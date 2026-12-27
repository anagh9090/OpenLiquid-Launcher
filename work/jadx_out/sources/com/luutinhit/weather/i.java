package com.luutinhit.weather;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20883k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WeatherFragment f20884l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f20885m;

    public /* synthetic */ i(WeatherFragment weatherFragment, Context context, int i6) {
        this.f20883k = i6;
        this.f20884l = weatherFragment;
        this.f20885m = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z5;
        boolean z6;
        int i6 = 3;
        WeatherFragment weatherFragment = this.f20884l;
        switch (this.f20883k) {
            case 0:
                J4.b bVar = WeatherFragment.f20814Y0;
                weatherFragment.getClass();
                Context context = this.f20885m;
                String k5 = com.luutinhit.weather.network.n.k(context);
                String e = com.luutinhit.weather.network.n.e();
                long l2 = com.luutinhit.weather.network.n.l(context);
                if (com.luutinhit.weather.network.n.t(context, 1, k5, e, l2, 0.0d, 0.0d) && com.luutinhit.weather.network.n.t(context, 2, k5, e, l2, 0.0d, 0.0d) && com.luutinhit.weather.network.n.t(context, 3, k5, e, l2, 0.0d, 0.0d)) {
                    return 0;
                }
                if (!com.luutinhit.weather.network.c.c(context)) {
                    return 1;
                }
                if (weatherFragment.f0()) {
                    return 2;
                }
                if (com.luutinhit.weather.network.n.n(context) == null) {
                    i6 = 4;
                }
                return Integer.valueOf(i6);
            default:
                J4.b bVar2 = WeatherFragment.f20814Y0;
                weatherFragment.getClass();
                Context context2 = this.f20885m;
                boolean c6 = com.luutinhit.weather.network.c.c(context2);
                if (c6 && weatherFragment.f0()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (c6 && !z5) {
                    String k6 = com.luutinhit.weather.network.n.k(context2);
                    String e4 = com.luutinhit.weather.network.n.e();
                    long l5 = com.luutinhit.weather.network.n.l(context2);
                    if ((!com.luutinhit.weather.network.n.t(context2, 1, k6, e4, l5, 0.0d, 0.0d) || !com.luutinhit.weather.network.n.t(context2, 2, k6, e4, l5, 0.0d, 0.0d) || !com.luutinhit.weather.network.n.t(context2, 3, k6, e4, l5, 0.0d, 0.0d)) && com.luutinhit.weather.network.n.n(context2) != null) {
                        z6 = true;
                        return new boolean[]{c6, z5, z6};
                    }
                }
                z6 = false;
                return new boolean[]{c6, z5, z6};
        }
    }
}
