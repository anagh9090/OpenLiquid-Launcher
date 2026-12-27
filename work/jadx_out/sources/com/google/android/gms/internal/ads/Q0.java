package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Q0 extends O0 {
    public static final Parcelable.Creator<Q0> CREATOR = new C0(10);

    /* renamed from: l, reason: collision with root package name */
    public final String f9808l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9809m;

    /* renamed from: n, reason: collision with root package name */
    public final String f9810n;

    public Q0(Parcel parcel) {
        super("----");
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f9808l = readString;
        this.f9809m = parcel.readString();
        this.f9810n = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Q0.class == obj.getClass()) {
            Q0 q02 = (Q0) obj;
            if (AbstractC1230sp.c(this.f9809m, q02.f9809m) && AbstractC1230sp.c(this.f9808l, q02.f9808l) && AbstractC1230sp.c(this.f9810n, q02.f9810n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8 = 0;
        String str = this.f9808l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        String str2 = this.f9809m;
        if (str2 != null) {
            i7 = str2.hashCode();
        } else {
            i7 = 0;
        }
        int i9 = i6 + 527;
        String str3 = this.f9810n;
        if (str3 != null) {
            i8 = str3.hashCode();
        }
        return (((i9 * 31) + i7) * 31) + i8;
    }

    @Override // com.google.android.gms.internal.ads.O0
    public final String toString() {
        return this.f9531k + ": domain=" + this.f9808l + ", description=" + this.f9809m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f9531k);
        parcel.writeString(this.f9808l);
        parcel.writeString(this.f9810n);
    }

    public Q0(String str, String str2, String str3) {
        super("----");
        this.f9808l = str;
        this.f9809m = str2;
        this.f9810n = str3;
    }
}
