package com.luutinhit.weather.model.visualcrossing;

import Y2.b;
import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes.dex */
public class Hour {

    @b("cloudcover")
    public Double cloudcover;

    @b("conditions")
    public String conditions;

    @b("datetime")
    public String datetime;

    @b("datetimeEpoch")
    public Long datetimeEpoch;

    @b("dew")
    public Double dew;

    @b("feelslike")
    public Double feelslike;

    @b("humidity")
    public Double humidity;

    @b("icon")
    public String icon;

    @b("precip")
    public Double precip;

    @b("precipprob")
    public Double precipprob;

    @b("preciptype")
    public List<String> preciptype;

    @b("pressure")
    public Double pressure;

    @b("severerisk")
    public Double severerisk;

    @b("snow")
    public Double snow;

    @b("snowdepth")
    public Double snowdepth;

    @b("solarenergy")
    public Double solarenergy;

    @b("solarradiation")
    public Double solarradiation;

    @b("source")
    public String source;

    @b("stations")
    public List<String> stations;

    @b("temp")
    public Double temp;

    @b("uvindex")
    public Double uvindex;

    @b("visibility")
    public Double visibility;

    @b("winddir")
    public Double winddir;

    @b("windgust")
    public Double windgust;

    @b("windspeed")
    public Double windspeed;
}
