package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public final class W0 implements Parcelable {
    public static final Parcelable.Creator<W0> CREATOR = new C0(17);

    /* renamed from: k, reason: collision with root package name */
    public final long f10751k;

    /* renamed from: l, reason: collision with root package name */
    public final long f10752l;

    /* renamed from: m, reason: collision with root package name */
    public final int f10753m;

    public W0(int i6, long j6, long j7) {
        boolean z5;
        if (j6 < j7) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        this.f10751k = j6;
        this.f10752l = j7;
        this.f10753m = i6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && W0.class == obj.getClass()) {
            W0 w02 = (W0) obj;
            if (this.f10751k == w02.f10751k && this.f10752l == w02.f10752l && this.f10753m == w02.f10753m) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f10751k), Long.valueOf(this.f10752l), Integer.valueOf(this.f10753m)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "Segment: startTimeMs=" + this.f10751k + ", endTimeMs=" + this.f10752l + ", speedDivisor=" + this.f10753m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeLong(this.f10751k);
        parcel.writeLong(this.f10752l);
        parcel.writeInt(this.f10753m);
    }
}
