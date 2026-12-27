package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import r.C2044j;

/* loaded from: classes.dex */
public final class Mg implements Vh, Oh {

    /* renamed from: k, reason: collision with root package name */
    public final Context f9339k;

    /* renamed from: l, reason: collision with root package name */
    public final C0354Qe f9340l;

    /* renamed from: m, reason: collision with root package name */
    public final C1539zq f9341m;

    /* renamed from: n, reason: collision with root package name */
    public final E1.a f9342n;

    /* renamed from: o, reason: collision with root package name */
    public C0528cn f9343o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9344p;

    /* renamed from: q, reason: collision with root package name */
    public final C0485bn f9345q;

    public Mg(Context context, C0354Qe c0354Qe, C1539zq c1539zq, E1.a aVar, C0485bn c0485bn) {
        this.f9339k = context;
        this.f9340l = c0354Qe;
        this.f9341m = c1539zq;
        this.f9342n = aVar;
        this.f9345q = c0485bn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.Map, r.j] */
    public final synchronized void a() {
        String str;
        int i6;
        int i7;
        try {
            if (this.f9341m.f15936T && this.f9340l != null) {
                Context context = this.f9339k;
                A1.r rVar = A1.r.f67A;
                rVar.f87v.getClass();
                if (Si.i(context)) {
                    E1.a aVar = this.f9342n;
                    String str2 = aVar.f1051l + "." + aVar.f1052m;
                    Cl cl = this.f9341m.f15938V;
                    if (cl.u() - 1 != 1) {
                        str = "javascript";
                    } else {
                        str = null;
                    }
                    String str3 = str;
                    if (cl.u() == 1) {
                        i6 = 2;
                        i7 = 3;
                    } else {
                        if (this.f9341m.e == 1) {
                            i6 = 3;
                        } else {
                            i6 = 1;
                        }
                        i7 = 1;
                    }
                    C0354Qe c0354Qe = this.f9340l;
                    C1539zq c1539zq = this.f9341m;
                    Si si = rVar.f87v;
                    ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
                    String str4 = c1539zq.f15963l0;
                    si.getClass();
                    C0528cn c6 = Si.c(i6, i7, viewTreeObserverOnGlobalLayoutListenerC0366Se, str2, str3, str4);
                    this.f9343o = c6;
                    C0354Qe c0354Qe2 = this.f9340l;
                    if (c6 != null) {
                        Pr pr = c6.f11653a;
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14421B4)).booleanValue()) {
                            C0354Qe c0354Qe3 = this.f9340l;
                            Si si2 = rVar.f87v;
                            ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se2 = c0354Qe3.f9850k;
                            si2.getClass();
                            Si.g(pr, viewTreeObserverOnGlobalLayoutListenerC0366Se2);
                            ArrayList M02 = this.f9340l.M0();
                            int size = M02.size();
                            int i8 = 0;
                            while (i8 < size) {
                                Object obj = M02.get(i8);
                                i8++;
                                A1.r.f67A.f87v.getClass();
                                Si.o(new Wm(pr, (View) obj, 0));
                            }
                        } else {
                            rVar.f87v.getClass();
                            Si.g(pr, c0354Qe2);
                        }
                        this.f9340l.J0(this.f9343o);
                        A1.r.f67A.f87v.getClass();
                        Si.h(pr);
                        this.f9344p = true;
                        this.f9340l.a("onSdkLoaded", new C2044j(0));
                    }
                }
            }
        } finally {
        }
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final synchronized void a0() {
        if (b()) {
            this.f9345q.b();
        } else {
            if (this.f9344p) {
                return;
            }
            a();
        }
    }

    public final boolean b() {
        C0431ad c0431ad;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14426C4)).booleanValue()) {
            C0485bn c0485bn = this.f9345q;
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
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map, r.j] */
    @Override // com.google.android.gms.internal.ads.Oh
    public final synchronized void s() {
        C0354Qe c0354Qe;
        if (b()) {
            this.f9345q.a();
            return;
        }
        if (!this.f9344p) {
            a();
        }
        if (this.f9341m.f15936T && this.f9343o != null && (c0354Qe = this.f9340l) != 0) {
            c0354Qe.a("onSdkImpression", new C2044j(0));
        }
    }
}
