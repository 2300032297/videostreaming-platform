package com.example.demo.service;

import com.example.demo.entity.UserList;
import com.example.demo.repository.UserListRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserListService {
    private final UserListRepository userListRepository;

    public UserListService(UserListRepository userListRepository) {
        this.userListRepository = userListRepository;
    }

    public List<UserList> getUserList(Long userId) {
        return userListRepository.findByUserId(userId);
    }

    public UserList addToUserList(UserList userList) {
        return userListRepository.save(userList);
    }
}
