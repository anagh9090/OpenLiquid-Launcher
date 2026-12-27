package B1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Z0 extends X1.a {
    public static final Parcelable.Creator<Z0> CREATOR = new C0022i0(9);

    /* renamed from: k, reason: collision with root package name */
    public final int f378k;

    /* renamed from: l, reason: collision with root package name */
    public final int f379l;

    /* renamed from: m, reason: collision with root package name */
    public final String f380m;

    /* renamed from: n, reason: collision with root package name */
    public final long f381n;

    public Z0(int i6, int i7, long j6, String str) {
        this.f378k = i6;
        this.f379l = i7;
        this.f380m = str;
        this.f381n = j6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f378k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f379l);
        android.support.v4.media.session.i.W(parcel, 3, this.f380m);
        android.support.v4.media.session.i.f0(parcel, 4, 8);
        parcel.writeLong(this.f381n);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
