package com.user.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "BRANCH")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BranchEntity {

    @Id
    @Column(name = "branch_id", length = 36, nullable = false)
    private String branchId;

    @Column(name = "branch_name", length = 100, nullable = false)
    private String branchName;

    @Column(name = "location", length = 100)
    private String location;

    @Column(name = "manager_id", length = 36)
    private String managerId; // If you want a relationship, model as @ManyToOne

}
