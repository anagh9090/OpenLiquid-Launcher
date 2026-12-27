package com.luutinhit.launcher6;

/* loaded from: classes.dex */
public final class m3 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Q2 f19001k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f19002l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f19003m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ AbstractC1584i1 f19004n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Workspace f19005o;

    public m3(Workspace workspace, Q2 q22, long j6, long j7, AbstractC1584i1 abstractC1584i1) {
        this.f19005o = workspace;
        this.f19001k = q22;
        this.f19002l = j6;
        this.f19003m = j7;
        this.f19004n = abstractC1584i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Workspace workspace = this.f19005o;
        workspace.f17461K0 = true;
        Launcher launcher = workspace.f17487b1;
        int[] iArr = workspace.f17468O0;
        AbstractC1584i1 abstractC1584i1 = this.f19004n;
        launcher.addPendingItem(this.f19001k, this.f19002l, this.f19003m, iArr, abstractC1584i1.f18363q, abstractC1584i1.f18364r);
    }
}
