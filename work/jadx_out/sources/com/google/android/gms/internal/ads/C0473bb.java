package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.bb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0473bb extends AbstractC1379w5 implements InterfaceC0516cb {
    public C0473bb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0516cb
    public final void q(B1.A0 a02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, a02);
        s2(Q5, 3);
    }
}
