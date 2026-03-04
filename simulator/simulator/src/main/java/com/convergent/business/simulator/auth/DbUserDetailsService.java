package com.convergent.business.simulator.auth;

import com.convergent.business.simulator.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DbUserDetailsService implements UserDetailsService {

    public record DbUserPrincipal(Long userId, String username, String passwordHash) implements UserDetails {
        @Override public Collection<? extends GrantedAuthority> getAuthorities() { return List.of(); }
        @Override public String getPassword() { return passwordHash; }
        @Override public String getUsername() { return username; }
        @Override public boolean isAccountNonExpired() { return true; }
        @Override public boolean isAccountNonLocked() { return true; }
        @Override public boolean isCredentialsNonExpired() { return true; }
        @Override public boolean isEnabled() { return true; }
    }

    private final UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var u = userRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new DbUserPrincipal(u.getId(), u.getUsername(), u.getPasswordHash());
    }
}