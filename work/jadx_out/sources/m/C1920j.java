package m;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: m.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1920j implements Parcelable {
    public static final Parcelable.Creator<C1920j> CREATOR = new android.support.v4.media.session.h(18);

    /* renamed from: k, reason: collision with root package name */
    public int f22526k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f22526k);
    }
}
