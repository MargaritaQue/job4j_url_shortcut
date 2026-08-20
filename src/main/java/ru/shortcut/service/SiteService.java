package ru.shortcut.service;

import ru.shortcut.dto.RegistrationResponse;
import ru.shortcut.model.Site;

public interface SiteService {

    RegistrationResponse registration(String site);

    Site findByLogin(String login);
}
