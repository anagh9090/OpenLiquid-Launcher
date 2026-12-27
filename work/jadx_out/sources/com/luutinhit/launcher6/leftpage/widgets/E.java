package com.luutinhit.launcher6.leftpage.widgets;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class E implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18624k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ DigitalClockWidget_2x2 f18625l;

    public /* synthetic */ E(DigitalClockWidget_2x2 digitalClockWidget_2x2, int i6) {
        this.f18624k = i6;
        this.f18625l = digitalClockWidget_2x2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DigitalClockWidget_2x2 digitalClockWidget_2x2 = this.f18625l;
        switch (this.f18624k) {
            case 0:
                int i6 = DigitalClockWidget_2x2.f18612p1;
                digitalClockWidget_2x2.K0();
                return;
            default:
                int i7 = DigitalClockWidget_2x2.f18612p1;
                digitalClockWidget_2x2.K0();
                return;
        }
    }
}
