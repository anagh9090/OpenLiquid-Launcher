package com.luutinhit.launcher6;

import android.widget.RemoteViews;

/* loaded from: classes.dex */
public final class Y1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17536k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1553a2 f17537l;

    public /* synthetic */ Y1(C1553a2 c1553a2, int i6) {
        this.f17536k = i6;
        this.f17537l = c1553a2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17536k) {
            case 0:
                this.f17537l.f17554E.start();
                return;
            default:
                C1553a2 c1553a2 = this.f17537l;
                if (c1553a2.getAppWidgetInfo() != null && c1553a2.getAppWidgetInfo().provider != null) {
                    c1553a2.updateAppWidget(new RemoteViews(c1553a2.getAppWidgetInfo().provider.getPackageName(), 0));
                    return;
                }
                return;
        }
    }
}
