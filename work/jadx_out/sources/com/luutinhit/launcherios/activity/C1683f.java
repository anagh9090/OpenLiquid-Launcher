package com.luutinhit.launcherios.activity;

import android.view.KeyEvent;
import androidx.core.widget.NestedScrollView;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import w3.j0;

/* renamed from: com.luutinhit.launcherios.activity.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1683f implements R.h, H3.g {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f20053k;

    public /* synthetic */ C1683f(KeyEvent.Callback callback) {
        this.f20053k = callback;
    }

    @Override // H3.g
    public void b(boolean z5) {
        int i6 = WeatherConfigActivity.f0;
        WeatherConfigActivity weatherConfigActivity = (WeatherConfigActivity) this.f20053k;
        weatherConfigActivity.getClass();
        com.luutinhit.launcher6.leftpage.widgets.r.j(z5);
        weatherConfigActivity.f20019K.edit().putBoolean("preference_weather_widget_liquid_glass", z5).apply();
        j0.b(weatherConfigActivity.getApplicationContext(), "preference_weather_widget_liquid_glass", z5, false);
    }

    @Override // R.h
    public void c(NestedScrollView nestedScrollView, int i6, int i7, int i8) {
        int i9 = BaseActivity.f19691J;
        ((RealTimeBlurView) this.f20053k).j();
    }
}
