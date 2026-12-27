package B1;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.C0922lo;
import com.google.android.gms.internal.ads.C1465y3;
import com.google.android.gms.internal.ads.E3;
import com.google.android.gms.internal.ads.I3;
import com.google.android.gms.internal.ads.I5;
import com.google.android.gms.internal.ads.O4;
import com.google.android.gms.internal.ads.T7;
import d2.InterfaceC1722a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import u1.AbstractC2152h;
import u1.C2149e;
import v1.InterfaceC2168b;

/* loaded from: classes.dex */
public final class B0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f294a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f295b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f296c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f297d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f298f;
    public Object[] g;

    /* renamed from: h, reason: collision with root package name */
    public Object f299h;

    /* renamed from: i, reason: collision with root package name */
    public Object f300i;

    /* renamed from: j, reason: collision with root package name */
    public Serializable f301j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f302k;

    public B0(P3.h hVar, C0922lo c0922lo) {
        O4 o42 = new O4(new Handler(Looper.getMainLooper()));
        this.f294a = new AtomicInteger();
        this.f295b = new HashSet();
        this.f296c = new PriorityBlockingQueue();
        this.f297d = new PriorityBlockingQueue();
        this.f300i = new ArrayList();
        this.f301j = new ArrayList();
        this.e = hVar;
        this.f298f = c0922lo;
        this.g = new E3[4];
        this.f302k = o42;
    }

    public static Y0 a(Context context, C2149e[] c2149eArr) {
        for (C2149e c2149e : c2149eArr) {
            if (c2149e.equals(C2149e.f24267j)) {
                return new Y0("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false);
            }
        }
        Y0 y02 = new Y0(context, c2149eArr);
        y02.f372t = false;
        return y02;
    }

    public void b(I3 i32) {
        i32.f8698r = this;
        synchronized (((HashSet) this.f295b)) {
            ((HashSet) this.f295b).add(i32);
        }
        i32.f8697q = Integer.valueOf(((AtomicInteger) this.f294a).incrementAndGet());
        i32.d("add-to-queue");
        c();
        ((PriorityBlockingQueue) this.f296c).add(i32);
    }

    public void c() {
        synchronized (((ArrayList) this.f301j)) {
            try {
                Iterator it = ((ArrayList) this.f301j).iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        C1465y3 c1465y3 = (C1465y3) this.f299h;
        if (c1465y3 != null) {
            c1465y3.f15505n = true;
            c1465y3.interrupt();
        }
        E3[] e3Arr = (E3[]) this.g;
        for (int i6 = 0; i6 < 4; i6++) {
            E3 e32 = e3Arr[i6];
            if (e32 != null) {
                e32.f7873n = true;
                e32.interrupt();
            }
        }
        C1465y3 c1465y32 = new C1465y3((PriorityBlockingQueue) this.f296c, (PriorityBlockingQueue) this.f297d, (P3.h) this.e, (O4) this.f302k);
        this.f299h = c1465y32;
        c1465y32.start();
        for (int i7 = 0; i7 < 4; i7++) {
            E3 e33 = new E3((PriorityBlockingQueue) this.f297d, (C0922lo) this.f298f, (P3.h) this.e, (O4) this.f302k);
            ((E3[]) this.g)[i7] = e33;
            e33.start();
        }
    }

    public void e(C0053y0 c0053y0) {
        J j6;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            J j7 = (J) this.f300i;
            AbstractC2152h abstractC2152h = (AbstractC2152h) this.f302k;
            if (j7 == null) {
                if (((C2149e[]) this.g) != null && ((String) this.f301j) != null) {
                    Context context = abstractC2152h.getContext();
                    Y0 a6 = a(context, (C2149e[]) this.g);
                    if ("search_v2".equals(a6.f363k)) {
                        j6 = (J) new C0019h(C0035p.f435f.f437b, context, a6, (String) this.f301j).d(context, false);
                    } else {
                        j6 = (J) new C0015f(C0035p.f435f.f437b, context, a6, (String) this.f301j, (BinderC1479ya) this.f294a).d(context, false);
                    }
                    this.f300i = j6;
                    j6.C1(new T0((C0055z0) this.f297d));
                    InterfaceC0005a interfaceC0005a = (InterfaceC0005a) this.e;
                    if (interfaceC0005a != null) {
                        ((J) this.f300i).Q1(new BinderC0037q(interfaceC0005a));
                    }
                    InterfaceC2168b interfaceC2168b = (InterfaceC2168b) this.f299h;
                    if (interfaceC2168b != null) {
                        ((J) this.f300i).D3(new I5(interfaceC2168b));
                    }
                    ((J) this.f300i).u0(new P0());
                    ((J) this.f300i).t3(false);
                    J j8 = (J) this.f300i;
                    if (j8 != null) {
                        try {
                            InterfaceC1722a m5 = j8.m();
                            if (m5 != null) {
                                if (((Boolean) T7.f10283f.t()).booleanValue()) {
                                    if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                                        E1.f.f1061b.post(new A1.d(1, this, m5));
                                    }
                                }
                                abstractC2152h.addView((View) d2.b.U2(m5));
                            }
                        } catch (RemoteException e) {
                            E1.k.i("#007 Could not call remote method.", e);
                        }
                    }
                } else {
                    throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");
                }
            }
            if (c0053y0 != null) {
                c0053y0.f462j = currentTimeMillis;
            }
            J j9 = (J) this.f300i;
            if (j9 != null) {
                X0 x02 = (X0) this.f295b;
                Context context2 = abstractC2152h.getContext();
                x02.getClass();
                j9.W2(X0.a(context2, c0053y0));
                return;
            }
            throw null;
        } catch (RemoteException e4) {
            E1.k.i("#007 Could not call remote method.", e4);
        }
    }

    public void f(InterfaceC0005a interfaceC0005a) {
        BinderC0037q binderC0037q;
        try {
            this.e = interfaceC0005a;
            J j6 = (J) this.f300i;
            if (j6 != null) {
                if (interfaceC0005a != null) {
                    binderC0037q = new BinderC0037q(interfaceC0005a);
                } else {
                    binderC0037q = null;
                }
                j6.Q1(binderC0037q);
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    public B0(AbstractC2152h abstractC2152h) {
        X0 x02 = X0.f362k;
        this.f294a = new BinderC1479ya();
        this.f296c = new m2.h(29);
        this.f297d = new C0055z0(this);
        this.f302k = abstractC2152h;
        this.f295b = x02;
        this.f300i = null;
        new AtomicBoolean(false);
    }
}
