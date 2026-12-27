package A1;

import B1.C0035p;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1335v5;
import com.google.android.gms.internal.ads.H4;
import com.google.android.gms.internal.ads.J4;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.K4;
import com.google.android.gms.internal.ads.Ns;
import com.google.android.gms.internal.ads.SharedPreferencesOnSharedPreferenceChangeListenerC1249t7;
import java.io.File;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class h implements Runnable, J4 {

    /* renamed from: n, reason: collision with root package name */
    public boolean f22n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f23o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f24p;

    /* renamed from: q, reason: collision with root package name */
    public final ExecutorService f25q;

    /* renamed from: r, reason: collision with root package name */
    public final V0.b f26r;

    /* renamed from: s, reason: collision with root package name */
    public Context f27s;

    /* renamed from: t, reason: collision with root package name */
    public final Context f28t;

    /* renamed from: u, reason: collision with root package name */
    public E1.a f29u;

    /* renamed from: v, reason: collision with root package name */
    public final E1.a f30v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f31w;

    /* renamed from: y, reason: collision with root package name */
    public int f33y;

    /* renamed from: k, reason: collision with root package name */
    public final Vector f19k = new Vector();

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReference f20l = new AtomicReference();

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference f21m = new AtomicReference();

    /* renamed from: x, reason: collision with root package name */
    public final CountDownLatch f32x = new CountDownLatch(1);

    public h(Context context, E1.a aVar) {
        this.f27s = context;
        this.f28t = context;
        this.f29u = aVar;
        this.f30v = aVar;
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        this.f25q = newCachedThreadPool;
        C1161r7 c1161r7 = AbstractC1293u7.f14586e2;
        B1.r rVar = B1.r.f441d;
        boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
        this.f31w = booleanValue;
        this.f26r = V0.b.f(context, newCachedThreadPool, booleanValue);
        C1161r7 c1161r72 = AbstractC1293u7.b2;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        this.f23o = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue();
        this.f24p = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14591f2)).booleanValue();
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14580d2)).booleanValue()) {
            this.f33y = 2;
        } else {
            this.f33y = 1;
        }
        if (!((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14574c3)).booleanValue()) {
            this.f22n = i();
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14537W2)).booleanValue()) {
            AbstractC0257Bd.f7309a.execute(this);
            return;
        }
        E1.f fVar = C0035p.f435f.f436a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            AbstractC0257Bd.f7309a.execute(this);
        } else {
            run();
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void a(MotionEvent motionEvent) {
        J4 k5 = k();
        if (k5 != null) {
            l();
            k5.a(motionEvent);
        } else {
            this.f19k.add(new Object[]{motionEvent});
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void b(View view) {
        J4 k5 = k();
        if (k5 != null) {
            k5.b(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void c(StackTraceElement[] stackTraceElementArr) {
        J4 k5;
        if (j() && (k5 = k()) != null) {
            k5.c(stackTraceElementArr);
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String d(Context context, View view, Activity activity) {
        C1161r7 c1161r7 = AbstractC1293u7.I9;
        B1.r rVar = B1.r.f441d;
        boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (booleanValue) {
            if (j()) {
                J4 k5 = k();
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.J9)).booleanValue()) {
                    J j6 = r.f67A.f70c;
                    J.h(2, view);
                }
                if (k5 != null) {
                    return k5.d(context, view, activity);
                }
                return "";
            }
            return "";
        }
        J4 k6 = k();
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.J9)).booleanValue()) {
            J j7 = r.f67A.f70c;
            J.h(2, view);
        }
        if (k6 != null) {
            return k6.d(context, view, activity);
        }
        return "";
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String e(Context context) {
        J4 k5;
        if (j() && (k5 = k()) != null) {
            l();
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            return k5.e(context);
        }
        return "";
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void f(int i6, int i7, int i8) {
        J4 k5 = k();
        if (k5 != null) {
            l();
            k5.f(i6, i7, i8);
        } else {
            this.f19k.add(new Object[]{Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String g(Context context, String str, View view) {
        return h(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String h(Context context, String str, View view, Activity activity) {
        if (j()) {
            J4 k5 = k();
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.J9)).booleanValue()) {
                J j6 = r.f67A.f70c;
                J.h(4, view);
            }
            if (k5 != null) {
                l();
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                return k5.h(context, str, view, activity);
            }
            return "";
        }
        return "";
    }

    public final boolean i() {
        Context context = this.f27s;
        I0.j jVar = new I0.j(1, this);
        Ns ns = new Ns(context, K.q(context, this.f26r), jVar, ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14573c2)).booleanValue());
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (Ns.f9507p) {
            try {
                C1335v5 g = ns.g(1);
                if (g == null) {
                    ns.f(4025, currentTimeMillis);
                    return false;
                }
                File d6 = ns.d(g.F());
                if (!new File(d6, "pcam.jar").exists()) {
                    ns.f(4026, currentTimeMillis);
                    return false;
                }
                if (!new File(d6, "pcbc").exists()) {
                    ns.f(4027, currentTimeMillis);
                    return false;
                }
                ns.f(5019, currentTimeMillis);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j() {
        try {
            this.f32x.await();
            return true;
        } catch (InterruptedException unused) {
            E1.k.j(5);
            return false;
        }
    }

    public final J4 k() {
        int i6;
        if (this.f23o && !this.f22n) {
            i6 = 1;
        } else {
            i6 = this.f33y;
        }
        if (i6 == 2) {
            return (J4) this.f21m.get();
        }
        return (J4) this.f20l.get();
    }

    public final void l() {
        Vector vector = this.f19k;
        J4 k5 = k();
        if (!vector.isEmpty() && k5 != null) {
            Iterator it = vector.iterator();
            while (it.hasNext()) {
                Object[] objArr = (Object[]) it.next();
                int length = objArr.length;
                if (length == 1) {
                    k5.a((MotionEvent) objArr[0]);
                } else if (length == 3) {
                    k5.f(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
                }
            }
            vector.clear();
        }
    }

    public final void m(boolean z5) {
        String str = this.f29u.f1050k;
        Context context = this.f27s;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        K4.t(context, z5);
        this.f20l.set(new K4(context, str, z5));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        boolean z5;
        try {
            C1161r7 c1161r7 = AbstractC1293u7.f14574c3;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                this.f22n = i();
            }
            boolean z6 = this.f29u.f1053n;
            boolean z7 = false;
            if (!((Boolean) rVar.f444c.a(AbstractC1293u7.f14484N0)).booleanValue() && z6) {
                z7 = true;
            }
            if (this.f23o && !this.f22n) {
                i6 = 1;
            } else {
                i6 = this.f33y;
            }
            if (i6 == 1) {
                m(z7);
                if (this.f33y == 2) {
                    this.f25q.execute(new g(this, z7, 0));
                }
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    String str = this.f29u.f1050k;
                    Context context = this.f27s;
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    H4 i7 = H4.i(context, str, z7, this.f31w);
                    this.f21m.set(i7);
                    if (this.f24p) {
                        synchronized (i7) {
                            z5 = i7.f8539z;
                        }
                        if (!z5) {
                            this.f33y = 1;
                            m(z7);
                        }
                    }
                } catch (NullPointerException e) {
                    this.f33y = 1;
                    m(z7);
                    this.f26r.g(2031, System.currentTimeMillis() - currentTimeMillis, e);
                }
            }
            this.f32x.countDown();
            this.f27s = null;
            this.f29u = null;
        } catch (Throwable th) {
            this.f32x.countDown();
            this.f27s = null;
            this.f29u = null;
            throw th;
        }
    }
}
