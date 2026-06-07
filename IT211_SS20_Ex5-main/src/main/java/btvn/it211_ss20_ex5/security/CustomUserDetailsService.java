package btvn.it211_ss20_ex5.security;

import btvn.it211_ss20_ex5.entity.FanAccount;
import btvn.it211_ss20_ex5.repository.FanAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final FanAccountRepository fanAccountRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        FanAccount fan = fanAccountRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Fan not found"));

        return User.builder()
                .username(fan.getEmail())
                .password(fan.getPassword())
                .authorities(
                        List.of(fan.getRole())
                                .stream()
                                .map(SimpleGrantedAuthority::new)
                                .toList()
                )
                .build();
    }
}