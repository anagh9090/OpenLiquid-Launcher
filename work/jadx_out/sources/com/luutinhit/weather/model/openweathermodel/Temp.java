package com.luutinhit.weather.model.openweathermodel;

import Y2.b;
import androidx.annotation.Keep;

@Keep
/* loaded from: classes.dex */
public class Temp {

    @b("day")
    private double day;

    @b("eve")
    private double eve;

    @b("max")
    private double max;

    @b("min")
    private double min;

    @b("morn")
    private double morn;

    @b("night")
    private double night;

    public double getDay() {
        return this.day;
    }

    public double getEve() {
        return this.eve;
    }

    public int getMax() {
        return (int) this.max;
    }

    public int getMin() {
        return (int) this.min;
    }

    public double getMorn() {
        return this.morn;
    }

    public double getNight() {
        return this.night;
    }

    public void setDay(double d6) {
        this.day = d6;
    }

    public void setEve(double d6) {
        this.eve = d6;
    }

    public void setMax(double d6) {
        this.max = d6;
    }

    public void setMin(double d6) {
        this.min = d6;
    }

    public void setMorn(double d6) {
        this.morn = d6;
    }

    public void setNight(double d6) {
        this.night = d6;
    }
}
