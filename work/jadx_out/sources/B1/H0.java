package B1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class H0 extends X1.a {
    public static final Parcelable.Creator<H0> CREATOR = new C0022i0(2);

    /* renamed from: k, reason: collision with root package name */
    public final int f317k;

    /* renamed from: l, reason: collision with root package name */
    public final int f318l;

    /* renamed from: m, reason: collision with root package name */
    public final String f319m;

    public H0(String str, int i6, int i7) {
        this.f317k = i6;
        this.f318l = i7;
        this.f319m = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f317k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f318l);
        android.support.v4.media.session.i.W(parcel, 3, this.f319m);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
