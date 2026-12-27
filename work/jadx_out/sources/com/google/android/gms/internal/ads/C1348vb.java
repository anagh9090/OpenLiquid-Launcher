package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.vb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1348vb extends AbstractC1379w5 implements InterfaceC1392wb {
    public C1348vb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    public final void O2(InterfaceC1722a interfaceC1722a, C1.a aVar) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, aVar);
        s2(Q5, 6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    public final void g() {
        s2(Q(), 3);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    public final void g2(String[] strArr, int[] iArr, InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        Q5.writeStringArray(strArr);
        Q5.writeIntArray(iArr);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    public final void l0(Intent intent) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, intent);
        s2(Q5, 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1392wb
    public final void q0(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 4);
    }
}
