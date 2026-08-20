package ru.shortcut.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.shortcut.dto.RegistrationRequest;
import ru.shortcut.dto.RegistrationResponse;
import ru.shortcut.service.SiteService;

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
