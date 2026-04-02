package com.id.cozy.home.cozystore.repository;

import com.id.cozy.home.cozystore.entity.PurchaseEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseRepository extends JpaRepository<PurchaseEntity, Long> {

    List<PurchaseEntity> findAllByOrderByPurchasedAtDesc();
}
