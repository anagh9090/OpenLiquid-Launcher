package com.luutinhit.launcher6;

import java.util.ArrayList;

/* renamed from: com.luutinhit.launcher6.k2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1593k2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18419k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1597l2 f18420l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f18421m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ LauncherModel f18422n;

    public /* synthetic */ RunnableC1593k2(LauncherModel launcherModel, InterfaceC1597l2 interfaceC1597l2, ArrayList arrayList, int i6) {
        this.f18419k = i6;
        this.f18422n = launcherModel;
        this.f18420l = interfaceC1597l2;
        this.f18421m = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18419k) {
            case 0:
                InterfaceC1597l2 m5 = this.f18422n.m();
                if (m5 != null && this.f18420l == m5) {
                    m5.bindAppsUpdated(this.f18421m);
                    return;
                }
                return;
            case 1:
                InterfaceC1597l2 m6 = this.f18422n.m();
                if (m6 != null && this.f18420l == m6) {
                    m6.bindAppsUpdated(this.f18421m);
                    return;
                }
                return;
            default:
                this.f18422n.z(new RunnableC1562d(8, this));
                return;
        }
    }
}
