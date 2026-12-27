package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.xj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1444xj implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15438a;

    /* renamed from: b, reason: collision with root package name */
    public final C0385Vf f15439b;

    public /* synthetic */ C1444xj(C0385Vf c0385Vf, int i6) {
        this.f15438a = i6;
        this.f15439b = c0385Vf;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f15438a) {
            case 0:
                return new BinderC1400wj(this.f15439b.a());
            default:
                return new Hk(this.f15439b.a());
        }
    }
}
