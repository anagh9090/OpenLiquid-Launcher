package B1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.B7;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.C1261tc;
import com.google.android.gms.internal.ads.InterfaceC0297Hb;
import com.google.android.gms.internal.ads.InterfaceC0303Ib;
import com.google.android.gms.internal.ads.InterfaceC0417a6;
import d2.InterfaceC1722a;

/* loaded from: classes.dex */
public abstract class I extends AbstractBinderC1423x5 implements J {
    public I() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC0050x interfaceC0050x = null;
        U u4 = null;
        InterfaceC0054z interfaceC0054z = null;
        InterfaceC0030m0 interfaceC0030m0 = null;
        InterfaceC0417a6 interfaceC0417a6 = null;
        C1261tc c1261tc = null;
        S s4 = null;
        InterfaceC0044u interfaceC0044u = null;
        B7 b7 = null;
        O o5 = null;
        switch (i6) {
            case 1:
                InterfaceC1722a m5 = m();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, m5);
                return true;
            case 2:
                z();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean b02 = b0();
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeInt(b02 ? 1 : 0);
                return true;
            case 4:
                V0 v02 = (V0) AbstractC1467y5.a(parcel, V0.CREATOR);
                AbstractC1467y5.b(parcel);
                boolean W22 = W2(v02);
                parcel2.writeNoException();
                parcel2.writeInt(W22 ? 1 : 0);
                return true;
            case 5:
                l1();
                parcel2.writeNoException();
                return true;
            case 6:
                C();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    if (queryLocalInterface instanceof InterfaceC0050x) {
                        interfaceC0050x = (InterfaceC0050x) queryLocalInterface;
                    } else {
                        interfaceC0050x = new C0046v(readStrongBinder);
                    }
                }
                AbstractC1467y5.b(parcel);
                C1(interfaceC0050x);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    if (queryLocalInterface2 instanceof O) {
                        o5 = (O) queryLocalInterface2;
                    } else {
                        o5 = new M(readStrongBinder2);
                    }
                }
                AbstractC1467y5.b(parcel);
                D3(o5);
                parcel2.writeNoException();
                return true;
            case 9:
                D1();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                I();
                parcel2.writeNoException();
                return true;
            case 12:
                Y0 h6 = h();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, h6);
                return true;
            case 13:
                Y0 y02 = (Y0) AbstractC1467y5.a(parcel, Y0.CREATOR);
                AbstractC1467y5.b(parcel);
                u1(y02);
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IInAppPurchaseListener");
                    if (queryLocalInterface3 instanceof InterfaceC0297Hb) {
                    }
                }
                AbstractC1467y5.b(parcel);
                G();
                parcel2.writeNoException();
                return true;
            case 15:
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IPlayStorePurchaseListener");
                    if (queryLocalInterface4 instanceof InterfaceC0303Ib) {
                    }
                }
                parcel.readString();
                AbstractC1467y5.b(parcel);
                e0();
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                String F4 = F();
                parcel2.writeNoException();
                parcel2.writeString(F4);
                return true;
            case 19:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
                    if (queryLocalInterface5 instanceof B7) {
                        b7 = (B7) queryLocalInterface5;
                    } else {
                        b7 = new AbstractC1379w5(readStrongBinder5, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                T1(b7);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    if (queryLocalInterface6 instanceof InterfaceC0044u) {
                        interfaceC0044u = (InterfaceC0044u) queryLocalInterface6;
                    } else {
                        interfaceC0044u = new AbstractC1379w5(readStrongBinder6, "com.google.android.gms.ads.internal.client.IAdClickListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                Q1(interfaceC0044u);
                parcel2.writeNoException();
                return true;
            case C0898l7.zzm /* 21 */:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    if (queryLocalInterface7 instanceof S) {
                        s4 = (S) queryLocalInterface7;
                    } else {
                        s4 = new S(readStrongBinder7);
                    }
                }
                AbstractC1467y5.b(parcel);
                F0(s4);
                parcel2.writeNoException();
                return true;
            case 22:
                boolean f6 = AbstractC1467y5.f(parcel);
                AbstractC1467y5.b(parcel);
                t3(f6);
                parcel2.writeNoException();
                return true;
            case 23:
                boolean b32 = b3();
                parcel2.writeNoException();
                ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                parcel2.writeInt(b32 ? 1 : 0);
                return true;
            case 24:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    if (queryLocalInterface8 instanceof C1261tc) {
                        c1261tc = (C1261tc) queryLocalInterface8;
                    } else {
                        c1261tc = new C1261tc(readStrongBinder8);
                    }
                }
                AbstractC1467y5.b(parcel);
                U0(c1261tc);
                parcel2.writeNoException();
                return true;
            case 25:
                parcel.readString();
                AbstractC1467y5.b(parcel);
                T();
                parcel2.writeNoException();
                return true;
            case 26:
                InterfaceC0045u0 l2 = l();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, l2);
                return true;
            case 29:
                S0 s02 = (S0) AbstractC1467y5.a(parcel, S0.CREATOR);
                AbstractC1467y5.b(parcel);
                D2(s02);
                parcel2.writeNoException();
                return true;
            case 30:
                AbstractC1467y5.b(parcel);
                R();
                parcel2.writeNoException();
                return true;
            case 31:
                String s5 = s();
                parcel2.writeNoException();
                parcel2.writeString(s5);
                return true;
            case 32:
                O i7 = i();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, i7);
                return true;
            case 33:
                InterfaceC0050x d6 = d();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, d6);
                return true;
            case 34:
                boolean f7 = AbstractC1467y5.f(parcel);
                AbstractC1467y5.b(parcel);
                Y1(f7);
                parcel2.writeNoException();
                return true;
            case 35:
                String w5 = w();
                parcel2.writeNoException();
                parcel2.writeString(w5);
                return true;
            case 36:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    if (queryLocalInterface9 instanceof L) {
                    }
                }
                AbstractC1467y5.b(parcel);
                h0();
                parcel2.writeNoException();
                return true;
            case 37:
                Bundle j6 = j();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, j6);
                return true;
            case 38:
                parcel.readString();
                AbstractC1467y5.b(parcel);
                i0();
                parcel2.writeNoException();
                return true;
            case 39:
                b1 b1Var = (b1) AbstractC1467y5.a(parcel, b1.CREATOR);
                AbstractC1467y5.b(parcel);
                b2(b1Var);
                parcel2.writeNoException();
                return true;
            case 40:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
                    if (queryLocalInterface10 instanceof InterfaceC0417a6) {
                        interfaceC0417a6 = (InterfaceC0417a6) queryLocalInterface10;
                    } else {
                        interfaceC0417a6 = new AbstractC1379w5(readStrongBinder10, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                k3(interfaceC0417a6);
                parcel2.writeNoException();
                return true;
            case 41:
                InterfaceC0039r0 k5 = k();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, k5);
                return true;
            case 42:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    if (queryLocalInterface11 instanceof InterfaceC0030m0) {
                        interfaceC0030m0 = (InterfaceC0030m0) queryLocalInterface11;
                    } else {
                        interfaceC0030m0 = new C0028l0(readStrongBinder11);
                    }
                }
                AbstractC1467y5.b(parcel);
                u0(interfaceC0030m0);
                parcel2.writeNoException();
                return true;
            case 43:
                V0 v03 = (V0) AbstractC1467y5.a(parcel, V0.CREATOR);
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    if (queryLocalInterface12 instanceof InterfaceC0054z) {
                        interfaceC0054z = (InterfaceC0054z) queryLocalInterface12;
                    } else {
                        interfaceC0054z = new AbstractC1379w5(readStrongBinder12, "com.google.android.gms.ads.internal.client.IAdLoadCallback", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                p2(v03, interfaceC0054z);
                parcel2.writeNoException();
                return true;
            case 44:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                M2(A22);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    if (queryLocalInterface13 instanceof U) {
                        u4 = (U) queryLocalInterface13;
                    } else {
                        u4 = new AbstractC1379w5(readStrongBinder13, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                o1(u4);
                parcel2.writeNoException();
                return true;
            case 46:
                boolean u22 = u2();
                parcel2.writeNoException();
                ClassLoader classLoader3 = AbstractC1467y5.f15509a;
                parcel2.writeInt(u22 ? 1 : 0);
                return true;
        }
    }
}
