package com.denis.poetrybackend.controller.admin;

import com.denis.poetrybackend.dto.admin.LoginRequest;
import com.denis.poetrybackend.dto.admin.LoginResponse;
import com.denis.poetrybackend.util.AdminProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AuthController {


    private final AdminProperties admin;


    public AuthController(AdminProperties admin) {
        this.admin = admin;
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request
    ) {
        System.out.println(admin.getLogin());
        System.out.println(admin.getPassword());
        System.out.println(admin.getToken());
        if(
                request.login().equals(admin.getLogin())
                        &&
                        request.password().equals(admin.getPassword())
        ){

            return ResponseEntity.ok(
                    new LoginResponse(
                            admin.getToken()
                    )
            );

        }


        return ResponseEntity
                .status(401)
                .build();
    }
}