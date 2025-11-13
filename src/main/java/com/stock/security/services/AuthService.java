package com.stock.security.services;

import com.stock.constants.Constants;
import com.stock.controller.authcontroller.request.LoginRequest;
import com.stock.controller.authcontroller.request.SignupRequest;
import com.stock.controller.authcontroller.request.UpdatePasswordRequest;
import com.stock.controller.authcontroller.response.JwtResponse;
import com.stock.exception.BadRequestException;
import com.stock.exception.ResourceNotFoundException;
import com.stock.model.Role;
import com.stock.model.User;
import com.stock.model.enums.RoleType;
import com.stock.repository.RoleRepository;
import com.stock.repository.UserRepository;
import com.stock.security.jwt.JwtUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void register(@Valid SignupRequest signUpRequest, MultipartFile file) {

        if (Boolean.TRUE.equals(userRepository.existsByEmail(signUpRequest.getEmail()))) {
            throw new IllegalArgumentException(String.format(Constants.EMAIL_ALREADY_EXISTS, signUpRequest.getEmail()));
        }

        // Create new user's account
        User user = new User();
        user.setUserName(userNameSaveFormat(signUpRequest.getUserName()));
        user.setEmail(signUpRequest.getEmail());
        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
        user.setUserSurname(userNameSaveFormat(signUpRequest.getUserSurname()));
        user.setCreatedDate(LocalDateTime.now());

        //  Set<String> strRoles = signUpRequest.getRole();
        Set<Role> roles = new HashSet<>();

        if (signUpRequest.getRole() == null) {
            Role userRole = roleRepository.findByName(RoleType.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException(String.format(Constants.ROLE_NOT_FOUND, RoleType.ROLE_USER)));
            roles.add(userRole);
        } else {
            Role adminRole = roleRepository.findByName(RoleType.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException(String.format(Constants.ROLE_NOT_FOUND, RoleType.ROLE_ADMIN)));
            roles.add(adminRole);
        }
        user.setRoles(roles);
        userRepository.save(user);
    }

    public JwtResponse signIn(@Valid LoginRequest loginRequest) {
        boolean existsEmail = userRepository.existsByEmail(loginRequest.getEmail());
        if (!existsEmail) {
            throw new BadRequestException(String.format(Constants.EMAIL_NOT_FOUND, loginRequest.getEmail()));
        }
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return new JwtResponse(jwt,
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getSurname(),
                userDetails.getEmail(),
                roles);
    }

    @Transactional
    public void updatePassword(@Valid UpdatePasswordRequest updatePasswordRequest) {
        User user = getCurrentUser();
        if (!passwordEncoder.matches(updatePasswordRequest.getOldPassword(), user.getPassword())) {
            throw new BadRequestException(Constants.PASSWORD_NOT_MISMATCH);
        }
        String hashedPassword = passwordEncoder.encode(updatePasswordRequest.getNewPassword());
        user.setPassword(hashedPassword);
        userRepository.save(user);
    }

    public User getCurrentUser() {
        String email = SecurityUtils.getCurrentUserLogin().orElseThrow(() ->
                new ResourceNotFoundException(Constants.USER_NOT_FOUND));
        return getUserByEmail(email);
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NoSuchElementException(Constants.USER_NOT_FOUND));
    }

    public String userNameSaveFormat(String username) {
        String[] words = username.split("\\s+");
        StringBuilder formattedName = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                formattedName.append(word.substring(0, 1).toUpperCase())
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }
        }
        return formattedName.toString().trim();
    }
}
