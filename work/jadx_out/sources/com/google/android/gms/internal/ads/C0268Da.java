package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Da, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0268Da extends AbstractC1379w5 implements InterfaceC0282Fa {
    public C0268Da(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void A() {
        s2(Q(), 11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void K1(InterfaceC0249Ac interfaceC0249Ac) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC0249Ac);
        s2(Q5, 16);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void L1(String str, String str2) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        s2(Q5, 9);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void M(String str) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        s2(Q5, 21);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void M0() {
        s2(Q(), 13);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void O1(J8 j8, String str) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, j8);
        Q5.writeString(str);
        s2(Q5, 10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void X0(int i6, String str) {
        Parcel Q5 = Q();
        Q5.writeInt(i6);
        Q5.writeString(str);
        s2(Q5, 22);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void a() {
        s2(Q(), 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void b1(B1.A0 a02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, a02);
        s2(Q5, 24);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void c() {
        s2(Q(), 2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void c0() {
        s2(Q(), 15);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void m() {
        s2(Q(), 4);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void m2(C1481yc c1481yc) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void n() {
        s2(Q(), 6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void n2(B1.A0 a02) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, a02);
        s2(Q5, 23);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void o() {
        s2(Q(), 8);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void p() {
        s2(Q(), 5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void t() {
        s2(Q(), 18);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void w1(int i6) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void y(int i6) {
        Parcel Q5 = Q();
        Q5.writeInt(i6);
        s2(Q5, 3);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void z() {
        s2(Q(), 20);
    }
}
