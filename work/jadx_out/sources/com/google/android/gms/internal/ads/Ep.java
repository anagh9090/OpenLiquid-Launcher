package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Ep implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7931a;

    public Ep(C0924lq c0924lq) {
        this.f7931a = c0924lq != null;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        return 36;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        So so;
        if (this.f7931a) {
            so = new So(5);
        } else {
            so = null;
        }
        return At.Q(so);
    }
}
