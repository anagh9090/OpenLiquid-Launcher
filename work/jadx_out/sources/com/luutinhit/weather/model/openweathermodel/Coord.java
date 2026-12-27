package com.luutinhit.weather.model.openweathermodel;

import Y2.b;

/* loaded from: classes.dex */
public class Coord {

    @b("lat")
    private double lat;

    @b("lon")
    private double lon;

    public double getLat() {
        return this.lat;
    }

    public double getLon() {
        return this.lon;
    }

    public void setLat(double d6) {
        this.lat = d6;
    }

    public void setLon(double d6) {
        this.lon = d6;
    }
}
