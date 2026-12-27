package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Ik implements InterfaceC1383w9 {

    /* renamed from: k, reason: collision with root package name */
    public final Sh f8743k;

    /* renamed from: l, reason: collision with root package name */
    public final C1481yc f8744l;

    /* renamed from: m, reason: collision with root package name */
    public final String f8745m;

    /* renamed from: n, reason: collision with root package name */
    public final String f8746n;

    public Ik(Sh sh, C1539zq c1539zq) {
        this.f8743k = sh;
        this.f8744l = c1539zq.f15962l;
        this.f8745m = c1539zq.f15958j;
        this.f8746n = c1539zq.f15960k;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1383w9
    public final void G0(C1481yc c1481yc) {
        int i6;
        String str;
        C1481yc c1481yc2 = this.f8744l;
        if (c1481yc2 != null) {
            c1481yc = c1481yc2;
        }
        if (c1481yc != null) {
            str = c1481yc.f15538k;
            i6 = c1481yc.f15539l;
        } else {
            i6 = 1;
            str = "";
        }
        BinderC1130qc binderC1130qc = new BinderC1130qc(str, i6);
        Sh sh = this.f8743k;
        sh.getClass();
        sh.g1(new Qq(binderC1130qc, this.f8745m, this.f8746n, 12, false));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1383w9
    public final void b() {
        this.f8743k.g1(new Rh(4));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1383w9
    public final void r() {
        this.f8743k.g1(new Rh(3));
    }
}
