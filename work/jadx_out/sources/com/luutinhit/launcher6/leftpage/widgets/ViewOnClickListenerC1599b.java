package com.luutinhit.launcher6.leftpage.widgets;

import android.view.View;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1599b implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18832k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AnalogClockWidget_2x2 f18833l;

    public /* synthetic */ ViewOnClickListenerC1599b(AnalogClockWidget_2x2 analogClockWidget_2x2, int i6) {
        this.f18832k = i6;
        this.f18833l = analogClockWidget_2x2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AnalogClockWidget_2x2 analogClockWidget_2x2 = this.f18833l;
        switch (this.f18832k) {
            case 0:
                int i6 = AnalogClockWidget_2x2.f18466p1;
                analogClockWidget_2x2.K0();
                return;
            default:
                int i7 = AnalogClockWidget_2x2.f18466p1;
                analogClockWidget_2x2.K0();
                return;
        }
    }
}
