package com.google.android.gms.internal.ads;

import a2.C0162a;

/* renamed from: com.google.android.gms.internal.ads.jh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0827jh implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12691a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f12692b;

    /* renamed from: c, reason: collision with root package name */
    public final Ah f12693c;

    public C0827jh(Ah ah, C1430xC c1430xC) {
        this.f12691a = 2;
        this.f12693c = ah;
        this.f12692b = c1430xC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f12691a) {
            case 0:
                return new C0784ih((C0959mh) this.f12692b.e(), this.f12693c.a());
            case 1:
                return new No(0, (C0162a) this.f12692b.e(), this.f12693c.a());
            default:
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                Iq a6 = this.f12693c.a();
                return new Po(c0250Ad, a6, 0);
        }
    }

    public /* synthetic */ C0827jh(C1430xC c1430xC, Ah ah, int i6) {
        this.f12691a = i6;
        this.f12692b = c1430xC;
        this.f12693c = ah;
    }
}
