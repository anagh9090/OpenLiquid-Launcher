package com.google.android.gms.internal.ads;

import B1.InterfaceC0050x;
import android.content.Context;
import java.util.ArrayList;
import r.C2044j;
import x1.C2231a;

/* renamed from: com.google.android.gms.internal.ads.wo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1405wo extends B1.E {

    /* renamed from: k, reason: collision with root package name */
    public final Context f15206k;

    /* renamed from: l, reason: collision with root package name */
    public final C1308uf f15207l;

    /* renamed from: m, reason: collision with root package name */
    public final Hq f15208m;

    /* renamed from: n, reason: collision with root package name */
    public final C0805j2 f15209n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC0050x f15210o;

    public BinderC1405wo(C1308uf c1308uf, Context context, String str) {
        Hq hq = new Hq();
        this.f15208m = hq;
        this.f15209n = new C0805j2();
        this.f15207l = c1308uf;
        hq.f8647c = str;
        this.f15206k = context;
    }

    @Override // B1.F
    public final void E2(C2231a c2231a) {
        Hq hq = this.f15208m;
        hq.f8652j = c2231a;
        if (c2231a != null) {
            hq.e = c2231a.f25018k;
        }
    }

    @Override // B1.F
    public final void H2(T8 t8) {
        this.f15209n.f12584m = t8;
    }

    @Override // B1.F
    public final void J1(P9 p9) {
        this.f15209n.f12586o = p9;
    }

    @Override // B1.F
    public final void J2(B1.S s4) {
        this.f15208m.f8663u = s4;
    }

    @Override // B1.F
    public final void S2(InterfaceC0050x interfaceC0050x) {
        this.f15210o = interfaceC0050x;
    }

    @Override // B1.F
    public final void T0(L8 l8) {
        this.f15209n.f12582k = l8;
    }

    @Override // B1.F
    public final B1.C a() {
        C0805j2 c0805j2 = this.f15209n;
        c0805j2.getClass();
        Kj kj = new Kj(c0805j2);
        ArrayList arrayList = new ArrayList();
        if (kj.f9088c != null) {
            arrayList.add(Integer.toString(6));
        }
        if (kj.f9086a != null) {
            arrayList.add(Integer.toString(1));
        }
        if (kj.f9087b != null) {
            arrayList.add(Integer.toString(2));
        }
        C2044j c2044j = kj.f9090f;
        if (!c2044j.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (kj.e != null) {
            arrayList.add(Integer.toString(7));
        }
        Hq hq = this.f15208m;
        hq.f8649f = arrayList;
        ArrayList arrayList2 = new ArrayList(c2044j.f23575m);
        for (int i6 = 0; i6 < c2044j.f23575m; i6++) {
            arrayList2.add((String) c2044j.f(i6));
        }
        hq.g = arrayList2;
        if (hq.f8646b == null) {
            hq.f8646b = B1.Y0.c();
        }
        InterfaceC0050x interfaceC0050x = this.f15210o;
        return new BinderC1449xo(this.f15206k, this.f15207l, this.f15208m, kj, interfaceC0050x);
    }

    @Override // B1.F
    public final void g3(String str, P8 p8, N8 n8) {
        C0805j2 c0805j2 = this.f15209n;
        ((C2044j) c0805j2.f12587p).put(str, p8);
        if (n8 != null) {
            ((C2044j) c0805j2.f12588q).put(str, n8);
        }
    }

    @Override // B1.F
    public final void h3(C1119q8 c1119q8) {
        this.f15208m.f8650h = c1119q8;
    }

    @Override // B1.F
    public final void i1(R8 r8, B1.Y0 y02) {
        this.f15209n.f12585n = r8;
        this.f15208m.f8646b = y02;
    }

    @Override // B1.F
    public final void j2(x1.d dVar) {
        Hq hq = this.f15208m;
        hq.f8653k = dVar;
        if (dVar != null) {
            hq.e = dVar.f25025k;
            hq.f8654l = dVar.f25026l;
        }
    }

    @Override // B1.F
    public final void w0(K8 k8) {
        this.f15209n.f12583l = k8;
    }

    @Override // B1.F
    public final void z3(L9 l9) {
        Hq hq = this.f15208m;
        hq.f8656n = l9;
        hq.f8648d = new B1.S0(false, true, false);
    }
}
