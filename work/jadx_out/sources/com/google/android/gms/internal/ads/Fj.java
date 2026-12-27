package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0043t0;
import B1.C0047v0;
import B1.InterfaceC0045u0;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class Fj extends AbstractBinderC0043t0 {

    /* renamed from: k, reason: collision with root package name */
    public final Object f8208k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0045u0 f8209l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC0326Ma f8210m;

    public Fj(InterfaceC0045u0 interfaceC0045u0, InterfaceC0326Ma interfaceC0326Ma) {
        this.f8209l = interfaceC0045u0;
        this.f8210m = interfaceC0326Ma;
    }

    @Override // B1.InterfaceC0045u0
    public final void V(boolean z5) {
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final float a() {
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final float c() {
        InterfaceC0326Ma interfaceC0326Ma = this.f8210m;
        if (interfaceC0326Ma != null) {
            return interfaceC0326Ma.h();
        }
        return 0.0f;
    }

    @Override // B1.InterfaceC0045u0
    public final C0047v0 d() {
        synchronized (this.f8208k) {
            try {
                InterfaceC0045u0 interfaceC0045u0 = this.f8209l;
                if (interfaceC0045u0 != null) {
                    return interfaceC0045u0.d();
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B1.InterfaceC0045u0
    public final int g() {
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final float h() {
        InterfaceC0326Ma interfaceC0326Ma = this.f8210m;
        if (interfaceC0326Ma != null) {
            return interfaceC0326Ma.g();
        }
        return 0.0f;
    }

    @Override // B1.InterfaceC0045u0
    public final void k() {
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final void l() {
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final void m() {
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final boolean n() {
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final boolean p() {
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final void r3(C0047v0 c0047v0) {
        synchronized (this.f8208k) {
            try {
                InterfaceC0045u0 interfaceC0045u0 = this.f8209l;
                if (interfaceC0045u0 != null) {
                    interfaceC0045u0.r3(c0047v0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B1.InterfaceC0045u0
    public final boolean u() {
        throw new RemoteException();
    }
}
