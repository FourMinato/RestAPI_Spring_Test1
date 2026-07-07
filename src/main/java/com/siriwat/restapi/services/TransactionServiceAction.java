package com.siriwat.restapi.services;

import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // สำคัญมาก
import java.util.List;

import com.siriwat.restapi.entity.Transaction;
import com.siriwat.restapi.entity.User;
import com.siriwat.restapi.repository.TransactionRepository;
import com.siriwat.restapi.repository.UserRepository;

@Service
public class TransactionServiceAction implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    @Autowired
    public TransactionServiceAction(TransactionRepository transactionRepository, UserRepository userRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAllByOrderByTimestampDesc();
    }

    @Override
    @Transactional
    public Transaction deposit(String userId, BigDecimal amount) {
        // 1. ค้นหาผู้ใช้ในระบบ
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("ไม่พบผู้ใช้งานรหัส: " + userId));

        // 2. คำนวณยอดเงินใหม่ (ใช้เมธอด .add() ของ BigDecimal)
        BigDecimal newBalance = user.getBalance().add(amount);
        user.setBalance(newBalance);
        userRepository.save(user); // อัปเดตยอดเงินในตาราง users

        // 3. บันทึกประวัติการทำรายการ
        Transaction transaction = new Transaction("DEPOSIT", amount, user);
        return transactionRepository.save(transaction); // บันทึกและรันเลขรายการธนาคารอัตโนมัติ
    }

    @Override
    @Transactional
    public Transaction withdraw(String userId, BigDecimal amount) {
        // 1. ค้นหาผู้ใช้ในระบบ
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("ไม่พบผู้ใช้งานรหัส: " + userId));

        // 2. ตรวจสอบว่าเงินในบัญชีพอให้ถอนไหม (compareTo < 0 หมายถึง
        // ยอดเงินน้อยกว่าจำนวนที่ถอน)
        if (user.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("ยอดเงินในบัญชีไม่เพียงพอสำหรับการทำรายการ");
        }

        // 3. หักยอดเงินออกจากบัญชี (ใช้เมธอด .subtract() ของ BigDecimal)
        BigDecimal newBalance = user.getBalance().subtract(amount);
        user.setBalance(newBalance);
        userRepository.save(user); // อัปเดตยอดเงินในตาราง users

        // 4. บันทึกประวัติการทำรายการ
        Transaction transaction = new Transaction("WITHDRAW", amount, user);
        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getTransactionHistory(String userId) {
        // 1. ตรวจสอบก่อนว่ามี User คนนี้ในระบบจริงๆ ไหม (ถ้าไม่มีให้โยน Error ออกไป)
        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("ไม่พบผู้ใช้งานรหัส: " + userId));

        // 2. ดึงประวัติที่เรียงลำดับเวลาเรียบร้อยแล้วส่งกลับไป
        return transactionRepository.findByUserIdOrderByTimestampDesc(userId);
    }

}
