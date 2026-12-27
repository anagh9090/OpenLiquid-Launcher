package com.google.android.gms.internal.ads;

import B1.C0026k0;
import B1.InterfaceC0030m0;
import B1.InterfaceC0039r0;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.Cc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0263Cc extends AbstractBinderC1423x5 implements InterfaceC0270Dc {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7473k = 0;

    public AbstractBinderC0263Cc() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        boolean z5 = false;
        InterfaceC0316Kc interfaceC0316Kc = null;
        InterfaceC0316Kc interfaceC0316Kc2 = null;
        C0026k0 c0026k0 = null;
        C0322Lc c0322Lc = null;
        InterfaceC0291Gc interfaceC0291Gc = null;
        switch (i6) {
            case 1:
                B1.V0 v02 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    if (queryLocalInterface instanceof InterfaceC0316Kc) {
                        interfaceC0316Kc = (InterfaceC0316Kc) queryLocalInterface;
                    } else {
                        interfaceC0316Kc = new C0304Ic(readStrongBinder);
                    }
                }
                AbstractC1467y5.b(parcel);
                Z1(v02, interfaceC0316Kc);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    if (queryLocalInterface2 instanceof InterfaceC0291Gc) {
                        interfaceC0291Gc = (InterfaceC0291Gc) queryLocalInterface2;
                    } else {
                        interfaceC0291Gc = new AbstractC1379w5(readStrongBinder2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                Z0(interfaceC0291Gc);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean n2 = n();
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeInt(n2 ? 1 : 0);
                return true;
            case 4:
                String a6 = a();
                parcel2.writeNoException();
                parcel2.writeString(a6);
                return true;
            case 5:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                Y(A22);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    if (queryLocalInterface3 instanceof C0322Lc) {
                        c0322Lc = (C0322Lc) queryLocalInterface3;
                    } else {
                        c0322Lc = new AbstractC1379w5(readStrongBinder3, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                l2(c0322Lc);
                parcel2.writeNoException();
                return true;
            case 7:
                C0340Oc c0340Oc = (C0340Oc) AbstractC1467y5.a(parcel, C0340Oc.CREATOR);
                AbstractC1467y5.b(parcel);
                E1(c0340Oc);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
                    if (queryLocalInterface4 instanceof C0026k0) {
                        c0026k0 = (C0026k0) queryLocalInterface4;
                    } else {
                        c0026k0 = new AbstractC1379w5(readStrongBinder4, "com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                G2(c0026k0);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle e = e();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, e);
                return true;
            case 10:
                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                if (parcel.readInt() != 0) {
                    z5 = true;
                }
                AbstractC1467y5.b(parcel);
                a3(A23, z5);
                parcel2.writeNoException();
                return true;
            case 11:
                InterfaceC0249Ac j6 = j();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, j6);
                return true;
            case 12:
                InterfaceC0039r0 f6 = f();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, f6);
                return true;
            case 13:
                InterfaceC0030m0 G32 = B1.P0.G3(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                J0(G32);
                parcel2.writeNoException();
                return true;
            case 14:
                B1.V0 v03 = (B1.V0) AbstractC1467y5.a(parcel, B1.V0.CREATOR);
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    if (queryLocalInterface5 instanceof InterfaceC0316Kc) {
                        interfaceC0316Kc2 = (InterfaceC0316Kc) queryLocalInterface5;
                    } else {
                        interfaceC0316Kc2 = new C0304Ic(readStrongBinder5);
                    }
                }
                AbstractC1467y5.b(parcel);
                x2(v03, interfaceC0316Kc2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean f7 = AbstractC1467y5.f(parcel);
                AbstractC1467y5.b(parcel);
                C0(f7);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
