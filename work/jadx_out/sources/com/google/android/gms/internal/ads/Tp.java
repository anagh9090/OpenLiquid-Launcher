package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Tp implements InterfaceC1032o9 {
    public static final Parcelable.Creator<Tp> CREATOR = new C0351Qb(12);

    /* renamed from: k, reason: collision with root package name */
    public final float f10342k;

    /* renamed from: l, reason: collision with root package name */
    public final float f10343l;

    public Tp(float f6, float f7) {
        boolean z5 = false;
        if (f6 >= -90.0f && f6 <= 90.0f && f7 >= -180.0f && f7 <= 180.0f) {
            z5 = true;
        }
        K.S("Invalid latitude or longitude", z5);
        this.f10342k = f6;
        this.f10343l = f7;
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
        if (obj != null && Tp.class == obj.getClass()) {
            Tp tp = (Tp) obj;
            if (this.f10342k == tp.f10342k && this.f10343l == tp.f10343l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f10342k).hashCode() + 527) * 31) + Float.valueOf(this.f10343l).hashCode();
    }

    public final String toString() {
        return "xyz: latitude=" + this.f10342k + ", longitude=" + this.f10343l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeFloat(this.f10342k);
        parcel.writeFloat(this.f10343l);
    }

    public /* synthetic */ Tp(Parcel parcel) {
        this.f10342k = parcel.readFloat();
        this.f10343l = parcel.readFloat();
    }
}
