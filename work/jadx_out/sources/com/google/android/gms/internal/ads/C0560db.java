package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.db, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0560db extends AbstractC1379w5 implements InterfaceC0603eb {
    public C0560db(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0603eb
    public final void q(B1.A0 a02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, a02);
        s2(Q5, 4);
    }
}
