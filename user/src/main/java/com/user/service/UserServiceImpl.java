package com.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.user.dto.NewUserDto;
import com.user.entities.UserEntity;
import com.user.exception.BusinessException;
import com.user.exception.ErrorCode;
import com.user.repo.UserRepo;
@Service
public class UserServiceImpl implements UserService {

    private UserRepo userRepository;

    @Autowired
    public UserServiceImpl(UserRepo ur) {
        this.userRepository = ur;
    }

    @Override
    public List<UserEntity> getallUsers() {
        return userRepository.findAll();
    }

    public UserEntity registerNewUser(NewUserDto newUserDto) {
        // Basic input validation (could also use @Valid in controller)
        if (newUserDto.getUsername() == null || newUserDto.getUsername().isBlank()) {
            throw new BusinessException(ErrorCode.VALIDATION_ERROR);
        }
        if (newUserDto.getEmail() == null || newUserDto.getEmail().isBlank()) {
            throw new BusinessException(ErrorCode.VALIDATION_ERROR);
        }
        // Username/email must be unique
        if (userRepository.existsByUsername(newUserDto.getUsername())) {
            throw new BusinessException(ErrorCode.DATA_INTEGRITY);
        }
        if (userRepository.existsByEmail(newUserDto.getEmail())) {
            throw new BusinessException(ErrorCode.DATA_INTEGRITY);
        }

        UserEntity newUser = UserEntity.builder()
                .username(newUserDto.getUsername())
                .email(newUserDto.getEmail())
                .password(newUserDto.getPassword()) // Hash in real application!
                .branchId(newUserDto.getBranchId())
                .role("CUSTOMER")
                .status("ACTIVE")
                .build();

        try {
            return userRepository.save(newUser);
        } catch (DataIntegrityViolationException ex) {
            throw new BusinessException(ErrorCode.DATA_INTEGRITY); // Fallback for DB constraint
        }
    }

    @Override
    public UserEntity updateUser(Long userId, NewUserDto newUserDto) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        if (!user.getUsername().equals(newUserDto.getUsername()) &&
                userRepository.existsByUsername(newUserDto.getUsername())) {
            throw new BusinessException(ErrorCode.DATA_INTEGRITY);
        }
        if (!user.getEmail().equals(newUserDto.getEmail()) &&
                userRepository.existsByEmail(newUserDto.getEmail())) {
            throw new BusinessException(ErrorCode.DATA_INTEGRITY);
        }

        user.setUsername(newUserDto.getUsername());
        user.setEmail(newUserDto.getEmail());
        user.setPassword(newUserDto.getPassword()); // Hash in real application!
        user.setBranchId(newUserDto.getBranchId());

        try {
            return userRepository.save(user);
        } catch (DataIntegrityViolationException ex) {
            throw new BusinessException(ErrorCode.DATA_INTEGRITY);
        }
    }

    @Override
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }
        userRepository.deleteById(userId);
    }

	@Override
	public UserEntity getById(Long userId) {
		return userRepository.findById(userId)
				.orElseThrow(()->new BusinessException(ErrorCode.USER_NOT_FOUND));
	}
}
	

