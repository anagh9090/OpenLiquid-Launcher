package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.uf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1308uf {

    /* renamed from: p0, reason: collision with root package name */
    public static C1308uf f14798p0;

    /* renamed from: A, reason: collision with root package name */
    public final C1430xC f14799A;

    /* renamed from: B, reason: collision with root package name */
    public final C1430xC f14800B;

    /* renamed from: C, reason: collision with root package name */
    public final H5 f14801C;

    /* renamed from: D, reason: collision with root package name */
    public final C1430xC f14802D;

    /* renamed from: E, reason: collision with root package name */
    public final C1430xC f14803E;

    /* renamed from: F, reason: collision with root package name */
    public final C1430xC f14804F;

    /* renamed from: G, reason: collision with root package name */
    public final C1430xC f14805G;

    /* renamed from: H, reason: collision with root package name */
    public final C1430xC f14806H;

    /* renamed from: I, reason: collision with root package name */
    public final C1430xC f14807I;

    /* renamed from: J, reason: collision with root package name */
    public final C1430xC f14808J;

    /* renamed from: K, reason: collision with root package name */
    public final C1430xC f14809K;

    /* renamed from: L, reason: collision with root package name */
    public final C1430xC f14810L;

    /* renamed from: M, reason: collision with root package name */
    public final C1430xC f14811M;

    /* renamed from: N, reason: collision with root package name */
    public final C1001nf f14812N;

    /* renamed from: O, reason: collision with root package name */
    public final C1430xC f14813O;

    /* renamed from: P, reason: collision with root package name */
    public final C0695gf f14814P;

    /* renamed from: Q, reason: collision with root package name */
    public final C1430xC f14815Q;

    /* renamed from: R, reason: collision with root package name */
    public final C1430xC f14816R;

    /* renamed from: S, reason: collision with root package name */
    public final C1430xC f14817S;

    /* renamed from: T, reason: collision with root package name */
    public final C1430xC f14818T;

    /* renamed from: U, reason: collision with root package name */
    public final C1430xC f14819U;

    /* renamed from: V, reason: collision with root package name */
    public final C1430xC f14820V;

    /* renamed from: W, reason: collision with root package name */
    public final C1430xC f14821W;

    /* renamed from: X, reason: collision with root package name */
    public final C1430xC f14822X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1430xC f14823Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C0825jf f14824Z;

    /* renamed from: a, reason: collision with root package name */
    public final C0651ff f14825a;

    /* renamed from: a0, reason: collision with root package name */
    public final C1430xC f14826a0;

    /* renamed from: b, reason: collision with root package name */
    public final C1308uf f14827b = this;

    /* renamed from: b0, reason: collision with root package name */
    public final C1430xC f14828b0;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f14829c;

    /* renamed from: c0, reason: collision with root package name */
    public final C0869kf f14830c0;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f14831d;

    /* renamed from: d0, reason: collision with root package name */
    public final C1045of f14832d0;
    public final C1430xC e;

    /* renamed from: e0, reason: collision with root package name */
    public final C1430xC f14833e0;

    /* renamed from: f, reason: collision with root package name */
    public final C1430xC f14834f;
    public final C1264tf f0;
    public final C0739hf g;

    /* renamed from: g0, reason: collision with root package name */
    public final C1264tf f14835g0;

    /* renamed from: h, reason: collision with root package name */
    public final C1430xC f14836h;

    /* renamed from: h0, reason: collision with root package name */
    public final H5 f14837h0;

    /* renamed from: i, reason: collision with root package name */
    public final C1430xC f14838i;

    /* renamed from: i0, reason: collision with root package name */
    public final C1430xC f14839i0;

    /* renamed from: j, reason: collision with root package name */
    public final C0957mf f14840j;

    /* renamed from: j0, reason: collision with root package name */
    public final E7 f14841j0;

    /* renamed from: k, reason: collision with root package name */
    public final C1430xC f14842k;

    /* renamed from: k0, reason: collision with root package name */
    public final C1430xC f14843k0;

    /* renamed from: l, reason: collision with root package name */
    public final C1430xC f14844l;

    /* renamed from: l0, reason: collision with root package name */
    public final C1430xC f14845l0;

    /* renamed from: m, reason: collision with root package name */
    public final C1430xC f14846m;

    /* renamed from: m0, reason: collision with root package name */
    public final C1430xC f14847m0;

    /* renamed from: n, reason: collision with root package name */
    public final C1430xC f14848n;

    /* renamed from: n0, reason: collision with root package name */
    public final C1430xC f14849n0;

    /* renamed from: o, reason: collision with root package name */
    public final C1430xC f14850o;

    /* renamed from: o0, reason: collision with root package name */
    public final C1430xC f14851o0;

    /* renamed from: p, reason: collision with root package name */
    public final C1430xC f14852p;

    /* renamed from: q, reason: collision with root package name */
    public final C1430xC f14853q;

    /* renamed from: r, reason: collision with root package name */
    public final C1430xC f14854r;

    /* renamed from: s, reason: collision with root package name */
    public final C1430xC f14855s;

    /* renamed from: t, reason: collision with root package name */
    public final C1430xC f14856t;

    /* renamed from: u, reason: collision with root package name */
    public final C0825jf f14857u;

    /* renamed from: v, reason: collision with root package name */
    public final C1430xC f14858v;

    /* renamed from: w, reason: collision with root package name */
    public final C1430xC f14859w;

    /* renamed from: x, reason: collision with root package name */
    public final C1430xC f14860x;

    /* renamed from: y, reason: collision with root package name */
    public final C1430xC f14861y;

    /* renamed from: z, reason: collision with root package name */
    public final C1518zC f14862z;

    public C1308uf(C0651ff c0651ff) {
        int i6 = 3;
        int i7 = 4;
        this.f14825a = c0651ff;
        C1430xC b2 = C1430xC.b(AbstractC0821jb.f12647M);
        this.f14829c = b2;
        C1430xC b6 = C1430xC.b(new C1139ql(C1430xC.b(GA.f8286P), 22));
        this.f14831d = b6;
        this.e = C1430xC.b(GA.f8285O);
        C1430xC b7 = C1430xC.b(new Pq(1));
        this.f14834f = b7;
        C0739hf c0739hf = new C0739hf(c0651ff);
        this.g = c0739hf;
        C0825jf c0825jf = new C0825jf(c0739hf, i7);
        C1430xC b8 = C1430xC.b(GA.f8273C);
        this.f14836h = b8;
        C1430xC b9 = C1430xC.b(new C0388Wc(c0825jf, b8, 18));
        this.f14838i = b9;
        C0957mf c0957mf = new C0957mf(c0651ff);
        this.f14840j = c0957mf;
        C1430xC b10 = C1430xC.b(new C0695gf(b9, i7));
        this.f14842k = b10;
        C1430xC b11 = C1430xC.b(new Lj(20));
        this.f14844l = b11;
        Cif cif = new Cif(c0651ff, 0);
        C1430xC b12 = C1430xC.b(new H5(i6));
        this.f14846m = b12;
        CC a6 = EC.a(new C0695gf(C1430xC.b(new Cif(c0651ff, i6)), 6));
        C1430xC b13 = C1430xC.b(new C0400Yc(a6, new K1.v(c0739hf, c0957mf, 1), c0739hf, 14));
        this.f14848n = b13;
        C1430xC b14 = C1430xC.b(new E7(b12, b13, 19));
        C1430xC b15 = C1430xC.b(AbstractC0821jb.f12635A);
        this.f14850o = b15;
        C1430xC b16 = C1430xC.b(new C0695gf(b15, 2));
        int i8 = DC.f7610c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(b16);
        Dh dh = new Dh(new DC(list, arrayList), 16);
        C1430xC b17 = C1430xC.b(new C1091ph(c0739hf, c0957mf, b8, 2));
        this.f14852p = b17;
        C1430xC b18 = C1430xC.b(new C1003nh(b2, c0739hf, cif, b9, b6, b14, c0957mf, dh, b17, 2));
        this.f14853q = b18;
        C1430xC b19 = C1430xC.b(new H5(9));
        this.f14854r = b19;
        C1430xC b20 = C1430xC.b(new Lj(8));
        this.f14855s = b20;
        C1430xC b21 = C1430xC.b(new C0388Wc(c0739hf, c0957mf, 22));
        C1430xC b22 = C1430xC.b(new C0825jf(c0739hf, 7));
        C1430xC b23 = C1430xC.b(new C0825jf(c0739hf, 6));
        C1430xC b24 = C1430xC.b(new E7(b18, b8, 20));
        C1430xC b25 = C1430xC.b(new C0400Yc(c0739hf, cif, b21, 16));
        this.f14856t = b25;
        C0825jf c0825jf2 = new C0825jf(c0739hf, 0);
        this.f14857u = c0825jf2;
        C1430xC b26 = C1430xC.b(new Pj(b21, b22, b23, c0739hf, c0957mf, b24, b25, c0825jf2, 4));
        this.f14858v = b26;
        Cif cif2 = new Cif(c0651ff, 1);
        C1430xC b27 = C1430xC.b(new C1091ph(c0739hf, b17, c0957mf));
        this.f14859w = b27;
        C1430xC b28 = C1430xC.b(new C0655fj(b13, 20));
        this.f14860x = b28;
        this.f14861y = C1430xC.b(new C0325Lf(c0739hf, c0957mf, b9, b10, b11, b18, b19, b20, b26, cif2, b17, c0825jf, b27, b28));
        C1518zC a7 = C1518zC.a(this);
        this.f14862z = a7;
        C1430xC b29 = C1430xC.b(new Cif(c0651ff, 2));
        this.f14799A = b29;
        C1430xC b30 = C1430xC.b(new C0695gf(b29, 1));
        this.f14800B = b30;
        this.f14801C = new H5(5);
        C1430xC b31 = C1430xC.b(new C0825jf(c0739hf, 11));
        this.f14802D = b31;
        C1430xC b32 = C1430xC.b(new C0400Yc(c0739hf, a6, b17, 25));
        this.f14803E = b32;
        C1430xC b33 = C1430xC.b(new K1.k((InterfaceC1474yC) c0739hf, b31, a6, b28, 12));
        this.f14804F = b33;
        C1430xC b34 = C1430xC.b(new C1139ql(b30, 20));
        this.f14805G = b34;
        C1430xC b35 = C1430xC.b(new C0695gf(C1430xC.b(new C1003nh(c0739hf, b2, b30, c0957mf, b31, b32, b28, b33, b34)), 5));
        this.f14806H = b35;
        int i9 = 0;
        C1430xC b36 = C1430xC.b(new K1.v(c0739hf, b13, i9));
        this.f14807I = C1430xC.b(new K1.h(a7, c0739hf, b30, b35, b6, b13, b32, c0957mf, new E7(b6, b36, i9), b34, b36));
        int i10 = 1;
        this.f14808J = C1430xC.b(new K1.j(b13, i10));
        this.f14809K = C1430xC.b(AbstractC0821jb.f12639E);
        this.f14810L = C1430xC.b(new K1.m(c0739hf, i10));
        C1430xC b37 = C1430xC.b(new H5(i10));
        this.f14811M = b37;
        this.f14812N = new C1001nf(b37);
        this.f14813O = C1430xC.b(new C0655fj(b7, 21));
        this.f14814P = new C0695gf(b37, 0);
        this.f14815Q = C1430xC.b(AbstractC0821jb.f12648N);
        this.f14816R = C1430xC.b(new Mm(new C0825jf(c0739hf, 22), b7, 4));
        this.f14817S = C1430xC.b(GA.f8280J);
        int i11 = 2;
        this.f14818T = C1430xC.b(new Mm(new C0825jf(c0739hf, 17), b7, i11));
        this.f14819U = C1430xC.b(new C1139ql(b7, 11));
        this.f14820V = C1430xC.b(new H5(i11));
        this.f14821W = C1430xC.b(GA.f8308w);
        this.f14822X = C1430xC.b(new Cif(c0651ff, 4));
        int i12 = 3;
        this.f14823Y = C1430xC.b(new Mm(new C0825jf(c0739hf, 21), b7, i12));
        this.f14824Z = new C0825jf(c0739hf, 1);
        this.f14826a0 = C1430xC.b(GA.f8282L);
        this.f14828b0 = C1430xC.b(new C0695gf(b9, i12));
        int i13 = 0;
        this.f14830c0 = new C0869kf(a7, i13);
        this.f14832d0 = new C1045of(c0739hf, b17, i13);
        this.f14833e0 = C1430xC.b(GA.f8305t);
        this.f0 = new C1264tf(i13, this);
        int i14 = 1;
        this.f14835g0 = new C1264tf(i14, this);
        this.f14837h0 = new H5(7);
        this.f14839i0 = C1430xC.b(new C1091ph(c0739hf, c0957mf, b17, i14));
        this.f14841j0 = new E7(b6, b7, 6);
        this.f14843k0 = C1430xC.b(GA.f8283M);
        this.f14845l0 = C1430xC.b(GA.f8284N);
        this.f14847m0 = C1430xC.b(new C0825jf(c0739hf, 2));
        this.f14849n0 = C1430xC.b(AbstractC0821jb.f12659l);
        this.f14851o0 = C1430xC.b(new C0825jf(c0739hf, 25));
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [com.google.android.gms.internal.ads.ff, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12, types: [com.google.android.gms.internal.ads.ff, java.lang.Object] */
    public static C1308uf z(Context context, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        Context context2;
        SharedPreferences sharedPreferences;
        synchronized (C1308uf.class) {
            try {
                C1308uf c1308uf = f14798p0;
                if (c1308uf != null) {
                    return c1308uf;
                }
                A1.r rVar = A1.r.f67A;
                rVar.f75j.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                AbstractC1293u7.a(context);
                if (((Boolean) N7.e.t()).booleanValue() && (sharedPreferences = context.getSharedPreferences("admob", 0)) != null) {
                    sharedPreferences.edit().putInt("init_without_write", K.T(context, "init_without_write") + 1).commit();
                }
                Qq A5 = Qq.A(context);
                boolean d6 = com.google.android.gms.ads.internal.util.J.d((Context) A5.f9900l);
                E1.a aVar = new E1.a(242402000, i6, true, d6);
                if (((Boolean) W7.f10779c.t()).booleanValue()) {
                    B1.X x2 = (B1.X) A5.f9901m;
                    B1.H0 h02 = null;
                    if (x2 != null) {
                        try {
                            h02 = x2.getLiteSdkVersion();
                        } catch (RemoteException unused) {
                        }
                    }
                    if (h02 != null) {
                        aVar = new E1.a(242402000, h02.f318l, true, d6);
                    }
                }
                A5.H(interfaceC0247Aa);
                ?? obj = new Object();
                obj.f12125a = aVar;
                obj.f12128d = new WeakReference(context);
                if (context.getApplicationContext() != null) {
                    context2 = context.getApplicationContext();
                } else {
                    context2 = context;
                }
                obj.f12126b = context2;
                obj.f12127c = currentTimeMillis;
                ?? obj2 = new Object();
                obj2.f12125a = obj.f12125a;
                obj2.f12126b = obj.f12126b;
                obj2.f12128d = obj.f12128d;
                obj2.f12127c = obj.f12127c;
                C1308uf c1308uf2 = new C1308uf(obj2);
                rVar.g.g(context, aVar);
                rVar.f74i.v(context);
                rVar.f70c.A(context);
                rVar.f70c.z(context);
                com.bumptech.glide.e.Z(context);
                rVar.f72f.p(context);
                rVar.f89x.a(context);
                ((com.google.android.gms.ads.internal.util.A) c1308uf2.f14810L.e()).a();
                C0431ad.f(context);
                C1161r7 c1161r7 = AbstractC1293u7.B5;
                B1.r rVar2 = B1.r.f441d;
                if (((Boolean) rVar2.f444c.a(c1161r7)).booleanValue()) {
                    if (!((Boolean) rVar2.f444c.a(AbstractC1293u7.f14647p0)).booleanValue()) {
                        C1073p6 c1073p6 = new C1073p6(new com.bumptech.glide.manager.w(context, 4));
                        C1049oj c1049oj = new C1049oj(22, new Gm(context), (Wv) c1308uf2.e.e());
                        try {
                            c1049oj.i(new M.f(new Qq(context, aVar, c1073p6, c1049oj), rVar.g.d().r()));
                        } catch (Exception e) {
                            E1.k.e("Error in offline signals database startup: ".concat(String.valueOf(e.getMessage())));
                        }
                    }
                }
                f14798p0 = c1308uf2;
                return c1308uf2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final RunnableC1540zr A() {
        return (RunnableC1540zr) this.f14852p.e();
    }

    public final Executor a() {
        return (Executor) this.f14829c.e();
    }
}
