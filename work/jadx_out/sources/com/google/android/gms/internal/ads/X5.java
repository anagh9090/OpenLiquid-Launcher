package com.google.android.gms.internal.ads;

import B1.InterfaceC0039r0;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* loaded from: classes.dex */
public final class X5 extends AbstractC1379w5 implements Y5 {
    @Override // com.google.android.gms.internal.ads.Y5
    public final InterfaceC0039r0 c() {
        Parcel f0 = f0(Q(), 5);
        InterfaceC0039r0 G32 = Bh.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // com.google.android.gms.internal.ads.Y5
    public final void t0(InterfaceC1722a interfaceC1722a, InterfaceC0548d6 interfaceC0548d6) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0548d6);
        s2(Q5, 4);
    }
}
