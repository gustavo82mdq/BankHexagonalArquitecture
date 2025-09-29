package com.bank.infrastructure.adapters.output.jpa.repository;

import com.bank.infrastructure.adapters.output.jpa.data.TransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TransferRepository extends JpaRepository<TransferEntity, UUID> {
    @Override
    Optional<TransferEntity> findById(UUID uuid);
}
