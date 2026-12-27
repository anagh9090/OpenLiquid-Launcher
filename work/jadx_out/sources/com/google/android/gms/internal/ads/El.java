package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class El {

    /* renamed from: d, reason: collision with root package name */
    public final long f7911d;

    /* renamed from: f, reason: collision with root package name */
    public final Context f7912f;
    public final WeakReference g;

    /* renamed from: h, reason: collision with root package name */
    public final Yk f7913h;

    /* renamed from: i, reason: collision with root package name */
    public final Wv f7914i;

    /* renamed from: j, reason: collision with root package name */
    public final Executor f7915j;

    /* renamed from: k, reason: collision with root package name */
    public final ScheduledExecutorService f7916k;

    /* renamed from: l, reason: collision with root package name */
    public final C1051ol f7917l;

    /* renamed from: m, reason: collision with root package name */
    public final E1.a f7918m;

    /* renamed from: o, reason: collision with root package name */
    public final Fi f7920o;

    /* renamed from: p, reason: collision with root package name */
    public final RunnableC1540zr f7921p;

    /* renamed from: a, reason: collision with root package name */
    public boolean f7908a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7909b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7910c = false;
    public final C0264Cd e = new C0264Cd();

    /* renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap f7919n = new ConcurrentHashMap();

    /* renamed from: q, reason: collision with root package name */
    public boolean f7922q = true;

    public El(Executor executor, Context context, WeakReference weakReference, Wv wv, Yk yk, ScheduledExecutorService scheduledExecutorService, C1051ol c1051ol, E1.a aVar, Fi fi, RunnableC1540zr runnableC1540zr) {
        this.f7913h = yk;
        this.f7912f = context;
        this.g = weakReference;
        this.f7914i = wv;
        this.f7916k = scheduledExecutorService;
        this.f7915j = executor;
        this.f7917l = c1051ol;
        this.f7918m = aVar;
        this.f7920o = fi;
        this.f7921p = runnableC1540zr;
        A1.r.f67A.f75j.getClass();
        this.f7911d = SystemClock.elapsedRealtime();
        d("com.google.android.gms.ads.MobileAds", 0, "", false);
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = this.f7919n;
        for (String str : concurrentHashMap.keySet()) {
            F9 f9 = (F9) concurrentHashMap.get(str);
            arrayList.add(new F9(str, f9.f8155m, f9.f8156n, f9.f8154l));
        }
        return arrayList;
    }

    public final void b() {
        if (!((Boolean) AbstractC0463b8.f11449a.t()).booleanValue()) {
            int i6 = this.f7918m.f1052m;
            C1161r7 c1161r7 = AbstractC1293u7.f14429D1;
            B1.r rVar = B1.r.f441d;
            if (i6 >= ((Integer) rVar.f444c.a(c1161r7)).intValue() && this.f7922q) {
                if (!this.f7908a) {
                    synchronized (this) {
                        try {
                            if (this.f7908a) {
                                return;
                            }
                            this.f7917l.d();
                            this.f7920o.c();
                            C0264Cd c0264Cd = this.e;
                            final int i7 = 1;
                            c0264Cd.f7474k.a(new Runnable(this) { // from class: com.google.android.gms.internal.ads.Al

                                /* renamed from: l, reason: collision with root package name */
                                public final /* synthetic */ El f7213l;

                                {
                                    this.f7213l = this;
                                }

                                private final void a() {
                                    El el = this.f7213l;
                                    synchronized (el) {
                                        try {
                                            if (el.f7910c) {
                                                return;
                                            }
                                            A1.r.f67A.f75j.getClass();
                                            el.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - el.f7911d), "Timeout.", false);
                                            el.f7917l.a("com.google.android.gms.ads.MobileAds", "timeout");
                                            el.f7920o.j("com.google.android.gms.ads.MobileAds", "timeout");
                                            el.e.c(new Exception());
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i7) {
                                        case 0:
                                            a();
                                            return;
                                        default:
                                            El el = this.f7213l;
                                            C1051ol c1051ol = el.f7917l;
                                            synchronized (c1051ol) {
                                                try {
                                                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14496P1)).booleanValue() && !c1051ol.f13426d) {
                                                        HashMap e = c1051ol.e();
                                                        e.put("action", "init_finished");
                                                        c1051ol.f13424b.add(e);
                                                        ArrayList arrayList = c1051ol.f13424b;
                                                        int size = arrayList.size();
                                                        int i8 = 0;
                                                        while (i8 < size) {
                                                            Object obj = arrayList.get(i8);
                                                            i8++;
                                                            c1051ol.f13427f.a((Map) obj, false);
                                                        }
                                                        c1051ol.f13426d = true;
                                                    }
                                                } finally {
                                                }
                                            }
                                            el.f7920o.a();
                                            el.f7909b = true;
                                            return;
                                    }
                                }
                            }, this.f7914i);
                            this.f7908a = true;
                            W2.a c6 = c();
                            final int i8 = 0;
                            this.f7916k.schedule(new Runnable(this) { // from class: com.google.android.gms.internal.ads.Al

                                /* renamed from: l, reason: collision with root package name */
                                public final /* synthetic */ El f7213l;

                                {
                                    this.f7213l = this;
                                }

                                private final void a() {
                                    El el = this.f7213l;
                                    synchronized (el) {
                                        try {
                                            if (el.f7910c) {
                                                return;
                                            }
                                            A1.r.f67A.f75j.getClass();
                                            el.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - el.f7911d), "Timeout.", false);
                                            el.f7917l.a("com.google.android.gms.ads.MobileAds", "timeout");
                                            el.f7920o.j("com.google.android.gms.ads.MobileAds", "timeout");
                                            el.e.c(new Exception());
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i8) {
                                        case 0:
                                            a();
                                            return;
                                        default:
                                            El el = this.f7213l;
                                            C1051ol c1051ol = el.f7917l;
                                            synchronized (c1051ol) {
                                                try {
                                                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14496P1)).booleanValue() && !c1051ol.f13426d) {
                                                        HashMap e = c1051ol.e();
                                                        e.put("action", "init_finished");
                                                        c1051ol.f13424b.add(e);
                                                        ArrayList arrayList = c1051ol.f13424b;
                                                        int size = arrayList.size();
                                                        int i82 = 0;
                                                        while (i82 < size) {
                                                            Object obj = arrayList.get(i82);
                                                            i82++;
                                                            c1051ol.f13427f.a((Map) obj, false);
                                                        }
                                                        c1051ol.f13426d = true;
                                                    }
                                                } finally {
                                                }
                                            }
                                            el.f7920o.a();
                                            el.f7909b = true;
                                            return;
                                    }
                                }
                            }, ((Long) rVar.f444c.a(AbstractC1293u7.f14441F1)).longValue(), TimeUnit.SECONDS);
                            Cl cl = new Cl(0, this);
                            c6.a(new Rv(0, c6, cl), this.f7914i);
                            return;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return;
            }
        }
        if (!this.f7908a) {
            d("com.google.android.gms.ads.MobileAds", 0, "", true);
            this.e.b(Boolean.FALSE);
            this.f7908a = true;
            this.f7909b = true;
        }
    }

    public final synchronized W2.a c() {
        A1.r rVar = A1.r.f67A;
        String str = rVar.g.d().y().e;
        if (!TextUtils.isEmpty(str)) {
            return At.Q(str);
        }
        C0264Cd c0264Cd = new C0264Cd();
        com.google.android.gms.ads.internal.util.H d6 = rVar.g.d();
        d6.f6972c.add(new Rv(26, this, c0264Cd));
        return c0264Cd;
    }

    public final void d(String str, int i6, String str2, boolean z5) {
        this.f7919n.put(str, new F9(str, i6, str2, z5));
    }
}
