package k2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: k2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1866c implements e, IInterface {

    /* renamed from: k, reason: collision with root package name */
    public final IBinder f21999k;

    public C1866c(IBinder iBinder) {
        this.f21999k = iBinder;
    }

    public final Parcel O() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return obtain;
    }

    public final void Q(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f21999k.transact(i6, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f21999k;
    }
}
