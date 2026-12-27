package B1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class R0 extends X1.a {
    public static final Parcelable.Creator<R0> CREATOR = new C0022i0(5);

    /* renamed from: k, reason: collision with root package name */
    public final String f329k;

    public R0(String str) {
        this.f329k = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 15, this.f329k);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
