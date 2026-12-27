package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0043t0;
import B1.InterfaceC0045u0;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import d2.InterfaceC1722a;
import java.util.Collections;
import java.util.List;
import r.C2044j;

/* loaded from: classes.dex */
public final class Gj {

    /* renamed from: a, reason: collision with root package name */
    public int f8438a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractBinderC0043t0 f8439b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1250t8 f8440c;

    /* renamed from: d, reason: collision with root package name */
    public View f8441d;
    public List e;
    public B1.F0 g;

    /* renamed from: h, reason: collision with root package name */
    public Bundle f8443h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC0306Ie f8444i;

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC0306Ie f8445j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC0306Ie f8446k;

    /* renamed from: l, reason: collision with root package name */
    public C0528cn f8447l;

    /* renamed from: m, reason: collision with root package name */
    public W2.a f8448m;

    /* renamed from: n, reason: collision with root package name */
    public C0264Cd f8449n;

    /* renamed from: o, reason: collision with root package name */
    public View f8450o;

    /* renamed from: p, reason: collision with root package name */
    public View f8451p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC1722a f8452q;

    /* renamed from: r, reason: collision with root package name */
    public double f8453r;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC1470y8 f8454s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1470y8 f8455t;

    /* renamed from: u, reason: collision with root package name */
    public String f8456u;

    /* renamed from: x, reason: collision with root package name */
    public float f8459x;

    /* renamed from: y, reason: collision with root package name */
    public String f8460y;

    /* renamed from: v, reason: collision with root package name */
    public final C2044j f8457v = new C2044j(0);

    /* renamed from: w, reason: collision with root package name */
    public final C2044j f8458w = new C2044j(0);

    /* renamed from: f, reason: collision with root package name */
    public List f8442f = Collections.EMPTY_LIST;

    public static Gj A(Fj fj, InterfaceC1250t8 interfaceC1250t8, View view, String str, List list, String str2, Bundle bundle, String str3, View view2, InterfaceC1722a interfaceC1722a, String str4, String str5, double d6, InterfaceC1470y8 interfaceC1470y8, String str6, float f6) {
        Gj gj = new Gj();
        gj.f8438a = 6;
        gj.f8439b = fj;
        gj.f8440c = interfaceC1250t8;
        gj.f8441d = view;
        gj.u("headline", str);
        gj.e = list;
        gj.u("body", str2);
        gj.f8443h = bundle;
        gj.u("call_to_action", str3);
        gj.f8450o = view2;
        gj.f8452q = interfaceC1722a;
        gj.u("store", str4);
        gj.u("price", str5);
        gj.f8453r = d6;
        gj.f8454s = interfaceC1470y8;
        gj.u("advertiser", str6);
        synchronized (gj) {
            gj.f8459x = f6;
        }
        return gj;
    }

    public static Object B(InterfaceC1722a interfaceC1722a) {
        if (interfaceC1722a == null) {
            return null;
        }
        return d2.b.U2(interfaceC1722a);
    }

    public static Gj S(InterfaceC0326Ma interfaceC0326Ma) {
        Fj fj;
        InterfaceC0326Ma interfaceC0326Ma2;
        try {
            InterfaceC0045u0 i6 = interfaceC0326Ma.i();
            if (i6 == null) {
                interfaceC0326Ma2 = interfaceC0326Ma;
                fj = null;
            } else {
                interfaceC0326Ma2 = interfaceC0326Ma;
                fj = new Fj(i6, interfaceC0326Ma2);
            }
            return A(fj, interfaceC0326Ma2.k(), (View) B(interfaceC0326Ma2.o()), interfaceC0326Ma2.F(), interfaceC0326Ma2.x(), interfaceC0326Ma2.u(), interfaceC0326Ma2.d(), interfaceC0326Ma2.s(), (View) B(interfaceC0326Ma2.m()), interfaceC0326Ma2.n(), interfaceC0326Ma2.t(), interfaceC0326Ma2.w(), interfaceC0326Ma2.a(), interfaceC0326Ma2.l(), interfaceC0326Ma2.p(), interfaceC0326Ma2.c());
        } catch (RemoteException unused) {
            E1.k.j(5);
            return null;
        }
    }

    public final synchronized float C() {
        return this.f8459x;
    }

    public final synchronized int D() {
        return this.f8438a;
    }

    public final synchronized Bundle E() {
        try {
            if (this.f8443h == null) {
                this.f8443h = new Bundle();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f8443h;
    }

    public final synchronized View F() {
        return this.f8441d;
    }

    public final synchronized View G() {
        return this.f8450o;
    }

    public final synchronized C2044j H() {
        return this.f8457v;
    }

    public final synchronized C2044j I() {
        return this.f8458w;
    }

    public final synchronized InterfaceC0045u0 J() {
        return this.f8439b;
    }

    public final synchronized B1.F0 K() {
        return this.g;
    }

    public final synchronized InterfaceC1250t8 L() {
        return this.f8440c;
    }

    public final InterfaceC1470y8 M() {
        List list = this.e;
        if (list != null && !list.isEmpty()) {
            Object obj = this.e.get(0);
            if (obj instanceof IBinder) {
                return BinderC1031o8.G3((IBinder) obj);
            }
            return null;
        }
        return null;
    }

    public final synchronized InterfaceC1470y8 N() {
        return this.f8454s;
    }

    public final synchronized C0264Cd O() {
        return this.f8449n;
    }

    public final synchronized InterfaceC0306Ie P() {
        return this.f8445j;
    }

    public final synchronized InterfaceC0306Ie Q() {
        return this.f8446k;
    }

    public final synchronized InterfaceC0306Ie R() {
        return this.f8444i;
    }

    public final synchronized C0528cn T() {
        return this.f8447l;
    }

    public final synchronized InterfaceC1722a U() {
        return this.f8452q;
    }

    public final synchronized W2.a V() {
        return this.f8448m;
    }

    public final synchronized String W() {
        return e("advertiser");
    }

    public final synchronized String X() {
        return e("body");
    }

    public final synchronized String Y() {
        return e("call_to_action");
    }

    public final synchronized String a() {
        return this.f8456u;
    }

    public final synchronized String b() {
        return e("headline");
    }

    public final synchronized String c() {
        return e("price");
    }

    public final synchronized String d() {
        return e("store");
    }

    public final synchronized String e(String str) {
        return (String) this.f8458w.get(str);
    }

    public final synchronized List f() {
        return this.e;
    }

    public final synchronized List g() {
        return this.f8442f;
    }

    public final synchronized void h(InterfaceC1250t8 interfaceC1250t8) {
        this.f8440c = interfaceC1250t8;
    }

    public final synchronized void i(String str) {
        this.f8456u = str;
    }

    public final synchronized void j(B1.F0 f0) {
        this.g = f0;
    }

    public final synchronized void k(InterfaceC1470y8 interfaceC1470y8) {
        this.f8454s = interfaceC1470y8;
    }

    public final synchronized void l(String str, BinderC1031o8 binderC1031o8) {
        if (binderC1031o8 == null) {
            this.f8457v.remove(str);
        } else {
            this.f8457v.put(str, binderC1031o8);
        }
    }

    public final synchronized void m(InterfaceC0306Ie interfaceC0306Ie) {
        this.f8445j = interfaceC0306Ie;
    }

    public final synchronized void n(InterfaceC1470y8 interfaceC1470y8) {
        this.f8455t = interfaceC1470y8;
    }

    public final synchronized void o(AbstractC1191ru abstractC1191ru) {
        this.f8442f = abstractC1191ru;
    }

    public final synchronized void p(InterfaceC0306Ie interfaceC0306Ie) {
        this.f8446k = interfaceC0306Ie;
    }

    public final synchronized void q(W2.a aVar) {
        this.f8448m = aVar;
    }

    public final synchronized void r(String str) {
        this.f8460y = str;
    }

    public final synchronized void s(C0264Cd c0264Cd) {
        this.f8449n = c0264Cd;
    }

    public final synchronized void t(double d6) {
        this.f8453r = d6;
    }

    public final synchronized void u(String str, String str2) {
        if (str2 == null) {
            this.f8458w.remove(str);
        } else {
            this.f8458w.put(str, str2);
        }
    }

    public final synchronized double v() {
        return this.f8453r;
    }

    public final synchronized void w(BinderC0378Ue binderC0378Ue) {
        this.f8439b = binderC0378Ue;
    }

    public final synchronized void x(View view) {
        this.f8450o = view;
    }

    public final synchronized void y(InterfaceC0306Ie interfaceC0306Ie) {
        this.f8444i = interfaceC0306Ie;
    }

    public final synchronized void z(View view) {
        this.f8451p = view;
    }
}
