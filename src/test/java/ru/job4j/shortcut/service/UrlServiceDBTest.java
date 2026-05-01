package ru.job4j.shortcut.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import ru.job4j.shortcut.dto.StatisticResponse;
import ru.job4j.shortcut.model.Site;
import ru.job4j.shortcut.model.Url;
import ru.job4j.shortcut.repository.UrlRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UrlServiceDBTest {

    @Mock
    private UrlRepository urlRepository;

    @InjectMocks
    private UrlServiceDB urlService;

    @Test
    void whenConvertNewUrlThenReturnCodeAndSave() {
        Site site = new Site();
        site.setId(1L);

        when(urlRepository.findByUrlAndSite("https://job4j.ru/task", site))
                .thenReturn(Optional.empty());
        when(urlRepository.findByCode(any(String.class))).thenReturn(Optional.empty());

        String code = urlService.convert("https://job4j.ru/task", site);

        assertThat(code).isNotBlank();
        verify(urlRepository).save(any(Url.class));
    }

    @Test
    void whenConvertExistingUrlThenReturnExistingCode() {
        Site site = new Site();
        Url url = new Url();
        url.setCode("ABC1234");

        when(urlRepository.findByUrlAndSite("https://job4j.ru/task", site))
                .thenReturn(Optional.of(url));

        String code = urlService.convert("https://job4j.ru/task", site);

        assertThat(code).isEqualTo("ABC1234");
        verify(urlRepository, never()).save(any(Url.class));
    }

    @Test
    void whenRedirectThenReturnUrlAndIncrementTotal() {
        Url url = new Url();
        url.setUrl("https://job4j.ru/task");

        when(urlRepository.findByCode("ABC1234")).thenReturn(Optional.of(url));

        String result = urlService.getRedirectUrl("ABC1234");

        assertThat(result).isEqualTo("https://job4j.ru/task");
        verify(urlRepository).incrementTotalByCode("ABC1234");
    }

    @Test
    void whenRedirectByMissingCodeThenThrowException() {
        when(urlRepository.findByCode("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> urlService.getRedirectUrl("missing"))
                .isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void whenGetStatisticThenReturnList() {
        Site site = new Site();
        Url url = new Url();
        url.setUrl("https://job4j.ru/task");
        url.setTotal(5L);

        when(urlRepository.findAllBySite(site)).thenReturn(List.of(url));

        List<StatisticResponse> result = urlService.statistic(site);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getUrl()).isEqualTo("https://job4j.ru/task");
        assertThat(result.get(0).getTotal()).isEqualTo(5L);
    }
}