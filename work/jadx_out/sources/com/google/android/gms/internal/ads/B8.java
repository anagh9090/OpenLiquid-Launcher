package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import d2.InterfaceC1722a;

/* loaded from: classes.dex */
public abstract class B8 extends AbstractBinderC1423x5 implements C8 {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7294k = 0;

    public B8() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC1382w8 abstractC1379w5;
        switch (i6) {
            case 1:
                String readString = parcel.readString();
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                z0(A22, readString);
                parcel2.writeNoException();
                return true;
            case 2:
                String readString2 = parcel.readString();
                AbstractC1467y5.b(parcel);
                InterfaceC1722a E5 = E(readString2);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, E5);
                return true;
            case 3:
                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                N1(A23);
                parcel2.writeNoException();
                return true;
            case 4:
                r();
                parcel2.writeNoException();
                return true;
            case 5:
                d2.b.A2(parcel.readStrongBinder());
                parcel.readInt();
                AbstractC1467y5.b(parcel);
                parcel2.writeNoException();
                return true;
            case 6:
                InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                d2(A24);
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC1722a A25 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                z2(A25);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    abstractC1379w5 = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
                    if (queryLocalInterface instanceof InterfaceC1382w8) {
                        abstractC1379w5 = (InterfaceC1382w8) queryLocalInterface;
                    } else {
                        abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                Q0(abstractC1379w5);
                parcel2.writeNoException();
                return true;
            case 9:
                InterfaceC1722a A26 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                p0(A26);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
