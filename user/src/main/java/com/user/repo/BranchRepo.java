package com.user.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.user.entities.BranchEntity;

@Repository
public interface BranchRepo extends JpaRepository<BranchEntity, String> {

}
