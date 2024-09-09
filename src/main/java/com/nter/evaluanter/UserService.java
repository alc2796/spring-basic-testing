package com.nter.evaluanter;

import java.util.List;
import java.util.Optional;

public interface UserService {
    UserEntity saveUser(UserEntity userEntity);

    List<UserEntity> findUsers();
    Optional<UserEntity> findUserByName(String userName);

    UserEntity findUserById(Integer userId);

    UserEntity deleteUserById(Integer userId);
}
