package com.kiptoo.e_com_tel.Dtos;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.kiptoo.e_com_tel.models.Roles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UsersDto {
    private Long id;
    private String email;
    private String password;
    private List<RolesDto> rolesDto;
}