package com.luutinhit.launcher6;

import android.os.SystemClock;
import java.util.ArrayList;

/* renamed from: com.luutinhit.launcher6.o2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1634o2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19048k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1597l2 f19049l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19050m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ RunnableC1645r2 f19051n;

    public /* synthetic */ RunnableC1634o2(RunnableC1645r2 runnableC1645r2, InterfaceC1597l2 interfaceC1597l2, ArrayList arrayList, int i6) {
        this.f19048k = i6;
        this.f19051n = runnableC1645r2;
        this.f19049l = interfaceC1597l2;
        this.f19050m = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19048k) {
            case 0:
                SystemClock.uptimeMillis();
                InterfaceC1597l2 n2 = this.f19051n.n(this.f19049l);
                if (n2 != null) {
                    n2.bindAllApplications(this.f19050m);
                    return;
                }
                return;
            case 1:
                SystemClock.uptimeMillis();
                InterfaceC1597l2 n5 = this.f19051n.n(this.f19049l);
                if (n5 != null) {
                    n5.bindAllApplications(this.f19050m);
                    return;
                }
                return;
            default:
                InterfaceC1597l2 n6 = this.f19051n.n(this.f19049l);
                if (n6 != null) {
                    n6.bindScreens(this.f19050m);
                    return;
                }
                return;
        }
    }
}
