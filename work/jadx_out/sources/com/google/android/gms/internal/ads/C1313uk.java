package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.uk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1313uk implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14876a;

    /* renamed from: b, reason: collision with root package name */
    public final C0435ah f14877b;

    /* renamed from: c, reason: collision with root package name */
    public final C0484bm f14878c;

    /* renamed from: d, reason: collision with root package name */
    public final C0385Vf f14879d;

    public /* synthetic */ C1313uk(C0435ah c0435ah, C0484bm c0484bm, C0385Vf c0385Vf, int i6) {
        this.f14876a = i6;
        this.f14877b = c0435ah;
        this.f14878c = c0484bm;
        this.f14879d = c0385Vf;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f14876a) {
            case 0:
                return new BinderC1269tk((String) this.f14877b.f11344b.f9902n, (Cj) this.f14878c.e(), this.f14879d.a());
            default:
                return new BinderC1357vk((String) this.f14877b.f11344b.f9902n, (Cj) this.f14878c.e(), this.f14879d.a());
        }
    }
}
