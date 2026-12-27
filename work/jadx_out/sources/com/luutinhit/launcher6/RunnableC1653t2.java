package com.luutinhit.launcher6;

import java.util.ArrayList;

/* renamed from: com.luutinhit.launcher6.t2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1653t2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19133k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1597l2 f19134l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ RunnableC1657u2 f19135m;

    public /* synthetic */ RunnableC1653t2(RunnableC1657u2 runnableC1657u2, InterfaceC1597l2 interfaceC1597l2, int i6) {
        this.f19133k = i6;
        this.f19135m = runnableC1657u2;
        this.f19134l = interfaceC1597l2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19133k) {
            case 0:
                InterfaceC1597l2 m5 = this.f19135m.f19178u.m();
                InterfaceC1597l2 interfaceC1597l2 = this.f19134l;
                if (interfaceC1597l2 == m5 && m5 != null) {
                    interfaceC1597l2.notifyWidgetProvidersChanged();
                    return;
                }
                return;
            default:
                RunnableC1657u2 runnableC1657u2 = this.f19135m;
                InterfaceC1597l2 m6 = runnableC1657u2.f19178u.m();
                InterfaceC1597l2 interfaceC1597l22 = this.f19134l;
                if (interfaceC1597l22 == m6 && m6 != null) {
                    interfaceC1597l22.onAllAppsChanged((ArrayList) runnableC1657u2.f19178u.f17142v.f429l);
                    return;
                }
                return;
        }
    }
}
