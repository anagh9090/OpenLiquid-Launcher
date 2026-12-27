package m2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;

/* loaded from: classes.dex */
public final class f extends X1.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<f> CREATOR = new android.support.v4.media.session.h(26);

    /* renamed from: k, reason: collision with root package name */
    public final boolean f22679k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f22680l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f22681m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f22682n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f22683o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f22684p;

    public f(boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.f22679k = z5;
        this.f22680l = z6;
        this.f22681m = z7;
        this.f22682n = z8;
        this.f22683o = z9;
        this.f22684p = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f22679k ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f22680l ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f22681m ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f22682n ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f22683o ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 6, 4);
        parcel.writeInt(this.f22684p ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
