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
import java.util.Map;

@RestController
@RequestMapping("/roles")
public class RolesController {

    @Autowired
    RolesService rolesService;

    // URL: GET /roles
    @GetMapping("/roles")
    public ResponseEntity<?> getAllRoles() {
        try {
            List<RolesResponse> roles = rolesService.getAllRoles();
            if (roles == null) {
                return new ResponseEntity<>(Map.of("message", "No roles found"), HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(roles, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // URL: GET /roles/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getRoleById(@PathVariable Long id) {
        try {
            RolesResponse role = rolesService.getRoleById(id);
            return new ResponseEntity<>(role, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // URL: POST /roles
    @PostMapping
    public ResponseEntity<?> addRole(@RequestBody RolesDto rolesDto) {
        try {
            // Ensure roles start with "ROLE_" if you are using Spring Security
            if (rolesDto.getRole() != null && !rolesDto.getRole().startsWith("ROLE_")) {
                rolesDto.setRole("ROLE_" + rolesDto.getRole());
            }
            RolesResponse savedRole = rolesService.saveRole(rolesDto);
            return ResponseEntity.status(savedRole.getStatusCode()).body(savedRole);
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    // URL: PUT /roles/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRole( @RequestBody RolesDto rolesDto, @PathVariable Long id) {
        try {
            // Fetch existing role to make sure it exists before updating

            RolesResponse updatedRole = rolesService.updateRole(rolesDto, id);

            return ResponseEntity.status(updatedRole.getStatusCode()).body(updatedRole);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // URL: DELETE /roles/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRole(@PathVariable Long id) {
        try {
            rolesService.deleteRole(id);
            return new ResponseEntity<>(Map.of("message", "Role deleted successfully"), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}