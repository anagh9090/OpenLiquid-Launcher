package W1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class m extends X1.a {
    public static final Parcelable.Creator<m> CREATOR = new A1.j(21);

    /* renamed from: k, reason: collision with root package name */
    public final int f3899k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f3900l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3901m;

    /* renamed from: n, reason: collision with root package name */
    public final int f3902n;

    /* renamed from: o, reason: collision with root package name */
    public final int f3903o;

    public m(int i6, int i7, int i8, boolean z5, boolean z6) {
        this.f3899k = i6;
        this.f3900l = z5;
        this.f3901m = z6;
        this.f3902n = i7;
        this.f3903o = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f3899k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f3900l ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f3901m ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f3902n);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f3903o);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
