package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "supplier_orders")
public class SupplierOrder {

    @Id
    @Column(name = "supplier_order_id", nullable = false)
    private Long supplierOrderId;   // Manual ID — NO @GeneratedValue

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "order_date", nullable = false)
    private LocalDate orderDate;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "supplier_name", nullable = false, length = 100)
    private String supplierName;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "total_amount", nullable = false)
    private Double totalAmount;

    @Column(name = "delivery_address", length = 255)
    private String deliveryAddress;

    @Column(name = "remarks", length = 500)
    private String remarks;

    // ── Constructors ────────────────────────────────────────────────────────

    public SupplierOrder() {
    }

    public SupplierOrder(Long supplierOrderId, String name, LocalDate orderDate,
                         String status, String supplierName, Integer quantity,
                         Double totalAmount, String deliveryAddress, String remarks) {
        this.supplierOrderId = supplierOrderId;
        this.name            = name;
        this.orderDate       = orderDate;
        this.status          = status;
        this.supplierName    = supplierName;
        this.quantity        = quantity;
        this.totalAmount     = totalAmount;
        this.deliveryAddress = deliveryAddress;
        this.remarks         = remarks;
    }

    // ── Getters & Setters ───────────────────────────────────────────────────

    public Long getSupplierOrderId() { return supplierOrderId; }
    public void setSupplierOrderId(Long supplierOrderId) {
        this.supplierOrderId = supplierOrderId;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    @Override
    public String toString() {
        return "SupplierOrder{" +
                "supplierOrderId=" + supplierOrderId +
                ", name='" + name + '\'' +
                ", orderDate=" + orderDate +
                ", status='" + status + '\'' +
                ", supplierName='" + supplierName + '\'' +
                ", quantity=" + quantity +
                ", totalAmount=" + totalAmount +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}
