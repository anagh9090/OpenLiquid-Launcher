package com.google.android.gms.internal.ads;

import W1.AbstractC0140e;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.internal.ads.Wb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0387Wb extends AbstractC0140e {
    @Override // W1.AbstractC0140e
    public final IInterface p(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsService");
        if (queryLocalInterface instanceof InterfaceC0604ec) {
            return (InterfaceC0604ec) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.request.IAdsService", 0);
    }

    @Override // W1.AbstractC0140e
    public final String v() {
        return "com.google.android.gms.ads.internal.request.IAdsService";
    }

    @Override // W1.AbstractC0140e
    public final String w() {
        return "com.google.android.gms.ads.service.ADS";
    }
}
