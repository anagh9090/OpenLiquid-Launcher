package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import d2.InterfaceC1722a;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class A8 extends AbstractC1379w5 implements C8 {
    public A8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate", 0);
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final InterfaceC1722a E(String str) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        return AbstractC1854a.k(f0(Q5, 2));
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final void H1(d2.b bVar, int i6) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, bVar);
        Q5.writeInt(i6);
        s2(Q5, 5);
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final void N1(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 3);
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final void Q0(InterfaceC1382w8 interfaceC1382w8) {
        Parcel Q5 = Q();
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        Q5.writeStrongBinder(null);
        s2(Q5, 8);
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final void d2(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 6);
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final void p0(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 9);
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final void z0(InterfaceC1722a interfaceC1722a, String str) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 1);
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final void z2(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 7);
    }
}
