package com.kiptoo.e_com_tel.controllers;

import com.kiptoo.e_com_tel.Dtos.RolesDto;
import com.kiptoo.e_com_tel.Response.RolesResponse;
import com.kiptoo.e_com_tel.models.Roles;
import com.kiptoo.e_com_tel.service.Roles.RolesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles") // Optional: Adds a base path for all endpoints here
public class RolesController {

    @Autowired
    RolesService rolesService;

    @GetMapping("/roles")
    public ResponseEntity<RolesResponse> getAllRoles() {
        RolesResponse roles = rolesService.getAllRoles();

        if (roles == null ) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(roles, HttpStatus.OK);
    }

    @GetMapping("/roles/{id}")
    public ResponseEntity<RolesResponse> getRoleById(@PathVariable Long id) {
        try {
            RolesResponse role = rolesService.getRoleById(id);
            return new ResponseEntity<>(role, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/roles")
    public ResponseEntity<RolesResponse> addRole(@RequestBody RolesDto rolesDto) {

            // Best practice: Ensure roles start with "ROLE_" if you are using Spring Security
            if (rolesDto.getRole() != null && !rolesDto.getRole().startsWith("ROLE_")) {
                rolesDto.setRole("ROLE_" + rolesDto.getRole());
            }
            RolesResponse savedRole = rolesService.saveRole(rolesDto);
            return  ResponseEntity.status(savedRole.getStatusCode()).body(savedRole); // 201 Created

    }

    @PutMapping("/roles/{id}")
    public ResponseEntity<RolesResponse> updateRole(@PathVariable Long id, @RequestBody RolesDto rolesDto) {
        try {
            // Fetch existing role to make sure it exists before updating
            RolesResponse existingRole = rolesService.getRoleById(id);

            return  ResponseEntity.status(existingRole.getStatusCode()).body(existingRole);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/roles/{id}")
    public ResponseEntity<?> deleteRole(@PathVariable Long id) {
        try {
            rolesService.deleteRole(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}