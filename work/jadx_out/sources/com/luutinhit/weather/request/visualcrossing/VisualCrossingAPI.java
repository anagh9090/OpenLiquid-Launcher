package com.luutinhit.weather.request.visualcrossing;

import androidx.annotation.Keep;
import com.luutinhit.weather.model.visualcrossing.VisualCrossingWeatherResponse;
import h5.InterfaceC1799c;
import j5.f;
import j5.s;
import j5.t;

@Keep
/* loaded from: classes.dex */
public interface VisualCrossingAPI {
    @f("{coords}/next7days")
    InterfaceC1799c<VisualCrossingWeatherResponse> getTimelineNext7Days(@s(encoded = true, value = "coords") String str, @t("unitGroup") String str2, @t("include") String str3, @t("iconSet") String str4, @t("elements") String str5, @t("lang") String str6, @t("key") String str7);

    @f("{lat},{lon}?")
    InterfaceC1799c<VisualCrossingWeatherResponse> getWeatherData(@s("lat") double d6, @s("lon") double d7, @t("unitGroup") String str, @t("lang") String str2, @t("key") String str3);
}
