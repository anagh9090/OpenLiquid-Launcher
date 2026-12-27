package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import B1.InterfaceC0044u;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class Co implements InterfaceC0005a, Ri {

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC0044u f7554k;

    @Override // com.google.android.gms.internal.ads.Ri
    public final synchronized void j0() {
        InterfaceC0044u interfaceC0044u = this.f7554k;
        if (interfaceC0044u != null) {
            try {
                interfaceC0044u.b();
            } catch (RemoteException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final synchronized void v0() {
    }

    @Override // B1.InterfaceC0005a
    public final synchronized void y() {
        InterfaceC0044u interfaceC0044u = this.f7554k;
        if (interfaceC0044u != null) {
            try {
                interfaceC0044u.b();
            } catch (RemoteException unused) {
                E1.k.j(5);
            }
        }
    }
}
