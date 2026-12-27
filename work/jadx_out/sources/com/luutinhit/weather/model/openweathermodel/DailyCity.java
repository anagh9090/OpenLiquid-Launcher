package com.luutinhit.weather.model.openweathermodel;

import Y2.b;

/* loaded from: classes.dex */
public class DailyCity {

    @b("coord")
    private Coord coord;

    @b("country")
    private String country;

    @b("id")
    private long id;

    @b("name")
    private String name;

    @b("population")
    private long population;

    @b("timezone")
    private long timezone;

    public Coord getCoord() {
        return this.coord;
    }

    public String getCountry() {
        return this.country;
    }

    public long getID() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public long getPopulation() {
        return this.population;
    }

    public long getTimezone() {
        return this.timezone;
    }

    public void setCoord(Coord coord) {
        this.coord = coord;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setID(long j6) {
        this.id = j6;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPopulation(long j6) {
        this.population = j6;
    }

    public void setTimezone(long j6) {
        this.timezone = j6;
    }
}
