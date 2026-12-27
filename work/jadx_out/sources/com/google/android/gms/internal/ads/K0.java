package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class K0 extends O0 {
    public static final Parcelable.Creator<K0> CREATOR = new C0(7);

    /* renamed from: l, reason: collision with root package name */
    public final String f8969l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f8970m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f8971n;

    /* renamed from: o, reason: collision with root package name */
    public final String[] f8972o;

    /* renamed from: p, reason: collision with root package name */
    public final O0[] f8973p;

    public K0(Parcel parcel) {
        super("CTOC");
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f8969l = readString;
        this.f8970m = parcel.readByte() != 0;
        this.f8971n = parcel.readByte() != 0;
        this.f8972o = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.f8973p = new O0[readInt];
        for (int i7 = 0; i7 < readInt; i7++) {
            this.f8973p[i7] = (O0) parcel.readParcelable(O0.class.getClassLoader());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K0.class == obj.getClass()) {
            K0 k02 = (K0) obj;
            if (this.f8970m == k02.f8970m && this.f8971n == k02.f8971n && AbstractC1230sp.c(this.f8969l, k02.f8969l) && Arrays.equals(this.f8972o, k02.f8972o) && Arrays.equals(this.f8973p, k02.f8973p)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        String str = this.f8969l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return (((((this.f8970m ? 1 : 0) + 527) * 31) + (this.f8971n ? 1 : 0)) * 31) + i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f8969l);
        parcel.writeByte(this.f8970m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f8971n ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f8972o);
        O0[] o0Arr = this.f8973p;
        parcel.writeInt(o0Arr.length);
        for (O0 o02 : o0Arr) {
            parcel.writeParcelable(o02, 0);
        }
    }

    public K0(String str, boolean z5, boolean z6, String[] strArr, O0[] o0Arr) {
        super("CTOC");
        this.f8969l = str;
        this.f8970m = z5;
        this.f8971n = z6;
        this.f8972o = strArr;
        this.f8973p = o0Arr;
    }
}
