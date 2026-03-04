package cloudflight.integra.backend.controller;

import cloudflight.integra.backend.security.JwtUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/test")
    public List<String> testEndpoint() {
        return List.of("hello", "world");
    }

    @GetMapping("/protected/info")
    // endpoint protejat care returneaza informatii despre utilizatorul autentificat pentru test
    public Map<String, Object> protectedEndpoint() {
        /* acest endpoint este doar pentru testare, dar in aplicatia reala,
        ar putea fi un endpoint care returneaza informatii despre profilul utilizatorului sau alte date sensibile.

        necesar ca acest endpoint sa fie protejat in SecurityConfig, astfel incat doar utilizatorii autentificati
        sa poata accesa acest endpoint.

        endpoint are nevoie de un token valid pentru a fi accesat,
        iar JwtUtils va extrage informatiile despre utilizator din token.
        */
        var user = JwtUtils.getAuthenticatedUser();
        return Map.of(
            "username", user.getUsername(),
            "userId", user.getId()
        );
    }
}
