package com.google.android.gms.location;

import X1.a;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.support.v4.media.session.i;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class LocationRequest extends a implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new h(21);

    /* renamed from: k, reason: collision with root package name */
    public int f16027k = 102;

    /* renamed from: l, reason: collision with root package name */
    public long f16028l = 3600000;

    /* renamed from: m, reason: collision with root package name */
    public long f16029m = 600000;

    /* renamed from: n, reason: collision with root package name */
    public boolean f16030n = false;

    /* renamed from: o, reason: collision with root package name */
    public long f16031o = Long.MAX_VALUE;

    /* renamed from: p, reason: collision with root package name */
    public int f16032p = Integer.MAX_VALUE;

    /* renamed from: q, reason: collision with root package name */
    public float f16033q = 0.0f;

    /* renamed from: r, reason: collision with root package name */
    public long f16034r = 0;

    /* renamed from: s, reason: collision with root package name */
    public boolean f16035s = false;

    @Deprecated
    public LocationRequest() {
    }

    public static void c(long j6) {
        if (j6 >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("invalid interval: ");
        sb.append(j6);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void b(int i6) {
        if (i6 != 100 && i6 != 102 && i6 != 104 && i6 != 105) {
            StringBuilder sb = new StringBuilder(28);
            sb.append("invalid quality: ");
            sb.append(i6);
            throw new IllegalArgumentException(sb.toString());
        }
        this.f16027k = i6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f16027k == locationRequest.f16027k) {
                long j6 = this.f16028l;
                long j7 = locationRequest.f16028l;
                if (j6 == j7 && this.f16029m == locationRequest.f16029m && this.f16030n == locationRequest.f16030n && this.f16031o == locationRequest.f16031o && this.f16032p == locationRequest.f16032p && this.f16033q == locationRequest.f16033q) {
                    long j8 = this.f16034r;
                    if (j8 >= j6) {
                        j6 = j8;
                    }
                    long j9 = locationRequest.f16034r;
                    if (j9 >= j7) {
                        j7 = j9;
                    }
                    if (j6 == j7 && this.f16035s == locationRequest.f16035s) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f16027k), Long.valueOf(this.f16028l), Float.valueOf(this.f16033q), Long.valueOf(this.f16034r)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Request[");
        int i6 = this.f16027k;
        if (i6 != 100) {
            if (i6 != 102) {
                if (i6 != 104) {
                    if (i6 != 105) {
                        str = "???";
                    } else {
                        str = "PRIORITY_NO_POWER";
                    }
                } else {
                    str = "PRIORITY_LOW_POWER";
                }
            } else {
                str = "PRIORITY_BALANCED_POWER_ACCURACY";
            }
        } else {
            str = "PRIORITY_HIGH_ACCURACY";
        }
        sb.append(str);
        if (this.f16027k != 105) {
            sb.append(" requested=");
            sb.append(this.f16028l);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.f16029m);
        sb.append("ms");
        long j6 = this.f16028l;
        long j7 = this.f16034r;
        if (j7 > j6) {
            sb.append(" maxWait=");
            sb.append(j7);
            sb.append("ms");
        }
        float f6 = this.f16033q;
        if (f6 > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(f6);
            sb.append("m");
        }
        long j8 = this.f16031o;
        if (j8 != Long.MAX_VALUE) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j8 - elapsedRealtime);
            sb.append("ms");
        }
        int i7 = this.f16032p;
        if (i7 != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(i7);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        int i7 = this.f16027k;
        i.f0(parcel, 1, 4);
        parcel.writeInt(i7);
        long j6 = this.f16028l;
        i.f0(parcel, 2, 8);
        parcel.writeLong(j6);
        long j7 = this.f16029m;
        i.f0(parcel, 3, 8);
        parcel.writeLong(j7);
        boolean z5 = this.f16030n;
        i.f0(parcel, 4, 4);
        parcel.writeInt(z5 ? 1 : 0);
        long j8 = this.f16031o;
        i.f0(parcel, 5, 8);
        parcel.writeLong(j8);
        i.f0(parcel, 6, 4);
        parcel.writeInt(this.f16032p);
        i.f0(parcel, 7, 4);
        parcel.writeFloat(this.f16033q);
        i.f0(parcel, 8, 8);
        parcel.writeLong(this.f16034r);
        boolean z6 = this.f16035s;
        i.f0(parcel, 9, 4);
        parcel.writeInt(z6 ? 1 : 0);
        i.d0(parcel, b02);
    }
}
