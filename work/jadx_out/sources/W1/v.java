package W1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class v implements IInterface {

    /* renamed from: k, reason: collision with root package name */
    public final IBinder f3926k;

    public v(IBinder iBinder) {
        this.f3926k = iBinder;
    }

    public final void O(y yVar, C0143h c0143h) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(yVar);
            obtain.writeInt(1);
            A1.j.a(c0143h, obtain, 0);
            this.f3926k.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3926k;
    }
}
