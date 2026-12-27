package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class Z5 extends AbstractC1379w5 implements InterfaceC0417a6 {
    @Override // com.google.android.gms.internal.ads.InterfaceC0417a6
    public final void F1(B1.A0 a02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, a02);
        s2(Q5, 3);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0417a6
    public final void K2(Y5 y5) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, y5);
        s2(Q5, 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0417a6
    public final void v(int i6) {
        Parcel Q5 = Q();
        Q5.writeInt(i6);
        s2(Q5, 2);
    }
}
