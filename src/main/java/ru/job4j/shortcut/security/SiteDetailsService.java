package ru.job4j.shortcut.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.job4j.shortcut.model.Site;
import ru.job4j.shortcut.repository.SiteRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SiteDetailsService implements UserDetailsService {

    private final SiteRepository siteRepository;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Site site = siteRepository.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("Site not found"));

        return new User(
                site.getLogin(),
                site.getPasswordHash(),
                List.of(new SimpleGrantedAuthority("ROLE_SITE"))
        );
    }
}
