package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Y0 implements InterfaceC1032o9 {
    public static final Parcelable.Creator<Y0> CREATOR = new C0(18);

    /* renamed from: k, reason: collision with root package name */
    public final float f10984k;

    /* renamed from: l, reason: collision with root package name */
    public final int f10985l;

    public Y0(int i6, float f6) {
        this.f10984k = f6;
        this.f10985l = i6;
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
        if (obj != null && Y0.class == obj.getClass()) {
            Y0 y02 = (Y0) obj;
            if (this.f10984k == y02.f10984k && this.f10985l == y02.f10985l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f10984k).hashCode() + 527) * 31) + this.f10985l;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f10984k + ", svcTemporalLayerCount=" + this.f10985l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeFloat(this.f10984k);
        parcel.writeInt(this.f10985l);
    }

    public /* synthetic */ Y0(Parcel parcel) {
        this.f10984k = parcel.readFloat();
        this.f10985l = parcel.readInt();
    }
}
