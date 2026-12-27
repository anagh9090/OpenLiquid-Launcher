package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class Nn extends On {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9492a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final C1308uf f9493b;

    /* renamed from: c, reason: collision with root package name */
    public final C1530zh f9494c;

    /* renamed from: d, reason: collision with root package name */
    public final Bi f9495d;
    public final Tn e;

    /* renamed from: f, reason: collision with root package name */
    public final C0833jn f9496f;
    public final Object g;

    public Nn(C1308uf c1308uf, C1530zh c1530zh, Bi bi, Fq fq, Tn tn, C0833jn c0833jn) {
        this.f9493b = c1308uf;
        this.f9494c = c1530zh;
        this.f9495d = bi;
        this.g = fq;
        this.e = tn;
        this.f9496f = c0833jn;
    }

    @Override // com.google.android.gms.internal.ads.On
    public final C0925lr c(Iq iq, Bundle bundle, C1539zq c1539zq, Eq eq) {
        Fq fq;
        switch (this.f9492a) {
            case 0:
                C1530zh c1530zh = this.f9494c;
                c1530zh.f15891b = iq;
                c1530zh.f15892c = bundle;
                c1530zh.e = new Qq(eq, c1539zq, this.e, 11, false);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14610i3)).booleanValue()) {
                    c1530zh.f15894f = this.f9496f;
                }
                C1308uf c1308uf = this.f9493b.f14827b;
                C1530zh c1530zh2 = new C1530zh(c1530zh);
                C0922lo c0922lo = new C0922lo(19, null);
                Bi bi = this.f9495d;
                Ct.J(Bi.class, bi);
                C1049oj c1049oj = (C1049oj) this.g;
                Ct.J(C1049oj.class, c1049oj);
                C0653fh c0653fh = (C0653fh) new C1089pf(c1308uf, c0922lo, c1049oj, bi, c1530zh2, new Yi(), null, null).f13582M0.e();
                return c0653fh.a(c0653fh.b());
            case 1:
                C1530zh c1530zh3 = this.f9494c;
                c1530zh3.f15891b = iq;
                c1530zh3.f15892c = bundle;
                c1530zh3.e = new Qq(eq, c1539zq, this.e, 11, false);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14610i3)).booleanValue()) {
                    c1530zh3.f15894f = this.f9496f;
                }
                C1308uf c1308uf2 = this.f9493b.f14827b;
                C1530zh c1530zh4 = new C1530zh(c1530zh3);
                Bi bi2 = this.f9495d;
                Ct.J(Bi.class, bi2);
                C0922lo c0922lo2 = (C0922lo) this.g;
                Ct.J(C0922lo.class, c0922lo2);
                C0653fh c0653fh2 = (C0653fh) new C0273Df(c1308uf2, bi2, c1530zh4, new Yi(), c0922lo2, null, null).f7672J0.e();
                return c0653fh2.a(c0653fh2.b());
            default:
                C1530zh c1530zh5 = this.f9494c;
                c1530zh5.f15891b = iq;
                c1530zh5.f15892c = bundle;
                c1530zh5.e = new Qq(eq, c1539zq, this.e, 11, false);
                C1161r7 c1161r7 = AbstractC1293u7.f14603h3;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && (fq = (Fq) this.g) != null) {
                    c1530zh5.f15893d = fq;
                }
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14610i3)).booleanValue()) {
                    c1530zh5.f15894f = this.f9496f;
                }
                C1308uf c1308uf3 = this.f9493b.f14827b;
                C1530zh c1530zh6 = new C1530zh(c1530zh5);
                Bi bi3 = this.f9495d;
                Ct.J(Bi.class, bi3);
                C0653fh e = new C0294Gf(c1308uf3, bi3, c1530zh6, new Yi(), null, null).e();
                return e.a(e.b());
        }
    }

    public Nn(C1308uf c1308uf, C1530zh c1530zh, C0922lo c0922lo, Bi bi, Tn tn, C0833jn c0833jn) {
        this.f9493b = c1308uf;
        this.f9494c = c1530zh;
        this.g = c0922lo;
        this.f9495d = bi;
        this.e = tn;
        this.f9496f = c0833jn;
    }

    public Nn(C1308uf c1308uf, C1049oj c1049oj, C1530zh c1530zh, Bi bi, Tn tn, C0833jn c0833jn) {
        this.f9493b = c1308uf;
        this.g = c1049oj;
        this.f9494c = c1530zh;
        this.f9495d = bi;
        this.e = tn;
        this.f9496f = c0833jn;
    }
}
