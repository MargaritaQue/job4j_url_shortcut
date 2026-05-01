package ru.job4j.shortcut.service;

import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.job4j.shortcut.dto.RegistrationResponse;
import ru.job4j.shortcut.model.Site;
import ru.job4j.shortcut.repository.SiteRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@Service
public class SiteServiceDB implements SiteService {

    private final SiteRepository siteRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public RegistrationResponse registration(String name) {
        if (siteRepository.existsBySite(name)) {
            return new RegistrationResponse(false, null, null);
        }
        String login = generateLogin();
        String password = generatePassword();
        Site site = new Site();
        site.setSite(name);
        site.setLogin(login);
        site.setPasswordHash(passwordEncoder.encode(password));
        site.setRegistrationDate(LocalDateTime.now());
        siteRepository.save(site);
        return new RegistrationResponse(true, login, password);
    }

    @Override
    public Site findByLogin(String login) {
        return siteRepository.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("Site not found"));
    }

    private String generateLogin() {
        String login;
        do {
            login = UUID.randomUUID().toString();
        } while (siteRepository.findByLogin(login).isPresent());
        return login;
    }

    private String generatePassword() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
