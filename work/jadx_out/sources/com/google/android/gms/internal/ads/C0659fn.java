package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.fn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0659fn implements InterfaceC0615en {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0615en f12167a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1542zt f12168b;

    public C0659fn(InterfaceC0615en interfaceC0615en, InterfaceC1542zt interfaceC1542zt) {
        this.f12167a = interfaceC0615en;
        this.f12168b = interfaceC1542zt;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final W2.a a(Eq eq, C1539zq c1539zq) {
        return At.X(this.f12167a.a(eq, c1539zq), this.f12168b, AbstractC0257Bd.f7309a);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final boolean b(Eq eq, C1539zq c1539zq) {
        return this.f12167a.b(eq, c1539zq);
    }
}
