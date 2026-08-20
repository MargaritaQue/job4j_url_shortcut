package ru.shortcut.service;

import ru.shortcut.dto.StatisticResponse;
import ru.shortcut.model.Site;

import java.util.List;

public interface UrlService {

    String convert(String url, Site site);

    String getRedirectUrl(String code);

    List<StatisticResponse> statistic(Site site);
}
