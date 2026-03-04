package cloudflight.integra.backend.controller;

import cloudflight.integra.backend.models.User;
import cloudflight.integra.backend.security.CustomUserDetails;
import cloudflight.integra.backend.security.JwtUtils;
import cloudflight.integra.backend.service.UserService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;


    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) {

        if (userService.findByUsername(request.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username already exists!");
        }

        if (userService.findByUsername(request.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists!");        }

        // cream un obiect User nou cu datele din cerere
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());  // parola va fi criptată în UserService
        user.setEmail(request.getEmail());


        // salvam in baza de date si returnam un raspuns de succes
        User savedUser = userService.registerUser(user);

        // returnam un mesaj de succes și numele de utilizator în răspuns
        return new RegisterResponse("User registered successfully", savedUser.getUsername());
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        // autentificam utilizatorul (logica de autentificare va fi implementată în UserDetailsService)
        Authentication authentication = authenticationManager.authenticate(
            new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                request.getUsername(), request.getPassword()
            )
        );

        // extragem detaliile utilizatorului autentificat
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal() ;
        Set<String> roles = userDetails.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .collect(Collectors.toSet());

        // generam un token JWT pentru utilizatorul autentificat
        String token = jwtUtils.generateToken(authentication.getName(),roles);

        // returnam token-ul JWT și numele de utilizator în răspuns
        return new LoginResponse(token, userDetails.getUsername());
    }

    // clasa pentru cererea de login, contine username si parola
    @Data
    public static class LoginRequest {
        private String username;  // numele de utilizator
        private String password;  // Parola
    }

    /**
     * raspuns pentru inregistrare reusita
     */
    @Data
    public static class LoginResponse {
        private final String token;
        private final String username;
    }

    /**
     * contine user parola si emailul pentru inregistrare
     */
    @Data
    public static class RegisterRequest {
        private String username;  // Numele de utilizator dorit
        private String password;  // Parola dorită
        private String email;     // Adresa de email
    }

    /**
     * raspuns pentru inregistrare reusita
     */
    @Data
    public static class RegisterResponse {
        private final String message;
        private final String username;
    }

}
