package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes.dex */
public final class En implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7925a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f7926b;

    /* renamed from: c, reason: collision with root package name */
    public final C1518zC f7927c;

    /* renamed from: d, reason: collision with root package name */
    public final C0957mf f7928d;

    public En(C1430xC c1430xC, C0957mf c0957mf, C1518zC c1518zC) {
        this.f7926b = c1430xC;
        this.f7928d = c0957mf;
        this.f7927c = c1518zC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f7925a) {
            case 0:
                Context context = (Context) this.f7926b.e();
                E1.a a6 = this.f7928d.a();
                C0273Df c0273Df = (C0273Df) this.f7927c.f15760a;
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new C1536zn(context, a6, c0273Df, c0250Ad);
            default:
                return new C1536zn((Context) this.f7926b.e(), (C1089pf) this.f7927c.f15760a, this.f7928d.a());
        }
    }

    public En(C1430xC c1430xC, C1518zC c1518zC, C0957mf c0957mf) {
        this.f7926b = c1430xC;
        this.f7927c = c1518zC;
        this.f7928d = c0957mf;
    }
}
