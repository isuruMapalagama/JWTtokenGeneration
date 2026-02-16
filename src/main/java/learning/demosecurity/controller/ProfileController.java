package learning.demosecurity.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProfileController {

    @GetMapping("/profile")
    public Map<String, Object> profile(Authentication auth){
        return Map.of(
                "username",auth.getName(),
                "authorities", auth.getAuthorities()
        );
    }
}
