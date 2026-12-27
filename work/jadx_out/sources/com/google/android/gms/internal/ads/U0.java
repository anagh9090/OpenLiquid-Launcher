package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class U0 extends O0 {
    public static final Parcelable.Creator<U0> CREATOR = new C0(14);

    /* renamed from: l, reason: collision with root package name */
    public final String f10363l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10364m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public U0(Parcel parcel) {
        super(r0);
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f10363l = parcel.readString();
        this.f10364m = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && U0.class == obj.getClass()) {
            U0 u02 = (U0) obj;
            if (this.f9531k.equals(u02.f9531k) && AbstractC1230sp.c(this.f10363l, u02.f10363l) && AbstractC1230sp.c(this.f10364m, u02.f10364m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f9531k.hashCode() + 527;
        int i7 = 0;
        String str = this.f10363l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int i8 = hashCode * 31;
        String str2 = this.f10364m;
        if (str2 != null) {
            i7 = str2.hashCode();
        }
        return ((i8 + i6) * 31) + i7;
    }

    @Override // com.google.android.gms.internal.ads.O0
    public final String toString() {
        return this.f9531k + ": url=" + this.f10364m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f9531k);
        parcel.writeString(this.f10363l);
        parcel.writeString(this.f10364m);
    }

    public U0(String str, String str2, String str3) {
        super(str);
        this.f10363l = str2;
        this.f10364m = str3;
    }
}
