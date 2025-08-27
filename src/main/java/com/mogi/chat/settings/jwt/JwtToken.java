package com.mogi.chat.settings.jwt;

import lombok.*;
import org.springframework.stereotype.Component;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Component
public class JwtToken {

    private String accessToken;

    private String refreshToken;
}
