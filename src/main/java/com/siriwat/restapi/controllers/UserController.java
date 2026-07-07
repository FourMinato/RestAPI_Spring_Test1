package com.siriwat.restapi.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.siriwat.restapi.entity.User;
import com.siriwat.restapi.services.UserService;

@RestController
@RequestMapping("/api")
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // สร้าง user ใหม่ — UUID จะถูก generate อัตโนมัติ
    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public User addUser(@RequestBody User user) {
        user.setId(null); // ล้าง id เพื่อให้ Hibernate generate UUID ให้
        return userService.save(user);
    }

    // ดึง user ทั้งหมด
    @GetMapping("/users")
    public List<User> getAllUser() {
        return userService.getAllUser();
    }

    // ดึง user ตาม UUID
    @GetMapping("/users/{id}")
    public User getUser(@PathVariable String id) {
        return userService.findById(id);
    }

    // ลบ user ตาม UUID
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable String id) {
        userService.findById(id); // throw 404 ถ้าไม่เจอ
        userService.deleteById(id);
        return "Deleted user with id " + id + " successfully";
    }

    // อัพเดท user (ต้องส่ง id มาใน body)
    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable String id, @RequestBody User user) {
        User existingUser = userService.findById(id); // throw 404 ถ้าไม่เจอ
        user.setId(id); // ป้องกัน id ใน body ไม่ตรงกับ path
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword(existingUser.getPassword());
        }
        return userService.save(user);
    }
}
