package com.luutinhit.weather;

import androidx.lifecycle.EnumC0210m;
import java.lang.ref.WeakReference;
import java.util.Objects;
import u1.C2153i;

/* loaded from: classes.dex */
public final class f extends F1.b {

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f20876c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f20877d;

    public f(WeatherActivity weatherActivity, boolean z5) {
        this.f20876c = new WeakReference(weatherActivity);
        this.f20877d = z5;
    }

    @Override // u1.p
    public final void c(C2153i c2153i) {
        int i6 = WeatherActivity.f20788g0;
        Objects.toString(c2153i);
        WeatherActivity weatherActivity = (WeatherActivity) this.f20876c.get();
        if (weatherActivity != null) {
            weatherActivity.f0 = null;
        }
    }

    @Override // u1.p
    public final void f(Object obj) {
        F1.a aVar = (F1.a) obj;
        WeatherActivity weatherActivity = (WeatherActivity) this.f20876c.get();
        if (weatherActivity != null && !weatherActivity.isFinishing() && !weatherActivity.isDestroyed()) {
            weatherActivity.f0 = aVar;
            int i6 = WeatherActivity.f20788g0;
            aVar.b(new H3.e(weatherActivity));
            if (this.f20877d && weatherActivity.f4779n.f6293c.compareTo(EnumC0210m.f6286o) >= 0) {
                weatherActivity.X();
                return;
            }
            return;
        }
        aVar.b(null);
    }
}
