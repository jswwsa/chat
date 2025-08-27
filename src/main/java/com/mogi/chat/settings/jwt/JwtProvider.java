package com.mogi.chat.settings.jwt;

import com.dtcenter.dtlab.type.TokenStatus;
import com.mogi.chat.entity.User;
import com.mogi.chat.repository.UserRepository;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.*;

@Component
public class JwtProvider {

    private final UserRepository userRepository;

    /**
     * Secret Key
     */
    private static final SecretKey SECRET_KEY = Jwts.SIG.HS512.key().build();

    /**
     * Expiration Time
     */
    private static final long ACCESS_VALIDATION_TIME = 1000 * 10;
    private static final long REFRESH_VALIDATION_TIME = 1000 * 1000;

    public JwtProvider(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Create Token
     *
     * @return Generated Token
     */
    public String create() {
        return create(null);
    }

    public String createRefreshToken() {
        return createRefreshToken(null);
    }

    /**
     * Create Token with Claims
     *
     * @param claims Claims List
     * @return Generated Token
     */
    public String create(List<JWTClaim> claims) {

        Date issuedAt = new Date();
        Date expiration = new Date(issuedAt.getTime() + ACCESS_VALIDATION_TIME);

        JwtBuilder builder = Jwts
                .builder()
                .signWith(SECRET_KEY)
                .issuedAt(issuedAt)
                .expiration(expiration);

        if (claims != null) {
            for (JWTClaim claim : claims) {
                builder.claim(claim.getKey(), claim.getValue());
            }
        }

        return builder.compact();
    }

    public String createRefreshToken(List<JWTClaim> claims) {
        Date issuedAt = new Date();
        Date expiration = new Date(issuedAt.getTime() + REFRESH_VALIDATION_TIME);

        JwtBuilder builder = Jwts
                .builder()
                .signWith(SECRET_KEY)
                .issuedAt(issuedAt)
                .expiration(expiration);

        if (claims != null) {
            for (JWTClaim claim : claims) {
                builder.claim(claim.getKey(), claim.getValue());
            }
        }

        return builder.compact();
    }

    /**
     * Check Token Validation
     *
     * @param token Token from Client
     * @return
     */
    public TokenStatus check(String token, List<JWTClaim> claims) {
        return read(token, claims);
    }

    /**
     * Read Claims from Token
     *
     * @param token  Token from Client
     * @param claims Claim List
     * @return
     */
    public TokenStatus read(String token, List<JWTClaim> claims) {
        try {
            if (token == null) {
                return TokenStatus.EMPTY_EXCEPTION;
            }

            token = token.replace("bearer ", "");

            Jws<Claims> raw = Jwts
                    .parser()
                    .verifyWith(SECRET_KEY)
                    .build()
                    .parseSignedClaims(token);

            if (claims != null) {
                for (JWTClaim claim : claims) {
                    claim.setValue(raw.getPayload().get(claim.getKey()));
                }
            }

            return TokenStatus.VALIDATE;
        } catch (SignatureException e) {
            System.out.println("Invalid JWT signature");
            return TokenStatus.SIGNATURE_EXCEPTION;
        } catch (MalformedJwtException e) {
            System.out.println("Invalid JWT token");
            return  TokenStatus.MALFORMED_EXCEPTION;
        } catch (ExpiredJwtException e) {
            System.out.println("Expired JWT token");
            return TokenStatus.EXPIRED_EXCEPTION;
        } catch (UnsupportedJwtException e) {
            System.out.println("Unsupported JWT token");
            return TokenStatus.UNSUPPORTED_EXCEPTION;
        } catch (IllegalArgumentException e) {
            System.out.println("JWT claims string is empty.");
            return TokenStatus.EMPTY_EXCEPTION;
        }
    }

    public JwtToken buildTokens(User user, List<JWTClaim> claims) {

        if (claims == null) {
            claims = new ArrayList<>();
        }

        claims.add(new JWTClaim("sub", String.valueOf(user.getId())));

        return JwtToken.builder()
                .accessToken(create(claims))
                .refreshToken(createRefreshToken(claims))
                .build();
    }

    public String resolveToken(HttpServletRequest request, String headerName) {
        return request.getHeader(headerName).replace("bearer ", "");
    }

//    public Authentication getAuthentication(String token) {
//        Jws<Claims> raw = Jwts
//                .parser()
//                .verifyWith(SECRET_KEY)
//                .build()
//                .parseSignedClaims(token);
//
//        User user = userRepository.findById(Long.parseLong(raw.getPayload().getSubject()));
//
//        Collection<GrantedAuthority> auth = new ArrayList<>();
//        auth.add(new SimpleGrantedAuthority(user.getRole().toString()));
//        auth.add(new SimpleGrantedAuthority(user.getRoleDept().toString()));
//
//        return new UsernamePasswordAuthenticationToken(user.getName(), user.getPassword(), auth);
//    }

    public String reIssueAccessToken(String refreshToken) {

        Jws<Claims> raw = Jwts
                .parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(refreshToken);

        List<JWTClaim> claims = new ArrayList<>();
        claims.add(new JWTClaim("sub", raw.getPayload().getSubject()));

        return create(claims);
    }

}
