package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class D0 implements InterfaceC1032o9 {
    public static final Parcelable.Creator<D0> CREATOR;

    /* renamed from: k, reason: collision with root package name */
    public final String f7578k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7579l;

    /* renamed from: m, reason: collision with root package name */
    public final long f7580m;

    /* renamed from: n, reason: collision with root package name */
    public final long f7581n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f7582o;

    /* renamed from: p, reason: collision with root package name */
    public int f7583p;

    static {
        S s4 = new S();
        s4.b("application/id3");
        new A0(s4);
        S s5 = new S();
        s5.b("application/x-scte35");
        new A0(s5);
        CREATOR = new C0(0);
    }

    public D0(Parcel parcel) {
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f7578k = readString;
        this.f7579l = parcel.readString();
        this.f7580m = parcel.readLong();
        this.f7581n = parcel.readLong();
        this.f7582o = parcel.createByteArray();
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
        if (obj != null && D0.class == obj.getClass()) {
            D0 d02 = (D0) obj;
            if (this.f7580m == d02.f7580m && this.f7581n == d02.f7581n && AbstractC1230sp.c(this.f7578k, d02.f7578k) && AbstractC1230sp.c(this.f7579l, d02.f7579l) && Arrays.equals(this.f7582o, d02.f7582o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7 = this.f7583p;
        if (i7 == 0) {
            int i8 = 0;
            String str = this.f7578k;
            if (str != null) {
                i6 = str.hashCode();
            } else {
                i6 = 0;
            }
            String str2 = this.f7579l;
            if (str2 != null) {
                i8 = str2.hashCode();
            }
            long j6 = this.f7581n;
            long j7 = this.f7580m;
            int hashCode = Arrays.hashCode(this.f7582o) + ((((((((i6 + 527) * 31) + i8) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31);
            this.f7583p = hashCode;
            return hashCode;
        }
        return i7;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f7578k + ", id=" + this.f7581n + ", durationMs=" + this.f7580m + ", value=" + this.f7579l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f7578k);
        parcel.writeString(this.f7579l);
        parcel.writeLong(this.f7580m);
        parcel.writeLong(this.f7581n);
        parcel.writeByteArray(this.f7582o);
    }
}
