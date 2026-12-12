package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;

import java.util.List;

public interface SupplierOrderService {

    String addSupplierOrder(SupplierOrder supplierOrder);

    List<SupplierOrder> getAllSupplierOrders();

    SupplierOrder getSupplierOrderById(Long id);
}
