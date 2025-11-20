package com.shgeek.springsec.config;

import com.shgeek.springsec.service.CustomerDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProjectAuthenticationProvider implements AuthenticationProvider {

    private final CustomerDetailsService customerDetailsService;

    private final PasswordEncoder passwordEncoder;


    /**
     * @param authentication the authentication request object.
     * @return
     * @throws AuthenticationException
     */


    @Override
    public Authentication authenticate(Authentication authentication)
            throws AuthenticationException {
        UserDetails userDetails = customerDetailsService.loadUserByUsername(authentication.getName());
        String inputPswd = authentication.getCredentials().toString();
        String dbPaswd = userDetails.getPassword();

        if(!passwordEncoder.matches(inputPswd,dbPaswd))
            throw new BadCredentialsException("Username / password mismatch");

        return new UsernamePasswordAuthenticationToken(
                userDetails.getUsername(),userDetails.getPassword(),userDetails.getAuthorities());


    }


    @Override
    public boolean supports(Class<?> authentication) {
        return  UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
