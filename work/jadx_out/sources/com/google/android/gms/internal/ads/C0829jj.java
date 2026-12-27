package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import r.C2044j;

/* renamed from: com.google.android.gms.internal.ads.jj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0829jj implements Vh, D1.j, Oh {

    /* renamed from: k, reason: collision with root package name */
    public final Context f12694k;

    /* renamed from: l, reason: collision with root package name */
    public final C0354Qe f12695l;

    /* renamed from: m, reason: collision with root package name */
    public final C1539zq f12696m;

    /* renamed from: n, reason: collision with root package name */
    public final E1.a f12697n;

    /* renamed from: o, reason: collision with root package name */
    public final EnumC1117q6 f12698o;

    /* renamed from: p, reason: collision with root package name */
    public final C0485bn f12699p;

    /* renamed from: q, reason: collision with root package name */
    public C0528cn f12700q;

    public C0829jj(Context context, C0354Qe c0354Qe, C1539zq c1539zq, E1.a aVar, EnumC1117q6 enumC1117q6, C0485bn c0485bn) {
        this.f12694k = context;
        this.f12695l = c0354Qe;
        this.f12696m = c1539zq;
        this.f12697n = aVar;
        this.f12698o = enumC1117q6;
        this.f12699p = c0485bn;
    }

    @Override // D1.j
    public final void O() {
    }

    @Override // D1.j
    public final void U2(int i6) {
        this.f12700q = null;
    }

    public final boolean a() {
        C0431ad c0431ad;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14426C4)).booleanValue()) {
            C0485bn c0485bn = this.f12699p;
            synchronized (c0485bn) {
                c0431ad = c0485bn.e;
            }
            if (c0431ad != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Map, r.j] */
    @Override // com.google.android.gms.internal.ads.Vh
    public final void a0() {
        C0354Qe c0354Qe;
        String str;
        int i6;
        int i7;
        int i8;
        C1161r7 c1161r7 = AbstractC1293u7.f14465J4;
        B1.r rVar = B1.r.f441d;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            EnumC1117q6 enumC1117q6 = EnumC1117q6.REWARD_BASED_VIDEO_AD;
            EnumC1117q6 enumC1117q62 = this.f12698o;
            if (enumC1117q62 != enumC1117q6 && enumC1117q62 != EnumC1117q6.INTERSTITIAL && enumC1117q62 != EnumC1117q6.APP_OPEN) {
                return;
            }
        }
        C1539zq c1539zq = this.f12696m;
        if (c1539zq.f15936T && (c0354Qe = this.f12695l) != 0) {
            A1.r rVar2 = A1.r.f67A;
            Si si = rVar2.f87v;
            Context context = this.f12694k;
            si.getClass();
            if (Si.i(context)) {
                if (a()) {
                    this.f12699p.b();
                    return;
                }
                E1.a aVar = this.f12697n;
                String str2 = aVar.f1051l + "." + aVar.f1052m;
                Cl cl = c1539zq.f15938V;
                if (cl.u() - 1 != 1) {
                    str = "javascript";
                } else {
                    str = null;
                }
                String str3 = str;
                if (cl.u() == 1) {
                    i7 = 2;
                    i8 = 3;
                } else {
                    if (c1539zq.f15941Y == 2) {
                        i6 = 4;
                    } else {
                        i6 = 1;
                    }
                    i7 = i6;
                    i8 = 1;
                }
                Si si2 = rVar2.f87v;
                si2.getClass();
                C0528cn c6 = Si.c(i7, i8, c0354Qe.f9850k, str2, str3, c1539zq.f15963l0);
                this.f12700q = c6;
                if (c6 != null) {
                    boolean booleanValue = ((Boolean) rVar.f444c.a(AbstractC1293u7.f14421B4)).booleanValue();
                    Pr pr = c6.f11653a;
                    if (booleanValue) {
                        si2.getClass();
                        Si.g(pr, c0354Qe.f9850k);
                        ArrayList M02 = c0354Qe.M0();
                        int size = M02.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = M02.get(i9);
                            i9++;
                            A1.r.f67A.f87v.getClass();
                            Si.o(new Wm(pr, (View) obj, 0));
                        }
                    } else {
                        si2.getClass();
                        Si.g(pr, c0354Qe);
                    }
                    c0354Qe.J0(this.f12700q);
                    A1.r.f67A.f87v.getClass();
                    Si.h(pr);
                    c0354Qe.a("onSdkLoaded", new C2044j(0));
                }
            }
        }
    }

    @Override // D1.j
    public final void d3() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Map, r.j] */
    @Override // D1.j
    public final void f0() {
        C0354Qe c0354Qe;
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.G4)).booleanValue() && (c0354Qe = this.f12695l) != 0) {
            if (this.f12700q != null || a()) {
                if (this.f12700q != null) {
                    c0354Qe.a("onSdkImpression", new C2044j(0));
                } else {
                    this.f12699p.a();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Map, r.j] */
    @Override // com.google.android.gms.internal.ads.Oh
    public final void s() {
        C0354Qe c0354Qe;
        if (a()) {
            this.f12699p.a();
        } else if (this.f12700q != null && (c0354Qe = this.f12695l) != 0) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.G4)).booleanValue()) {
                c0354Qe.a("onSdkImpression", new C2044j(0));
            }
        }
    }

    @Override // D1.j
    public final void v2() {
    }

    @Override // D1.j
    public final void w3() {
    }
}
