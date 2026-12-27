package com.luutinhit.weather.model.visualcrossing;

import Y2.b;
import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes.dex */
public class Day {

    @b("cloudcover")
    public Double cloudcover;

    @b("conditions")
    public String conditions;

    @b("datetime")
    public String datetime;

    @b("datetimeEpoch")
    public Long datetimeEpoch;

    @b("description")
    public String description;

    @b("dew")
    public Double dew;

    @b("feelslike")
    public Double feelslike;

    @b("feelslikemax")
    public Double feelslikemax;

    @b("feelslikemin")
    public Double feelslikemin;

    @b("hours")
    public List<Hour> hours;

    @b("humidity")
    public Double humidity;

    @b("icon")
    public String icon;

    @b("moonphase")
    public Double moonphase;

    @b("precip")
    public Double precip;

    @b("precipcover")
    public Double precipcover;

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

    @b("sunrise")
    public String sunrise;

    @b("sunriseEpoch")
    public Long sunriseEpoch;

    @b("sunset")
    public String sunset;

    @b("sunsetEpoch")
    public Long sunsetEpoch;

    @b("temp")
    public Double temp;

    @b("tempmax")
    public Double tempmax;

    @b("tempmin")
    public Double tempmin;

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
