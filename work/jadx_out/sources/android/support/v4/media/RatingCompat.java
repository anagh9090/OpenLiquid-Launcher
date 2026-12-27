package android.support.v4.media;

import A1.j;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new j(28);

    /* renamed from: k, reason: collision with root package name */
    public final int f4722k;

    /* renamed from: l, reason: collision with root package name */
    public final float f4723l;

    public RatingCompat(int i6, float f6) {
        this.f4722k = i6;
        this.f4723l = f6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f4722k;
    }

    public final String toString() {
        String valueOf;
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f4722k);
        sb.append(" rating=");
        float f6 = this.f4723l;
        if (f6 < 0.0f) {
            valueOf = "unrated";
        } else {
            valueOf = String.valueOf(f6);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f4722k);
        parcel.writeFloat(this.f4723l);
    }
}
