package com.mogi.chat.controller;

import com.dtcenter.dtlab.settings.jwt.JwtProvider;
import com.dtcenter.dtlab.entity.User;
import com.dtcenter.dtlab.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
//@PreAuthorize("hasRole('ROLE_MANAGER') and hasRole('ROLE_WSA')")
public class UserController {

    private final JwtProvider jwtProvider;

    private final UserRepository userRepository;

    public UserController(JwtProvider jwtProvider, UserRepository userRepository) {
        this.jwtProvider = jwtProvider;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        User checkUser = userRepository.findByName(user.getName());

        if (checkUser == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(checkUser, HttpStatus.OK);
//        JwtToken result = jwtProvider.buildTokens(checkUser, null);
//        System.out.println("ACCESS : " + result.getAccessToken());
//        System.out.println("REFRESH : " + result.getRefreshToken());
//
//        if (checkUser.getRefreshToken() == null) {
//            checkUser.setRefreshToken(result.getRefreshToken());
//        }
//
//        return ResponseEntity
//                .ok()
//                .header("Authorization", "bearer " + result.getAccessToken())
//                .header("Refresh", "bearer " + checkUser.getRefreshToken())
//                .body(null);
    }

    @GetMapping("/all")
    public ResponseEntity<?> userList(HttpServletRequest request) {

        List<User> all = userRepository.findAll();

        return new ResponseEntity<>(all, HttpStatus.OK);
    }
}