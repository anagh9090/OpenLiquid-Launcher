package com.luutinhit.launcher6.leftpage.widgets;

import android.view.View;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1611n implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18918k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BatteryWidget f18919l;

    public /* synthetic */ ViewOnClickListenerC1611n(BatteryWidget batteryWidget, int i6) {
        this.f18918k = i6;
        this.f18919l = batteryWidget;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BatteryWidget batteryWidget = this.f18919l;
        switch (this.f18918k) {
            case 0:
                int i6 = BatteryWidget.f18522I1;
                batteryWidget.L0();
                return;
            default:
                int i7 = BatteryWidget.f18522I1;
                if (batteryWidget.q0()) {
                    batteryWidget.L0();
                    return;
                } else {
                    batteryWidget.R0();
                    return;
                }
        }
    }
}
