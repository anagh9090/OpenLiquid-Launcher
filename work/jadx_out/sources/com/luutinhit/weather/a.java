package com.luutinhit.weather;

import android.widget.ImageView;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20863k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ImageView f20864l;

    public /* synthetic */ a(ImageView imageView, int i6) {
        this.f20863k = i6;
        this.f20864l = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f20864l;
        switch (this.f20863k) {
            case 0:
                int i6 = WeatherActivity.f20788g0;
                imageView.animate().withLayer().alpha(0.26f).setDuration(10L).setStartDelay(0L).withEndAction(new a(imageView, 1)).start();
                return;
            case 1:
                int i7 = WeatherActivity.f20788g0;
                imageView.animate().withLayer().alpha(0.0f).setDuration(500L).setStartDelay(300L).withEndAction(new a(imageView, 4)).start();
                return;
            case 2:
                int i8 = WeatherActivity.f20788g0;
                imageView.animate().withLayer().alpha(0.05f).setDuration(50L).setStartDelay(50L).withEndAction(new a(imageView, 3)).start();
                return;
            case 3:
                int i9 = WeatherActivity.f20788g0;
                imageView.animate().withLayer().alpha(0.0f).setDuration(500L).setStartDelay(300L).withEndAction(new a(imageView, 5)).start();
                return;
            case 4:
                int i10 = WeatherActivity.f20788g0;
                imageView.setVisibility(8);
                return;
            case 5:
                int i11 = WeatherActivity.f20788g0;
                imageView.setVisibility(8);
                return;
            default:
                int i12 = WeatherActivity.f20788g0;
                imageView.animate().withLayer().alpha(0.26f).setDuration(10L).setStartDelay(0L).withEndAction(new a(imageView, 2)).start();
                return;
        }
    }
}
