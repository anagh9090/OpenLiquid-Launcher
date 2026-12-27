package com.luutinhit.weather.model.visualcrossing;

import Y2.b;
import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes.dex */
public class VisualCrossingWeatherResponse {

    @b("address")
    public String address;

    @b("alerts")
    public List<Object> alerts;

    @b("currentConditions")
    public CurrentConditions currentConditions;

    @b("days")
    public List<Day> days;

    @b("description")
    public String description;

    @b("latitude")
    public Double latitude;

    @b("longitude")
    public Double longitude;

    @b("queryCost")
    public Integer queryCost;

    @b("resolvedAddress")
    public String resolvedAddress;

    @b("stations")
    public Stations stations;

    @b("timezone")
    public String timezone;

    @b("tzoffset")
    public Double tzoffset;
}
