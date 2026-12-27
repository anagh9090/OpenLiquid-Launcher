package com.google.android.gms.internal.ads;

import B1.InterfaceC0030m0;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class Vp implements Hh, InterfaceC0436ai, InterfaceC0793iq, D1.j, InterfaceC0610ei, Mh, Ri {

    /* renamed from: k, reason: collision with root package name */
    public final Uq f10726k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReference f10727l = new AtomicReference();

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference f10728m = new AtomicReference();

    /* renamed from: n, reason: collision with root package name */
    public final AtomicReference f10729n = new AtomicReference();

    /* renamed from: o, reason: collision with root package name */
    public final AtomicReference f10730o = new AtomicReference();

    /* renamed from: p, reason: collision with root package name */
    public final AtomicReference f10731p = new AtomicReference();

    /* renamed from: q, reason: collision with root package name */
    public final AtomicReference f10732q = new AtomicReference();

    /* renamed from: r, reason: collision with root package name */
    public Vp f10733r = null;

    public Vp(Uq uq) {
        this.f10726k = uq;
    }

    @Override // D1.j
    public final void O() {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.O();
        } else {
            K.p(this.f10731p, new Si(23, (byte) 0));
        }
    }

    @Override // D1.j
    public final void U2(int i6) {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.U2(i6);
            return;
        }
        Object obj = this.f10731p.get();
        if (obj != null) {
            try {
                ((D1.j) obj).U2(i6);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    public final void a() {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.a();
            return;
        }
        Yi yi = this.f10726k.f10472a;
        if (yi != null) {
            C1039oG c1039oG = (C1039oG) yi.f11062l;
            synchronized (c1039oG) {
                c1039oG.f13366k = 1;
                c1039oG.f();
            }
        }
        if (this.f10728m.get() != null) {
            try {
                throw new ClassCastException();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj = this.f10729n.get();
        if (obj != null) {
            try {
                ((InterfaceC0548d6) obj).r();
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
    }

    public final void b(BinderC1353vg binderC1353vg) {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.b(binderC1353vg);
            return;
        }
        Object obj = this.f10727l.get();
        if (obj != null) {
            try {
                ((InterfaceC0417a6) obj).K2(binderC1353vg);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // D1.j
    public final void d3() {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.d3();
        } else {
            K.p(this.f10731p, new Si(25, (byte) 0));
        }
    }

    @Override // D1.j
    public final void f0() {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.f0();
            return;
        }
        Object obj = this.f10731p.get();
        if (obj != null) {
            try {
                ((D1.j) obj).f0();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        AtomicReference atomicReference = this.f10729n;
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((InterfaceC0548d6) obj2).c();
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 != null) {
            try {
                ((InterfaceC0548d6) obj3).a();
            } catch (RemoteException e6) {
                E1.k.i("#007 Could not call remote method.", e6);
            } catch (NullPointerException unused3) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0436ai
    public final void h() {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.h();
        } else {
            K.p(this.f10730o, new Si(24, (byte) 0));
        }
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void j0() {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.j0();
            return;
        }
        Object obj = this.f10729n.get();
        if (obj != null) {
            try {
                ((InterfaceC0548d6) obj).b();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0610ei
    public final void l(B1.Z0 z02) {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.l(z02);
            return;
        }
        Object obj = this.f10732q.get();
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
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.p(a02);
            return;
        }
        Object obj = this.f10729n.get();
        if (obj != null) {
            try {
                ((InterfaceC0548d6) obj).d0(a02);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void v0() {
    }

    @Override // D1.j
    public final void v2() {
    }

    @Override // D1.j
    public final void w3() {
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final void z0(B1.A0 a02) {
        Vp vp = this.f10733r;
        if (vp != null) {
            vp.z0(a02);
            return;
        }
        AtomicReference atomicReference = this.f10727l;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((InterfaceC0417a6) obj).F1(a02);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((InterfaceC0417a6) obj2).v(a02.f289k);
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
    }
}
