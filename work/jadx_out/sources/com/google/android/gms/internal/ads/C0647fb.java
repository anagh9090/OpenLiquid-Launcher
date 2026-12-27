package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0043t0;
import B1.InterfaceC0045u0;
import android.os.Bundle;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.fb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0647fb extends AbstractC1379w5 implements InterfaceC0691gb {
    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final boolean N(InterfaceC1722a interfaceC1722a) {
        boolean z5;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Parcel f0 = f0(Q5, 15);
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void O0(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0380Va interfaceC0380Va, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0380Va);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 23);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void R2(String str) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        s2(Q5, 19);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final boolean U(InterfaceC1722a interfaceC1722a) {
        boolean z5;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Parcel f0 = f0(Q5, 24);
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void U1(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0392Xa interfaceC0392Xa, InterfaceC0282Fa interfaceC0282Fa, B1.Y0 y02) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0392Xa);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        AbstractC1467y5.c(Q5, y02);
        s2(Q5, 21);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void Z2(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0603eb interfaceC0603eb, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0603eb);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 16);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final InterfaceC0045u0 a() {
        Parcel f0 = f0(Q(), 5);
        InterfaceC0045u0 G32 = AbstractBinderC0043t0.G3(f0.readStrongBinder());
        f0.recycle();
        return G32;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final C0909lb c() {
        Parcel f0 = f0(Q(), 2);
        C0909lb c0909lb = (C0909lb) AbstractC1467y5.a(f0, C0909lb.CREATOR);
        f0.recycle();
        return c0909lb;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void c1(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0392Xa interfaceC0392Xa, InterfaceC0282Fa interfaceC0282Fa, B1.Y0 y02) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0392Xa);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        AbstractC1467y5.c(Q5, y02);
        s2(Q5, 13);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final C0909lb h() {
        Parcel f0 = f0(Q(), 3);
        C0909lb c0909lb = (C0909lb) AbstractC1467y5.a(f0, C0909lb.CREATOR);
        f0.recycle();
        return c0909lb;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void h2(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0516cb interfaceC0516cb, InterfaceC0282Fa interfaceC0282Fa, C1119q8 c1119q8) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0516cb);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        AbstractC1467y5.c(Q5, c1119q8);
        s2(Q5, 22);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void m0(InterfaceC1722a interfaceC1722a, String str, Bundle bundle, Bundle bundle2, B1.Y0 y02, InterfaceC0779ib interfaceC0779ib) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Q5.writeString(str);
        AbstractC1467y5.c(Q5, bundle);
        AbstractC1467y5.c(Q5, bundle2);
        AbstractC1467y5.c(Q5, y02);
        AbstractC1467y5.e(Q5, interfaceC0779ib);
        s2(Q5, 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void n0(String str, String str2, B1.V0 v02, d2.b bVar, Jn jn, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, bVar);
        AbstractC1467y5.e(Q5, jn);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 18);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final boolean q1(d2.b bVar) {
        boolean z5;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, bVar);
        Parcel f0 = f0(Q5, 17);
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void y0(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0603eb interfaceC0603eb, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0603eb);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 20);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0691gb
    public final void y1(String str, String str2, B1.V0 v02, InterfaceC1722a interfaceC1722a, InterfaceC0429ab interfaceC0429ab, InterfaceC0282Fa interfaceC0282Fa) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.c(Q5, v02);
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0429ab);
        AbstractC1467y5.e(Q5, interfaceC0282Fa);
        s2(Q5, 14);
    }
}
