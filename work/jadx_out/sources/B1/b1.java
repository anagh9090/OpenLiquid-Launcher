package B1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class b1 extends X1.a {
    public static final Parcelable.Creator<b1> CREATOR = new C0022i0(11);

    /* renamed from: k, reason: collision with root package name */
    public final int f392k;

    public b1(int i6) {
        this.f392k = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f392k);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
