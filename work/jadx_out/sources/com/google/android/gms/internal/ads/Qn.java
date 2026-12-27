package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class Qn extends On {

    /* renamed from: a, reason: collision with root package name */
    public final C1308uf f9885a;

    /* renamed from: b, reason: collision with root package name */
    public final C1530zh f9886b;

    /* renamed from: c, reason: collision with root package name */
    public final C0922lo f9887c;

    /* renamed from: d, reason: collision with root package name */
    public final Bi f9888d;
    public final C1049oj e;

    /* renamed from: f, reason: collision with root package name */
    public final C0742hi f9889f;
    public final FrameLayout g;

    /* renamed from: h, reason: collision with root package name */
    public final C1223si f9890h;

    /* renamed from: i, reason: collision with root package name */
    public final Tn f9891i;

    /* renamed from: j, reason: collision with root package name */
    public final C0833jn f9892j;

    public Qn(C1308uf c1308uf, C1530zh c1530zh, C0922lo c0922lo, Bi bi, C1049oj c1049oj, C0742hi c0742hi, FrameLayout frameLayout, C1223si c1223si, Tn tn, C0833jn c0833jn) {
        this.f9885a = c1308uf;
        this.f9886b = c1530zh;
        this.f9887c = c0922lo;
        this.f9888d = bi;
        this.e = c1049oj;
        this.f9889f = c0742hi;
        this.g = frameLayout;
        this.f9890h = c1223si;
        this.f9891i = tn;
        this.f9892j = c0833jn;
    }

    @Override // com.google.android.gms.internal.ads.On
    public final C0925lr c(Iq iq, Bundle bundle, C1539zq c1539zq, Eq eq) {
        C1530zh c1530zh = this.f9886b;
        c1530zh.f15891b = iq;
        c1530zh.f15892c = bundle;
        c1530zh.e = new Qq(eq, c1539zq, this.f9891i, 11, false);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14610i3)).booleanValue()) {
            c1530zh.f15894f = this.f9892j;
        }
        C1308uf c1308uf = this.f9885a.f14827b;
        C1530zh c1530zh2 = new C1530zh(c1530zh);
        C1049oj c1049oj = new C1049oj(12, this.f9889f, this.f9890h);
        C0922lo c0922lo = new C0922lo(19, this.g);
        Bi bi = this.f9888d;
        Ct.J(Bi.class, bi);
        C0922lo c0922lo2 = this.f9887c;
        Ct.J(C0922lo.class, c0922lo2);
        Yi yi = new Yi();
        C1049oj c1049oj2 = this.e;
        Ct.J(C1049oj.class, c1049oj2);
        C0653fh c0653fh = (C0653fh) new C1528zf(c1308uf, c0922lo, c1049oj2, bi, c1530zh2, yi, c0922lo2, c1049oj, null, null).f15872t0.e();
        return c0653fh.a(c0653fh.b());
    }
}
