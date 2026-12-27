package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import B1.InterfaceC0030m0;
import B1.InterfaceC0050x;
import B1.InterfaceC0054z;
import android.os.RemoteException;
import android.util.Pair;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v1.InterfaceC2168b;

/* loaded from: classes.dex */
public final class Ao implements InterfaceC2168b, InterfaceC0828ji, Vh, Hh, Oh, InterfaceC0005a, Eh, InterfaceC0610ei, Mh, Ri {

    /* renamed from: s, reason: collision with root package name */
    public final C0875kl f7232s;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicReference f7224k = new AtomicReference();

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReference f7225l = new AtomicReference();

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference f7226m = new AtomicReference();

    /* renamed from: n, reason: collision with root package name */
    public final AtomicReference f7227n = new AtomicReference();

    /* renamed from: o, reason: collision with root package name */
    public final AtomicReference f7228o = new AtomicReference();

    /* renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f7229p = new AtomicBoolean(true);

    /* renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f7230q = new AtomicBoolean(false);

    /* renamed from: r, reason: collision with root package name */
    public final AtomicBoolean f7231r = new AtomicBoolean(false);

    /* renamed from: t, reason: collision with root package name */
    public final ArrayBlockingQueue f7233t = new ArrayBlockingQueue(((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.V7)).intValue());

    public Ao(C0875kl c0875kl) {
        this.f7232s = c0875kl;
    }

    public final void B() {
        if (this.f7230q.get() && this.f7231r.get()) {
            ArrayBlockingQueue arrayBlockingQueue = this.f7233t;
            Iterator it = arrayBlockingQueue.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object obj = this.f7225l.get();
                if (obj != null) {
                    try {
                        ((B1.O) obj).X1((String) pair.first, (String) pair.second);
                    } catch (RemoteException e) {
                        E1.k.i("#007 Could not call remote method.", e);
                    } catch (NullPointerException unused) {
                        E1.k.j(5);
                    }
                }
            }
            arrayBlockingQueue.clear();
            this.f7229p.set(false);
        }
    }

    @Override // v1.InterfaceC2168b
    public final synchronized void K(String str, String str2) {
        if (this.f7229p.get()) {
            if (!this.f7233t.offer(new Pair(str, str2))) {
                E1.k.d("The queue for app events is full, dropping the new event.");
                C0875kl c0875kl = this.f7232s;
                if (c0875kl != null) {
                    C1049oj a6 = c0875kl.a();
                    a6.p("action", "dae_action");
                    a6.p("dae_name", str);
                    a6.p("dae_data", str2);
                    a6.q();
                    return;
                }
            }
            return;
        }
        Object obj = this.f7225l.get();
        if (obj != null) {
            try {
                ((B1.O) obj).X1(str, str2);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void a() {
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final synchronized void a0() {
        Object obj = this.f7224k.get();
        if (obj != null) {
            try {
                ((InterfaceC0050x) obj).d();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = this.f7227n.get();
        if (obj2 != null) {
            try {
                ((InterfaceC0054z) obj2).r();
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
        this.f7231r.set(true);
        B();
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void b() {
        Object obj = this.f7224k.get();
        if (obj != null) {
            try {
                ((InterfaceC0050x) obj).g();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void c() {
    }

    public final synchronized InterfaceC0050x e() {
        return (InterfaceC0050x) this.f7224k.get();
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void f() {
        K.p(this.f7224k, new Si(20, (byte) 0));
        K.p(this.f7228o, new Si(21, (byte) 0));
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void j0() {
        Object obj;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O9)).booleanValue() && (obj = this.f7224k.get()) != null) {
            try {
                ((InterfaceC0050x) obj).r();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = this.f7228o.get();
        if (obj2 != null) {
            try {
                ((B1.U) obj2).b();
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k(Eq eq) {
        this.f7229p.set(true);
        this.f7231r.set(false);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0610ei
    public final void l(B1.Z0 z02) {
        Object obj = this.f7226m.get();
        if (obj != null) {
            try {
                ((InterfaceC0030m0) obj).G0(z02);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Mh
    public final void p(B1.A0 a02) {
        Object obj = this.f7228o.get();
        if (obj != null) {
            try {
                ((B1.U) obj).d0(a02);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void r() {
        Object obj = this.f7224k.get();
        if (obj != null) {
            try {
                ((InterfaceC0050x) obj).i();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        AtomicReference atomicReference = this.f7228o;
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((B1.U) obj2).c();
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 != null) {
            try {
                ((B1.U) obj3).a();
            } catch (RemoteException e6) {
                E1.k.i("#007 Could not call remote method.", e6);
            } catch (NullPointerException unused3) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Oh
    public final void s() {
        K.p(this.f7224k, new Si(19, (byte) 0));
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void v0() {
        Object obj = this.f7224k.get();
        if (obj != null) {
            try {
                ((InterfaceC0050x) obj).k();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    public final void w(B1.O o5) {
        this.f7225l.set(o5);
        this.f7230q.set(true);
        B();
    }

    @Override // B1.InterfaceC0005a
    public final void y() {
        Object obj;
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O9)).booleanValue() && (obj = this.f7224k.get()) != null) {
            try {
                ((InterfaceC0050x) obj).r();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final void z0(B1.A0 a02) {
        AtomicReference atomicReference = this.f7224k;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((InterfaceC0050x) obj).q(a02);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((InterfaceC0050x) obj2).D(a02.f289k);
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
        Object obj3 = this.f7227n.get();
        if (obj3 != null) {
            try {
                ((InterfaceC0054z) obj3).I0(a02);
            } catch (RemoteException e6) {
                E1.k.i("#007 Could not call remote method.", e6);
            } catch (NullPointerException unused3) {
                E1.k.j(5);
            }
        }
        this.f7229p.set(false);
        this.f7233t.clear();
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void j(BinderC1130qc binderC1130qc, String str, String str2) {
    }
}
