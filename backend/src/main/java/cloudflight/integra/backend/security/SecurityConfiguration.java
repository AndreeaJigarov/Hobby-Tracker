package cloudflight.integra.backend.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.core.userdetails.UserDetailsService;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;


@Configuration
@EnableWebSecurity
public class SecurityConfiguration {


    // da
    // Endpont-uri care nu cer token de autentificare (sunt publice)
    private static final String[] WHITE_LIST_URL = {
        "/auth/**",  // toate endpoint-urile din auth sunt publice (register, login)
        "/test/**",  // endpoint-ul de test este public
        "/error",// endpoint-ul pentru error pentru debugging
        "/v3/api-docs/**",
        "/v3/api-docs.yaml", // endpoint-urile pentru OpenAPI
    };


    private final UserDetailsService userDetailsService;

    private final AuthEntryPointJwt unauthorizedHandler;

    // Filtrul care verifica JWT-ul la fiecare request
    private final AuthTokenFilter authTokenFilter;

    public SecurityConfiguration(UserDetailsService userDetailsService,
                                AuthEntryPointJwt unauthorizedHandler, AuthTokenFilter authTokenFilter) {

        this.userDetailsService = userDetailsService;
        this.unauthorizedHandler = unauthorizedHandler;
        this.authTokenFilter = authTokenFilter;
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Dezactivam CSRF pentru ca folosim JWT (stateless, nu sesiuni)
            .csrf(AbstractHttpConfigurer::disable)

            // Activam CORS cu configurarea custom
            .cors(org.springframework.security.config.Customizer.withDefaults())

            // Configurare reguli de acces
            .authorizeHttpRequests(req -> req
                .requestMatchers(WHITE_LIST_URL).permitAll() // Pentru endpoint-urile publice
                .anyRequest() // toate celelalte request-uri necesita token
                .authenticated()
            )

            // Ce se intampla daca user-ul nu are drept de acces
            // unauthorizedHandler e din clasa AuthEntryPointJwt (trimite 401 si blocheaza request-ul)
            .exceptionHandling(ex -> ex.authenticationEntryPoint(unauthorizedHandler))


            // Setam aplicatia ca STATELESS -> nu se folosesc sesiuni
            .sessionManagement(session -> session.sessionCreationPolicy(STATELESS))

            // Setam providerul de autentificare (DB + BCrypt)
            .authenticationProvider(authenticationProvider())

            // Adaugam filtrul JWT inainte de filtrul standard de username/password
            .addFilterBefore(
                authTokenFilter, // filtrul care verifica tokenul JWT
                UsernamePasswordAuthenticationFilter.class // filtru standard Spring Security pt. user/pass
            );
        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        // Creaza un AuthenticationProvider care stie sa valideze username + parola
        // folosind UserDetailsService (cum sa incarce userul din DB)
        // si PasswordEncoder (cum sa verifice parola criptata)
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Folosim BCrypt pentru a cripta parolele
        return new BCryptPasswordEncoder();
    }

}
