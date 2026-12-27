package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class y implements Parcelable {
    public static final Parcelable.Creator<y> CREATOR = new android.support.v4.media.session.h(7);

    /* renamed from: k, reason: collision with root package name */
    public String f6234k;

    /* renamed from: l, reason: collision with root package name */
    public int f6235l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f6234k);
        parcel.writeInt(this.f6235l);
    }
}
