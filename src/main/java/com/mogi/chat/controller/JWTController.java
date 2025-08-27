package com.mogi.chat.controller;

import com.dtcenter.dtlab.settings.jwt.JwtProvider;
import com.dtcenter.dtlab.settings.jwt.JwtToken;
import com.dtcenter.dtlab.type.TokenStatus;
import com.dtcenter.dtlab.entity.User;
import com.dtcenter.dtlab.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jwt")
public class JWTController {

    private final JwtProvider jwtProvider;
    private final UserRepository userRepository;

    public JWTController(JwtProvider jwtProvider, UserRepository userRepository) {
        this.jwtProvider = jwtProvider;
        this.userRepository = userRepository;
    }

    @PostMapping("/generate")
    public ResponseEntity<?> generateToken(@RequestBody User user) {
        User checkUser = userRepository.findByName(user.getName());

        if (checkUser == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        JwtToken result = jwtProvider.buildTokens(checkUser, null);
        System.out.println("ACCESS : " + result.getAccessToken());
        System.out.println("REFRESH : " + result.getRefreshToken());

        if (checkUser.getRefreshToken() == null) {
            checkUser.setRefreshToken(result.getRefreshToken());
        }

        return ResponseEntity
                .ok()
                .header("Authorization", "bearer " + result.getAccessToken())
                .header("Refresh", "bearer " + checkUser.getRefreshToken())
                .body(null);
    }

    @GetMapping("/refresh")
    public ResponseEntity<?> findRefreshToken(HttpServletRequest request) {
        String refreshToken = request.getHeader("Refresh");

        if (refreshToken != null) {
            return ResponseEntity.ok(refreshToken);
        } else  {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/access")
    public ResponseEntity<?> findAccessToken(HttpServletRequest request) {
        String accessToken = request.getHeader("Authorization");

        if (accessToken != null) {
            return ResponseEntity.ok(accessToken);
        } else  {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/check")
    public ResponseEntity<?> check(HttpServletRequest request) {
        System.out.println("CHECK TOKEN : " + jwtProvider.resolveToken(request, "Authorization"));
        try {
            if (jwtProvider.check(request.getHeader("Authorization"), null).equals(TokenStatus.VALIDATE)) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
