package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class G0 implements InterfaceC1032o9 {
    public static final Parcelable.Creator<G0> CREATOR = new C0(3);

    /* renamed from: k, reason: collision with root package name */
    public final int f8238k;

    /* renamed from: l, reason: collision with root package name */
    public final String f8239l;

    /* renamed from: m, reason: collision with root package name */
    public final String f8240m;

    /* renamed from: n, reason: collision with root package name */
    public final String f8241n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f8242o;

    /* renamed from: p, reason: collision with root package name */
    public final int f8243p;

    public G0(int i6, int i7, String str, String str2, String str3, boolean z5) {
        boolean z6 = true;
        if (i7 != -1 && i7 <= 0) {
            z6 = false;
        }
        K.M(z6);
        this.f8238k = i6;
        this.f8239l = str;
        this.f8240m = str2;
        this.f8241n = str3;
        this.f8242o = z5;
        this.f8243p = i7;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1032o9
    public final void a(C1338v8 c1338v8) {
        String str = this.f8240m;
        if (str != null) {
            c1338v8.f14963v = str;
        }
        String str2 = this.f8239l;
        if (str2 != null) {
            c1338v8.f14962u = str2;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && G0.class == obj.getClass()) {
            G0 g02 = (G0) obj;
            if (this.f8238k == g02.f8238k && AbstractC1230sp.c(this.f8239l, g02.f8239l) && AbstractC1230sp.c(this.f8240m, g02.f8240m) && AbstractC1230sp.c(this.f8241n, g02.f8241n) && this.f8242o == g02.f8242o && this.f8243p == g02.f8243p) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8 = 0;
        String str = this.f8239l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        String str2 = this.f8240m;
        if (str2 != null) {
            i7 = str2.hashCode();
        } else {
            i7 = 0;
        }
        int i9 = ((this.f8238k + 527) * 31) + i6;
        String str3 = this.f8241n;
        if (str3 != null) {
            i8 = str3.hashCode();
        }
        return (((((((i9 * 31) + i7) * 31) + i8) * 31) + (this.f8242o ? 1 : 0)) * 31) + this.f8243p;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f8240m + "\", genre=\"" + this.f8239l + "\", bitrate=" + this.f8238k + ", metadataInterval=" + this.f8243p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f8238k);
        parcel.writeString(this.f8239l);
        parcel.writeString(this.f8240m);
        parcel.writeString(this.f8241n);
        int i7 = AbstractC1230sp.f14158a;
        parcel.writeInt(this.f8242o ? 1 : 0);
        parcel.writeInt(this.f8243p);
    }

    public G0(Parcel parcel) {
        this.f8238k = parcel.readInt();
        this.f8239l = parcel.readString();
        this.f8240m = parcel.readString();
        this.f8241n = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f8242o = parcel.readInt() != 0;
        this.f8243p = parcel.readInt();
    }
}
