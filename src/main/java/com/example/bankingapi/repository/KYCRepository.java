package com.example.bankingapi.repository;

import com.example.bankingapi.domain.KYC;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KYCRepository extends JpaRepository<KYC,Integer> {
}
