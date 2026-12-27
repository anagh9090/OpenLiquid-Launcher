package com.luutinhit.launcher6.leftpage.widgets;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18866k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WeatherWidget f18867l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f18868m;

    public /* synthetic */ g0(WeatherWidget weatherWidget, ArrayList arrayList, int i6) {
        this.f18866k = i6;
        this.f18867l = weatherWidget;
        this.f18868m = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        X3.k kVar;
        ArrayList arrayList = this.f18868m;
        WeatherWidget weatherWidget = this.f18867l;
        switch (this.f18866k) {
            case 0:
                weatherWidget.f18800z1.s(arrayList, false);
                return;
            default:
                int i6 = WeatherWidget.f18799A1;
                if (weatherWidget.f18514p1 && (kVar = weatherWidget.f18800z1) != null) {
                    kVar.s(arrayList, false);
                    return;
                }
                return;
        }
    }
}
