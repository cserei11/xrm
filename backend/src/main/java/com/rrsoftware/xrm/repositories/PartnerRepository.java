package com.rrsoftware.xrm.repositories;

import com.rrsoftware.xrm.model.entities.Partner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerRepository extends JpaRepository<Partner, Long> {
    boolean existsByTaxNumber(String taxNumber);
}