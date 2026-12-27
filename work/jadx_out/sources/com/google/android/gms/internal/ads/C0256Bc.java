package com.google.android.gms.internal.ads;

import B1.InterfaceC0039r0;
import android.os.IBinder;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.Bc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0256Bc extends AbstractC1379w5 implements InterfaceC0270Dc {
    public C0256Bc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final void Y(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final void Z0(InterfaceC0291Gc interfaceC0291Gc) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC0291Gc);
        s2(Q5, 2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final void Z1(B1.V0 v02, InterfaceC0316Kc interfaceC0316Kc) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC0316Kc);
        s2(Q5, 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final InterfaceC0039r0 f() {
        Parcel f0 = f0(Q(), 12);
        InterfaceC0039r0 G32 = Bh.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0270Dc
    public final void x2(B1.V0 v02, InterfaceC0316Kc interfaceC0316Kc) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC0316Kc);
        s2(Q5, 14);
    }
}
