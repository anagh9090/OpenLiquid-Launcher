package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.gg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0696gg implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12266k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0783ig f12267l;

    public /* synthetic */ RunnableC0696gg(C0783ig c0783ig, int i6) {
        this.f12266k = i6;
        this.f12267l = c0783ig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12266k) {
            case 0:
                C0783ig c0783ig = this.f12267l;
                c0783ig.getClass();
                c0783ig.f12513l.execute(new RunnableC0696gg(c0783ig, 1));
                return;
            default:
                this.f12267l.k();
                return;
        }
    }
}
