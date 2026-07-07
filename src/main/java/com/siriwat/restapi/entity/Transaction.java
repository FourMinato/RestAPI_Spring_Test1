package com.siriwat.restapi.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @Column(name = "id", updatable = false, nullable = false, length = 30)
    private String id;

    // ประเภทรายการ เช่น "DEPOSIT" (ฝาก), "WITHDRAW" (ถอน), "TRANSFER" (โอน)
    @Column(nullable = false, length = 20)
    private String type;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    // วันที่และเวลาที่ทำรายการ (สร้างอัตโนมัติ)
    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp = LocalDateTime.now();

    // ส่วนสำคัญ: การเชื่อมความสัมพันธ์ Many-to-One กลับไปหา User
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false) // สร้างคอลัมน์ user_id ในตารางนี้ เพื่อเก็บ ID ของ User
    @JsonIgnoreProperties("transactions") // "ยอมให้แสดงข้อมูล User ได้ แต่ในก้อน User นั้น ไม่ต้องเอาลิสต์ transactions
                                          // ออกมาโชว์ซ้ำนะ"
    // ส่งกลับไปให้หน้าบ้าน
    private User user;

    @PrePersist
    public void generateTransactionReferreance() {
        if (this.id == null) {
            String datePart = DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now());
            String randomPart = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            this.id = "TXN-" + datePart + "-" + randomPart;
        }
    }

    public Transaction() {
    }

    public Transaction(String type, BigDecimal amount, User user) {
        this.type = type;
        this.amount = amount;
        this.user = user;
    }

    // --- Getter & Setter ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}