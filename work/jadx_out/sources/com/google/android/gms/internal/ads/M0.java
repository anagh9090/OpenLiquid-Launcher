package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class M0 extends O0 {
    public static final Parcelable.Creator<M0> CREATOR = new C0(9);

    /* renamed from: l, reason: collision with root package name */
    public final String f9270l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9271m;

    /* renamed from: n, reason: collision with root package name */
    public final String f9272n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f9273o;

    public M0(Parcel parcel) {
        super("GEOB");
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f9270l = readString;
        this.f9271m = parcel.readString();
        this.f9272n = parcel.readString();
        this.f9273o = parcel.createByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && M0.class == obj.getClass()) {
            M0 m02 = (M0) obj;
            if (AbstractC1230sp.c(this.f9270l, m02.f9270l) && AbstractC1230sp.c(this.f9271m, m02.f9271m) && AbstractC1230sp.c(this.f9272n, m02.f9272n) && Arrays.equals(this.f9273o, m02.f9273o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8 = 0;
        String str = this.f9270l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        String str2 = this.f9271m;
        if (str2 != null) {
            i7 = str2.hashCode();
        } else {
            i7 = 0;
        }
        int i9 = i6 + 527;
        String str3 = this.f9272n;
        if (str3 != null) {
            i8 = str3.hashCode();
        }
        return Arrays.hashCode(this.f9273o) + (((((i9 * 31) + i7) * 31) + i8) * 31);
    }

    @Override // com.google.android.gms.internal.ads.O0
    public final String toString() {
        return this.f9531k + ": mimeType=" + this.f9270l + ", filename=" + this.f9271m + ", description=" + this.f9272n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f9270l);
        parcel.writeString(this.f9271m);
        parcel.writeString(this.f9272n);
        parcel.writeByteArray(this.f9273o);
    }

    public M0(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f9270l = str;
        this.f9271m = str2;
        this.f9272n = str3;
        this.f9273o = bArr;
    }
}
