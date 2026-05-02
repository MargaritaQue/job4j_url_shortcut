package ru.job4j.shortcut.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.job4j.shortcut.dto.RegistrationRequest;
import ru.job4j.shortcut.dto.RegistrationResponse;
import ru.job4j.shortcut.service.SiteService;

@AllArgsConstructor
@RestController
@RequestMapping
public class SiteController {

    private final SiteService siteService;

    @PostMapping("/registration")
    public RegistrationResponse registration(@Valid @RequestBody RegistrationRequest request) {
        return siteService.registration(request.getSite());
    }
}
