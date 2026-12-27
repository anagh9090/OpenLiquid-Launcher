package com.luutinhit.weather.model.openweathermodel;

import Y2.b;
import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public class Main {

    @b("dew_point")
    private Double dewPoint;

    @b("feels_like")
    private double feelsLike;

    @b("grnd_level")
    private long grndLevel;

    @b("humidity")
    private int humidity;

    @b("pressure")
    private long pressure;

    @b("sea_level")
    private long seaLevel;

    @b("temp")
    private double temp;

    @b("temp_kf")
    private double tempKf;

    @b("temp_max")
    private double tempMax;

    @b("temp_min")
    private double tempMin;

    public Double getDewPoint() {
        return this.dewPoint;
    }

    public int getFeelsLike() {
        return (int) this.feelsLike;
    }

    public long getGrndLevel() {
        return this.grndLevel;
    }

    public String getHumidity() {
        return Up.p(new StringBuilder(), this.humidity, "");
    }

    public long getPressure() {
        return this.pressure;
    }

    public long getSeaLevel() {
        return this.seaLevel;
    }

    public int getTemp() {
        return (int) this.temp;
    }

    public double getTempKf() {
        return this.tempKf;
    }

    public int getTempMax() {
        return (int) this.tempMax;
    }

    public int getTempMin() {
        return (int) this.tempMin;
    }

    public void setDewPoint(Double d6) {
        this.dewPoint = d6;
    }

    public void setFeelsLike(double d6) {
        this.feelsLike = d6;
    }

    public void setGrndLevel(long j6) {
        this.grndLevel = j6;
    }

    public void setHumidity(int i6) {
        this.humidity = i6;
    }

    public void setPressure(long j6) {
        this.pressure = j6;
    }

    public void setSeaLevel(long j6) {
        this.seaLevel = j6;
    }

    public void setTemp(double d6) {
        this.temp = d6;
    }

    public void setTempKf(double d6) {
        this.tempKf = d6;
    }

    public void setTempMax(double d6) {
        this.tempMax = d6;
    }

    public void setTempMin(double d6) {
        this.tempMin = d6;
    }
}
