package com.luutinhit.weather;

import android.content.Context;
import com.luutinhit.weather.network.OpenWeather;
import j4.InterfaceC1844b;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements InterfaceC1844b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20886k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WeatherFragment f20887l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f20888m;

    public /* synthetic */ j(WeatherFragment weatherFragment, Context context, int i6) {
        this.f20886k = i6;
        this.f20887l = weatherFragment;
        this.f20888m = context;
    }

    @Override // j4.InterfaceC1844b
    public final void f(Object obj) {
        com.luutinhit.weather.network.d dVar;
        Context context = this.f20888m;
        WeatherFragment weatherFragment = this.f20887l;
        switch (this.f20886k) {
            case 0:
                Integer num = (Integer) obj;
                J4.b bVar = WeatherFragment.f20814Y0;
                if (weatherFragment.g0()) {
                    if (num.intValue() == 0) {
                        weatherFragment.f20824I0 = com.luutinhit.weather.network.n.f(context);
                        return;
                    }
                    if (num.intValue() == 1) {
                        weatherFragment.j0();
                        return;
                    }
                    if (num.intValue() == 2) {
                        weatherFragment.c0();
                        return;
                    }
                    if (num.intValue() == 3) {
                        weatherFragment.c0();
                    }
                    if (!weatherFragment.f20826K0) {
                        weatherFragment.f20826K0 = true;
                        if (!weatherFragment.b0()) {
                            weatherFragment.j0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                boolean[] zArr = (boolean[]) obj;
                J4.b bVar2 = WeatherFragment.f20814Y0;
                if (weatherFragment.g0()) {
                    boolean z5 = zArr[0];
                    boolean z6 = zArr[1];
                    boolean z7 = zArr[2];
                    if (z5) {
                        if (z6) {
                            boolean v5 = com.luutinhit.weather.network.n.v(context);
                            weatherFragment.f20822G0 = v5;
                            if (v5) {
                                dVar = com.luutinhit.weather.network.d.f20909l;
                            } else {
                                dVar = com.luutinhit.weather.network.d.f20908k;
                            }
                            OpenWeather openWeather = weatherFragment.f20827L0;
                            openWeather.setUnit(dVar);
                            openWeather.requestWeatherSmartRefresh(context, weatherFragment);
                            return;
                        }
                        if (z7) {
                            weatherFragment.c0();
                        }
                        if (!weatherFragment.f20826K0) {
                            weatherFragment.f20826K0 = true;
                            weatherFragment.b0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
