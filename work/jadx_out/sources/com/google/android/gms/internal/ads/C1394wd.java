package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.ads.wd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1394wd {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15154a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f15155b;

    /* renamed from: c, reason: collision with root package name */
    public final C1482yd f15156c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15157d;
    public Context e;

    /* renamed from: f, reason: collision with root package name */
    public E1.a f15158f;
    public String g;

    /* renamed from: h, reason: collision with root package name */
    public Q0.j f15159h;

    /* renamed from: i, reason: collision with root package name */
    public Boolean f15160i;

    /* renamed from: j, reason: collision with root package name */
    public final AtomicInteger f15161j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f15162k;

    /* renamed from: l, reason: collision with root package name */
    public final C1350vd f15163l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f15164m;

    /* renamed from: n, reason: collision with root package name */
    public W2.a f15165n;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f15166o;

    public C1394wd() {
        com.google.android.gms.ads.internal.util.H h6 = new com.google.android.gms.ads.internal.util.H();
        this.f15155b = h6;
        this.f15156c = new C1482yd(C0035p.f435f.f438c, h6);
        this.f15157d = false;
        this.f15159h = null;
        this.f15160i = null;
        this.f15161j = new AtomicInteger(0);
        this.f15162k = new AtomicInteger(0);
        this.f15163l = new C1350vd();
        this.f15164m = new Object();
        this.f15166o = new AtomicBoolean();
    }

    public final boolean a(Context context) {
        if (a2.b.e()) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.A7)).booleanValue()) {
                return this.f15166o.get();
            }
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public final Resources b() {
        if (this.f15158f.f1053n) {
            return this.e.getResources();
        }
        try {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.S9)).booleanValue()) {
                return E1.k.b(this.e).f21290a.getResources();
            }
            E1.k.b(this.e).f21290a.getResources();
            return null;
        } catch (E1.l unused) {
            E1.k.j(5);
            return null;
        }
    }

    public final Q0.j c() {
        Q0.j jVar;
        synchronized (this.f15154a) {
            jVar = this.f15159h;
        }
        return jVar;
    }

    public final com.google.android.gms.ads.internal.util.H d() {
        com.google.android.gms.ads.internal.util.H h6;
        synchronized (this.f15154a) {
            h6 = this.f15155b;
        }
        return h6;
    }

    public final W2.a e() {
        if (this.e != null) {
            if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14683v2)).booleanValue()) {
                synchronized (this.f15164m) {
                    try {
                        W2.a aVar = this.f15165n;
                        if (aVar != null) {
                            return aVar;
                        }
                        W2.a c6 = AbstractC0257Bd.f7309a.c(new CallableC1262td(0, this));
                        this.f15165n = c6;
                        return c6;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return At.Q(new ArrayList());
    }

    public final Boolean f() {
        Boolean bool;
        synchronized (this.f15154a) {
            bool = this.f15160i;
        }
        return bool;
    }

    public final void g(Context context, E1.a aVar) {
        Q0.j jVar;
        synchronized (this.f15154a) {
            try {
                if (!this.f15157d) {
                    this.e = context.getApplicationContext();
                    this.f15158f = aVar;
                    A1.r.f67A.f72f.n(this.f15156c);
                    this.f15155b.F(this.e);
                    C0363Sb.e(this.e, this.f15158f);
                    C1161r7 c1161r7 = AbstractC1293u7.f14485N1;
                    B1.r rVar = B1.r.f441d;
                    if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                        com.google.android.gms.ads.internal.util.E.k("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                        jVar = null;
                    } else {
                        jVar = new Q0.j();
                    }
                    this.f15159h = jVar;
                    if (jVar != null) {
                        L.n(new D1.h(2, this).e(), "AppState.registerCsiReporter");
                    }
                    if (a2.b.e()) {
                        if (((Boolean) rVar.f444c.a(AbstractC1293u7.A7)).booleanValue()) {
                            try {
                                ((ConnectivityManager) context.getSystemService("connectivity")).registerDefaultNetworkCallback(new androidx.work.impl.constraints.trackers.e(3, this));
                            } catch (RuntimeException unused) {
                                E1.k.j(5);
                                this.f15166o.set(true);
                            }
                        }
                    }
                    this.f15157d = true;
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        A1.r.f67A.f70c.w(context, aVar.f1050k);
    }

    public final void h(String str, Throwable th) {
        C0363Sb.e(this.e, this.f15158f).d(th, str, ((Double) AbstractC0593e8.g.t()).floatValue());
    }

    public final void i(String str, Throwable th) {
        C0363Sb.e(this.e, this.f15158f).c(str, th);
    }

    public final void j(String str, Throwable th) {
        Context context = this.e;
        E1.a aVar = this.f15158f;
        synchronized (C0363Sb.f10123u) {
            try {
                if (C0363Sb.f10125w == null) {
                    C1161r7 c1161r7 = AbstractC1293u7.R6;
                    B1.r rVar = B1.r.f441d;
                    if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                        if (!((Boolean) rVar.f444c.a(AbstractC1293u7.Q6)).booleanValue()) {
                            C0363Sb.f10125w = new C0363Sb(context, aVar);
                        }
                    }
                    C0363Sb.f10125w = new C0515ca(10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C0363Sb.f10125w.c(str, th);
    }

    public final void k(Boolean bool) {
        synchronized (this.f15154a) {
            this.f15160i = bool;
        }
    }
}
