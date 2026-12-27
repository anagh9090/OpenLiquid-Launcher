package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Fc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0284Fc extends AbstractBinderC1423x5 implements InterfaceC0291Gc {
    public AbstractBinderC0284Fc() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC0249Ac c1525zc;
        switch (i6) {
            case 1:
                i();
                break;
            case 2:
                h();
                break;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    c1525zc = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    if (queryLocalInterface instanceof InterfaceC0249Ac) {
                        c1525zc = (InterfaceC0249Ac) queryLocalInterface;
                    } else {
                        c1525zc = new C1525zc(readStrongBinder);
                    }
                }
                AbstractC1467y5.b(parcel);
                p1(c1525zc);
                break;
            case 4:
                int readInt = parcel.readInt();
                AbstractC1467y5.b(parcel);
                j0(readInt);
                break;
            case 5:
                B1.A0 a02 = (B1.A0) AbstractC1467y5.a(parcel, B1.A0.CREATOR);
                AbstractC1467y5.b(parcel);
                N2(a02);
                break;
            case 6:
                c();
                break;
            case 7:
                a();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
