package com.google.android.gms.internal.ads;

import B1.InterfaceC0030m0;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class Bo implements InterfaceC0610ei {

    /* renamed from: k, reason: collision with root package name */
    public final AtomicReference f7391k = new AtomicReference();

    @Override // com.google.android.gms.internal.ads.InterfaceC0610ei
    public final void l(B1.Z0 z02) {
        Object obj = this.f7391k.get();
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
}
