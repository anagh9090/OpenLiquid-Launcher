package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Rf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0361Rf implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9989a;

    /* renamed from: b, reason: collision with root package name */
    public final C0695gf f9990b;

    public /* synthetic */ C0361Rf(C0695gf c0695gf, int i6) {
        this.f9989a = i6;
        this.f9990b = c0695gf;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final /* bridge */ /* synthetic */ Object e() {
        switch (this.f9989a) {
            case 0:
                return new C0355Qf(this.f9990b.a(), 0);
            default:
                return new C0355Qf(this.f9990b.a(), 1);
        }
    }
}
