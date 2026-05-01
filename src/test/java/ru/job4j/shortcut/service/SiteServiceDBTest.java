package ru.job4j.shortcut.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.job4j.shortcut.dto.RegistrationResponse;
import ru.job4j.shortcut.model.Site;
import ru.job4j.shortcut.repository.SiteRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SiteServiceDBTest {

    @Mock
    private SiteRepository siteRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private SiteServiceDB siteService;

    @Test
    void whenRegisterNewSiteThenReturnRegistrationTrue() {
        when(siteRepository.existsBySite("job4j.ru")).thenReturn(false);
        when(siteRepository.findByLogin(any(String.class))).thenReturn(Optional.empty());
        when(passwordEncoder.encode(any(String.class))).thenReturn("encoded-password");

        RegistrationResponse response = siteService.registration("job4j.ru");

        assertThat(response.isRegistration()).isTrue();
        assertThat(response.getLogin()).isNotBlank();
        assertThat(response.getPassword()).isNotBlank();
        verify(siteRepository).save(any(Site.class));
    }

    @Test
    void whenRegisterExistingSiteThenReturnRegistrationFalse() {
        when(siteRepository.existsBySite("job4j.ru")).thenReturn(true);

        RegistrationResponse response = siteService.registration("job4j.ru");

        assertThat(response.isRegistration()).isFalse();
        assertThat(response.getLogin()).isNull();
        assertThat(response.getPassword()).isNull();
        verify(siteRepository, never()).save(any(Site.class));
    }
}