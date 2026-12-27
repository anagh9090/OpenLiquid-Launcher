package com.google.android.gms.internal.ads;

import B1.InterfaceC0050x;
import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.xo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1449xo extends B1.B {

    /* renamed from: k, reason: collision with root package name */
    public final Qq f15446k;

    /* JADX WARN: Type inference failed for: r6v4, types: [com.google.android.gms.internal.ads.g6, java.lang.Object] */
    public BinderC1449xo(Context context, C1308uf c1308uf, Hq hq, Kj kj, InterfaceC0050x interfaceC0050x) {
        Qq qq = new Qq(kj, (C0875kl) c1308uf.f14860x.e());
        ((Ao) qq.f9901m).f7224k.set(interfaceC0050x);
        ?? obj = new Object();
        obj.f12239l = c1308uf;
        obj.f12242o = context;
        obj.f12240m = qq;
        obj.f12238k = hq;
        obj.f12241n = c1308uf.A();
        hq.f8660r = (Ao) qq.f9901m;
        this.f15446k = new Qq(23, (Object) obj, hq.f8647c);
    }

    @Override // B1.C
    public final synchronized void V1(B1.V0 v02, int i6) {
        this.f15446k.B(v02, i6);
    }

    @Override // B1.C
    public final synchronized String a() {
        return this.f15446k.n();
    }

    @Override // B1.C
    public final synchronized String c() {
        return this.f15446k.x();
    }

    @Override // B1.C
    public final synchronized boolean d() {
        return this.f15446k.E();
    }

    @Override // B1.C
    public final void u3(B1.V0 v02) {
        this.f15446k.B(v02, 1);
    }
}
