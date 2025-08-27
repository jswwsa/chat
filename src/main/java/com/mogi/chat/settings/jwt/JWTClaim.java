package com.mogi.chat.settings.jwt;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class JWTClaim {

    private String key;

    private Object value;

}
