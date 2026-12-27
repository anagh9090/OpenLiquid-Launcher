package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0043t0;
import B1.InterfaceC0045u0;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.List;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.Ba, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0254Ba extends AbstractC1379w5 implements InterfaceC0261Ca {
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void C3(InterfaceC1722a interfaceC1722a, InterfaceC1437xc interfaceC1437xc, List list) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC1437xc);
        Q5.writeStringList(list);
        s2(Q5, 23);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void F2(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, v02);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 38);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final boolean G() {
        boolean z5;
        Parcel f0 = f0(Q(), 22);
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final boolean J() {
        boolean z5;
        Parcel f0 = f0(Q(), 13);
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void L() {
        s2(Q(), 9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0302Ia P() {
        C0302Ia abstractC1379w5;
        Parcel f0 = f0(Q(), 15);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            abstractC1379w5 = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            if (queryLocalInterface instanceof C0302Ia) {
                abstractC1379w5 = (C0302Ia) queryLocalInterface;
            } else {
                abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper", 0);
            }
        }
        f0.recycle();
        return abstractC1379w5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void P1(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, String str2, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, v02);
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void R0(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 21);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void S0(InterfaceC1722a interfaceC1722a, B1.V0 v02, InterfaceC1437xc interfaceC1437xc, String str) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, v02);
        Q5.writeString(null);
        AbstractC1467y5.e(Q5, interfaceC1437xc);
        Q5.writeString(str);
        s2(Q5, 10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void V0(InterfaceC1722a interfaceC1722a, B1.Y0 y02, B1.V0 v02, String str, String str2, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, y02);
        AbstractC1467y5.c(Q5, v02);
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 35);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0308Ja W() {
        C0308Ja abstractC1379w5;
        Parcel f0 = f0(Q(), 16);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            abstractC1379w5 = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            if (queryLocalInterface instanceof C0308Ja) {
                abstractC1379w5 = (C0308Ja) queryLocalInterface;
            } else {
                abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper", 0);
            }
        }
        f0.recycle();
        return abstractC1379w5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void W0(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, v02);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 32);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void Z() {
        s2(Q(), 12);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void d1(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, v02);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 28);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void e1(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 39);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void e3(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 37);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final InterfaceC0045u0 g() {
        Parcel f0 = f0(Q(), 26);
        InterfaceC0045u0 G32 = AbstractBinderC0043t0.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void g0() {
        s2(Q(), 4);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void g1(B1.V0 v02, String str) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, v02);
        Q5.writeString(str);
        s2(Q5, 11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0289Ga i() {
        C0289Ga c0289Ga;
        Parcel f0 = f0(Q(), 36);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c0289Ga = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            if (queryLocalInterface instanceof C0289Ga) {
                c0289Ga = (C0289Ga) queryLocalInterface;
            } else {
                c0289Ga = new C0289Ga(readStrongBinder);
            }
        }
        f0.recycle();
        return c0289Ga;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final InterfaceC0326Ma k() {
        InterfaceC0326Ma c0314Ka;
        Parcel f0 = f0(Q(), 27);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c0314Ka = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            if (queryLocalInterface instanceof InterfaceC0326Ma) {
                c0314Ka = (InterfaceC0326Ma) queryLocalInterface;
            } else {
                c0314Ka = new C0314Ka(readStrongBinder);
            }
        }
        f0.recycle();
        return c0314Ka;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void k2(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 30);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0909lb l() {
        Parcel f0 = f0(Q(), 33);
        C0909lb c0909lb = (C0909lb) AbstractC1467y5.a(f0, C0909lb.CREATOR);
        f0.recycle();
        return c0909lb;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final InterfaceC1722a m() {
        return AbstractC1854a.k(f0(Q(), 2));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void n() {
        s2(Q(), 5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void n1() {
        s2(Q(), 8);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final C0909lb o() {
        Parcel f0 = f0(Q(), 34);
        C0909lb c0909lb = (C0909lb) AbstractC1467y5.a(f0, C0909lb.CREATOR);
        f0.recycle();
        return c0909lb;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void r1(boolean z5) {
        Parcel Q5 = Q();
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        Q5.writeInt(z5 ? 1 : 0);
        s2(Q5, 25);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void s3(InterfaceC1722a interfaceC1722a, H9 h9, ArrayList arrayList) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, h9);
        Q5.writeTypedList(arrayList);
        s2(Q5, 31);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void v3(InterfaceC1722a interfaceC1722a, B1.Y0 y02, B1.V0 v02, String str, String str2, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, y02);
        AbstractC1467y5.c(Q5, v02);
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0261Ca
    public final void w2(InterfaceC1722a interfaceC1722a, B1.V0 v02, String str, String str2, InterfaceC0282Fa interfaceC0282Fa, C1119q8 c1119q8, ArrayList arrayList) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, v02);
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        AbstractC1467y5.c(Q5, c1119q8);
        Q5.writeStringList(arrayList);
        s2(Q5, 14);
    }
}
