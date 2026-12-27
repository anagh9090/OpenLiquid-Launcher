package B1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class N extends X1.a {
    public static final Parcelable.Creator<N> CREATOR = new C0022i0(0);

    /* renamed from: k, reason: collision with root package name */
    public final String f325k;

    /* renamed from: l, reason: collision with root package name */
    public final String f326l;

    public N(String str, String str2) {
        this.f325k = str;
        this.f326l = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f325k);
        android.support.v4.media.session.i.W(parcel, 2, this.f326l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
