package com.luutinhit.weather.request.openweatherrequest;

import androidx.annotation.Keep;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import h5.InterfaceC1799c;
import j5.f;
import j5.t;

@Keep
/* loaded from: classes.dex */
public interface WeatherService {
    @f("data/2.5/weather?")
    InterfaceC1799c<CurrentResponse> getCurrentWeatherData(@t("lat") double d6, @t("lon") double d7, @t("units") String str, @t("lang") String str2, @t("appid") String str3);

    @f("data/2.5/forecast/daily?")
    InterfaceC1799c<DailyResponse> getDailyWeatherData(@t("lat") double d6, @t("lon") double d7, @t("units") String str, @t("lang") String str2, @t("appid") String str3);

    @f("data/2.5/forecast")
    InterfaceC1799c<HourlyResponse> getFreeForecastData(@t("lat") double d6, @t("lon") double d7, @t("units") String str, @t("lang") String str2, @t("appid") String str3);

    @f("data/2.5/forecast/hourly?")
    InterfaceC1799c<HourlyResponse> getHourlyWeatherData(@t("lat") double d6, @t("lon") double d7, @t("units") String str, @t("lang") String str2, @t("appid") String str3);
}
