package ru.job4j.shortcut.service;

import ru.job4j.shortcut.dto.StatisticResponse;
import ru.job4j.shortcut.model.Site;

import java.util.List;

public interface UrlService {

    String convert(String url, Site site);

    String getRedirectUrl(String code);

    List<StatisticResponse> statistic(Site site);
}
