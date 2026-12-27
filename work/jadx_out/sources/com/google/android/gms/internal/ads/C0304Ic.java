package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Ic, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0304Ic extends AbstractC1379w5 implements InterfaceC0316Kc {
    public C0304Ic(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0316Kc
    public final void D(int i6) {
        Parcel Q5 = Q();
        Q5.writeInt(i6);
        s2(Q5, 2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0316Kc
    public final void h() {
        s2(Q(), 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0316Kc
    public final void q(B1.A0 a02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, a02);
        s2(Q5, 3);
    }
}
