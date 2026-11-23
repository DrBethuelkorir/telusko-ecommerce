package com.kiptoo.e_com_tel.service.Roles;

import com.kiptoo.e_com_tel.Dtos.RolesDto;
import com.kiptoo.e_com_tel.Response.RolesResponse;

import java.util.List;

public interface IRolesService {

    RolesResponse saveRole(RolesDto rolesDto);

    RolesResponse updateRole(RolesDto rolesDto, Long id);

    List<RolesResponse> getAllRoles();

    RolesResponse getRoleById(Long id);


    RolesResponse deleteRole(Long id);
}