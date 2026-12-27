package B1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Q0 extends X1.a {
    public static final Parcelable.Creator<Q0> CREATOR = new C0022i0(4);

    /* renamed from: k, reason: collision with root package name */
    public final int f327k;

    /* renamed from: l, reason: collision with root package name */
    public final int f328l;

    public Q0(int i6, int i7) {
        this.f327k = i6;
        this.f328l = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f327k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f328l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
