package ru.job4j.shortcut.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.job4j.shortcut.dto.StatisticResponse;
import ru.job4j.shortcut.model.Site;
import ru.job4j.shortcut.model.Url;
import ru.job4j.shortcut.repository.UrlRepository;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@RequiredArgsConstructor
@Service
public class UrlServiceDB implements UrlService {

    private final UrlRepository urlRepository;
    private final Random random = new Random();

    @Override
    public String convert(String url, Site site) {
        Optional<Url> existingUrl = urlRepository.findByUrlAndSite(url, site);

        if (existingUrl.isPresent()) {
            return existingUrl.get().getCode();
        }

        Url newUrl = new Url();
        String code = generateCode();
        newUrl.setUrl(url);
        newUrl.setCode(code);
        newUrl.setTotal(0L);
        newUrl.setSite(site);
        urlRepository.save(newUrl);
        return code;
    }

    @Override
    public String getRedirectUrl(String code) {
        Url url = urlRepository.findByCode(code)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Code not found"));
        urlRepository.incrementTotalByCode(code);
        return url.getUrl();
    }

    @Override
    public List<StatisticResponse> statistic(Site site) {
        return urlRepository.findAllBySite(site).stream()
                .map(url -> new StatisticResponse(url.getUrl(), url.getTotal()))
                .toList();
    }

    private String generateCode() {
        String code;
        do {
            code = randomString(7);
        } while (urlRepository.findByCode(code).isPresent());
        return code;
    }

    private String randomString(int length) {
        String symbols = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < length; i++) {
            builder.append(symbols.charAt(random.nextInt(symbols.length())));
        }
        return builder.toString();
    }
}
