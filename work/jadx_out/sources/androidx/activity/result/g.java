package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.h;

/* loaded from: classes.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new h(5);

    /* renamed from: k, reason: collision with root package name */
    public final IntentSender f4831k;

    /* renamed from: l, reason: collision with root package name */
    public final Intent f4832l;

    /* renamed from: m, reason: collision with root package name */
    public final int f4833m;

    /* renamed from: n, reason: collision with root package name */
    public final int f4834n;

    public g(IntentSender intentSender, int i6, int i7) {
        this.f4831k = intentSender;
        this.f4832l = null;
        this.f4833m = i6;
        this.f4834n = i7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f4831k, i6);
        parcel.writeParcelable(this.f4832l, i6);
        parcel.writeInt(this.f4833m);
        parcel.writeInt(this.f4834n);
    }

    public g(Parcel parcel) {
        this.f4831k = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f4832l = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f4833m = parcel.readInt();
        this.f4834n = parcel.readInt();
    }
}
