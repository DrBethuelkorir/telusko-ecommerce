package com.kiptoo.e_com_tel.service.Roles;

import com.kiptoo.e_com_tel.Dtos.RolesDto;
import com.kiptoo.e_com_tel.Exeption.CustomExeption;
import com.kiptoo.e_com_tel.Response.RolesResponse;
import com.kiptoo.e_com_tel.Utils.DtosMapping;
import com.kiptoo.e_com_tel.models.Roles;
import com.kiptoo.e_com_tel.repo.RolesRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RolesService implements IRolesService {

    private final RolesRepo rolesRepo;

    // 1. Create or Update a Role
    public RolesResponse saveRole(RolesDto rolesDto) {
        Roles roles = new Roles();
        roles.setRole(rolesDto.getRole());

        Roles savedRoles = rolesRepo.save(roles);
        RolesDto rolesDto1 = DtosMapping.mapRolesEntityToRolesDto(savedRoles);

        return new RolesResponse(201, "Role created successfully", rolesDto1, null);
    }

    @Override
    public RolesResponse updateRole(RolesDto rolesDto,Long id) {

        Roles role = rolesRepo.findById(id)
                .orElseThrow(() -> new CustomExeption("role not found"));
        role.setRole(rolesDto.getRole());
        Roles savedRoles = rolesRepo.save(role);
        RolesDto rolesDto1 =  DtosMapping.mapRolesEntityToRolesDto(savedRoles);
        return new RolesResponse(200, "Role updated successfully", rolesDto1, null);
    }

    // 2. Get all roles
    public List<RolesResponse> getAllRoles() {
        List<Roles> roles = rolesRepo.findAll();
        List<RolesDto> rolesDtoList = roles.stream()
                .map(DtosMapping::mapRolesEntityToRolesDto)
                .collect(Collectors.toList());

        // Fixed the message here from "Role created" to "Roles retrieved"
        return Collections.singletonList(new RolesResponse(200, "Roles retrieved successfully", null, rolesDtoList));
    }

    // 3. Get a role by ID
    public RolesResponse getRoleById(Long id) {
        Roles role = rolesRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));

        RolesDto rolesDto = DtosMapping.mapRolesEntityToRolesDto(role);

        return new RolesResponse(200, "Role retrieved successfully", rolesDto, null);
    }

    // 4. Get a role by name (e.g., "ROLE_USER", "ROLE_ADMIN")
    public RolesResponse getRoleByName(String roleName) {
        Roles role = rolesRepo.findByRole(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found with name: " + roleName));

        RolesDto rolesDto = DtosMapping.mapRolesEntityToRolesDto(role);

        return new RolesResponse(200, "Role retrieved successfully", rolesDto, null);
    }

    // 5. Delete a role
    public RolesResponse deleteRole(Long id) {
        // Check if it exists first, otherwise it will throw an empty result exception
        if (!rolesRepo.existsById(id)) {
            throw new RuntimeException("Role not found with id: " + id);
        }

        rolesRepo.deleteById(id);

        // No DTO to return for a delete, so we pass null for both DTO fields
        return new RolesResponse(200, "Role deleted successfully", null, null);
    }
}