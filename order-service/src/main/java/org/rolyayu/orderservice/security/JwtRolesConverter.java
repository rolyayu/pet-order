package org.rolyayu.orderservice.security;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class JwtRolesConverter implements Converter<Jwt, Collection<GrantedAuthority>> {
    @Override
    public Collection<GrantedAuthority> convert(Jwt source) {
        Map<String, Object> claims = source.getClaims();
        var resourceAccess = Optional.ofNullable((Map<String, Object>) claims.get("resource_access"));
        var clientRoles = resourceAccess.flatMap(map -> Optional.ofNullable((Map<String, Object>)map.get("pet-order-gateway-client")));
        var roles = clientRoles.flatMap(map -> Optional.ofNullable((List<String>) map.get("roles")));
        return roles.stream().flatMap(Collection::stream)
                .map(role -> "ROLE_" + role.toUpperCase())
                .map(SimpleGrantedAuthority::new)
                .map(GrantedAuthority.class::cast)
                .toList();
    }
}
