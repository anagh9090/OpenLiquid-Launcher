package com.google.android.gms.internal.ads;

import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.wc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1393wc extends AbstractBinderC1423x5 implements InterfaceC1437xc {
    public AbstractBinderC1393wc() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                Y2(A22);
                break;
            case 2:
                d2.b.A2(parcel.readStrongBinder());
                parcel.readInt();
                AbstractC1467y5.b(parcel);
                x1();
                break;
            case 3:
                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                r2(A23);
                break;
            case 4:
                InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                s1(A24);
                break;
            case 5:
                InterfaceC1722a A25 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                N0(A25);
                break;
            case 6:
                InterfaceC1722a A26 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                j1(A26);
                break;
            case 7:
                InterfaceC1722a A27 = d2.b.A2(parcel.readStrongBinder());
                C1481yc c1481yc = (C1481yc) AbstractC1467y5.a(parcel, C1481yc.CREATOR);
                AbstractC1467y5.b(parcel);
                r0(A27, c1481yc);
                break;
            case 8:
                InterfaceC1722a A28 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                zze(A28);
                break;
            case 9:
                InterfaceC1722a A29 = d2.b.A2(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                AbstractC1467y5.b(parcel);
                X(A29, readInt);
                break;
            case 10:
                d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                f2();
                break;
            case 11:
                InterfaceC1722a A210 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                A1(A210);
                break;
            case 12:
                AbstractC1467y5.b(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
