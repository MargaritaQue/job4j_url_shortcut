package ru.job4j.shortcut.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.job4j.shortcut.dto.ConvertRequest;
import ru.job4j.shortcut.dto.ConvertResponse;
import ru.job4j.shortcut.dto.StatisticResponse;
import ru.job4j.shortcut.model.Site;
import ru.job4j.shortcut.service.SiteService;
import ru.job4j.shortcut.service.UrlService;

import java.net.URI;
import java.util.List;

@AllArgsConstructor
@RestController
public class UrlController {

    private final UrlService urlService;
    private final SiteService siteService;


    @PostMapping("/convert")
    public ConvertResponse convert(@Valid @RequestBody ConvertRequest request,
                                   Authentication authentication) {
        String url = request.getUrl();
        String login = authentication.getName();
        Site site = siteService.findByLogin(login);
        String code = urlService.convert(url, site);
        return new ConvertResponse(code);
    }

    @GetMapping("/redirect/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        String url = urlService.getRedirectUrl(code);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(url))
                .build();
    }

    @GetMapping("/statistic")
    public List<StatisticResponse> statistic(Authentication authentication) {
        String login = authentication.getName();
        Site site = siteService.findByLogin(login);
        return urlService.statistic(site);
    }

}
