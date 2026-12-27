package c;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.session.h;

/* loaded from: classes.dex */
public class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new h(10);

    /* renamed from: k, reason: collision with root package name */
    public b f6702k;

    public final void c(int i6, Bundle bundle) {
        b bVar = this.f6702k;
        if (bVar != null) {
            try {
                bVar.B3(i6, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        synchronized (this) {
            try {
                if (this.f6702k == null) {
                    this.f6702k = new c(this);
                }
                parcel.writeStrongBinder(this.f6702k.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(int i6, Bundle bundle) {
    }
}
