package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.kf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0869kf implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12805a;

    /* renamed from: b, reason: collision with root package name */
    public final C1518zC f12806b;

    public /* synthetic */ C0869kf(C1518zC c1518zC, int i6) {
        this.f12805a = i6;
        this.f12806b = c1518zC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f12805a) {
            case 0:
                C1308uf c1308uf = (C1308uf) this.f12806b.f15760a;
                Ct.C(c1308uf);
                return c1308uf;
            case 1:
                return new Yi(6, (C1427x9) this.f12806b.f15760a);
            case 2:
                return new Cl(7, (C0273Df) this.f12806b.f15760a);
            case 3:
                return new Io(3, (C0618eq) this.f12806b.f15760a);
            default:
                return new Ep((C0924lq) this.f12806b.f15760a);
        }
    }
}
