package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ts extends AbstractBinderC1423x5 implements Ss {
    public Ts() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void C2(byte[] bArr) {
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 2:
                d2.b.A2(parcel.readStrongBinder());
                parcel.readString();
                AbstractC1467y5.b(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                AbstractC1467y5.b(parcel);
                break;
            case 5:
                parcel.createByteArray();
                AbstractC1467y5.b(parcel);
                break;
            case 6:
                parcel.readInt();
                AbstractC1467y5.b(parcel);
                break;
            case 7:
                parcel.readInt();
                AbstractC1467y5.b(parcel);
                break;
            case 8:
                d2.b.A2(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                AbstractC1467y5.b(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void L0(int i6) {
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void y(int i6) {
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void Q2() {
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void t1(d2.b bVar, String str) {
    }
}
