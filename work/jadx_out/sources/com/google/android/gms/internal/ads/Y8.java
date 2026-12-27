package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0043t0;
import B1.InterfaceC0039r0;
import B1.InterfaceC0045u0;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.List;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Y8 extends AbstractC1379w5 implements InterfaceC0420a9 {
    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String F() {
        Parcel f0 = f0(Q(), 10);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final double a() {
        Parcel f0 = f0(Q(), 8);
        double readDouble = f0.readDouble();
        f0.recycle();
        return readDouble;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC1250t8 d() {
        InterfaceC1250t8 c1162r8;
        Parcel f0 = f0(Q(), 14);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c1162r8 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            if (queryLocalInterface instanceof InterfaceC1250t8) {
                c1162r8 = (InterfaceC1250t8) queryLocalInterface;
            } else {
                c1162r8 = new C1162r8(readStrongBinder);
            }
        }
        f0.recycle();
        return c1162r8;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC0045u0 g() {
        Parcel f0 = f0(Q(), 11);
        InterfaceC0045u0 G32 = AbstractBinderC0043t0.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC0039r0 h() {
        Parcel f0 = f0(Q(), 31);
        InterfaceC0039r0 G32 = Bh.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC1470y8 k() {
        InterfaceC1470y8 c1426x8;
        Parcel f0 = f0(Q(), 5);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c1426x8 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            if (queryLocalInterface instanceof InterfaceC1470y8) {
                c1426x8 = (InterfaceC1470y8) queryLocalInterface;
            } else {
                c1426x8 = new C1426x8(readStrongBinder);
            }
        }
        f0.recycle();
        return c1426x8;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC1722a l() {
        return AbstractC1854a.k(f0(Q(), 19));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String m() {
        Parcel f0 = f0(Q(), 7);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String n() {
        Parcel f0 = f0(Q(), 4);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC1722a o() {
        return AbstractC1854a.k(f0(Q(), 18));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String p() {
        Parcel f0 = f0(Q(), 6);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final List t() {
        Parcel f0 = f0(Q(), 3);
        ArrayList readArrayList = f0.readArrayList(AbstractC1467y5.f15509a);
        f0.recycle();
        return readArrayList;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String u() {
        Parcel f0 = f0(Q(), 2);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String w() {
        Parcel f0 = f0(Q(), 9);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final List x() {
        Parcel f0 = f0(Q(), 23);
        ArrayList readArrayList = f0.readArrayList(AbstractC1467y5.f15509a);
        f0.recycle();
        return readArrayList;
    }
}
