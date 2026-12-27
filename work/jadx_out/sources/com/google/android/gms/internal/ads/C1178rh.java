package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.rh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1178rh implements InterfaceC0828ji, Xi {

    /* renamed from: k, reason: collision with root package name */
    public final Context f13971k;

    /* renamed from: l, reason: collision with root package name */
    public final Iq f13972l;

    /* renamed from: m, reason: collision with root package name */
    public final E1.a f13973m;

    /* renamed from: n, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f13974n;

    /* renamed from: o, reason: collision with root package name */
    public final El f13975o;

    /* renamed from: p, reason: collision with root package name */
    public final RunnableC1540zr f13976p;

    public C1178rh(Context context, Iq iq, E1.a aVar, com.google.android.gms.ads.internal.util.H h6, El el, RunnableC1540zr runnableC1540zr) {
        this.f13971k = context;
        this.f13972l = iq;
        this.f13973m = aVar;
        this.f13974n = h6;
        this.f13975o = el;
        this.f13976p = runnableC1540zr;
    }

    @Override // com.google.android.gms.internal.ads.Xi
    public final void a(String str) {
    }

    @Override // com.google.android.gms.internal.ads.Xi
    public final void b(K1.n nVar) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14431D3)).booleanValue()) {
            c();
        }
    }

    public final void c() {
        String str;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14425C3)).booleanValue()) {
            Iq iq = this.f13972l;
            C1218sd y5 = this.f13974n.y();
            A1.e eVar = A1.r.f67A.f76k;
            if (y5 != null) {
                eVar.getClass();
                str = y5.f14099d;
            } else {
                str = null;
            }
            eVar.u(this.f13971k, this.f13973m, false, y5, str, iq.f8778f, null, this.f13976p, null, null);
        }
        this.f13975o.b();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k(Eq eq) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
        c();
    }
}
