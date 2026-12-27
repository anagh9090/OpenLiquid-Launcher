package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.Ab, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0248Ab extends AbstractC1379w5 implements InterfaceC0262Cb {
    public C0248Ab(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void A() {
        s2(Q(), 14);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void E0(Bundle bundle) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, bundle);
        s2(Q5, 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void L2(int i6, String[] strArr, int[] iArr) {
        Parcel Q5 = Q();
        Q5.writeInt(i6);
        Q5.writeStringArray(strArr);
        Q5.writeIntArray(iArr);
        s2(Q5, 15);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void c2(int i6, int i7, Intent intent) {
        Parcel Q5 = Q();
        Q5.writeInt(i6);
        Q5.writeInt(i7);
        AbstractC1467y5.c(Q5, intent);
        s2(Q5, 12);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void d() {
        s2(Q(), 10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void f1(Bundle bundle) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, bundle);
        Parcel f0 = f0(Q5, 6);
        if (f0.readInt() != 0) {
            bundle.readFromParcel(f0);
        }
        f0.recycle();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void n() {
        s2(Q(), 5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void o() {
        s2(Q(), 8);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void s() {
        s2(Q(), 4);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void t() {
        s2(Q(), 7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final boolean t2() {
        boolean z5;
        Parcel f0 = f0(Q(), 11);
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void u() {
        s2(Q(), 2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void w() {
        s2(Q(), 3);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void x0(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 13);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void z() {
        s2(Q(), 9);
    }
}
