package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHostView;
import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p3 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f19068k;

    /* renamed from: l, reason: collision with root package name */
    public final V1 f19069l;

    /* renamed from: m, reason: collision with root package name */
    public final Handler f19070m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f19071n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Workspace f19072o;

    public p3(Workspace workspace, ArrayList arrayList, V1 v12) {
        this.f19072o = workspace;
        this.f19068k = arrayList;
        this.f19069l = v12;
        Handler handler = new Handler();
        this.f19070m = handler;
        this.f19071n = true;
        v12.f17383a.add(this);
        handler.postDelayed(this, 10000L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        V1 v12 = this.f19069l;
        if (v12 != null) {
            v12.f17383a.remove(this);
        }
        Handler handler = this.f19070m;
        if (handler != null) {
            handler.removeCallbacks(this);
        }
        if (this.f19071n) {
            this.f19071n = false;
            ArrayList arrayList = this.f19068k;
            if (arrayList != null) {
                Workspace workspace = this.f19072o;
                if (workspace.f17487b1 != null) {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        C1557b2 c1557b2 = (C1557b2) obj;
                        if (c1557b2 != null) {
                            AppWidgetHostView appWidgetHostView = c1557b2.f17838G;
                            if (appWidgetHostView instanceof R2) {
                                workspace.f17487b1.removeItem((R2) appWidgetHostView, c1557b2, false);
                                workspace.f17487b1.bindAppWidget(c1557b2);
                            }
                        }
                    }
                }
            }
        }
    }
}
