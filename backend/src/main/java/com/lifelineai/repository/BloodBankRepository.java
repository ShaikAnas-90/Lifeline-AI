package com.lifelineai.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.lifelineai.model.entity.BloodBank;

@Repository
public interface BloodBankRepository
        extends JpaRepository<BloodBank, UUID>,
                JpaSpecificationExecutor<BloodBank> {

    List<BloodBank> findAllByOrderByNameAsc();

    Optional<BloodBank> findById(UUID id);

    List<BloodBank> findAllByCityIgnoreCaseOrderByNameAsc(String city);

    List<BloodBank> findAllByBloodGroupIgnoreCaseOrderByNameAsc(String bloodGroup);

    List<BloodBank> findAllByCityIgnoreCaseAndBloodGroupIgnoreCaseOrderByNameAsc(
            String city,
            String bloodGroup
    );
}