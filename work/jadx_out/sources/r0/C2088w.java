package r0;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: r0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2088w implements Parcelable {
    public static final Parcelable.Creator<C2088w> CREATOR = new q2.f(1);

    /* renamed from: k, reason: collision with root package name */
    public int f23863k;

    /* renamed from: l, reason: collision with root package name */
    public int f23864l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f23865m;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f23863k);
        parcel.writeInt(this.f23864l);
        parcel.writeInt(this.f23865m ? 1 : 0);
    }
}
