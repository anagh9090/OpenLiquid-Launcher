package com.luutinhit.launcher6.leftpage.widgets;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class o0 implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18928k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WorldClockWidget_4x2 f18929l;

    public /* synthetic */ o0(WorldClockWidget_4x2 worldClockWidget_4x2, int i6) {
        this.f18928k = i6;
        this.f18929l = worldClockWidget_4x2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2;
        WorldClockWidget_4x2 worldClockWidget_4x2 = this.f18929l;
        switch (this.f18928k) {
            case 0:
                int i6 = WorldClockWidget_4x2.f18801t1;
                if (worldClockWidget_4x2.q0() && (onClickListener = worldClockWidget_4x2.f18815r1) != null) {
                    onClickListener.onClick(worldClockWidget_4x2);
                    return;
                }
                return;
            default:
                int i7 = WorldClockWidget_4x2.f18801t1;
                if (worldClockWidget_4x2.q0() && (onClickListener2 = worldClockWidget_4x2.f18815r1) != null) {
                    onClickListener2.onClick(worldClockWidget_4x2);
                    return;
                }
                return;
        }
    }
}
