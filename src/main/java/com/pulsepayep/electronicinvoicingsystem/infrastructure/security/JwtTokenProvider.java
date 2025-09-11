package com.pulsepayep.electronicinvoicingsystem.infrastructure.security;

import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.Role;
import com.pulsepayep.electronicinvoicingsystem.domain.model.auth.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider {

  @Value("${app.jwt.secret}")
  private String secretKey;

  @Value("${app.jwt.access-token-expiration}")
  private long accessTokenExpiration;

  @Value("${app.jwt.issuer}")
  private String issuer;

  @Value("${app.jwt.audience}")
  private String audience;

  private SecretKey getSigningKey() {
    return Keys.hmacShaKeyFor(secretKey.getBytes());
  }

  public String generateAccessToken(User user) {
    Map<String, Object> claims = new HashMap<>();
    claims.put("userId", user.getId());
    claims.put("username", user.getUsername());
    claims.put("email", user.getEmail());

    Optional.ofNullable(user.getRoles())
        .ifPresent(
            roles -> {
              Set<String> roleNames = roles.stream().map(Role::getName).collect(Collectors.toSet());
              claims.put("roles", roleNames);
            });

    return createToken(claims, user.getUsername(), accessTokenExpiration);
  }

  private String createToken(Map<String, Object> claims, String subject, long expiration) {
    Date now = new Date();
    Date expiryDate = new Date(now.getTime() + expiration);

    return Jwts.builder()
        .claims(claims)
        .subject(subject)
        .issuer(issuer)
        .audience()
        .add(audience)
        .and()
        .id(UUID.randomUUID().toString())
        .notBefore(now)
        .issuedAt(now)
        .expiration(expiryDate)
        .signWith(getSigningKey(), Jwts.SIG.HS256)
        .compact();
  }

  public String extractUsername(String token) {
    return extractClaim(token, Claims::getSubject);
  }

  public Date extractExpiration(String token) {
    return extractClaim(token, Claims::getExpiration);
  }

  public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
    final Claims claims = extractAllClaims(token);
    return claimsResolver.apply(claims);
  }

  private Claims extractAllClaims(String token) {
    return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
  }

  public Boolean isTokenExpired(String token) {
    return extractExpiration(token).before(new Date());
  }

  public Boolean validateToken(String token, String username) {
    final Claims claims = extractAllClaims(token);

    return Stream.of(
            c -> c.getSubject().equals(username),
            c -> !isTokenExpired(token),
            c -> issuer == null || issuer.equals(c.getIssuer()),
            c -> audience == null || c.getAudience() == null || c.getAudience().contains(audience),
            (Predicate<Claims>) c -> c.getNotBefore() == null || new Date().after(c.getNotBefore()))
        .allMatch(p -> p.test(claims));
  }

  public long getAccessTokenExpirationInMinutes() {
    return accessTokenExpiration / (1000 * 60);
  }
}
