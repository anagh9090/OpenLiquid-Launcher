package W1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class C extends X1.a {
    public static final Parcelable.Creator<C> CREATOR = new A1.j(22);

    /* renamed from: k, reason: collision with root package name */
    public Bundle f3816k;

    /* renamed from: l, reason: collision with root package name */
    public T1.d[] f3817l;

    /* renamed from: m, reason: collision with root package name */
    public int f3818m;

    /* renamed from: n, reason: collision with root package name */
    public C0142g f3819n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.S(parcel, 1, this.f3816k);
        android.support.v4.media.session.i.Z(parcel, 2, this.f3817l, i6);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f3818m);
        android.support.v4.media.session.i.V(parcel, 4, this.f3819n, i6);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
