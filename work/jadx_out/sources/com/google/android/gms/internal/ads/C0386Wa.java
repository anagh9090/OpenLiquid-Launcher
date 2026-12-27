package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Wa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0386Wa extends AbstractC1379w5 implements InterfaceC0392Xa {
    public C0386Wa(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0392Xa
    public final void q(B1.A0 a02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, a02);
        s2(Q5, 3);
    }
}
