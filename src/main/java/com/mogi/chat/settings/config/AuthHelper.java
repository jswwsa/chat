package com.mogi.chat.settings.config;

import com.dtcenter.dtlab.type.Role;
import org.springframework.stereotype.Component;

@Component
public class AuthHelper {

//    public boolean getAuth(String role) {
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//        return auth.getAuthorities().stream()
//                .map(GrantedAuthority::getAuthority)
//                .anyMatch(i -> Role.valueOf(role).getValues().contains(i));
//    }
}
