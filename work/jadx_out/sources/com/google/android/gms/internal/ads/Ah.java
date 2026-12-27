package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Ah implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7187a;

    /* renamed from: b, reason: collision with root package name */
    public final C1530zh f7188b;

    public /* synthetic */ Ah(C1530zh c1530zh, int i6) {
        this.f7187a = i6;
        this.f7188b = c1530zh;
    }

    public Iq a() {
        Iq iq = this.f7188b.f15891b;
        Ct.C(iq);
        return iq;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f7187a) {
            case 0:
                return this.f7188b.f15892c;
            case 1:
                return this.f7188b.e;
            case 2:
                return this.f7188b.f15893d;
            case 3:
                Iq iq = this.f7188b.f15891b;
                Ct.C(iq);
                return iq;
            default:
                return this.f7188b.a();
        }
    }
}
