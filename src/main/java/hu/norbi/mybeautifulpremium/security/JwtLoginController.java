package hu.norbi.mybeautifulpremium.security;


import hu.norbi.mybeautifulpremium.dto.LoginRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class JwtLoginController {


    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/api/login")
    public String login(@RequestBody LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.employeeCode(),
                        loginRequest.password()));

        return jwtService.createJwtToken((UserDetails)authentication.getPrincipal());

    }

}
