package com.luutinhit.weather.model.openweathermodel;

import Y2.b;
import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes.dex */
public class CurrentResponse {

    @b("base")
    private String base;

    @b("clouds")
    private Clouds clouds;

    @b("cod")
    private long cod;

    @b("coord")
    private Coord coord;

    @b("dt")
    private long dt;

    @b("id")
    private long id;

    @b("main")
    private Main main;

    @b("name")
    private String name;

    @b("rain")
    private Rain rain;

    @b("snow")
    private Snow snow;

    @b("sys")
    private Sys sys;

    @b("timezone")
    private long timezone;

    @b("uv_index")
    private Double uvIndex;

    @b("visibility")
    private long visibility;

    @b("weather")
    private List<Weather> weather = null;

    @b("wind")
    private Wind wind;

    /* loaded from: classes.dex */
    public class Sys {
        private String country;
        private long id;
        private long sunrise;
        private long sunset;
        private long type;

        public Sys() {
        }

        public String getCountry() {
            return this.country;
        }

        public long getID() {
            return this.id;
        }

        public long getSunrise() {
            return this.sunrise * 1000;
        }

        public long getSunset() {
            return this.sunset * 1000;
        }

        public long getType() {
            return this.type;
        }

        public void setCountry(String str) {
            this.country = str;
        }

        public void setID(long j6) {
            this.id = j6;
        }

        public void setSunrise(long j6) {
            this.sunrise = j6;
        }

        public void setSunset(long j6) {
            this.sunset = j6;
        }

        public void setType(long j6) {
            this.type = j6;
        }
    }

    public String getBase() {
        return this.base;
    }

    public Clouds getClouds() {
        return this.clouds;
    }

    public long getCod() {
        return this.cod;
    }

    public Coord getCoord() {
        return this.coord;
    }

    public long getDt() {
        return this.dt;
    }

    public long getID() {
        return this.id;
    }

    public Main getMain() {
        return this.main;
    }

    public String getName() {
        return this.name;
    }

    public Rain getRain() {
        return this.rain;
    }

    public Snow getSnow() {
        return this.snow;
    }

    public Sys getSys() {
        return this.sys;
    }

    public long getTimezone() {
        return this.timezone;
    }

    public Double getUvIndex() {
        return this.uvIndex;
    }

    public long getVisibility() {
        return this.visibility;
    }

    public List<Weather> getWeather() {
        return this.weather;
    }

    public Wind getWind() {
        return this.wind;
    }

    public void setBase(String str) {
        this.base = str;
    }

    public void setClouds(Clouds clouds) {
        this.clouds = clouds;
    }

    public void setCod(long j6) {
        this.cod = j6;
    }

    public void setCoord(Coord coord) {
        this.coord = coord;
    }

    public void setDt(long j6) {
        this.dt = j6;
    }

    public void setID(long j6) {
        this.id = j6;
    }

    public void setMain(Main main) {
        this.main = main;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRain(Rain rain) {
        this.rain = rain;
    }

    public void setSnow(Snow snow) {
        this.snow = snow;
    }

    public void setSys(Sys sys) {
        this.sys = sys;
    }

    public void setTimezone(long j6) {
        this.timezone = j6;
    }

    public void setUvIndex(Double d6) {
        this.uvIndex = d6;
    }

    public void setVisibility(long j6) {
        this.visibility = j6;
    }

    public void setWeather(List<Weather> list) {
        this.weather = list;
    }

    public void setWind(Wind wind) {
        this.wind = wind;
    }
}
