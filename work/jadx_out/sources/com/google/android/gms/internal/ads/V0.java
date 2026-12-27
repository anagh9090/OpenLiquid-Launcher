package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class V0 implements InterfaceC1032o9 {
    public static final Parcelable.Creator<V0> CREATOR = new C0(15);

    /* renamed from: k, reason: collision with root package name */
    public final long f10493k;

    /* renamed from: l, reason: collision with root package name */
    public final long f10494l;

    /* renamed from: m, reason: collision with root package name */
    public final long f10495m;

    /* renamed from: n, reason: collision with root package name */
    public final long f10496n;

    /* renamed from: o, reason: collision with root package name */
    public final long f10497o;

    public V0(long j6, long j7, long j8, long j9, long j10) {
        this.f10493k = j6;
        this.f10494l = j7;
        this.f10495m = j8;
        this.f10496n = j9;
        this.f10497o = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1032o9
    public final /* synthetic */ void a(C1338v8 c1338v8) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && V0.class == obj.getClass()) {
            V0 v02 = (V0) obj;
            if (this.f10493k == v02.f10493k && this.f10494l == v02.f10494l && this.f10495m == v02.f10495m && this.f10496n == v02.f10496n && this.f10497o == v02.f10497o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f10493k;
        int i6 = ((int) (j6 ^ (j6 >>> 32))) + 527;
        long j7 = this.f10497o;
        long j8 = j7 ^ (j7 >>> 32);
        long j9 = this.f10496n;
        long j10 = j9 ^ (j9 >>> 32);
        long j11 = this.f10495m;
        long j12 = j11 ^ (j11 >>> 32);
        long j13 = this.f10494l;
        return (((((((i6 * 31) + ((int) (j13 ^ (j13 >>> 32)))) * 31) + ((int) j12)) * 31) + ((int) j10)) * 31) + ((int) j8);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f10493k + ", photoSize=" + this.f10494l + ", photoPresentationTimestampUs=" + this.f10495m + ", videoStartPosition=" + this.f10496n + ", videoSize=" + this.f10497o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeLong(this.f10493k);
        parcel.writeLong(this.f10494l);
        parcel.writeLong(this.f10495m);
        parcel.writeLong(this.f10496n);
        parcel.writeLong(this.f10497o);
    }

    public /* synthetic */ V0(Parcel parcel) {
        this.f10493k = parcel.readLong();
        this.f10494l = parcel.readLong();
        this.f10495m = parcel.readLong();
        this.f10496n = parcel.readLong();
        this.f10497o = parcel.readLong();
    }
}
