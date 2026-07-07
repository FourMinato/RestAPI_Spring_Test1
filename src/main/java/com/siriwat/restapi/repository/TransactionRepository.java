package com.siriwat.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import com.siriwat.restapi.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, String> {

    // ค้นหาประวัติทั้งหมดของ user คนนี้ และเรียงลำดับจากเวลาใหม่สุด (Desc)
    // ไปเก่าสุด
    List<Transaction> findByUserIdOrderByTimestampDesc(String userId);

    List<Transaction> findAllByOrderByTimestampDesc();
}
