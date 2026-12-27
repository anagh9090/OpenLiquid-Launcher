package com.google.android.gms.location;

import X1.a;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.h;
import android.support.v4.media.session.i;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import m2.n;

/* loaded from: classes.dex */
public final class LocationAvailability extends a implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new h(20);

    /* renamed from: k, reason: collision with root package name */
    public int f16022k;

    /* renamed from: l, reason: collision with root package name */
    public int f16023l;

    /* renamed from: m, reason: collision with root package name */
    public long f16024m;

    /* renamed from: n, reason: collision with root package name */
    public int f16025n;

    /* renamed from: o, reason: collision with root package name */
    public n[] f16026o;

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f16022k == locationAvailability.f16022k && this.f16023l == locationAvailability.f16023l && this.f16024m == locationAvailability.f16024m && this.f16025n == locationAvailability.f16025n && Arrays.equals(this.f16026o, locationAvailability.f16026o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f16025n), Integer.valueOf(this.f16022k), Integer.valueOf(this.f16023l), Long.valueOf(this.f16024m), this.f16026o});
    }

    public final String toString() {
        boolean z5;
        if (this.f16025n < 1000) {
            z5 = true;
        } else {
            z5 = false;
        }
        StringBuilder sb = new StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(z5);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.f0(parcel, 1, 4);
        parcel.writeInt(this.f16022k);
        i.f0(parcel, 2, 4);
        parcel.writeInt(this.f16023l);
        i.f0(parcel, 3, 8);
        parcel.writeLong(this.f16024m);
        i.f0(parcel, 4, 4);
        parcel.writeInt(this.f16025n);
        i.Z(parcel, 5, this.f16026o, i6);
        i.d0(parcel, b02);
    }
}
