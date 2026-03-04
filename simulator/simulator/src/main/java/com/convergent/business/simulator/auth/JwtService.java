package com.convergent.business.simulator.auth;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.*;
import com.nimbusds.jwt.*;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    private final byte[] secret = "verysecretkeyverysecretkey123456".getBytes();
    private final long expiryMs = 60 * 60 * 1000;

    public String issueToken(Long userId, String username) {
        try {

            JWSSigner signer = new MACSigner(secret);

            JWTClaimsSet claims = new JWTClaimsSet.Builder()
                    .subject(username)
                    .claim("uid", userId)
                    .issueTime(new Date())
                    .expirationTime(new Date(System.currentTimeMillis() + expiryMs))
                    .build();

            SignedJWT signedJWT = new SignedJWT(
                    new JWSHeader(JWSAlgorithm.HS256),
                    claims
            );

            signedJWT.sign(signer);

            return signedJWT.serialize();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Long parseUserId(String token) {
        try {

            SignedJWT jwt = SignedJWT.parse(token);

            JWSVerifier verifier = new MACVerifier(secret);

            if (!jwt.verify(verifier)) {
                throw new RuntimeException("Invalid token");
            }

            Object uid = jwt.getJWTClaimsSet().getClaim("uid");

            if (uid instanceof Integer i) return i.longValue();
            if (uid instanceof Long l) return l;

            throw new RuntimeException("Invalid uid claim");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public long expirySeconds() {
        return expiryMs / 1000;
    }
}