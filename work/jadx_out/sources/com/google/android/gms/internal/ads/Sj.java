package com.google.android.gms.internal.ads;

import a2.C0162a;

/* loaded from: classes.dex */
public final class Sj implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10211a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f10212b;

    /* renamed from: c, reason: collision with root package name */
    public final C1268tj f10213c;

    public Sj(C1268tj c1268tj, C1430xC c1430xC) {
        this.f10213c = c1268tj;
        this.f10212b = c1430xC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f10211a) {
            case 0:
                Dk dk = (Dk) this.f10213c.f14326b.f13420m;
                Ct.C(dk);
                return new Rj(dk, (C0162a) this.f10212b.e());
            default:
                Rk rk = (Rk) this.f10212b.e();
                Dk dk2 = (Dk) this.f10213c.f14326b.f13420m;
                Ct.C(dk2);
                return new Xj(rk, dk2);
        }
    }

    public Sj(C1430xC c1430xC, C1268tj c1268tj) {
        this.f10212b = c1430xC;
        this.f10213c = c1268tj;
    }
}
