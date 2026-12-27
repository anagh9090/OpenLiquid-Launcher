package com.google.android.gms.internal.ads;

import B1.InterfaceC0030m0;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.rq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1187rq implements N1.a, Vh, Hh, Eh, Mh, InterfaceC0610ei, InterfaceC0793iq, Ri {

    /* renamed from: k, reason: collision with root package name */
    public final Uq f14014k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReference f14015l = new AtomicReference();

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference f14016m = new AtomicReference();

    /* renamed from: n, reason: collision with root package name */
    public final AtomicReference f14017n = new AtomicReference();

    /* renamed from: o, reason: collision with root package name */
    public final AtomicReference f14018o = new AtomicReference();

    /* renamed from: p, reason: collision with root package name */
    public final AtomicReference f14019p = new AtomicReference();

    /* renamed from: q, reason: collision with root package name */
    public final AtomicReference f14020q = new AtomicReference();

    /* renamed from: r, reason: collision with root package name */
    public final AtomicReference f14021r = new AtomicReference();

    public C1187rq(Uq uq) {
        this.f14014k = uq;
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void a() {
        Object obj = this.f14018o.get();
        if (obj != null) {
            try {
                C1261tc c1261tc = (C1261tc) obj;
                c1261tc.s2(c1261tc.Q(), 8);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final void a0() {
        Object obj = this.f14016m.get();
        if (obj != null) {
            try {
                ((InterfaceC0316Kc) obj).h();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = this.f14018o.get();
        if (obj2 != null) {
            try {
                C1261tc c1261tc = (C1261tc) obj2;
                c1261tc.s2(c1261tc.Q(), 1);
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void b() {
        Object obj = this.f14018o.get();
        if (obj != null) {
            try {
                C1261tc c1261tc = (C1261tc) obj;
                c1261tc.s2(c1261tc.Q(), 6);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void c() {
        Object obj = this.f14018o.get();
        if (obj != null) {
            try {
                C1261tc c1261tc = (C1261tc) obj;
                c1261tc.s2(c1261tc.Q(), 3);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // N1.a
    public final void e() {
        K.p(this.f14015l, new Si(27, (byte) 0));
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void f() {
        Yi yi = this.f14014k.f10472a;
        if (yi != null) {
            C1039oG c1039oG = (C1039oG) yi.f11062l;
            synchronized (c1039oG) {
                c1039oG.f13366k = 1;
                c1039oG.f();
            }
        }
        Object obj = this.f14017n.get();
        if (obj != null) {
            try {
                ((InterfaceC0291Gc) obj).h();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = this.f14018o.get();
        if (obj2 != null) {
            try {
                C1261tc c1261tc = (C1261tc) obj2;
                c1261tc.s2(c1261tc.Q(), 4);
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void j(BinderC1130qc binderC1130qc, String str, String str2) {
        Object obj = this.f14017n.get();
        String str3 = binderC1130qc.f13831k;
        int i6 = binderC1130qc.f13832l;
        if (obj != null) {
            try {
                ((InterfaceC0291Gc) obj).p1(new BinderC0346Pc(str3, i6));
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = this.f14019p.get();
        if (obj2 != null) {
            try {
                C0322Lc c0322Lc = (C0322Lc) obj2;
                BinderC0346Pc binderC0346Pc = new BinderC0346Pc(str3, i6);
                Parcel Q5 = c0322Lc.Q();
                AbstractC1467y5.e(Q5, binderC0346Pc);
                Q5.writeString(str);
                Q5.writeString(str2);
                c0322Lc.s2(Q5, 2);
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
        Object obj3 = this.f14018o.get();
        if (obj3 != null) {
            try {
                C1261tc c1261tc = (C1261tc) obj3;
                Parcel Q6 = c1261tc.Q();
                AbstractC1467y5.e(Q6, binderC1130qc);
                c1261tc.s2(Q6, 5);
            } catch (RemoteException e6) {
                E1.k.i("#007 Could not call remote method.", e6);
            } catch (NullPointerException unused3) {
                E1.k.j(5);
            }
        }
        Object obj4 = this.f14020q.get();
        if (obj4 != null) {
            try {
                C1217sc c1217sc = (C1217sc) obj4;
                Parcel Q7 = c1217sc.Q();
                AbstractC1467y5.e(Q7, binderC1130qc);
                Q7.writeString(str);
                Q7.writeString(str2);
                c1217sc.s2(Q7, 2);
            } catch (RemoteException e7) {
                E1.k.i("#007 Could not call remote method.", e7);
            } catch (NullPointerException unused4) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void j0() {
        K.p(this.f14017n, new Si(28, (byte) 0));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0610ei
    public final void l(B1.Z0 z02) {
        Object obj = this.f14021r.get();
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
        AtomicReference atomicReference = this.f14017n;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((InterfaceC0291Gc) obj).N2(a02);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((InterfaceC0291Gc) obj2).j0(a02.f289k);
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void r() {
        AtomicReference atomicReference = this.f14017n;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((InterfaceC0291Gc) obj).i();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = this.f14018o.get();
        if (obj2 != null) {
            try {
                C1261tc c1261tc = (C1261tc) obj2;
                c1261tc.s2(c1261tc.Q(), 2);
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 != null) {
            try {
                ((InterfaceC0291Gc) obj3).c();
            } catch (RemoteException e6) {
                E1.k.i("#007 Could not call remote method.", e6);
            } catch (NullPointerException unused3) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void v0() {
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final void z0(B1.A0 a02) {
        int i6 = a02.f289k;
        AtomicReference atomicReference = this.f14016m;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((InterfaceC0316Kc) obj).q(a02);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            } catch (NullPointerException unused) {
                E1.k.j(5);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((InterfaceC0316Kc) obj2).D(i6);
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            } catch (NullPointerException unused2) {
                E1.k.j(5);
            }
        }
        Object obj3 = this.f14018o.get();
        if (obj3 != null) {
            try {
                C1261tc c1261tc = (C1261tc) obj3;
                Parcel Q5 = c1261tc.Q();
                Q5.writeInt(i6);
                c1261tc.s2(Q5, 7);
            } catch (RemoteException e6) {
                E1.k.i("#007 Could not call remote method.", e6);
            } catch (NullPointerException unused3) {
                E1.k.j(5);
            }
        }
    }
}
