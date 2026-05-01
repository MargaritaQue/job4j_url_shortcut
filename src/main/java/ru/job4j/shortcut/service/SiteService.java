package ru.job4j.shortcut.service;

import ru.job4j.shortcut.dto.RegistrationResponse;
import ru.job4j.shortcut.model.Site;

public interface SiteService {

    RegistrationResponse registration(String site);

    Site findByLogin(String login);
}
