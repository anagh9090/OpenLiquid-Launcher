package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.tr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1276tr implements Hi, Mh, Ji {

    /* renamed from: k, reason: collision with root package name */
    public final RunnableC1496yr f14356k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC1320ur f14357l;

    public C1276tr(Context context, RunnableC1496yr runnableC1496yr) {
        this.f14356k = runnableC1496yr;
        this.f14357l = K.j(context, 13);
    }

    @Override // com.google.android.gms.internal.ads.Ji
    public final void b() {
        if (((Boolean) O7.f9567d.t()).booleanValue()) {
            InterfaceC1320ur interfaceC1320ur = this.f14357l;
            interfaceC1320ur.g(true);
            this.f14356k.a(interfaceC1320ur);
        }
    }

    @Override // com.google.android.gms.internal.ads.Hi
    public final void k() {
    }

    @Override // com.google.android.gms.internal.ads.Hi
    public final void l() {
        if (((Boolean) O7.f9567d.t()).booleanValue()) {
            this.f14357l.d();
        }
    }

    @Override // com.google.android.gms.internal.ads.Mh
    public final void p(B1.A0 a02) {
        if (((Boolean) O7.f9567d.t()).booleanValue()) {
            String gVar = a02.b().toString();
            InterfaceC1320ur interfaceC1320ur = this.f14357l;
            interfaceC1320ur.B(gVar);
            interfaceC1320ur.g(false);
            this.f14356k.a(interfaceC1320ur);
        }
    }

    @Override // com.google.android.gms.internal.ads.Ji
    public final void f() {
    }
}
