package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import d2.InterfaceC1722a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import k0.AbstractC1854a;
import org.json.JSONObject;
import r.C2044j;

/* loaded from: classes.dex */
public final class Cj extends Sg {

    /* renamed from: A, reason: collision with root package name */
    public final E1.a f7516A;

    /* renamed from: B, reason: collision with root package name */
    public final Context f7517B;

    /* renamed from: C, reason: collision with root package name */
    public final Ej f7518C;

    /* renamed from: D, reason: collision with root package name */
    public final Bo f7519D;

    /* renamed from: E, reason: collision with root package name */
    public final HashMap f7520E;

    /* renamed from: F, reason: collision with root package name */
    public final ArrayList f7521F;

    /* renamed from: j, reason: collision with root package name */
    public final Executor f7522j;

    /* renamed from: k, reason: collision with root package name */
    public final Gj f7523k;

    /* renamed from: l, reason: collision with root package name */
    public final Jj f7524l;

    /* renamed from: m, reason: collision with root package name */
    public final Oj f7525m;

    /* renamed from: n, reason: collision with root package name */
    public final Ij f7526n;

    /* renamed from: o, reason: collision with root package name */
    public final Kj f7527o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC1342vC f7528p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1342vC f7529q;

    /* renamed from: r, reason: collision with root package name */
    public final InterfaceC1342vC f7530r;

    /* renamed from: s, reason: collision with root package name */
    public final InterfaceC1342vC f7531s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1342vC f7532t;

    /* renamed from: u, reason: collision with root package name */
    public AbstractBinderC1423x5 f7533u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f7534v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f7535w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f7536x;

    /* renamed from: y, reason: collision with root package name */
    public final C0475bd f7537y;

    /* renamed from: z, reason: collision with root package name */
    public final L4 f7538z;

    static {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Object[] objArr = {"3010", "3008", "1005", "1009", "2011", "2007"};
        Ct.A(6, objArr);
        AbstractC1191ru.l(6, objArr);
    }

    public Cj(Q0.j jVar, Executor executor, Gj gj, Jj jj, Oj oj, Ij ij, Kj kj, InterfaceC1342vC interfaceC1342vC, InterfaceC1342vC interfaceC1342vC2, InterfaceC1342vC interfaceC1342vC3, InterfaceC1342vC interfaceC1342vC4, InterfaceC1342vC interfaceC1342vC5, C0475bd c0475bd, L4 l42, E1.a aVar, Context context, Ej ej, Bo bo) {
        super(jVar);
        this.f7522j = executor;
        this.f7523k = gj;
        this.f7524l = jj;
        this.f7525m = oj;
        this.f7526n = ij;
        this.f7527o = kj;
        this.f7528p = interfaceC1342vC;
        this.f7529q = interfaceC1342vC2;
        this.f7530r = interfaceC1342vC3;
        this.f7531s = interfaceC1342vC4;
        this.f7532t = interfaceC1342vC5;
        this.f7537y = c0475bd;
        this.f7538z = l42;
        this.f7516A = aVar;
        this.f7517B = context;
        this.f7518C = ej;
        this.f7519D = bo;
        this.f7520E = new HashMap();
        this.f7521F = new ArrayList();
    }

    public static boolean n(View view) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.G9)).booleanValue()) {
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            long I5 = com.google.android.gms.ads.internal.util.J.I(view);
            if (view.isShown() && view.getGlobalVisibleRect(new Rect(), null)) {
                if (I5 >= ((Integer) r1.f444c.a(AbstractC1293u7.H9)).intValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (view.isShown() && view.getGlobalVisibleRect(new Rect(), null)) {
            return true;
        }
        return false;
    }

    public final synchronized JSONObject A(View view, Map map, Map map2) {
        return this.f7524l.q(view, map, map2, p());
    }

    public final synchronized void B() {
        this.f7524l.g();
    }

    @Override // com.google.android.gms.internal.ads.Sg
    public final void a() {
        RunnableC1532zj runnableC1532zj = new RunnableC1532zj(this, 0);
        Executor executor = this.f7522j;
        executor.execute(runnableC1532zj);
        if (this.f7523k.D() != 7) {
            Jj jj = this.f7524l;
            Objects.requireNonNull(jj);
            executor.execute(new G4(25, jj));
        }
        super.a();
    }

    public final synchronized void b(View view, Map map, Map map2, boolean z5) {
        try {
            if (!this.f7535w) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14412A1)).booleanValue() && this.f10204b.f15961k0) {
                    Iterator it = this.f7520E.keySet().iterator();
                    while (it.hasNext()) {
                        if (!((Boolean) this.f7520E.get((String) it.next())).booleanValue()) {
                            break;
                        }
                    }
                }
                if (!z5) {
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14700y3)).booleanValue() && map != null) {
                        Iterator it2 = map.entrySet().iterator();
                        while (it2.hasNext()) {
                            View view2 = (View) ((WeakReference) ((Map.Entry) it2.next()).getValue()).get();
                            if (view2 != null && n(view2)) {
                                t(view, map, map2);
                                return;
                            }
                        }
                    }
                } else {
                    t(view, map, map2);
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.Map, r.j] */
    public final synchronized void c(View view, View view2, Map map, Map map2, boolean z5) {
        Uj uj;
        Oj oj = this.f7525m;
        ?? r12 = this.f7533u;
        if (r12 != 0 && (uj = oj.e) != null && r12.g() != null && oj.f9627c.f()) {
            try {
                r12.g().addView(uj.a());
            } catch (C0336Ne unused) {
                com.google.android.gms.ads.internal.util.E.l();
            }
        }
        this.f7524l.r(view, view2, map, map2, z5, p());
        if (this.f7536x) {
            Gj gj = this.f7523k;
            if (gj.R() != null) {
                gj.R().a("onSdkAdUserInteractionClick", new C2044j(0));
            }
        }
    }

    public final synchronized void d(final int i6, final View view) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ba)).booleanValue()) {
            return;
        }
        AbstractBinderC1423x5 abstractBinderC1423x5 = this.f7533u;
        if (abstractBinderC1423x5 == null) {
            E1.k.d("Ad should be associated with an ad view before calling performClickForCustomGesture()");
        } else {
            final boolean z5 = abstractBinderC1423x5 instanceof Mj;
            this.f7522j.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.Aj
                /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
                /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
                /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
                @Override // java.lang.Runnable
                public final void run() {
                    Cj cj = Cj.this;
                    View c6 = cj.f7533u.c();
                    Map l2 = cj.f7533u.l();
                    Map o5 = cj.f7533u.o();
                    ImageView.ScaleType p5 = cj.p();
                    cj.f7524l.f(view, c6, l2, o5, z5, p5, i6);
                }
            });
        }
    }

    public final synchronized void e(String str) {
        this.f7524l.M(str);
    }

    public final synchronized void f(Bundle bundle) {
        this.f7524l.t(bundle);
    }

    public final void g(View view) {
        C0264Cd c0264Cd;
        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14454H4)).booleanValue();
        Gj gj = this.f7523k;
        if (booleanValue) {
            synchronized (gj) {
                c0264Cd = gj.f8449n;
            }
            if (c0264Cd == null) {
                return;
            }
            C0339Ob c0339Ob = new C0339Ob(this, view, 16, false);
            c0264Cd.a(new Rv(0, c0264Cd, c0339Ob), this.f7522j);
            return;
        }
        u(view, gj.T());
    }

    public final synchronized void h(View view, MotionEvent motionEvent, View view2) {
        this.f7524l.c(view2, motionEvent);
    }

    public final synchronized void i(Bundle bundle) {
        this.f7524l.a(bundle);
    }

    public final synchronized void j(View view) {
        this.f7524l.k(view);
    }

    public final synchronized void k(Yj yj) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14698y1)).booleanValue()) {
            com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC1488yj(this, yj, 0));
        } else {
            v(yj);
        }
    }

    public final synchronized void l(Yj yj) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14698y1)).booleanValue()) {
            com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC1488yj(this, yj, 1));
        } else {
            w(yj);
        }
    }

    public final synchronized boolean m() {
        return this.f7524l.I();
    }

    public final synchronized boolean o(Bundle bundle) {
        if (this.f7535w) {
            return true;
        }
        boolean i6 = this.f7524l.i(bundle);
        this.f7535w = i6;
        return i6;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    public final synchronized ImageView.ScaleType p() {
        ?? r02 = this.f7533u;
        if (r02 == 0) {
            E1.k.d("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        InterfaceC1722a i6 = r02.i();
        if (i6 != null) {
            return (ImageView.ScaleType) d2.b.U2(i6);
        }
        return Oj.f9624k;
    }

    public final synchronized int q() {
        return this.f7524l.b();
    }

    public final void r() {
        W2.a aVar;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14454H4)).booleanValue()) {
            Gj gj = this.f7523k;
            synchronized (gj) {
                aVar = gj.f8448m;
            }
            if (aVar == null) {
                return;
            }
            Yi yi = new Yi(1, this);
            aVar.a(new Rv(0, aVar, yi), this.f7522j);
            return;
        }
        y("Google", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    public final synchronized void t(View view, Map map, Map map2) {
        this.f7525m.a(this.f7533u);
        this.f7524l.h(view, map, map2, p());
        this.f7535w = true;
    }

    public final void u(View view, C0528cn c0528cn) {
        InterfaceC0306Ie Q5 = this.f7523k.Q();
        if (this.f7526n.c() && c0528cn != null && Q5 != null && view != null) {
            Si si = A1.r.f67A.f87v;
            Pr pr = c0528cn.f11653a;
            si.getClass();
            Si.g(pr, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    public final synchronized void v(Yj yj) {
        Iterator<String> keys;
        View view;
        J4 j42;
        try {
            if (!this.f7534v) {
                this.f7533u = (AbstractBinderC1423x5) yj;
                Oj oj = this.f7525m;
                oj.g.execute(new Rv(oj, yj));
                this.f7524l.m(yj.c(), yj.o(), yj.m(), yj, yj);
                C1161r7 c1161r7 = AbstractC1293u7.f14655q2;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && (j42 = this.f7538z.f9146b) != null) {
                    j42.b(yj.c());
                }
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14412A1)).booleanValue()) {
                    C1539zq c1539zq = this.f10204b;
                    if (c1539zq.f15961k0 && (keys = c1539zq.f15959j0.keys()) != null) {
                        while (keys.hasNext()) {
                            String next = keys.next();
                            WeakReference weakReference = (WeakReference) this.f7533u.l().get(next);
                            this.f7520E.put(next, Boolean.FALSE);
                            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                F5 f52 = new F5(this.f7517B, view);
                                this.f7521F.add(f52);
                                f52.f8147v.add(new Bj(this, next));
                                f52.c(3);
                            }
                        }
                    }
                }
                if (yj.d() != null) {
                    F5 d6 = yj.d();
                    d6.f8147v.add(this.f7537y);
                    d6.c(3);
                }
            }
        } finally {
        }
    }

    public final void w(Yj yj) {
        View c6 = yj.c();
        yj.l();
        this.f7524l.n(c6);
        if (yj.g() != null) {
            yj.g().setClickable(false);
            yj.g().removeAllViews();
        }
        if (yj.d() != null) {
            F5 d6 = yj.d();
            d6.f8147v.remove(this.f7537y);
        }
        this.f7533u = null;
    }

    public final synchronized void x() {
        this.f7534v = true;
        this.f7522j.execute(new RunnableC1532zj(this, 1));
        Qh qh = this.f10205c;
        qh.getClass();
        qh.g1(new C0533cs(null, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.google.android.gms.internal.ads.Zm] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, r.j] */
    public final C0528cn y(final String str, boolean z5) {
        boolean z6;
        boolean z7;
        final String str2;
        InterfaceC0306Ie interfaceC0306Ie;
        final int i6;
        final int i7;
        C0528cn c0528cn;
        Object obj;
        String str3;
        if (!this.f7526n.c() || TextUtils.isEmpty(str)) {
            return null;
        }
        Gj gj = this.f7523k;
        InterfaceC0306Ie Q5 = gj.Q();
        InterfaceC0306Ie R5 = gj.R();
        if (Q5 == null && R5 == null) {
            E1.k.h("Omid display and video webview are null. Skipping initialization.");
            return null;
        }
        if (Q5 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (R5 != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        C1161r7 c1161r7 = AbstractC1293u7.F4;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            this.f7526n.a();
            int u4 = this.f7526n.a().u();
            int i8 = u4 - 1;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (u4 != 1) {
                        if (u4 != 2) {
                            str3 = "UNKNOWN";
                        } else {
                            str3 = "DISPLAY";
                        }
                    } else {
                        str3 = "VIDEO";
                    }
                    E1.k.h("Unknown omid media type: " + str3 + ". Not initializing Omid.");
                    return null;
                }
                if (Q5 != null) {
                    z6 = true;
                    z7 = false;
                } else {
                    E1.k.h("Omid media type was display but there was no display webview.");
                    return null;
                }
            } else if (R5 != null) {
                z6 = false;
                z7 = true;
            } else {
                E1.k.h("Omid media type was video but there was no video webview.");
                return null;
            }
        }
        if (z6) {
            str2 = null;
            interfaceC0306Ie = Q5;
        } else {
            str2 = "javascript";
            interfaceC0306Ie = R5;
        }
        interfaceC0306Ie.m0();
        Context context = this.f7517B;
        A1.r rVar2 = A1.r.f67A;
        rVar2.f87v.getClass();
        if (!Si.i(context)) {
            E1.k.h("Failed to initialize omid in InternalNativeAd");
            return null;
        }
        E1.a aVar = this.f7516A;
        final String str4 = aVar.f1051l + "." + aVar.f1052m;
        if (z7) {
            i6 = 3;
            i7 = 2;
        } else if (this.f7523k.D() == 3) {
            i6 = 2;
            i7 = 4;
        } else {
            i6 = 2;
            i7 = 3;
        }
        Si si = rVar2.f87v;
        final WebView m02 = interfaceC0306Ie.m0();
        final String str5 = this.f10204b.f15963l0;
        si.getClass();
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14707z4)).booleanValue() && AbstractC0821jb.f12649O.f11932l) {
            try {
                obj = new Object() { // from class: com.google.android.gms.internal.ads.Zm
                    public final Object a() {
                        Ei a6 = Ei.a(str, str4);
                        Tr n2 = Si.n("javascript");
                        String str6 = str2;
                        Tr n5 = Si.n(str6);
                        int i9 = i6;
                        Qr j6 = Si.j(AbstractC1854a.f(i9));
                        Tr tr = Tr.f10349n;
                        if (n2 == tr) {
                            E1.k.h("Omid js session error; Unable to parse impression owner: javascript");
                            return null;
                        }
                        if (j6 == null) {
                            E1.k.h("Omid js session error; Unable to parse creative type: ".concat(AbstractC1854a.w(i9)));
                            return null;
                        }
                        if (j6 == Qr.f9906o && n5 == tr) {
                            E1.k.h("Omid js session error; Video events owner unknown for video creative: ".concat(String.valueOf(str6)));
                            return null;
                        }
                        C0805j2 c0805j2 = new C0805j2(a6, m02, str5, "", Or.f9660m);
                        Ns a7 = Ns.a(j6, Si.m(AbstractC1854a.g(i7)), n2, n5, true);
                        if (AbstractC0821jb.f12649O.f11932l) {
                            return new C0528cn(new Pr(a7, c0805j2, UUID.randomUUID().toString()), c0805j2);
                        }
                        throw new IllegalStateException("Method called before OM SDK activation");
                    }
                }.a();
            } catch (RuntimeException e) {
                A1.r.f67A.g.h("omid exception", e);
                obj = null;
            }
            c0528cn = (C0528cn) obj;
        } else {
            c0528cn = null;
        }
        if (c0528cn == null) {
            E1.k.h("Failed to create omid session in InternalNativeAd");
            return null;
        }
        Gj gj2 = this.f7523k;
        synchronized (gj2) {
            gj2.f8447l = c0528cn;
        }
        interfaceC0306Ie.J0(c0528cn);
        if (z7) {
            Pr pr = c0528cn.f11653a;
            View L5 = R5.L();
            rVar2.f87v.getClass();
            Si.g(pr, L5);
            this.f7536x = true;
        }
        if (z5) {
            Si si2 = rVar2.f87v;
            Pr pr2 = c0528cn.f11653a;
            si2.getClass();
            Si.h(pr2);
            interfaceC0306Ie.a("onSdkLoaded", new C2044j(0));
        }
        return c0528cn;
    }

    public final synchronized JSONObject z(View view, Map map, Map map2) {
        return this.f7524l.e(view, map, map2, p());
    }
}
