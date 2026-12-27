package s0;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: s0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2103e implements InterfaceC2104f {

    /* renamed from: k, reason: collision with root package name */
    public IBinder f23924k;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f23924k;
    }

    @Override // s0.InterfaceC2104f
    public final void m1(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC2104f.f23925i);
            obtain.writeStringArray(strArr);
            this.f23924k.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
