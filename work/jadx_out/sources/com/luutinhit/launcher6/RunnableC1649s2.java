package com.luutinhit.launcher6;

import java.util.ArrayList;

/* renamed from: com.luutinhit.launcher6.s2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1649s2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19111k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1597l2 f19112l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19113m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ RunnableC1657u2 f19114n;

    public /* synthetic */ RunnableC1649s2(RunnableC1657u2 runnableC1657u2, InterfaceC1597l2 interfaceC1597l2, ArrayList arrayList, int i6) {
        this.f19111k = i6;
        this.f19114n = runnableC1657u2;
        this.f19112l = interfaceC1597l2;
        this.f19113m = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19111k) {
            case 0:
                InterfaceC1597l2 m5 = this.f19114n.f19178u.m();
                InterfaceC1597l2 interfaceC1597l2 = this.f19112l;
                if (interfaceC1597l2 == m5 && m5 != null) {
                    interfaceC1597l2.bindAppsUpdated(this.f19113m);
                    return;
                }
                return;
            case 1:
                InterfaceC1597l2 m6 = this.f19114n.f19178u.m();
                InterfaceC1597l2 interfaceC1597l22 = this.f19112l;
                if (interfaceC1597l22 == m6 && m6 != null) {
                    interfaceC1597l22.bindWidgetsRestored(this.f19113m);
                    return;
                }
                return;
            default:
                InterfaceC1597l2 m7 = this.f19114n.f19178u.m();
                InterfaceC1597l2 interfaceC1597l23 = this.f19112l;
                if (interfaceC1597l23 == m7 && m7 != null) {
                    interfaceC1597l23.bindAppInfosRemoved(this.f19113m);
                    return;
                }
                return;
        }
    }
}
