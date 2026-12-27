package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Rp implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10021a;

    /* renamed from: b, reason: collision with root package name */
    public final E1.h f10022b;

    public /* synthetic */ Rp(E1.h hVar, int i6) {
        this.f10021a = i6;
        this.f10022b = hVar;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f10021a) {
            case 0:
                String str = ((C0910lc) this.f10022b.f1071l).f12933n;
                Ct.C(str);
                return str;
            case 1:
                return Integer.valueOf(this.f10022b.f1070k);
            case 2:
                return Boolean.valueOf(((C0910lc) this.f10022b.f1071l).f12941v);
            case 3:
                return Boolean.valueOf(((C0910lc) this.f10022b.f1071l).f12930k.getBoolean("is_gbid"));
            case 4:
                return Boolean.valueOf(((C0910lc) this.f10022b.f1071l).f12940u);
            default:
                String str2 = ((C0910lc) this.f10022b.f1071l).f12937r;
                Ct.C(str2);
                return str2;
        }
    }
}
