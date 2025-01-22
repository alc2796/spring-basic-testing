package com.nter.evaluanter;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final List<UserEntity> users = new ArrayList<>();
    private Integer idUser = 0;

    public UserEntity saveUser(UserEntity userEntity) {
        if (findUserByName(userEntity.getName()).isPresent())
            throw new UserAlreadyExistsException("User with name '" + userEntity.getName() + "' already exists");

        userEntity.setId(++idUser);
        users.add(userEntity);
        return userEntity;
    }

    public List<UserEntity> findUsers() {
        return users;
    }

    public Optional<UserEntity> findUserByName(String userName) {
        return users.stream()
                .filter(user -> user.getName().equals(userName))
                .findFirst();
    }

    public UserEntity findUserById(Integer userId) {
        return users.stream()
                .filter(user -> user.getId().equals(userId))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));
    }

    public UserEntity deleteUserById(Integer userId) {
        UserEntity userEntity = findUserById(userId);
        users.removeIf(user -> user.getId().equals(userId));
        return userEntity;
    }
}
