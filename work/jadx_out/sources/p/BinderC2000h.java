package p;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: p.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC2000h extends Binder implements IInterface {
    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        Bundle bundle = null;
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 1598968902) {
                    return super.onTransact(i6, parcel, parcel2, i7);
                }
                parcel2.writeString("android.support.customtabs.IPostMessageService");
                return true;
            }
            parcel.enforceInterface("android.support.customtabs.IPostMessageService");
            a.b O5 = BinderC1995c.O(parcel.readStrongBinder());
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
            }
            O5.I2(readString, bundle);
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("android.support.customtabs.IPostMessageService");
        a.b O6 = BinderC1995c.O(parcel.readStrongBinder());
        if (parcel.readInt() != 0) {
            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
        }
        O6.V2(bundle);
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
