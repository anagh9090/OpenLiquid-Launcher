package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHostView;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class M1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17178k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f17179l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f17180m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Launcher f17181n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f17182o;

    public M1(Launcher launcher, int i6, int i7, CellLayout cellLayout) {
        this.f17181n = launcher;
        this.f17179l = i6;
        this.f17180m = i7;
        this.f17182o = cellLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        switch (this.f17178k) {
            case 0:
                Launcher launcher = this.f17181n;
                Q2 q22 = launcher.mPendingAddInfo;
                launcher.completeAddAppWidget(this.f17179l, q22.f18359m, q22.f18360n, (AppWidgetHostView) this.f17182o, null);
                if (this.f17180m != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f17181n.exitSpringLoadedDragModeDelayed(z5, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT, null);
                return;
            default:
                this.f17181n.completeTwoStageWidgetDrop(this.f17179l, this.f17180m);
                ((CellLayout) this.f17182o).setDropPending(false);
                return;
        }
    }

    public M1(int i6, int i7, AppWidgetHostView appWidgetHostView, Launcher launcher) {
        this.f17181n = launcher;
        this.f17179l = i6;
        this.f17182o = appWidgetHostView;
        this.f17180m = i7;
    }
}
