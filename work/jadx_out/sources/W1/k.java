package W1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class k extends X1.a {
    public static final Parcelable.Creator<k> CREATOR = new A1.j(18);

    /* renamed from: k, reason: collision with root package name */
    public final int f3887k;

    /* renamed from: l, reason: collision with root package name */
    public final int f3888l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3889m;

    /* renamed from: n, reason: collision with root package name */
    public final long f3890n;

    /* renamed from: o, reason: collision with root package name */
    public final long f3891o;

    /* renamed from: p, reason: collision with root package name */
    public final String f3892p;

    /* renamed from: q, reason: collision with root package name */
    public final String f3893q;

    /* renamed from: r, reason: collision with root package name */
    public final int f3894r;

    /* renamed from: s, reason: collision with root package name */
    public final int f3895s;

    public k(int i6, int i7, int i8, long j6, long j7, String str, String str2, int i9, int i10) {
        this.f3887k = i6;
        this.f3888l = i7;
        this.f3889m = i8;
        this.f3890n = j6;
        this.f3891o = j7;
        this.f3892p = str;
        this.f3893q = str2;
        this.f3894r = i9;
        this.f3895s = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f3887k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f3888l);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f3889m);
        android.support.v4.media.session.i.f0(parcel, 4, 8);
        parcel.writeLong(this.f3890n);
        android.support.v4.media.session.i.f0(parcel, 5, 8);
        parcel.writeLong(this.f3891o);
        android.support.v4.media.session.i.W(parcel, 6, this.f3892p);
        android.support.v4.media.session.i.W(parcel, 7, this.f3893q);
        android.support.v4.media.session.i.f0(parcel, 8, 4);
        parcel.writeInt(this.f3894r);
        android.support.v4.media.session.i.f0(parcel, 9, 4);
        parcel.writeInt(this.f3895s);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
