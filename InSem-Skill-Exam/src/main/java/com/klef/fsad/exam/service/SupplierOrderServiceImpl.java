package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierOrderServiceImpl implements SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    @Override
    public String addSupplierOrder(SupplierOrder supplierOrder) {
        if (supplierOrder.getSupplierOrderId() == null) {
            return "Error: Supplier Order ID must not be null. Please provide a valid ID.";
        }
        if (supplierOrderRepository.existsById(supplierOrder.getSupplierOrderId())) {
            return "Error: Supplier Order with ID " + supplierOrder.getSupplierOrderId() + " already exists.";
        }
        supplierOrderRepository.save(supplierOrder);
        return "Supplier Order Added Successfully with ID: " + supplierOrder.getSupplierOrderId();
    }

    @Override
    public List<SupplierOrder> getAllSupplierOrders() {
        return supplierOrderRepository.findAll();
    }

    @Override
    public SupplierOrder getSupplierOrderById(Long id) {
        Optional<SupplierOrder> order = supplierOrderRepository.findById(id);
        return order.orElse(null);
    }
}
