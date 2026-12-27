package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.Cg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0267Cg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7510a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f7511b;

    /* renamed from: c, reason: collision with root package name */
    public final C0957mf f7512c;

    /* renamed from: d, reason: collision with root package name */
    public final C0435ah f7513d;
    public final Ah e;

    public /* synthetic */ C0267Cg(C1430xC c1430xC, C0957mf c0957mf, C0435ah c0435ah, Ah ah, int i6) {
        this.f7510a = i6;
        this.f7511b = c1430xC;
        this.f7512c = c0957mf;
        this.f7513d = c0435ah;
        this.e = ah;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f7510a) {
            case 0:
                return new Oi(new C1529zg((Context) this.f7511b.e(), this.f7512c.a(), this.f7513d.a(), this.e.a(), 0), AbstractC0257Bd.f7313f);
            default:
                return new Oi(new C1529zg((Context) this.f7511b.e(), this.f7512c.a(), this.f7513d.a(), this.e.a(), 1), AbstractC0257Bd.f7313f);
        }
    }
}
