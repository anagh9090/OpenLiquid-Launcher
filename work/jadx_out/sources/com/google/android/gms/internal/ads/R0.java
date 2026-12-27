package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class R0 extends O0 {
    public static final Parcelable.Creator<R0> CREATOR = new C0(11);

    /* renamed from: l, reason: collision with root package name */
    public final int f9924l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9925m;

    /* renamed from: n, reason: collision with root package name */
    public final int f9926n;

    /* renamed from: o, reason: collision with root package name */
    public final int[] f9927o;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f9928p;

    public R0(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f9924l = i6;
        this.f9925m = i7;
        this.f9926n = i8;
        this.f9927o = iArr;
        this.f9928p = iArr2;
    }

    @Override // com.google.android.gms.internal.ads.O0, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && R0.class == obj.getClass()) {
            R0 r02 = (R0) obj;
            if (this.f9924l == r02.f9924l && this.f9925m == r02.f9925m && this.f9926n == r02.f9926n && Arrays.equals(this.f9927o, r02.f9927o) && Arrays.equals(this.f9928p, r02.f9928p)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9928p) + ((Arrays.hashCode(this.f9927o) + ((((((this.f9924l + 527) * 31) + this.f9925m) * 31) + this.f9926n) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f9924l);
        parcel.writeInt(this.f9925m);
        parcel.writeInt(this.f9926n);
        parcel.writeIntArray(this.f9927o);
        parcel.writeIntArray(this.f9928p);
    }

    public R0(Parcel parcel) {
        super("MLLT");
        this.f9924l = parcel.readInt();
        this.f9925m = parcel.readInt();
        this.f9926n = parcel.readInt();
        int[] createIntArray = parcel.createIntArray();
        int i6 = AbstractC1230sp.f14158a;
        this.f9927o = createIntArray;
        this.f9928p = parcel.createIntArray();
    }
}
