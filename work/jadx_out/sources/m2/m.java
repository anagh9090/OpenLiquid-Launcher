package m2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class m extends X1.a {
    public static final Parcelable.Creator<m> CREATOR = new android.support.v4.media.session.h(23);

    /* renamed from: k, reason: collision with root package name */
    public final String f22692k;

    /* renamed from: l, reason: collision with root package name */
    public final String f22693l;

    /* renamed from: m, reason: collision with root package name */
    public final String f22694m;

    public m(String str, String str2, String str3) {
        this.f22694m = str;
        this.f22692k = str2;
        this.f22693l = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f22692k);
        android.support.v4.media.session.i.W(parcel, 2, this.f22693l);
        android.support.v4.media.session.i.W(parcel, 5, this.f22694m);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
