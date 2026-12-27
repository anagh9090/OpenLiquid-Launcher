package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.og, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1046og implements E5, Ph, D1.j, Oh {

    /* renamed from: k, reason: collision with root package name */
    public final C0914lg f13400k;

    /* renamed from: l, reason: collision with root package name */
    public final C0958mg f13401l;

    /* renamed from: n, reason: collision with root package name */
    public final C1347va f13403n;

    /* renamed from: o, reason: collision with root package name */
    public final Executor f13404o;

    /* renamed from: p, reason: collision with root package name */
    public final C0162a f13405p;

    /* renamed from: m, reason: collision with root package name */
    public final HashSet f13402m = new HashSet();

    /* renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f13406q = new AtomicBoolean(false);

    /* renamed from: r, reason: collision with root package name */
    public final C1002ng f13407r = new C1002ng();

    /* renamed from: s, reason: collision with root package name */
    public boolean f13408s = false;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference f13409t = new WeakReference(this);

    public C1046og(C1259ta c1259ta, C0958mg c0958mg, Executor executor, C0914lg c0914lg, C0162a c0162a) {
        this.f13400k = c0914lg;
        Charset charset = AbstractC0996na.f13247a;
        c1259ta.a();
        this.f13403n = new C1347va(c1259ta.f14282b, 0);
        this.f13401l = c0958mg;
        this.f13404o = executor;
        this.f13405p = c0162a;
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final synchronized void B(Context context) {
        this.f13407r.f13274d = "u";
        a();
        e();
        this.f13408s = true;
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final synchronized void C0(D5 d52) {
        C1002ng c1002ng = this.f13407r;
        c1002ng.f13271a = d52.f7601j;
        c1002ng.e = d52;
        a();
    }

    @Override // D1.j
    public final void O() {
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final synchronized void U(Context context) {
        this.f13407r.f13272b = false;
        a();
    }

    @Override // D1.j
    public final void U2(int i6) {
    }

    public final synchronized void a() {
        try {
            if (this.f13409t.get() != null) {
                if (!this.f13408s && this.f13406q.get()) {
                    try {
                        C1002ng c1002ng = this.f13407r;
                        this.f13405p.getClass();
                        c1002ng.f13273c = SystemClock.elapsedRealtime();
                        JSONObject l2 = this.f13401l.l(this.f13407r);
                        Iterator it = this.f13402m.iterator();
                        while (it.hasNext()) {
                            this.f13404o.execute(new Rv(19, (InterfaceC0306Ie) it.next(), l2));
                        }
                        C1347va c1347va = this.f13403n;
                        c1347va.getClass();
                        C1215sa c1215sa = new C1215sa(1, c1347va, l2);
                        C0250Ad c0250Ad = AbstractC0257Bd.f7313f;
                        C1500yv Z5 = At.Z(c1347va.f14971b, c1215sa, c0250Ad);
                        Z5.a(new Rv(0, Z5, new C0974mw("ActiveViewListener.callActiveViewJs", 6)), c0250Ad);
                        return;
                    } catch (Exception unused) {
                        com.google.android.gms.ads.internal.util.E.l();
                        return;
                    }
                }
                return;
            }
            b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        e();
        this.f13408s = true;
    }

    @Override // D1.j
    public final void d3() {
    }

    public final void e() {
        Iterator it = this.f13402m.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            String str = "/untrackActiveViewUnit";
            String str2 = "/updateActiveView";
            C0914lg c0914lg = this.f13400k;
            if (hasNext) {
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) it.next();
                interfaceC0306Ie.l0("/updateActiveView", c0914lg.e);
                interfaceC0306Ie.l0("/untrackActiveViewUnit", c0914lg.f12966f);
            } else {
                C0870kg c0870kg = c0914lg.e;
                C1259ta c1259ta = c0914lg.f12963b;
                W2.a aVar = c1259ta.f14282b;
                C1128qa c1128qa = new C1128qa(0, str2, c0870kg);
                C0250Ad c0250Ad = AbstractC0257Bd.f7313f;
                C1544zv X5 = At.X(aVar, c1128qa, c0250Ad);
                c1259ta.f14282b = X5;
                c1259ta.f14282b = At.X(X5, new C1128qa(0, str, c0914lg.f12966f), c0250Ad);
                return;
            }
        }
    }

    @Override // D1.j
    public final void f0() {
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final synchronized void l(Context context) {
        this.f13407r.f13272b = true;
        a();
    }

    @Override // com.google.android.gms.internal.ads.Oh
    public final synchronized void s() {
        if (this.f13406q.compareAndSet(false, true)) {
            C0914lg c0914lg = this.f13400k;
            C0870kg c0870kg = c0914lg.e;
            C1259ta c1259ta = c0914lg.f12963b;
            c1259ta.a();
            W2.a aVar = c1259ta.f14282b;
            C1215sa c1215sa = new C1215sa(0, "/updateActiveView", c0870kg);
            C0250Ad c0250Ad = AbstractC0257Bd.f7313f;
            c1259ta.f14282b = At.Z(aVar, c1215sa, c0250Ad);
            C0870kg c0870kg2 = c0914lg.f12966f;
            c1259ta.a();
            c1259ta.f14282b = At.Z(c1259ta.f14282b, new C1215sa(0, "/untrackActiveViewUnit", c0870kg2), c0250Ad);
            c0914lg.f12965d = this;
            a();
        }
    }

    @Override // D1.j
    public final synchronized void v2() {
        this.f13407r.f13272b = false;
        a();
    }

    @Override // D1.j
    public final synchronized void w3() {
        this.f13407r.f13272b = true;
        a();
    }
}
