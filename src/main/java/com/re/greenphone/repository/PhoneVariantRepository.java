package com.re.greenphone.repository;

import com.re.greenphone.entity.PhoneVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PhoneVariantRepository extends JpaRepository<PhoneVariant, Long> {

    List<PhoneVariant> findByPhoneId(Long phoneId);

    Optional<PhoneVariant> findBySku(String sku);
}
