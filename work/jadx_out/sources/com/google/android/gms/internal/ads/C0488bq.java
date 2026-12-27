package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import m3.C1956d;

/* renamed from: com.google.android.gms.internal.ads.bq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0488bq {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11512a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f11513b;

    /* renamed from: c, reason: collision with root package name */
    public final C1308uf f11514c;

    /* renamed from: d, reason: collision with root package name */
    public final Ao f11515d;
    public final Co e;

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f11516f;
    public B7 g;

    /* renamed from: h, reason: collision with root package name */
    public final C0742hi f11517h;

    /* renamed from: i, reason: collision with root package name */
    public final RunnableC1540zr f11518i;

    /* renamed from: j, reason: collision with root package name */
    public final C1223si f11519j;

    /* renamed from: k, reason: collision with root package name */
    public final Hq f11520k;

    /* renamed from: l, reason: collision with root package name */
    public C0925lr f11521l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11522m;

    /* renamed from: n, reason: collision with root package name */
    public B1.A0 f11523n;

    /* renamed from: o, reason: collision with root package name */
    public Fo f11524o;

    public C0488bq(Context context, Executor executor, B1.Y0 y02, C1308uf c1308uf, Ao ao, Co co, Hq hq, C1223si c1223si) {
        this.f11512a = context;
        this.f11513b = executor;
        this.f11514c = c1308uf;
        this.f11515d = ao;
        this.e = co;
        this.f11520k = hq;
        this.f11517h = new C0742hi((ScheduledExecutorService) c1308uf.f14831d.e(), (C0162a) c1308uf.f14834f.e());
        this.f11518i = c1308uf.A();
        this.f11516f = new FrameLayout(context);
        this.f11519j = c1223si;
        hq.f8646b = y02;
        this.f11522m = true;
        this.f11523n = null;
        this.f11524o = null;
    }

    public final boolean a() {
        C0925lr c0925lr = this.f11521l;
        if (c0925lr != null && !c0925lr.f13031m.isDone()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    public final boolean b(B1.V0 v02, String str, K k5, Fo fo) {
        C1528zf c1528zf;
        int i6 = 12;
        int i7 = 1;
        int i8 = 0;
        Executor executor = this.f11513b;
        if (str == null) {
            E1.k.e("Ad unit ID should not be null for banner ad.");
            executor.execute(new RunnableC0444aq(this, i7));
            return false;
        }
        boolean a6 = a();
        Hq hq = this.f11520k;
        if (a6) {
            if (!hq.f8658p) {
                this.f11522m = true;
                return false;
            }
        } else {
            C1161r7 c1161r7 = AbstractC1293u7.Y7;
            B1.r rVar = B1.r.f441d;
            boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
            C1308uf c1308uf = this.f11514c;
            if (booleanValue && v02.f351p) {
                ((Pl) c1308uf.f14858v.e()).e(true);
            }
            Pair pair = new Pair("api-call", Long.valueOf(v02.f345J));
            A1.r.f67A.f75j.getClass();
            Bundle g = L.g(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
            hq.f8647c = str;
            hq.f8645a = v02;
            hq.f8662t = g;
            Iq a7 = hq.a();
            int c02 = L.c0(a7);
            Context context = this.f11512a;
            InterfaceC1320ur u4 = K.u(context, c02, 3, v02);
            boolean booleanValue2 = ((Boolean) AbstractC0463b8.e.t()).booleanValue();
            RunnableC1496yr runnableC1496yr = null;
            Ao ao = this.f11515d;
            if (booleanValue2 && hq.f8646b.f373u) {
                if (ao != null) {
                    ao.z0(K.G(7, null, null));
                }
            } else {
                boolean booleanValue3 = ((Boolean) rVar.f444c.a(AbstractC1293u7.n7)).booleanValue();
                FrameLayout frameLayout = this.f11516f;
                C1223si c1223si = this.f11519j;
                C0742hi c0742hi = this.f11517h;
                if (booleanValue3) {
                    C1308uf c1308uf2 = c1308uf.f14827b;
                    ?? obj = new Object();
                    obj.f15890a = context;
                    obj.f15891b = a7;
                    C1530zh c1530zh = new C1530zh(obj);
                    Ai ai = new Ai();
                    ai.b(ao, executor);
                    ai.c(ao, executor);
                    c1528zf = new C1528zf(c1308uf2, new C0922lo(19, frameLayout), new C1049oj(i8, Kj.f9085h, runnableC1496yr), new Bi(ai), c1530zh, new Yi(), new C0922lo(i8, this.g), new C1049oj(i6, c0742hi, c1223si), null, null);
                } else {
                    C1308uf c1308uf3 = c1308uf.f14827b;
                    ?? obj2 = new Object();
                    obj2.f15890a = context;
                    obj2.f15891b = a7;
                    C1530zh c1530zh2 = new C1530zh(obj2);
                    Ai ai2 = new Ai();
                    ai2.b(ao, executor);
                    Oi oi = new Oi(ao, executor);
                    HashSet hashSet = ai2.f7191c;
                    hashSet.add(oi);
                    hashSet.add(new Oi(this.e, executor));
                    ai2.d(ao, executor);
                    ai2.f7193f.add(new Oi(ao, executor));
                    ai2.e.add(new Oi(ao, executor));
                    ai2.f7194h.add(new Oi(ao, executor));
                    ai2.a(ao, executor);
                    ai2.c(ao, executor);
                    ai2.f7199m.add(new Oi(ao, executor));
                    c1528zf = new C1528zf(c1308uf3, new C0922lo(19, frameLayout), new C1049oj(i8, Kj.f9085h, runnableC1496yr), new Bi(ai2), c1530zh2, new Yi(), new C0922lo(i8, this.g), new C1049oj(12, c0742hi, c1223si), null, null);
                }
                if (((Boolean) O7.f9566c.t()).booleanValue()) {
                    runnableC1496yr = (RunnableC1496yr) c1528zf.f15847h0.e();
                    runnableC1496yr.i(3);
                    runnableC1496yr.b(v02.f361z);
                    runnableC1496yr.f(v02.f358w);
                }
                this.f11524o = fo;
                C0653fh c0653fh = (C0653fh) c1528zf.f15872t0.e();
                C0925lr a8 = c0653fh.a(c0653fh.b());
                this.f11521l = a8;
                a8.a(new Rv(i8, a8, new C1956d(this, runnableC1496yr, u4, c1528zf, 8)), executor);
                return true;
            }
        }
        return false;
    }

    public final void c() {
        int i6;
        C1223si c1223si = this.f11519j;
        C0742hi c0742hi = this.f11517h;
        synchronized (c1223si) {
            i6 = c1223si.f14126l;
        }
        c0742hi.j1(i6);
    }

    public final void d() {
        synchronized (this) {
            try {
                C0925lr c0925lr = this.f11521l;
                if (c0925lr != null && c0925lr.f13031m.isDone()) {
                    try {
                        AbstractC1397wg abstractC1397wg = (AbstractC1397wg) this.f11521l.f13031m.get();
                        this.f11521l = null;
                        this.f11516f.removeAllViews();
                        if (abstractC1397wg.d() != null) {
                            ViewParent parent = abstractC1397wg.d().getParent();
                            if (parent instanceof ViewGroup) {
                                E1.k.h("Banner view provided from " + abstractC1397wg.f10207f.f7342k + " already has a parent view. Removing its old parent.");
                                ((ViewGroup) parent).removeView(abstractC1397wg.d());
                            }
                        }
                        C1161r7 c1161r7 = AbstractC1293u7.n7;
                        B1.r rVar = B1.r.f441d;
                        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                            O4 o42 = abstractC1397wg.g.f13144k;
                            Ao ao = this.f11515d;
                            C0960mi c0960mi = (C0960mi) o42.f9559l;
                            c0960mi.f13145l = ao;
                            c0960mi.f13146m = this.e;
                        }
                        this.f11516f.addView(abstractC1397wg.d());
                        this.f11524o.a(abstractC1397wg);
                        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                            Executor executor = this.f11513b;
                            Ao ao2 = this.f11515d;
                            Objects.requireNonNull(ao2);
                            executor.execute(new RunnableC0746hm(7, ao2));
                        }
                        if (abstractC1397wg.b() >= 0) {
                            this.f11522m = false;
                            this.f11517h.i1(abstractC1397wg.b());
                            this.f11517h.j1(abstractC1397wg.c());
                        } else {
                            this.f11522m = true;
                            this.f11517h.i1(abstractC1397wg.c());
                        }
                    } catch (InterruptedException | ExecutionException unused) {
                        f();
                        com.google.android.gms.ads.internal.util.E.l();
                        this.f11522m = true;
                        this.f11517h.f();
                    }
                } else if (this.f11521l != null) {
                    com.google.android.gms.ads.internal.util.E.k("Show timer went off but there is an ongoing ad request.");
                    this.f11522m = true;
                } else {
                    com.google.android.gms.ads.internal.util.E.k("No ad request was in progress or an ad was cached when show timer went off. Hence requesting a new ad.");
                    this.f11522m = true;
                    this.f11517h.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        PowerManager powerManager;
        Object parent = this.f11516f.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        Context context = view.getContext();
        Context applicationContext = context.getApplicationContext();
        KeyguardManager keyguardManager = null;
        if (applicationContext != null) {
            powerManager = (PowerManager) applicationContext.getSystemService("power");
        } else {
            powerManager = null;
        }
        Object systemService = context.getSystemService("keyguard");
        if (systemService != null && (systemService instanceof KeyguardManager)) {
            keyguardManager = (KeyguardManager) systemService;
        }
        return com.google.android.gms.ads.internal.util.J.o(view, powerManager, keyguardManager);
    }

    public final void f() {
        this.f11521l = null;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.n7)).booleanValue()) {
            this.f11513b.execute(new RunnableC0444aq(this, 0));
        }
        Fo fo = this.f11524o;
        if (fo != null) {
            fo.mo0b();
        }
    }
}
