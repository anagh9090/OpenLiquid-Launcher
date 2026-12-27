package com.luutinhit.launcher6;

import java.util.ArrayList;
import java.util.Objects;

/* renamed from: com.luutinhit.launcher6.q2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1642q2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1597l2 f19080k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19081l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19082m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19083n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w3.Q f19084o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f19085p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f19086q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ RunnableC1645r2 f19087r;

    public RunnableC1642q2(RunnableC1645r2 runnableC1645r2, InterfaceC1597l2 interfaceC1597l2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, w3.Q q5, boolean z5, int i6) {
        this.f19087r = runnableC1645r2;
        this.f19080k = interfaceC1597l2;
        this.f19081l = arrayList;
        this.f19082m = arrayList2;
        this.f19083n = arrayList3;
        this.f19084o = q5;
        this.f19085p = z5;
        this.f19086q = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        InterfaceC1597l2 interfaceC1597l2 = this.f19080k;
        RunnableC1645r2 runnableC1645r2 = this.f19087r;
        InterfaceC1597l2 n2 = runnableC1645r2.n(interfaceC1597l2);
        if (n2 != null) {
            n2.startBinding();
        }
        Objects.toString(interfaceC1597l2);
        ArrayList arrayList = this.f19081l;
        Objects.toString(arrayList);
        runnableC1645r2.f19103o.z(new RunnableC1634o2(runnableC1645r2, interfaceC1597l2, arrayList, 2));
        this.f19087r.b(interfaceC1597l2, this.f19082m, this.f19083n, this.f19084o, null);
        if (n2 != null && this.f19085p && (i6 = this.f19086q) != -1001) {
            n2.onPageBoundSynchronously(i6);
        }
    }
}
