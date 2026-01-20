package com.ap.repo;

import com.ap.entity.User;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepo {
    private final Map<UUID, User> userMap;

    public UserRepo(){
        this.userMap = new ConcurrentHashMap<>();
    }

    public User getUser(UUID userId){
        return userMap.get(userId);
    }

    public void addUser(User user){
        userMap.put(user.getId(), user);
    }
}
