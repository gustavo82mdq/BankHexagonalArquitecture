package com.bank.infrastructure.adapters.output.jpa.repository;

import com.bank.infrastructure.adapters.output.jpa.data.HolderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HolderRepository extends JpaRepository<HolderEntity, Long> {
    Optional<HolderEntity> findByTaxIdentifierTypeAndTaxIdentifierValue(String taxIdentifierType, String taxIdentifierValue);
}
