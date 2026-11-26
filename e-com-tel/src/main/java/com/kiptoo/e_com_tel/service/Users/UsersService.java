package com.kiptoo.e_com_tel.service.Users;

import com.kiptoo.e_com_tel.Dtos.UsersDto;
import com.kiptoo.e_com_tel.Exeption.CustomExeption;
import com.kiptoo.e_com_tel.Response.UsersResponse;
import com.kiptoo.e_com_tel.Security.JwtService;
import com.kiptoo.e_com_tel.Utils.DtosMapping;
import com.kiptoo.e_com_tel.models.Users;
import com.kiptoo.e_com_tel.repo.RolesRepo;
import com.kiptoo.e_com_tel.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.kiptoo.e_com_tel.models.Roles;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsersService implements IUserService {

    private final UserRepo userRepo;
    private final RolesRepo rolesRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public UsersResponse saveUser(UsersDto usersDto) {

        // 1. Check if user exists
        if (userRepo.findByEmail(usersDto.getEmail()).isPresent()) {
            throw new CustomExeption("User with this email already exists!");
        }

        // 2. Create new user and set basic fields
        Users users = new Users();
        users.setEmail(usersDto.getEmail());
        users.setPassword(passwordEncoder.encode(usersDto.getPassword()));

        Roles defaultRole = rolesRepo.findByRole("ROLE_USER")
                .orElseThrow(() -> new CustomExeption("Default role ROLE_USER not found in database. Please create it first."));

        // 4. Assign the role to the user
        users.setRoles(List.of(defaultRole));

        // 5. Keep both sides of the @ManyToMany relationship in sync
        defaultRole.getUsers().add(users);

        // 6. Save to database
        Users savedUser = userRepo.save(users);

        // 7. Map back to DTO for the response
        UsersDto usersDto1 = DtosMapping.mapUserEntityToUserDto(savedUser);

        return new UsersResponse(200L, "User created successfully with default ROLE_USER", usersDto1, null);
    }

    @Override
    public List<Users> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public Users getUserById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    public Users getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }

    @Override
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }

    @Override
    public String login(UsersDto usersDto) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(usersDto.getEmail(), usersDto.getPassword()));
        if(authentication.isAuthenticated()){
            return jwtService.generateToken(usersDto.getEmail());
        }
        return "Failure";
    }
}