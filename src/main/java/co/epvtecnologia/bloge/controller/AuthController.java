package co.epvtecnologia.bloge.controller;

import co.epvtecnologia.bloge.model.LoginRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<?> login(HttpServletRequest request,
                                   @RequestBody LoginRequest login) throws Exception {

        request.login(login.getUsername(), login.getPassword());
        return ResponseEntity.ok("Login OK");
    }
}
