package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class Pn extends On {

    /* renamed from: a, reason: collision with root package name */
    public final C1308uf f9774a;

    /* renamed from: b, reason: collision with root package name */
    public final C1530zh f9775b;

    /* renamed from: c, reason: collision with root package name */
    public final Bi f9776c;

    /* renamed from: d, reason: collision with root package name */
    public final Tn f9777d;
    public final C0833jn e;

    public Pn(C1308uf c1308uf, C1530zh c1530zh, Bi bi, Tn tn, C0833jn c0833jn) {
        this.f9774a = c1308uf;
        this.f9775b = c1530zh;
        this.f9776c = bi;
        this.f9777d = tn;
        this.e = c0833jn;
    }

    @Override // com.google.android.gms.internal.ads.On
    public final C0925lr c(Iq iq, Bundle bundle, C1539zq c1539zq, Eq eq) {
        C1530zh c1530zh = this.f9775b;
        c1530zh.f15891b = iq;
        c1530zh.f15892c = bundle;
        c1530zh.e = new Qq(eq, c1539zq, this.f9777d, 11, false);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14610i3)).booleanValue()) {
            c1530zh.f15894f = this.e;
        }
        C1308uf c1308uf = this.f9774a.f14827b;
        C1530zh c1530zh2 = new C1530zh(c1530zh);
        Bi bi = this.f9776c;
        Ct.J(Bi.class, bi);
        C0653fh e = new C1440xf(c1308uf, bi, c1530zh2, new Yi(), null, null).e();
        return e.a(e.b());
    }
}
