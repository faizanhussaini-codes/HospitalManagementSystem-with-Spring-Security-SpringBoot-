//package com.example.HospitalManagementSystem.security.jwt;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.stereotype.Component;
//
//import java.util.Date;
//@Component
//public class JwtUtil {
//    private final String SECRET = "abcdefghijklmnopqrstuvwxyz0123456789";
//    private final long EXPIRATION = 24 * 60 * 60 * 1000;
//
//    public String generateToken(String username){
//        Date now = new Date();
//        Date expiryDate = new Date(now.getTime() + EXPIRATION);
//        return Jwts.builder()
//                .setSubject(username)
//                .claim("role", role)
//                .setIssuedAt(now)
//                .setExpiration(expiryDate)
//                .signWith(Keys.hmacShaKeyFor(SECRET.getBytes()), SignatureAlgorithm.HS256)
//                .compact();
//
//    }
//
//    public boolean validateToken(String token){
//        Claims claims = Jwts.parserBuilder()
//                .setSigningKey(Keys.hmacShaKeyFor(SECRET.getBytes()))
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//        if (claims.getExpiration().before(new Date())){
//            return false;
//        }
//        return true;
//    }
//
//    public String getUsernameFromToken(String token){
//        Claims claims = Jwts.parserBuilder()
//                .setSigningKey(Keys.hmacShaKeyFor(SECRET.getBytes()))
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//        return claims.getSubject();
//    }
//}


package com.example.HospitalManagementSystem.security.jwt;

import com.example.HospitalManagementSystem.security.HospitalUserDetails;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {

    //  Must be at least 32 chars for HS256
    private static final String SECRET = "abcdefghijklmnopqrstuvwxyz0123456789";

    private static final long EXPIRATION = 24 * 60 * 60 * 1000; // 1 day

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }



    public String generateToken(Authentication authentication) {

        HospitalUserDetails user =
                (HospitalUserDetails) authentication.getPrincipal(); // Logged-in HMS user

        List<String> roles = user.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return Jwts.builder()
                .setSubject(user.getUsername())          // HMS uses username
                .claim("id", user.getId())                // user id
                .claim("roles", roles)                    // roles
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }


    public Boolean validateToken(String token){
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException | SignatureException | IllegalArgumentException e) {
            throw new JwtException(e.getMessage());
        }
    }


    public String getUsernameFromToken(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())//Only accept the token if it was signed using my secret key
                .build()
                .parseClaimsJws(token) //This single line does multiple checks automatically: verifies signature, checks token format ,checks expiration ,validates integrity
                .getBody().getSubject(); //Now that token is trusted, you safely read the data.
    }


}