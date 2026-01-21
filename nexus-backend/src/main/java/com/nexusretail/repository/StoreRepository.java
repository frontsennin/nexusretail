package com.nexusretail.repository;

import com.nexusretail.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StoreRepository extends JpaRepository<Store, Long> {
    Optional<Store> findByPhoneNumberId(String phoneNumberId);
    Optional<Store> findByWabaId(String wabaId);
}

