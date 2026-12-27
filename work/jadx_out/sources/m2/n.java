package m2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class n extends X1.a {
    public static final Parcelable.Creator<n> CREATOR = new android.support.v4.media.session.h(27);

    /* renamed from: k, reason: collision with root package name */
    public final int f22695k;

    /* renamed from: l, reason: collision with root package name */
    public final int f22696l;

    /* renamed from: m, reason: collision with root package name */
    public final long f22697m;

    /* renamed from: n, reason: collision with root package name */
    public final long f22698n;

    public n(int i6, int i7, long j6, long j7) {
        this.f22695k = i6;
        this.f22696l = i7;
        this.f22697m = j6;
        this.f22698n = j7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f22695k == nVar.f22695k && this.f22696l == nVar.f22696l && this.f22697m == nVar.f22697m && this.f22698n == nVar.f22698n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22696l), Integer.valueOf(this.f22695k), Long.valueOf(this.f22698n), Long.valueOf(this.f22697m)});
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f22695k + " Cell status: " + this.f22696l + " elapsed time NS: " + this.f22698n + " system time ms: " + this.f22697m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f22695k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f22696l);
        android.support.v4.media.session.i.f0(parcel, 3, 8);
        parcel.writeLong(this.f22697m);
        android.support.v4.media.session.i.f0(parcel, 4, 8);
        parcel.writeLong(this.f22698n);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
