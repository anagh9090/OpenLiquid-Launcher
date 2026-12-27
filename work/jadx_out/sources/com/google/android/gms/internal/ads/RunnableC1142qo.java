package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.qo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1142qo implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13893k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1185ro f13894l;

    public /* synthetic */ RunnableC1142qo(C1185ro c1185ro, int i6) {
        this.f13893k = i6;
        this.f13894l = c1185ro;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13893k) {
            case 0:
                C1185ro c1185ro = this.f13894l;
                synchronized (c1185ro) {
                    c1185ro.f14010b.clear();
                    c1185ro.f14009a.clear();
                    c1185ro.e.clear();
                    c1185ro.f14012d.clear();
                    c1185ro.i();
                    c1185ro.j();
                    c1185ro.g();
                }
                return;
            default:
                C1185ro c1185ro2 = this.f13894l;
                c1185ro2.getClass();
                c1185ro2.f14013f.execute(new RunnableC1142qo(c1185ro2, 0));
                return;
        }
    }
}
