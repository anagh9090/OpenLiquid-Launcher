package com.luutinhit.launcher6.leftpage.widgets;

/* loaded from: classes.dex */
public final /* synthetic */ class h0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18873k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WeatherWidget f18874l;

    public /* synthetic */ h0(WeatherWidget weatherWidget, int i6) {
        this.f18873k = i6;
        this.f18874l = weatherWidget;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeatherWidget weatherWidget = this.f18874l;
        switch (this.f18873k) {
            case 0:
                int i6 = WeatherWidget.f18799A1;
                if (weatherWidget.f18514p1) {
                    weatherWidget.postOnAnimation(new h0(weatherWidget, 1));
                    return;
                }
                return;
            default:
                weatherWidget.K0();
                return;
        }
    }
}
