package x1;

import B1.M;
import B1.O;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.i;
import com.google.android.gms.internal.ads.I5;

/* loaded from: classes.dex */
public final class d extends X1.a {
    public static final Parcelable.Creator<d> CREATOR = new q2.f(7);

    /* renamed from: k, reason: collision with root package name */
    public final boolean f25025k;

    /* renamed from: l, reason: collision with root package name */
    public final O f25026l;

    /* renamed from: m, reason: collision with root package name */
    public final IBinder f25027m;

    public d(boolean z5, IBinder iBinder, IBinder iBinder2) {
        O o5;
        this.f25025k = z5;
        if (iBinder != null) {
            int i6 = I5.f8707l;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
            if (queryLocalInterface instanceof O) {
                o5 = (O) queryLocalInterface;
            } else {
                o5 = new M(iBinder);
            }
        } else {
            o5 = null;
        }
        this.f25026l = o5;
        this.f25027m = iBinder2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        IBinder asBinder;
        int b02 = i.b0(parcel, 20293);
        i.f0(parcel, 1, 4);
        parcel.writeInt(this.f25025k ? 1 : 0);
        O o5 = this.f25026l;
        if (o5 == null) {
            asBinder = null;
        } else {
            asBinder = o5.asBinder();
        }
        i.U(parcel, 2, asBinder);
        i.U(parcel, 3, this.f25027m);
        i.d0(parcel, b02);
    }
}
