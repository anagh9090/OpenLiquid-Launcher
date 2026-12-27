package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.Bb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0255Bb extends AbstractBinderC1423x5 implements InterfaceC0262Cb {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7308k = 0;

    public AbstractBinderC0255Bb() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                Bundle bundle = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                E0(bundle);
                parcel2.writeNoException();
                return true;
            case 2:
                parcel2.writeNoException();
                return true;
            case 3:
                w();
                parcel2.writeNoException();
                return true;
            case 4:
                s();
                parcel2.writeNoException();
                return true;
            case 5:
                n();
                parcel2.writeNoException();
                return true;
            case 6:
                Bundle bundle2 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                f1(bundle2);
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, bundle2);
                return true;
            case 7:
                t();
                parcel2.writeNoException();
                return true;
            case 8:
                o();
                parcel2.writeNoException();
                return true;
            case 9:
                z();
                parcel2.writeNoException();
                return true;
            case 10:
                d();
                parcel2.writeNoException();
                return true;
            case 11:
                boolean t22 = t2();
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeInt(t22 ? 1 : 0);
                return true;
            case 12:
                parcel.readInt();
                parcel.readInt();
                AbstractC1467y5.b(parcel);
                parcel2.writeNoException();
                return true;
            case 13:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                x0(A22);
                parcel2.writeNoException();
                return true;
            case 14:
                A();
                parcel2.writeNoException();
                return true;
            case 15:
                int readInt = parcel.readInt();
                String[] createStringArray = parcel.createStringArray();
                int[] createIntArray = parcel.createIntArray();
                AbstractC1467y5.b(parcel);
                L2(readInt, createStringArray, createIntArray);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
