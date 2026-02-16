package learning.demosecurity.controller;

import learning.demosecurity.model.AppUser;
import learning.demosecurity.model.LoginRequest;
import learning.demosecurity.model.LoginResponse;
import learning.demosecurity.repository.UserRepository;
import learning.demosecurity.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authManager, UserRepository userRepo, JwtService jwtService) {
        this.authManager = authManager;
        this.userRepo = userRepo;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req){
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username, req.password)
        );

        AppUser user = userRepo.findByUsername(req.username)
                .orElseThrow(()-> new RuntimeException("User not found"));
        String token = jwtService.generateToken(user.getUsername(), user.getRole());

        return ResponseEntity.ok(new LoginResponse(token));

    }
}
