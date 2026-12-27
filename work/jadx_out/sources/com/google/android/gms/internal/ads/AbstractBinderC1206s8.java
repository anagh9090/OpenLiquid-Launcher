package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.s8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1206s8 extends AbstractBinderC1423x5 implements InterfaceC1250t8 {
    public static InterfaceC1250t8 G3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        if (queryLocalInterface instanceof InterfaceC1250t8) {
            return (InterfaceC1250t8) queryLocalInterface;
        }
        return new C1162r8(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 2) {
            if (i6 != 3) {
                return false;
            }
            ArrayList arrayList = ((BinderC0943m8) this).f13089m;
            parcel2.writeNoException();
            parcel2.writeList(arrayList);
            return true;
        }
        parcel2.writeNoException();
        parcel2.writeString(((BinderC0943m8) this).f13087k);
        return true;
    }
}
