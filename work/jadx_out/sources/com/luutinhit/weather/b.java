package com.luutinhit.weather;

import androidx.constraintlayout.utils.widget.ImageFilterView;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20865k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WeatherActivity f20866l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ImageFilterView f20867m;

    public /* synthetic */ b(WeatherActivity weatherActivity, ImageFilterView imageFilterView, int i6) {
        this.f20865k = i6;
        this.f20866l = weatherActivity;
        this.f20867m = imageFilterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageFilterView imageFilterView = this.f20867m;
        WeatherActivity weatherActivity = this.f20866l;
        switch (this.f20865k) {
            case 0:
                int i6 = WeatherActivity.f20788g0;
                weatherActivity.getClass();
                imageFilterView.animate().withLayer().alpha(1.0f).setDuration(10L).setStartDelay(0L).withEndAction(new b(weatherActivity, imageFilterView, 1)).start();
                return;
            case 1:
                int i7 = WeatherActivity.f20788g0;
                weatherActivity.getClass();
                imageFilterView.animate().withLayer().alpha(0.0f).setDuration(500L).setStartDelay(300L).withEndAction(new b(weatherActivity, imageFilterView, 4)).start();
                return;
            case 2:
                int i8 = WeatherActivity.f20788g0;
                weatherActivity.getClass();
                imageFilterView.animate().withLayer().alpha(0.5f).setDuration(50L).setStartDelay(50L).withEndAction(new b(weatherActivity, imageFilterView, 3)).start();
                return;
            case 3:
                int i9 = WeatherActivity.f20788g0;
                weatherActivity.getClass();
                imageFilterView.animate().withLayer().alpha(0.0f).setDuration(500L).setStartDelay(300L).withEndAction(new b(weatherActivity, imageFilterView, 5)).start();
                return;
            case 4:
                ConstraintWeatherLayout constraintWeatherLayout = weatherActivity.f20792N;
                if (constraintWeatherLayout != null) {
                    constraintWeatherLayout.removeView(imageFilterView);
                    return;
                }
                return;
            case 5:
                ConstraintWeatherLayout constraintWeatherLayout2 = weatherActivity.f20792N;
                if (constraintWeatherLayout2 != null) {
                    constraintWeatherLayout2.removeView(imageFilterView);
                    return;
                }
                return;
            default:
                int i10 = WeatherActivity.f20788g0;
                weatherActivity.getClass();
                imageFilterView.animate().withLayer().alpha(1.0f).setDuration(10L).setStartDelay(0L).withEndAction(new b(weatherActivity, imageFilterView, 2)).start();
                return;
        }
    }
}
