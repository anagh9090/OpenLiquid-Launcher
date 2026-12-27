package c;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class c extends Binder implements b {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f6700l = 0;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f6701k;

    public c(d dVar) {
        this.f6701k = dVar;
        attachInterface(this, b.f6699f);
    }

    @Override // c.b
    public final void B3(int i6, Bundle bundle) {
        this.f6701k.b(i6, bundle);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        Object obj;
        String str = b.f6699f;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i6 != 1) {
            return super.onTransact(i6, parcel, parcel2, i7);
        }
        int readInt = parcel.readInt();
        Parcelable.Creator creator = Bundle.CREATOR;
        if (parcel.readInt() != 0) {
            obj = creator.createFromParcel(parcel);
        } else {
            obj = null;
        }
        B3(readInt, (Bundle) obj);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
