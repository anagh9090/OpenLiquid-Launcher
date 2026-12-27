package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Po implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9778a;

    /* renamed from: b, reason: collision with root package name */
    public final C0250Ad f9779b;

    /* renamed from: c, reason: collision with root package name */
    public final Iq f9780c;

    public /* synthetic */ Po(C0250Ad c0250Ad, Iq iq, int i6) {
        this.f9778a = i6;
        this.f9779b = c0250Ad;
        this.f9780c = iq;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f9778a) {
            case 0:
                return 5;
            default:
                return 21;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        switch (this.f9778a) {
            case 0:
                return this.f9779b.c(new CallableC1262td(6, this));
            default:
                return this.f9779b.c(new CallableC1262td(16, this));
        }
    }
}
