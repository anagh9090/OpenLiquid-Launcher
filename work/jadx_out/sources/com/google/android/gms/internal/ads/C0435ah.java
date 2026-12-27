package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ah, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0435ah implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11343a;

    /* renamed from: b, reason: collision with root package name */
    public final Qq f11344b;

    public /* synthetic */ C0435ah(Qq qq, int i6) {
        this.f11343a = i6;
        this.f11344b = qq;
    }

    public C1539zq a() {
        C1539zq c1539zq = (C1539zq) this.f11344b.f9901m;
        Ct.C(c1539zq);
        return c1539zq;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f11343a) {
            case 0:
                C1539zq c1539zq = (C1539zq) this.f11344b.f9901m;
                Ct.C(c1539zq);
                return c1539zq;
            case 1:
                return (String) this.f11344b.f9902n;
            case 2:
                return this.f11344b.u();
            default:
                Eq eq = (Eq) this.f11344b.f9900l;
                Ct.C(eq);
                return eq;
        }
    }
}
