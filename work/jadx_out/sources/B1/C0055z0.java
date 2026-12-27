package B1;

import android.os.RemoteException;
import u1.AbstractC2145a;
import u1.C2153i;

/* renamed from: B1.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0055z0 extends AbstractC2145a {

    /* renamed from: k, reason: collision with root package name */
    public final Object f463k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public AbstractC2145a f464l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B0 f465m;

    public C0055z0(B0 b02) {
        this.f465m = b02;
    }

    @Override // u1.AbstractC2145a
    public final void a() {
        synchronized (this.f463k) {
            try {
                AbstractC2145a abstractC2145a = this.f464l;
                if (abstractC2145a != null) {
                    abstractC2145a.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u1.AbstractC2145a
    public final void b(C2153i c2153i) {
        B0 b02 = this.f465m;
        m2.h hVar = (m2.h) b02.f296c;
        J j6 = (J) b02.f300i;
        InterfaceC0045u0 interfaceC0045u0 = null;
        if (j6 != null) {
            try {
                interfaceC0045u0 = j6.l();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            }
        }
        hVar.h0(interfaceC0045u0);
        synchronized (this.f463k) {
            try {
                AbstractC2145a abstractC2145a = this.f464l;
                if (abstractC2145a != null) {
                    abstractC2145a.b(c2153i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u1.AbstractC2145a
    public final void e() {
        synchronized (this.f463k) {
            try {
                AbstractC2145a abstractC2145a = this.f464l;
                if (abstractC2145a != null) {
                    abstractC2145a.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u1.AbstractC2145a
    public final void f() {
        B0 b02 = this.f465m;
        m2.h hVar = (m2.h) b02.f296c;
        J j6 = (J) b02.f300i;
        InterfaceC0045u0 interfaceC0045u0 = null;
        if (j6 != null) {
            try {
                interfaceC0045u0 = j6.l();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            }
        }
        hVar.h0(interfaceC0045u0);
        synchronized (this.f463k) {
            try {
                AbstractC2145a abstractC2145a = this.f464l;
                if (abstractC2145a != null) {
                    abstractC2145a.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u1.AbstractC2145a
    public final void j() {
        synchronized (this.f463k) {
            try {
                AbstractC2145a abstractC2145a = this.f464l;
                if (abstractC2145a != null) {
                    abstractC2145a.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u1.AbstractC2145a
    public final void y() {
        synchronized (this.f463k) {
            try {
                AbstractC2145a abstractC2145a = this.f464l;
                if (abstractC2145a != null) {
                    abstractC2145a.y();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
