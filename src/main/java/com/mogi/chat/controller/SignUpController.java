package com.mogi.chat.controller;

import com.dtcenter.dtlab.settings.jwt.JwtProvider;
import com.dtcenter.dtlab.entity.User;
import com.dtcenter.dtlab.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sign")
public class SignUpController {

    private final JwtProvider jwtProvider;

    private final UserRepository userRepository;

    public SignUpController(JwtProvider jwtProvider, UserRepository userRepository) {
        this.jwtProvider = jwtProvider;
        this.userRepository = userRepository;
    }

    @PostMapping("/join")
    public ResponseEntity<?> join(@RequestBody User user) {
        user.setRefreshToken(jwtProvider.createRefreshToken());
        userRepository.save(user);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
