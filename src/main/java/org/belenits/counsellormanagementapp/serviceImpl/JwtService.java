package org.belenits.counsellormanagementapp.serviceImpl;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    private String secretKey="";

    public JwtService(){
        try{
            KeyGenerator keyGenerator=KeyGenerator.getInstance("HmacSHA256");
           SecretKey secretKey1= keyGenerator.generateKey();
           secretKey= Base64.getEncoder().encodeToString(secretKey1.getEncoded());
        }
        catch(NoSuchAlgorithmException exception){
            throw new RuntimeException(exception);
        }
    }

    public String generateToken(String userName) {

     Map<String,Object> claims=new HashMap<>();

     LocalDateTime issuedAt=LocalDateTime.now();
     LocalDateTime expireAt=issuedAt.plusMinutes(30);

     return Jwts.builder()
             .claims()
             .add(claims)
             .subject(userName)
             .issuedAt(Date.from(issuedAt.atZone(ZoneId.systemDefault()).toInstant()))
             .expiration(Date.from(expireAt.atZone(ZoneId.systemDefault()).toInstant()))
             .and()
             .signWith(getKey())
             .compact();

    }

    public Key getKey(){

        byte[] keyBytes= Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);

    }

    public String extractUserName(String token) {

        return Jwts.parser()
                .verifyWith((SecretKey) getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public Date extractExpiration(String token) {

        return Jwts.parser()
                .verifyWith((SecretKey) getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration();
    }

    private boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());
    }

    public boolean validateToken(String token, UserDetails userDetails) {

        String username = extractUserName(token);

        return username.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }
}
