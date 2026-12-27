package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0043t0;
import B1.InterfaceC0045u0;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.List;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.Ka, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0314Ka extends AbstractC1379w5 implements InterfaceC0326Ma {
    public C0314Ka(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final boolean C() {
        boolean z5;
        Parcel f0 = f0(Q(), 17);
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String F() {
        Parcel f0 = f0(Q(), 2);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final boolean I() {
        boolean z5;
        Parcel f0 = f0(Q(), 18);
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final void P0(InterfaceC1722a interfaceC1722a, InterfaceC1722a interfaceC1722a2, InterfaceC1722a interfaceC1722a3) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC1722a2);
        AbstractC1467y5.e(Q5, interfaceC1722a3);
        s2(Q5, 21);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final double a() {
        Parcel f0 = f0(Q(), 8);
        double readDouble = f0.readDouble();
        f0.recycle();
        return readDouble;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final float c() {
        Parcel f0 = f0(Q(), 23);
        float readFloat = f0.readFloat();
        f0.recycle();
        return readFloat;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final Bundle d() {
        Parcel f0 = f0(Q(), 16);
        Bundle bundle = (Bundle) AbstractC1467y5.a(f0, Bundle.CREATOR);
        f0.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final float g() {
        Parcel f0 = f0(Q(), 24);
        float readFloat = f0.readFloat();
        f0.recycle();
        return readFloat;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final float h() {
        Parcel f0 = f0(Q(), 25);
        float readFloat = f0.readFloat();
        f0.recycle();
        return readFloat;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final void h1(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 20);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC0045u0 i() {
        Parcel f0 = f0(Q(), 11);
        InterfaceC0045u0 G32 = AbstractBinderC0043t0.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1250t8 k() {
        Parcel f0 = f0(Q(), 12);
        InterfaceC1250t8 G32 = AbstractBinderC1206s8.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1470y8 l() {
        Parcel f0 = f0(Q(), 5);
        InterfaceC1470y8 G32 = BinderC1031o8.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1722a m() {
        return AbstractC1854a.k(f0(Q(), 14));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1722a n() {
        return AbstractC1854a.k(f0(Q(), 15));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1722a o() {
        return AbstractC1854a.k(f0(Q(), 13));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final void o2(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 22);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String p() {
        Parcel f0 = f0(Q(), 7);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String s() {
        Parcel f0 = f0(Q(), 6);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String t() {
        Parcel f0 = f0(Q(), 9);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String u() {
        Parcel f0 = f0(Q(), 4);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String w() {
        Parcel f0 = f0(Q(), 10);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final List x() {
        Parcel f0 = f0(Q(), 3);
        ArrayList readArrayList = f0.readArrayList(AbstractC1467y5.f15509a);
        f0.recycle();
        return readArrayList;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final void z() {
        s2(Q(), 19);
    }
}
