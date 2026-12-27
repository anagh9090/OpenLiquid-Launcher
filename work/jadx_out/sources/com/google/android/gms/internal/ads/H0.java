package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class H0 extends O0 {
    public static final Parcelable.Creator<H0> CREATOR = new C0(4);

    /* renamed from: l, reason: collision with root package name */
    public final String f8500l;

    /* renamed from: m, reason: collision with root package name */
    public final String f8501m;

    /* renamed from: n, reason: collision with root package name */
    public final int f8502n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f8503o;

    public H0(Parcel parcel) {
        super("APIC");
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f8500l = readString;
        this.f8501m = parcel.readString();
        this.f8502n = parcel.readInt();
        this.f8503o = parcel.createByteArray();
    }

    @Override // com.google.android.gms.internal.ads.O0, com.google.android.gms.internal.ads.InterfaceC1032o9
    public final void a(C1338v8 c1338v8) {
        c1338v8.a(this.f8502n, this.f8503o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && H0.class == obj.getClass()) {
            H0 h02 = (H0) obj;
            if (this.f8502n == h02.f8502n && AbstractC1230sp.c(this.f8500l, h02.f8500l) && AbstractC1230sp.c(this.f8501m, h02.f8501m) && Arrays.equals(this.f8503o, h02.f8503o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7 = 0;
        String str = this.f8500l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        String str2 = this.f8501m;
        if (str2 != null) {
            i7 = str2.hashCode();
        }
        return Arrays.hashCode(this.f8503o) + ((((((this.f8502n + 527) * 31) + i6) * 31) + i7) * 31);
    }

    @Override // com.google.android.gms.internal.ads.O0
    public final String toString() {
        return this.f9531k + ": mimeType=" + this.f8500l + ", description=" + this.f8501m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f8500l);
        parcel.writeString(this.f8501m);
        parcel.writeInt(this.f8502n);
        parcel.writeByteArray(this.f8503o);
    }

    public H0(String str, String str2, int i6, byte[] bArr) {
        super("APIC");
        this.f8500l = str;
        this.f8501m = str2;
        this.f8502n = i6;
        this.f8503o = bArr;
    }
}
