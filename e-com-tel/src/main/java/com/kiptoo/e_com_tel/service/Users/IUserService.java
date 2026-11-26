package com.kiptoo.e_com_tel.service.Users;

import com.kiptoo.e_com_tel.Dtos.UsersDto;
import com.kiptoo.e_com_tel.Response.UsersResponse;
import com.kiptoo.e_com_tel.models.Users;

import java.util.List;

public interface IUserService {
    UsersResponse saveUser(UsersDto usersDto);
    List<Users> getAllUsers();
    Users getUserById(Long id);
    Users getUserByEmail(String email);
    void deleteUser(Long id);
    String login(UsersDto usersDto);
}
