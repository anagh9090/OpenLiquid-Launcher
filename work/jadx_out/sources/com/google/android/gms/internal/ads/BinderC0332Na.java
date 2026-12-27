package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0043t0;
import B1.C0047v0;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.Na, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0332Na extends AbstractBinderC0043t0 {

    /* renamed from: k, reason: collision with root package name */
    public final Object f9453k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public volatile C0047v0 f9454l;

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
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final C0047v0 d() {
        C0047v0 c0047v0;
        synchronized (this.f9453k) {
            c0047v0 = this.f9454l;
        }
        return c0047v0;
    }

    @Override // B1.InterfaceC0045u0
    public final int g() {
        throw new RemoteException();
    }

    @Override // B1.InterfaceC0045u0
    public final float h() {
        throw new RemoteException();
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
        synchronized (this.f9453k) {
            this.f9454l = c0047v0;
        }
    }

    @Override // B1.InterfaceC0045u0
    public final boolean u() {
        throw new RemoteException();
    }
}
