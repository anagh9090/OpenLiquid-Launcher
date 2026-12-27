package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import m3.C1956d;

/* loaded from: classes.dex */
public final class H4 implements J4 {

    /* renamed from: B, reason: collision with root package name */
    public static H4 f8522B;

    /* renamed from: A, reason: collision with root package name */
    public final int f8523A;

    /* renamed from: k, reason: collision with root package name */
    public final Context f8524k;

    /* renamed from: l, reason: collision with root package name */
    public final Mn f8525l;

    /* renamed from: m, reason: collision with root package name */
    public final Ns f8526m;

    /* renamed from: n, reason: collision with root package name */
    public final Ps f8527n;

    /* renamed from: o, reason: collision with root package name */
    public final U3.e f8528o;

    /* renamed from: p, reason: collision with root package name */
    public final V0.b f8529p;

    /* renamed from: q, reason: collision with root package name */
    public final ExecutorService f8530q;

    /* renamed from: r, reason: collision with root package name */
    public final C1110q f8531r;

    /* renamed from: t, reason: collision with root package name */
    public final C0547d5 f8533t;

    /* renamed from: u, reason: collision with root package name */
    public final C1373w f8534u;

    /* renamed from: v, reason: collision with root package name */
    public final C0922lo f8535v;

    /* renamed from: y, reason: collision with root package name */
    public volatile boolean f8538y;

    /* renamed from: z, reason: collision with root package name */
    public volatile boolean f8539z;

    /* renamed from: w, reason: collision with root package name */
    public volatile long f8536w = 0;

    /* renamed from: x, reason: collision with root package name */
    public final Object f8537x = new Object();

    /* renamed from: s, reason: collision with root package name */
    public final CountDownLatch f8532s = new CountDownLatch(1);

    public H4(Context context, V0.b bVar, Mn mn, Ns ns, Ps ps, U3.e eVar, ExecutorService executorService, C1110q c1110q, int i6, C0547d5 c0547d5, C1373w c1373w, C0922lo c0922lo) {
        this.f8539z = false;
        this.f8524k = context;
        this.f8529p = bVar;
        this.f8525l = mn;
        this.f8526m = ns;
        this.f8527n = ps;
        this.f8528o = eVar;
        this.f8530q = executorService;
        this.f8523A = i6;
        this.f8533t = c0547d5;
        this.f8534u = c1373w;
        this.f8535v = c0922lo;
        this.f8539z = false;
        this.f8531r = new C1110q(c1110q);
    }

    public static synchronized H4 i(Context context, String str, boolean z5, boolean z6) {
        H4 j6;
        synchronized (H4.class) {
            j6 = j(str, context, Executors.newCachedThreadPool(), z5, z6);
        }
        return j6;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [U3.e, java.lang.Object] */
    public static synchronized H4 j(String str, Context context, ExecutorService executorService, boolean z5, boolean z6) {
        H4 h42;
        O4 o42;
        C0547d5 c0547d5;
        C1373w c1373w;
        synchronized (H4.class) {
            try {
                if (f8522B == null) {
                    byte b2 = (byte) (((byte) (0 | 1)) | 2);
                    if (str != null) {
                        byte b6 = (byte) (b2 | 1);
                        if (b6 == 3) {
                            C1233ss c1233ss = new C1233ss(str, z5, true);
                            V0.b f6 = V0.b.f(context, executorService, z6);
                            C1161r7 c1161r7 = AbstractC1293u7.f14548Y2;
                            B1.r rVar = B1.r.f441d;
                            C0922lo c0922lo = null;
                            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                                o42 = O4.m(context);
                            } else {
                                o42 = null;
                            }
                            if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14554Z2)).booleanValue()) {
                                c0547d5 = C0547d5.a(context, executorService);
                            } else {
                                c0547d5 = null;
                            }
                            if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
                                c1373w = new C1373w();
                            } else {
                                c1373w = null;
                            }
                            if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14672t2)).booleanValue()) {
                                c0922lo = new C0922lo(6);
                            }
                            C0922lo c0922lo2 = c0922lo;
                            C0031n D5 = C0031n.D(context, executorService, f6, c1233ss);
                            zzavi zzaviVar = new zzavi(context);
                            ViewOnAttachStateChangeListenerC0460b5 viewOnAttachStateChangeListenerC0460b5 = new ViewOnAttachStateChangeListenerC0460b5(context, zzaviVar);
                            ?? obj = new Object();
                            obj.f3555a = c1233ss;
                            obj.f3556b = D5;
                            obj.f3557c = viewOnAttachStateChangeListenerC0460b5;
                            obj.f3558d = zzaviVar;
                            obj.e = o42;
                            obj.f3559f = c0547d5;
                            obj.g = c1373w;
                            obj.f3560h = c0922lo2;
                            int q5 = K.q(context, f6);
                            C1110q c1110q = new C1110q(4);
                            H4 h43 = new H4(context, f6, new Mn(context, q5), new Ns(context, q5, new O4(8, f6), ((Boolean) rVar.f444c.a(AbstractC1293u7.f14573c2)).booleanValue()), new Ps(context, obj, f6, c1110q), obj, executorService, c1110q, q5, c0547d5, c1373w, c0922lo2);
                            f8522B = h43;
                            h43.l();
                            f8522B.m();
                        } else {
                            StringBuilder sb = new StringBuilder();
                            if ((b6 & 1) == 0) {
                                sb.append(" shouldGetAdvertisingId");
                            }
                            if ((b6 & 2) == 0) {
                                sb.append(" isGooglePlayServicesAvailable");
                            }
                            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                        }
                    } else {
                        throw new NullPointerException("Null clientVersion");
                    }
                }
                h42 = f8522B;
            } catch (Throwable th) {
                throw th;
            }
        }
        return h42;
    }

    public static void k(H4 h42) {
        String str;
        String str2;
        int length;
        boolean d6;
        long currentTimeMillis = System.currentTimeMillis();
        C0031n n2 = h42.n();
        if (n2 != null) {
            str = ((C1335v5) n2.f429l).F();
            str2 = ((C1335v5) n2.f429l).E();
        } else {
            str = null;
            str2 = null;
        }
        try {
            try {
                Ms h6 = L.h(h42.f8524k, h42.f8523A, str, str2, h42.f8529p);
                byte[] bArr = h6.f9382l;
                if (bArr != null && (length = bArr.length) != 0) {
                    try {
                        C1208sA s4 = AbstractC1296uA.s(bArr, 0, length);
                        CA ca = CA.f7448a;
                        C0772iB c0772iB = C0772iB.f12463c;
                        C1247t5 x2 = C1247t5.x(s4, CA.f7449b);
                        if (!x2.y().F().isEmpty() && !x2.y().E().isEmpty() && x2.z().c().length != 0) {
                            C0031n n5 = h42.n();
                            if (n5 != null) {
                                C1335v5 c1335v5 = (C1335v5) n5.f429l;
                                if (x2.y().F().equals(c1335v5.F())) {
                                    if (!x2.y().E().equals(c1335v5.E())) {
                                    }
                                }
                            }
                            C1110q c1110q = h42.f8531r;
                            int i6 = h6.f9383m;
                            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14560a2)).booleanValue()) {
                                if (i6 == 3) {
                                    d6 = h42.f8526m.b(x2);
                                } else {
                                    if (i6 == 4) {
                                        d6 = h42.f8526m.c(x2, c1110q);
                                    }
                                    h42.f8529p.h(4009, System.currentTimeMillis() - currentTimeMillis);
                                }
                            } else {
                                d6 = h42.f8525l.d(x2, c1110q);
                            }
                            if (d6) {
                                C0031n n6 = h42.n();
                                if (n6 != null) {
                                    if (h42.f8527n.c(n6)) {
                                        h42.f8539z = true;
                                    }
                                    h42.f8536w = System.currentTimeMillis() / 1000;
                                }
                            }
                            h42.f8529p.h(4009, System.currentTimeMillis() - currentTimeMillis);
                        }
                        h42.f8529p.h(5010, System.currentTimeMillis() - currentTimeMillis);
                    } catch (NullPointerException unused) {
                        h42.f8529p.h(2030, System.currentTimeMillis() - currentTimeMillis);
                    }
                } else {
                    h42.f8529p.h(5009, System.currentTimeMillis() - currentTimeMillis);
                }
            } catch (Throwable th) {
                h42.f8532s.countDown();
                throw th;
            }
        } catch (TA e) {
            h42.f8529p.g(4002, System.currentTimeMillis() - currentTimeMillis, e);
        }
        h42.f8532s.countDown();
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void a(MotionEvent motionEvent) {
        C1956d a6 = this.f8527n.a();
        if (a6 != null) {
            try {
                a6.j(motionEvent);
            } catch (Os e) {
                this.f8529p.g(e.f9663k, -1L, e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void b(View view) {
        ((ViewOnAttachStateChangeListenerC0460b5) this.f8528o.f3557c).a(view);
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void c(StackTraceElement[] stackTraceElementArr) {
        C0922lo c0922lo = this.f8535v;
        if (c0922lo != null) {
            c0922lo.f13024l = new ArrayList(Arrays.asList(stackTraceElementArr));
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String d(Context context, View view, Activity activity) {
        String p5;
        C0547d5 c0547d5 = this.f8533t;
        if (c0547d5 != null && c0547d5.f11755d) {
            c0547d5.f11753b = System.currentTimeMillis();
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
            this.f8534u.b(context, view);
        }
        m();
        C1956d a6 = this.f8527n.a();
        if (a6 != null) {
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (a6) {
                U3.e eVar = (U3.e) a6.f22834n;
                HashMap e = eVar.e();
                C0922lo c0922lo = (C0922lo) eVar.f3560h;
                if (c0922lo != null) {
                    List list = (List) c0922lo.f13024l;
                    c0922lo.f13024l = Collections.EMPTY_LIST;
                    e.put("vst", list);
                }
                e.put("f", "v");
                e.put("ctx", context);
                e.put("aid", null);
                e.put("view", view);
                e.put("act", activity);
                p5 = C1956d.p(a6.q(e));
            }
            this.f8529p.k(5002, System.currentTimeMillis() - currentTimeMillis, null, p5, null);
            return p5;
        }
        return "";
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String e(Context context) {
        String p5;
        C0547d5 c0547d5 = this.f8533t;
        if (c0547d5 != null && c0547d5.f11755d) {
            c0547d5.f11753b = System.currentTimeMillis();
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
            C1373w c1373w = this.f8534u;
            c1373w.f15086b = c1373w.f15085a;
            c1373w.f15085a = SystemClock.uptimeMillis();
        }
        m();
        C1956d a6 = this.f8527n.a();
        if (a6 != null) {
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (a6) {
                HashMap d6 = ((U3.e) a6.f22834n).d();
                d6.put("f", "q");
                d6.put("ctx", context);
                d6.put("aid", null);
                p5 = C1956d.p(a6.q(d6));
            }
            this.f8529p.k(5001, System.currentTimeMillis() - currentTimeMillis, null, p5, null);
            return p5;
        }
        return "";
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void f(int i6, int i7, int i8) {
        DisplayMetrics displayMetrics;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Va)).booleanValue() && (displayMetrics = this.f8524k.getResources().getDisplayMetrics()) != null) {
            float f6 = i6;
            float f7 = displayMetrics.density;
            float f8 = i7;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, f6 * f7, f8 * f7, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            a(obtain);
            obtain.recycle();
            float f9 = displayMetrics.density;
            MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 2, f6 * f9, f8 * f9, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            a(obtain2);
            obtain2.recycle();
            float f10 = displayMetrics.density;
            MotionEvent obtain3 = MotionEvent.obtain(0L, i8, 1, f6 * f10, f8 * f10, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            a(obtain3);
            obtain3.recycle();
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String g(Context context, String str, View view) {
        return h(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String h(Context context, String str, View view, Activity activity) {
        String p5;
        View view2;
        C0547d5 c0547d5 = this.f8533t;
        if (c0547d5 != null && c0547d5.f11755d) {
            c0547d5.f11753b = System.currentTimeMillis();
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
            C1373w c1373w = this.f8534u;
            c1373w.f15090h = c1373w.g;
            c1373w.g = SystemClock.uptimeMillis();
        }
        m();
        C1956d a6 = this.f8527n.a();
        if (a6 != null) {
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (a6) {
                U3.e eVar = (U3.e) a6.f22834n;
                HashMap e = eVar.e();
                ViewOnAttachStateChangeListenerC0460b5 viewOnAttachStateChangeListenerC0460b5 = (ViewOnAttachStateChangeListenerC0460b5) eVar.f3557c;
                if (viewOnAttachStateChangeListenerC0460b5.f11435v <= -2) {
                    WeakReference weakReference = viewOnAttachStateChangeListenerC0460b5.f11431r;
                    if (weakReference != null) {
                        view2 = (View) weakReference.get();
                    } else {
                        view2 = null;
                    }
                    if (view2 == null) {
                        viewOnAttachStateChangeListenerC0460b5.f11435v = -3L;
                    }
                }
                e.put("lts", Long.valueOf(viewOnAttachStateChangeListenerC0460b5.f11435v));
                e.put("f", "c");
                e.put("ctx", context);
                e.put("cs", str);
                e.put("aid", null);
                e.put("view", view);
                e.put("act", activity);
                p5 = C1956d.p(a6.q(e));
            }
            this.f8529p.k(5000, System.currentTimeMillis() - currentTimeMillis, null, p5, null);
            return p5;
        }
        return "";
    }

    public final synchronized void l() {
        long currentTimeMillis = System.currentTimeMillis();
        C0031n n2 = n();
        if (n2 != null) {
            if (this.f8527n.c(n2)) {
                this.f8539z = true;
                this.f8532s.countDown();
                return;
            }
            return;
        }
        this.f8529p.h(4013, System.currentTimeMillis() - currentTimeMillis);
    }

    public final void m() {
        boolean z5;
        if (!this.f8538y) {
            synchronized (this.f8537x) {
                try {
                    if (!this.f8538y) {
                        if ((System.currentTimeMillis() / 1000) - this.f8536w < 3600) {
                            return;
                        }
                        C0031n b2 = this.f8527n.b();
                        if (b2 == null || ((C1335v5) b2.f429l).y() - (System.currentTimeMillis() / 1000) < 3600) {
                            int i6 = this.f8523A - 1;
                            if (i6 != 2 && i6 != 4 && i6 != 5 && i6 != 6 && i6 != 7) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (z5) {
                                this.f8530q.execute(new G4(0, this));
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final C0031n n() {
        boolean z5;
        int i6 = this.f8523A - 1;
        if (i6 != 2 && i6 != 4 && i6 != 5 && i6 != 6 && i6 != 7) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14560a2)).booleanValue()) {
                Ns ns = this.f8526m;
                long currentTimeMillis = System.currentTimeMillis();
                synchronized (Ns.f9507p) {
                    try {
                        C1335v5 g = ns.g(1);
                        if (g == null) {
                            ns.f(4022, currentTimeMillis);
                            return null;
                        }
                        File d6 = ns.d(g.F());
                        File file = new File(d6, "pcam.jar");
                        if (!file.exists()) {
                            file = new File(d6, "pcam");
                        }
                        File file2 = new File(d6, "pcbc");
                        File file3 = new File(d6, "pcopt");
                        ns.f(5016, currentTimeMillis);
                        return new C0031n(g, file, file2, file3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Mn mn = this.f8525l;
            C1335v5 e = mn.e(1);
            if (e != null) {
                String F4 = e.F();
                File D5 = L.D(F4, "pcam.jar", mn.h());
                if (!D5.exists()) {
                    D5 = L.D(F4, "pcam", mn.h());
                }
                return new C0031n(e, D5, L.D(F4, "pcbc", mn.h()), L.D(F4, "pcopt", mn.h()));
            }
        }
        return null;
    }
}
