package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f16456k;

    public b(ClockFaceView clockFaceView) {
        this.f16456k = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f16456k;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f16430n.f16444l) - clockFaceView.f16437u;
        if (height != clockFaceView.f16460l) {
            clockFaceView.f16460l = height;
            clockFaceView.w();
            int i6 = clockFaceView.f16460l;
            ClockHandView clockHandView = clockFaceView.f16430n;
            clockHandView.f16452t = i6;
            clockHandView.invalidate();
        }
        return true;
    }
}
