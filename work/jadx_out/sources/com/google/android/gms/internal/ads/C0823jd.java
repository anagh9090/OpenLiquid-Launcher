package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.jd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0823jd extends AbstractC1379w5 implements InterfaceC0911ld {
    public C0823jd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0911ld
    public final void T2(InterfaceC1722a interfaceC1722a, C1087pd c1087pd, InterfaceC0781id interfaceC0781id) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, c1087pd);
        AbstractC1467y5.e(Q5, interfaceC0781id);
        s2(Q5, 1);
    }
}
