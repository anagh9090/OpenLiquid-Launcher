package com.luutinhit.weather.network;

import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;

/* loaded from: classes.dex */
public interface o {
    void e(HourlyResponse hourlyResponse);

    void f(String str, CurrentResponse currentResponse, Throwable th);

    void h(DailyResponse dailyResponse);
}
