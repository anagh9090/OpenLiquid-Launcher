package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class L0 extends O0 {
    public static final Parcelable.Creator<L0> CREATOR = new C0(8);

    /* renamed from: l, reason: collision with root package name */
    public final String f9131l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9132m;

    /* renamed from: n, reason: collision with root package name */
    public final String f9133n;

    public L0(Parcel parcel) {
        super("COMM");
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f9131l = readString;
        this.f9132m = parcel.readString();
        this.f9133n = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && L0.class == obj.getClass()) {
            L0 l02 = (L0) obj;
            if (AbstractC1230sp.c(this.f9132m, l02.f9132m) && AbstractC1230sp.c(this.f9131l, l02.f9131l) && AbstractC1230sp.c(this.f9133n, l02.f9133n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8 = 0;
        String str = this.f9131l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        String str2 = this.f9132m;
        if (str2 != null) {
            i7 = str2.hashCode();
        } else {
            i7 = 0;
        }
        int i9 = i6 + 527;
        String str3 = this.f9133n;
        if (str3 != null) {
            i8 = str3.hashCode();
        }
        return (((i9 * 31) + i7) * 31) + i8;
    }

    @Override // com.google.android.gms.internal.ads.O0
    public final String toString() {
        return this.f9531k + ": language=" + this.f9131l + ", description=" + this.f9132m + ", text=" + this.f9133n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f9531k);
        parcel.writeString(this.f9131l);
        parcel.writeString(this.f9133n);
    }

    public L0(String str, String str2, String str3) {
        super("COMM");
        this.f9131l = str;
        this.f9132m = str2;
        this.f9133n = str3;
    }
}
