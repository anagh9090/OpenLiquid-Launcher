package androidx.versionedparcelable;

import A1.j;
import D0.b;
import D0.c;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new j(2);

    /* renamed from: k, reason: collision with root package name */
    public final c f6504k;

    public ParcelImpl(Parcel parcel) {
        this.f6504k = new b(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        new b(parcel).k(this.f6504k);
    }
}
