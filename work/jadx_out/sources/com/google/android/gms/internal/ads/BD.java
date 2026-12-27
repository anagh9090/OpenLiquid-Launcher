package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class BD extends AbstractC1429xB {

    /* renamed from: m, reason: collision with root package name */
    public final ZC f7296m;

    /* renamed from: n, reason: collision with root package name */
    public final C0585e0 f7297n;

    public BD(RC rc) {
        super(5);
        C0585e0 c0585e0 = new C0585e0(3);
        this.f7297n = c0585e0;
        try {
            this.f7296m = new ZC(rc, this);
            c0585e0.c();
        } catch (Throwable th) {
            this.f7297n.c();
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void T0(int i6, long j6) {
        this.f7297n.a();
        this.f7296m.T0(i6, j6);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final int W0() {
        this.f7297n.a();
        return this.f7296m.W0();
    }

    public final int c() {
        this.f7297n.a();
        return this.f7296m.c();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final AbstractC0519ce e1() {
        this.f7297n.a();
        return this.f7296m.e1();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void g() {
        this.f7297n.a();
        this.f7296m.v1();
    }

    public final int h() {
        this.f7297n.a();
        ZC zc = this.f7296m;
        zc.v1();
        return zc.f11168b0.f14250m;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1429xB
    public final void h1() {
        this.f7297n.a();
        this.f7296m.v1();
    }

    public final int i1() {
        this.f7297n.a();
        ZC zc = this.f7296m;
        zc.v1();
        if (zc.A1()) {
            return zc.f11168b0.f14241b.f15145b;
        }
        return -1;
    }

    public final int j1() {
        this.f7297n.a();
        ZC zc = this.f7296m;
        zc.v1();
        if (zc.A1()) {
            return zc.f11168b0.f14241b.f15146c;
        }
        return -1;
    }

    public final long k1() {
        this.f7297n.a();
        ZC zc = this.f7296m;
        zc.v1();
        if (zc.A1()) {
            C1255tD c1255tD = zc.f11168b0;
            if (c1255tD.f14248k.equals(c1255tD.f14241b)) {
                return AbstractC1230sp.x(zc.f11168b0.f14252o);
            }
            return zc.x1();
        }
        zc.v1();
        if (zc.f11168b0.f14240a.o()) {
            return zc.f11170d0;
        }
        C1255tD c1255tD2 = zc.f11168b0;
        long j6 = 0;
        if (c1255tD2.f14248k.f15147d != c1255tD2.f14241b.f15147d) {
            return AbstractC1230sp.x(c1255tD2.f14240a.e(zc.W0(), (C0353Qd) zc.f15282k, 0L).f9847j);
        }
        long j7 = c1255tD2.f14252o;
        if (zc.f11168b0.f14248k.b()) {
            C1255tD c1255tD3 = zc.f11168b0;
            C0292Gd n2 = c1255tD3.f14240a.n(c1255tD3.f14248k.f15144a, zc.f11183x);
            n2.f8335f.a(zc.f11168b0.f14248k.f15145b).getClass();
        } else {
            j6 = j7;
        }
        C1255tD c1255tD4 = zc.f11168b0;
        c1255tD4.f14240a.n(c1255tD4.f14248k.f15144a, zc.f11183x);
        return AbstractC1230sp.x(j6);
    }

    public final long l1() {
        this.f7297n.a();
        return this.f7296m.w1();
    }

    public final long m1() {
        this.f7297n.a();
        return this.f7296m.x1();
    }

    public final C0280Ef n1() {
        this.f7297n.a();
        ZC zc = this.f7296m;
        zc.v1();
        return (C0280Ef) zc.f11168b0.f14246i.f13369n;
    }

    public final boolean o1() {
        this.f7297n.a();
        return this.f7296m.z1();
    }

    public final boolean p1() {
        this.f7297n.a();
        return this.f7296m.A1();
    }
}
