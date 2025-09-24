package com.example.demo.controller;

import com.example.demo.entity.UserList;
import com.example.demo.service.UserListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userlist")
public class UserListController {
    private final UserListService userListService;

    public UserListController(UserListService userListService) {
        this.userListService = userListService;
    }

    @GetMapping("/{userId}")
    public List<UserList> getUserList(@PathVariable Long userId) {
        return userListService.getUserList(userId);
    }

    @PostMapping
    public UserList addToUserList(@RequestBody UserList userList) {
        return userListService.addToUserList(userList);
    }
}
