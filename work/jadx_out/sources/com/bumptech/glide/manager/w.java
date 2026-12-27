package com.bumptech.glide.manager;

import B1.A0;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.EnumC0210m;
import androidx.lifecycle.r;
import androidx.savedstate.Recreator;
import com.google.android.gms.ads.internal.util.D;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.C0747hn;
import com.google.android.gms.internal.ads.C0767i6;
import com.google.android.gms.internal.ads.C0790in;
import com.google.android.gms.internal.ads.InterfaceC1320ur;
import com.google.android.gms.internal.ads.K5;
import com.google.android.gms.internal.ads.L5;
import com.google.android.gms.internal.ads.Lx;
import com.google.android.gms.internal.ads.Qv;
import com.google.android.gms.internal.ads.RunnableC1496yr;
import com.google.android.gms.internal.ads.Rv;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import o.C1977d;
import o.C1979f;
import v0.InterfaceC2165c;
import v0.InterfaceC2166d;

/* loaded from: classes.dex */
public final class w implements Qv {

    /* renamed from: o, reason: collision with root package name */
    public static volatile w f6884o;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6885k;

    /* renamed from: l, reason: collision with root package name */
    public Object f6886l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6887m;

    /* renamed from: n, reason: collision with root package name */
    public Object f6888n;

    public w(C0747hn c0747hn, C0264Cd c0264Cd) {
        this.f6885k = 5;
        this.f6888n = c0747hn;
        this.f6886l = c0264Cd;
        this.f6887m = false;
    }

    public static w b(Context context) {
        if (f6884o == null) {
            synchronized (w.class) {
                try {
                    if (f6884o == null) {
                        f6884o = new w(context.getApplicationContext(), 0);
                    }
                } finally {
                }
            }
        }
        return f6884o;
    }

    public static /* bridge */ /* synthetic */ void r(w wVar) {
        synchronized (wVar.f6886l) {
            try {
                C0767i6 c0767i6 = (C0767i6) wVar.f6888n;
                if (c0767i6 == null) {
                    return;
                }
                c0767i6.k();
                wVar.f6888n = null;
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(o1.c cVar) {
        boolean z5 = true;
        if (cVar == null) {
            return true;
        }
        boolean remove = ((Set) this.f6888n).remove(cVar);
        if (!((HashSet) this.f6886l).remove(cVar) && !remove) {
            z5 = false;
        }
        if (z5) {
            cVar.clear();
        }
        return z5;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.r, v0.d, java.lang.Object] */
    public void c() {
        ?? r02 = this.f6888n;
        androidx.lifecycle.t u4 = r02.u();
        if (u4.f6293c == EnumC0210m.f6283l) {
            u4.a(new Recreator(r02));
            final D d6 = (D) this.f6886l;
            d6.getClass();
            if (!d6.f6959a) {
                u4.a(new androidx.lifecycle.p() { // from class: v0.a
                    @Override // androidx.lifecycle.p
                    public final void a(r rVar, EnumC0209l enumC0209l) {
                        D d7 = D.this;
                        I4.d.e(d7, "this$0");
                        if (enumC0209l == EnumC0209l.ON_START) {
                            d7.f6961c = true;
                        } else if (enumC0209l == EnumC0209l.ON_STOP) {
                            d7.f6961c = false;
                        }
                    }
                });
                d6.f6959a = true;
                this.f6887m = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.r, java.lang.Object] */
    public void d(Bundle bundle) {
        Bundle bundle2;
        if (!this.f6887m) {
            c();
        }
        androidx.lifecycle.t u4 = this.f6888n.u();
        if (u4.f6293c.compareTo(EnumC0210m.f6285n) < 0) {
            D d6 = (D) this.f6886l;
            if (d6.f6959a) {
                if (!d6.f6960b) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    d6.e = bundle2;
                    d6.f6960b = true;
                    return;
                }
                throw new IllegalStateException("SavedStateRegistry was already restored.");
            }
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + u4.f6293c).toString());
    }

    public void e(Bundle bundle) {
        D d6 = (D) this.f6886l;
        d6.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) d6.e;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C1979f c1979f = (C1979f) d6.f6962d;
        c1979f.getClass();
        C1977d c1977d = new C1977d(c1979f);
        c1979f.f23245m.put(c1977d, Boolean.FALSE);
        while (c1977d.hasNext()) {
            Map.Entry entry = (Map.Entry) c1977d.next();
            bundle2.putBundle((String) entry.getKey(), ((InterfaceC2165c) entry.getValue()).a());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public Activity f() {
        synchronized (this.f6888n) {
            try {
                K5 k5 = (K5) this.f6886l;
                if (k5 != null) {
                    return k5.f9031k;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void g(int i6) {
        if (this.f6887m) {
            return;
        }
        this.f6887m = true;
        q(new A0(i6, "Error from: " + ((C0747hn) this.f6888n).f12392a + ", code: " + i6, "undefined", null, null));
    }

    public void h(r2.i iVar) {
        synchronized (this.f6888n) {
            try {
                if (((ArrayDeque) this.f6886l) == null) {
                    this.f6886l = new ArrayDeque();
                }
                ((ArrayDeque) this.f6886l).add(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Application i() {
        synchronized (this.f6888n) {
            K5 k5 = (K5) this.f6886l;
            if (k5 != null) {
                return k5.f9032l;
            }
            return null;
        }
    }

    public synchronized void j(A0 a02) {
        if (this.f6887m) {
            return;
        }
        this.f6887m = true;
        q(a02);
    }

    public void k(r2.l lVar) {
        r2.i iVar;
        synchronized (this.f6888n) {
            if (((ArrayDeque) this.f6886l) != null && !this.f6887m) {
                this.f6887m = true;
                while (true) {
                    synchronized (this.f6888n) {
                        try {
                            iVar = (r2.i) ((ArrayDeque) this.f6886l).poll();
                            if (iVar == null) {
                                this.f6887m = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    iVar.f(lVar);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f6886l;
        interfaceC1320ur.g(true);
        RunnableC1496yr runnableC1496yr = (RunnableC1496yr) this.f6888n;
        runnableC1496yr.a(interfaceC1320ur);
        if (this.f6887m) {
            runnableC1496yr.h();
        }
    }

    public synchronized void m(int i6, String str) {
        try {
            if (this.f6887m) {
                return;
            }
            this.f6887m = true;
            if (str == null) {
                str = "Error from: " + ((C0747hn) this.f6888n).f12392a + ", code: " + i6;
            }
            q(new A0(i6, str, "undefined", null, null));
        } catch (Throwable th) {
            throw th;
        }
    }

    public void n(L5 l5) {
        synchronized (this.f6888n) {
            try {
                if (((K5) this.f6886l) == null) {
                    this.f6886l = new K5();
                }
                ((K5) this.f6886l).a(l5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void o() {
        ((C0264Cd) this.f6886l).b(null);
    }

    public void p(Context context) {
        Application application;
        synchronized (this.f6888n) {
            try {
                if (!this.f6887m) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = context;
                    }
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                    } else {
                        application = null;
                    }
                    if (application == null) {
                        E1.k.h("Can not cast Context to Application");
                        return;
                    }
                    if (((K5) this.f6886l) == null) {
                        this.f6886l = new K5();
                    }
                    K5 k5 = (K5) this.f6886l;
                    if (!k5.f9039s) {
                        application.registerActivityLifecycleCallbacks(k5);
                        if (context instanceof Activity) {
                            k5.c((Activity) context);
                        }
                        k5.f9032l = application;
                        k5.f9040t = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14462J0)).longValue();
                        k5.f9039s = true;
                    }
                    this.f6887m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void q(A0 a02) {
        int i6 = 1;
        if (true == ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14505Q4)).booleanValue()) {
            i6 = 3;
        }
        ((C0264Cd) this.f6886l).c(new C0790in(i6, a02));
    }

    public void s(L5 l5) {
        synchronized (this.f6888n) {
            try {
                K5 k5 = (K5) this.f6886l;
                if (k5 == null) {
                    return;
                }
                k5.b(l5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.f6885k) {
            case 1:
                return super.toString() + "{numRequests=" + ((Set) this.f6888n).size() + ", isPaused=" + this.f6887m + "}";
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.f6886l;
        if (interfaceC1320ur.k()) {
            interfaceC1320ur.f(th);
            interfaceC1320ur.g(false);
            RunnableC1496yr runnableC1496yr = (RunnableC1496yr) this.f6888n;
            runnableC1496yr.a(interfaceC1320ur);
            if (this.f6887m) {
                runnableC1496yr.h();
            }
        }
    }

    public w(RunnableC1496yr runnableC1496yr, InterfaceC1320ur interfaceC1320ur, boolean z5) {
        this.f6885k = 6;
        this.f6888n = runnableC1496yr;
        this.f6886l = interfaceC1320ur;
        this.f6887m = z5;
    }

    public w(int i6) {
        this.f6885k = i6;
        switch (i6) {
            case 2:
                this.f6888n = new Object();
                this.f6886l = null;
                this.f6887m = false;
                return;
            case 3:
            case 5:
            case 6:
            default:
                this.f6888n = Collections.newSetFromMap(new WeakHashMap());
                this.f6886l = new HashSet();
                return;
            case 4:
                this.f6886l = E1.c.f1058b;
                return;
            case 7:
                this.f6888n = new ArrayList();
                this.f6886l = Lx.f9265b;
                this.f6887m = false;
                return;
            case 8:
                this.f6888n = new Object();
                return;
        }
    }

    public w(InterfaceC2166d interfaceC2166d) {
        this.f6885k = 9;
        this.f6888n = interfaceC2166d;
        this.f6886l = new D();
    }

    public w(Context context, int i6) {
        Object vVar;
        this.f6885k = i6;
        switch (i6) {
            case 3:
                this.f6886l = new Object();
                return;
            case 4:
                ExecutorService executorService = E1.c.f1058b;
                this.f6886l = executorService;
                executorService.execute(new Rv(6, this, context));
                return;
            default:
                this.f6886l = new HashSet();
                Z0.l lVar = new Z0.l(new r(context, 0));
                s sVar = new s(this);
                if (Build.VERSION.SDK_INT >= 24) {
                    vVar = new V0.b(lVar, sVar);
                } else {
                    vVar = new v(context, lVar, sVar);
                }
                this.f6888n = vVar;
                return;
        }
    }
}
