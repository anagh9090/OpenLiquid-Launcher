package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.ads.qq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1144qq implements InterfaceC1032o9 {
    public static final Parcelable.Creator<C1144qq> CREATOR = new C0351Qb(13);

    /* renamed from: k, reason: collision with root package name */
    public final long f13899k;

    /* renamed from: l, reason: collision with root package name */
    public final long f13900l;

    /* renamed from: m, reason: collision with root package name */
    public final long f13901m;

    public C1144qq(long j6, long j7, long j8) {
        this.f13899k = j6;
        this.f13900l = j7;
        this.f13901m = j8;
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
        if (!(obj instanceof C1144qq)) {
            return false;
        }
        C1144qq c1144qq = (C1144qq) obj;
        if (this.f13899k == c1144qq.f13899k && this.f13900l == c1144qq.f13900l && this.f13901m == c1144qq.f13901m) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f13899k;
        int i6 = ((int) (j6 ^ (j6 >>> 32))) + 527;
        long j7 = this.f13901m;
        long j8 = j7 ^ (j7 >>> 32);
        long j9 = this.f13900l;
        return (((i6 * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31) + ((int) j8);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f13899k + ", modification time=" + this.f13900l + ", timescale=" + this.f13901m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeLong(this.f13899k);
        parcel.writeLong(this.f13900l);
        parcel.writeLong(this.f13901m);
    }

    public /* synthetic */ C1144qq(Parcel parcel) {
        this.f13899k = parcel.readLong();
        this.f13900l = parcel.readLong();
        this.f13901m = parcel.readLong();
    }
}
