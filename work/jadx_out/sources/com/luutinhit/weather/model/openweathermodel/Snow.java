package com.luutinhit.weather.model.openweathermodel;

import Y2.b;
import androidx.annotation.Keep;

@Keep
/* loaded from: classes.dex */
public class Snow {

    @b("1h")
    private double _1h;

    @b("3h")
    private double _3h;

    public double get1h() {
        return this._1h;
    }

    public double get3h() {
        return this._3h;
    }

    public void set1h(double d6) {
        this._1h = d6;
    }

    public void set3h(double d6) {
        this._3h = d6;
    }
}
