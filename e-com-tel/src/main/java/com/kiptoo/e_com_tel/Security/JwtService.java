package com.kiptoo.e_com_tel.Security;

import io.jsonwebtoken.Claims;
import java.util.function.Function;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    String jwtSecrets = "QmQeYb67M3LzHycoJvzfz6iATj6vNVPx1w/wO8VBig0=";

    public String generateToken(String email){
        Map<String, Object> claims=  new HashMap<>();

        return Jwts.builder()
                .claims()
                .add(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 60 * 60 * 10 * 1000))
                .and()
                .signWith(getKey())
                .compact();
    }

    private SecretKey getKey() {
        byte[] keybyte = Decoders.BASE64.decode(jwtSecrets);

        return Keys.hmacShaKeyFor(keybyte);
    }

    public String extractUserName(String jwtToken) {
        return extractClaim(jwtToken, Claims::getSubject);
    }

    // Helper method to extract specific claims
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Parses the token and verifies the signature
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey()) // Verify the signature using our secret key
                .build()
                .parseSignedClaims(token)
                .getPayload();        // In 0.12.x, getBody() is renamed to getPayload()
    }

    // --- 2. Validate Token ---
    public boolean validateToken(String jwtToken, UserDetails userDetails) {
        // Check if the username in the token matches the username in the database
        final String userName = extractUserName(jwtToken);
        return (userName.equals(userDetails.getUsername()) && !isTokenExpired(jwtToken));
    }

    // Helper method to check if the token is expired
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }
}
