package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.x5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1423x5 extends Binder implements IInterface {
    public AbstractBinderC1423x5(String str) {
        attachInterface(this, str);
    }

    public abstract boolean F3(int i6, Parcel parcel, Parcel parcel2);

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 > 16777215) {
            if (super.onTransact(i6, parcel, parcel2, i7)) {
                return true;
            }
        } else {
            parcel.enforceInterface(getInterfaceDescriptor());
        }
        return F3(i6, parcel, parcel2);
    }
}
