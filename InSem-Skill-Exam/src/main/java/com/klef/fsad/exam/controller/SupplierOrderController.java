package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/supplierorder")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    // ── POST: Add Supplier Order ────────────────────────────────────────────
    @PostMapping("/add")
    public ResponseEntity<String> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        try {
            if (supplierOrder.getSupplierOrderId() == null) {
                return new ResponseEntity<>(
                        "Error: Supplier Order ID must not be null!",
                        HttpStatus.BAD_REQUEST);
            }
            String result = supplierOrderService.addSupplierOrder(supplierOrder);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(
                    "Error adding Supplier Order: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ── GET: View All Supplier Orders ───────────────────────────────────────
    @GetMapping("/viewall")
    public ResponseEntity<?> getAllSupplierOrders() {
        try {
            List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
            if (orders.isEmpty()) {
                return new ResponseEntity<>("No Supplier Orders found.", HttpStatus.OK);
            }
            return new ResponseEntity<>(orders, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(
                    "Error fetching Supplier Orders: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ── GET: View Supplier Order by ID ──────────────────────────────────────
    @GetMapping("/view/{id}")
    public ResponseEntity<?> getSupplierOrderById(@PathVariable Long id) {
        try {
            SupplierOrder order = supplierOrderService.getSupplierOrderById(id);
            if (order == null) {
                return new ResponseEntity<>(
                        "Supplier Order with ID " + id + " not found.",
                        HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(order, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(
                    "Error fetching Supplier Order: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
