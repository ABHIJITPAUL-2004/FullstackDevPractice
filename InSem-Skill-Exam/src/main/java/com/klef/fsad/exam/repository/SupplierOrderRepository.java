package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.SupplierOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupplierOrderRepository extends JpaRepository<SupplierOrder, Long> {

    List<SupplierOrder> findByStatus(String status);

    List<SupplierOrder> findBySupplierName(String supplierName);
}
