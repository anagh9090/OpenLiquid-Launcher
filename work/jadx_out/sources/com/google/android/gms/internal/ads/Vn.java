package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Vn implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10715a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f10716b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f10717c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f10718d;

    public /* synthetic */ Vn(C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, int i6) {
        this.f10715a = i6;
        this.f10716b = c1430xC;
        this.f10717c = c1430xC2;
        this.f10718d = c1430xC3;
    }

    public Uo a() {
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        return new Uo(c0250Ad, (Yk) this.f10716b.e(), (El) this.f10717c.e(), (Yo) this.f10718d.e(), 1);
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f10715a) {
            case 0:
                return new Qq((Nq) this.f10716b.e(), (Wk) this.f10717c.e(), (C0875kl) this.f10718d.e(), 22, false);
            case 1:
                return a();
            default:
                return new BinderC1451xq((C1275tq) this.f10716b.e(), (C1187rq) this.f10717c.e(), (Fq) this.f10718d.e());
        }
    }
}
