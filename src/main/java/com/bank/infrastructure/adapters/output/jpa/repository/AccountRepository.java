package com.bank.infrastructure.adapters.output.jpa.repository;

import com.bank.infrastructure.adapters.output.jpa.data.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, UUID> {
    @Override
    Optional<AccountEntity> findById(UUID uuid);
}
