package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.hg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0740hg implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12369k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0783ig f12370l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f12371m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12372n;

    public /* synthetic */ RunnableC0740hg(C0783ig c0783ig, int i6, int i7, int i8) {
        this.f12369k = i8;
        this.f12370l = c0783ig;
        this.f12371m = i6;
        this.f12372n = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12369k) {
            case 0:
                this.f12370l.l(this.f12371m - 1, this.f12372n);
                return;
            default:
                C0783ig c0783ig = this.f12370l;
                c0783ig.getClass();
                c0783ig.f12513l.execute(new RunnableC0740hg(c0783ig, this.f12371m, this.f12372n, 0));
                return;
        }
    }
}
