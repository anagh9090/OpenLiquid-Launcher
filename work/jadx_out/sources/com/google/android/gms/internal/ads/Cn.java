package com.google.android.gms.internal.ads;

import d2.InterfaceC1722a;
import java.util.concurrent.Executor;
import q3.C2030b;

/* loaded from: classes.dex */
public final class Cn extends AbstractBinderC1393wc implements Th {

    /* renamed from: k, reason: collision with root package name */
    public BinderC0616eo f7551k;

    /* renamed from: l, reason: collision with root package name */
    public com.bumptech.glide.manager.w f7552l;

    /* renamed from: m, reason: collision with root package name */
    public C2030b f7553m;

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void A1(InterfaceC1722a interfaceC1722a) {
        BinderC0616eo binderC0616eo = this.f7551k;
        if (binderC0616eo != null) {
            binderC0616eo.f12052m.g1(new Rh(4));
        }
    }

    @Override // com.google.android.gms.internal.ads.Th
    public final synchronized void A2(com.bumptech.glide.manager.w wVar) {
        this.f7552l = wVar;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void N0(InterfaceC1722a interfaceC1722a) {
        BinderC0616eo binderC0616eo = this.f7551k;
        if (binderC0616eo != null) {
            binderC0616eo.f12053n.r();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void X(InterfaceC1722a interfaceC1722a, int i6) {
        com.bumptech.glide.manager.w wVar = this.f7552l;
        if (wVar != null) {
            wVar.g(i6);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void Y2(InterfaceC1722a interfaceC1722a) {
        C2030b c2030b = this.f7553m;
        if (c2030b != null) {
            Executor executor = ((Zn) c2030b.f23490n).f11230c;
            C0747hn c0747hn = (C0747hn) c2030b.f23489m;
            executor.execute(new F1.c(c2030b, (Eq) c2030b.f23487k, (C1539zq) c2030b.f23488l, c0747hn, 7));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void f2() {
        BinderC0616eo binderC0616eo = this.f7551k;
        if (binderC0616eo != null) {
            binderC0616eo.f12052m.b();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void j1(InterfaceC1722a interfaceC1722a) {
        BinderC0616eo binderC0616eo = this.f7551k;
        if (binderC0616eo != null) {
            binderC0616eo.j1(interfaceC1722a);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void r0(InterfaceC1722a interfaceC1722a, C1481yc c1481yc) {
        BinderC0616eo binderC0616eo = this.f7551k;
        if (binderC0616eo != null) {
            binderC0616eo.f12053n.G0(c1481yc);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void r2(InterfaceC1722a interfaceC1722a) {
        com.bumptech.glide.manager.w wVar = this.f7552l;
        if (wVar != null) {
            wVar.o();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void s1(InterfaceC1722a interfaceC1722a) {
        BinderC0616eo binderC0616eo = this.f7551k;
        if (binderC0616eo != null) {
            binderC0616eo.f12050k.f0();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void x1() {
        C2030b c2030b = this.f7553m;
        if (c2030b != null) {
            E1.k.h("Fail to initialize adapter ".concat(String.valueOf(((C0747hn) c2030b.f23489m).f12392a)));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1437xc
    public final synchronized void zze(InterfaceC1722a interfaceC1722a) {
        BinderC0616eo binderC0616eo = this.f7551k;
        if (binderC0616eo != null) {
            binderC0616eo.f12051l.y();
        }
    }
}
