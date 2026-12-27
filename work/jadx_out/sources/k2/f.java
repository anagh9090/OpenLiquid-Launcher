package k2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class f extends X1.a {
    public static final Parcelable.Creator<f> CREATOR = new android.support.v4.media.session.h(17);

    /* renamed from: k, reason: collision with root package name */
    public final long f22001k;

    /* renamed from: l, reason: collision with root package name */
    public final long f22002l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f22003m;

    /* renamed from: n, reason: collision with root package name */
    public final String f22004n;

    /* renamed from: o, reason: collision with root package name */
    public final String f22005o;

    /* renamed from: p, reason: collision with root package name */
    public final String f22006p;

    /* renamed from: q, reason: collision with root package name */
    public final Bundle f22007q;

    /* renamed from: r, reason: collision with root package name */
    public final String f22008r;

    public f(long j6, long j7, boolean z5, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f22001k = j6;
        this.f22002l = j7;
        this.f22003m = z5;
        this.f22004n = str;
        this.f22005o = str2;
        this.f22006p = str3;
        this.f22007q = bundle;
        this.f22008r = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 8);
        parcel.writeLong(this.f22001k);
        android.support.v4.media.session.i.f0(parcel, 2, 8);
        parcel.writeLong(this.f22002l);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f22003m ? 1 : 0);
        android.support.v4.media.session.i.W(parcel, 4, this.f22004n);
        android.support.v4.media.session.i.W(parcel, 5, this.f22005o);
        android.support.v4.media.session.i.W(parcel, 6, this.f22006p);
        android.support.v4.media.session.i.S(parcel, 7, this.f22007q);
        android.support.v4.media.session.i.W(parcel, 8, this.f22008r);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
