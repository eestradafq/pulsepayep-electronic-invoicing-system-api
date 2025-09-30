package com.pulsepayep.electronicinvoicingsystem.infrastructure.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

  private final JwtTokenProvider jwtTokenProvider;
  private final UserDetailsService userDetailsService;

  @Override
  protected void doFilterInternal(
      @NonNull HttpServletRequest request,
      @NonNull HttpServletResponse response,
      @NonNull FilterChain filterChain) {
    try {
      getJwtFromRequest(request)
          .filter(jwt -> SecurityContextHolder.getContext().getAuthentication() == null)
          .ifPresent(jwt -> authenticate(jwt, request));
      filterChain.doFilter(request, response);
    } catch (Exception ex) {
      log.error("Could not set user authentication in security context", ex);
    }
  }

  private void authenticate(String jwt, HttpServletRequest request) {
    Optional.of(this.jwtTokenProvider.extractUsername(jwt))
        .filter(username -> this.jwtTokenProvider.validateToken(jwt, username))
        .ifPresent(
            username -> {
              UserDetails userDetails = userDetailsService.loadUserByUsername(username);
              UsernamePasswordAuthenticationToken authToken =
                  new UsernamePasswordAuthenticationToken(
                      userDetails, null, userDetails.getAuthorities());
              authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
              SecurityContextHolder.getContext().setAuthentication(authToken);
              log.debug("Authentication set for user: {}", username);
            });
  }

  private Optional<String> getJwtFromRequest(HttpServletRequest request) {
    return Optional.ofNullable(request.getHeader("Authorization"))
        .filter(StringUtils::hasText)
        .filter(token -> token.startsWith("Bearer "))
        .map(token -> token.substring(7));
  }
}
