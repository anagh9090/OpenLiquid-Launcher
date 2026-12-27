package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.Ea, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0275Ea extends AbstractBinderC1423x5 implements InterfaceC0282Fa {
    public AbstractBinderC0275Ea() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static InterfaceC0282Fa G3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if (queryLocalInterface instanceof InterfaceC0282Fa) {
            return (InterfaceC0282Fa) queryLocalInterface;
        }
        return new C0268Da(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC0249Ac c1525zc;
        switch (i6) {
            case 1:
                a();
                break;
            case 2:
                c();
                break;
            case 3:
                int readInt = parcel.readInt();
                AbstractC1467y5.b(parcel);
                y(readInt);
                break;
            case 4:
                m();
                break;
            case 5:
                p();
                break;
            case 6:
                n();
                break;
            case 7:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                    if (queryLocalInterface instanceof AbstractC0296Ha) {
                        AbstractC1854a.s(queryLocalInterface);
                    }
                }
                AbstractC1467y5.b(parcel);
                break;
            case 8:
                o();
                break;
            case 9:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                AbstractC1467y5.b(parcel);
                L1(readString, readString2);
                break;
            case 10:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
                    if (queryLocalInterface2 instanceof J8) {
                    }
                }
                parcel.readString();
                AbstractC1467y5.b(parcel);
                break;
            case 11:
                A();
                break;
            case 12:
                parcel.readString();
                AbstractC1467y5.b(parcel);
                break;
            case 13:
                M0();
                break;
            case 14:
                C1481yc c1481yc = (C1481yc) AbstractC1467y5.a(parcel, C1481yc.CREATOR);
                AbstractC1467y5.b(parcel);
                m2(c1481yc);
                break;
            case 15:
                c0();
                break;
            case 16:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 == null) {
                    c1525zc = null;
                } else {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    if (queryLocalInterface3 instanceof InterfaceC0249Ac) {
                        c1525zc = (InterfaceC0249Ac) queryLocalInterface3;
                    } else {
                        c1525zc = new C1525zc(readStrongBinder3);
                    }
                }
                AbstractC1467y5.b(parcel);
                K1(c1525zc);
                break;
            case 17:
                int readInt2 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                w1(readInt2);
                break;
            case 18:
                t();
                break;
            case 19:
                AbstractC1467y5.b(parcel);
                break;
            case 20:
                z();
                break;
            case C0898l7.zzm /* 21 */:
                String readString3 = parcel.readString();
                AbstractC1467y5.b(parcel);
                M(readString3);
                break;
            case 22:
                int readInt3 = parcel.readInt();
                String readString4 = parcel.readString();
                AbstractC1467y5.b(parcel);
                X0(readInt3, readString4);
                break;
            case 23:
                B1.A0 a02 = (B1.A0) AbstractC1467y5.a(parcel, B1.A0.CREATOR);
                AbstractC1467y5.b(parcel);
                n2(a02);
                break;
            case 24:
                B1.A0 a03 = (B1.A0) AbstractC1467y5.a(parcel, B1.A0.CREATOR);
                AbstractC1467y5.b(parcel);
                b1(a03);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
