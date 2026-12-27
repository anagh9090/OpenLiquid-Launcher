package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class J0 extends O0 {
    public static final Parcelable.Creator<J0> CREATOR = new C0(6);

    /* renamed from: l, reason: collision with root package name */
    public final String f8805l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8806m;

    /* renamed from: n, reason: collision with root package name */
    public final int f8807n;

    /* renamed from: o, reason: collision with root package name */
    public final long f8808o;

    /* renamed from: p, reason: collision with root package name */
    public final long f8809p;

    /* renamed from: q, reason: collision with root package name */
    public final O0[] f8810q;

    public J0(Parcel parcel) {
        super("CHAP");
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f8805l = readString;
        this.f8806m = parcel.readInt();
        this.f8807n = parcel.readInt();
        this.f8808o = parcel.readLong();
        this.f8809p = parcel.readLong();
        int readInt = parcel.readInt();
        this.f8810q = new O0[readInt];
        for (int i7 = 0; i7 < readInt; i7++) {
            this.f8810q[i7] = (O0) parcel.readParcelable(O0.class.getClassLoader());
        }
    }

    @Override // com.google.android.gms.internal.ads.O0, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && J0.class == obj.getClass()) {
            J0 j02 = (J0) obj;
            if (this.f8806m == j02.f8806m && this.f8807n == j02.f8807n && this.f8808o == j02.f8808o && this.f8809p == j02.f8809p && AbstractC1230sp.c(this.f8805l, j02.f8805l) && Arrays.equals(this.f8810q, j02.f8810q)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        String str = this.f8805l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return ((((((((this.f8806m + 527) * 31) + this.f8807n) * 31) + ((int) this.f8808o)) * 31) + ((int) this.f8809p)) * 31) + i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f8805l);
        parcel.writeInt(this.f8806m);
        parcel.writeInt(this.f8807n);
        parcel.writeLong(this.f8808o);
        parcel.writeLong(this.f8809p);
        O0[] o0Arr = this.f8810q;
        parcel.writeInt(o0Arr.length);
        for (O0 o02 : o0Arr) {
            parcel.writeParcelable(o02, 0);
        }
    }

    public J0(String str, int i6, int i7, long j6, long j7, O0[] o0Arr) {
        super("CHAP");
        this.f8805l = str;
        this.f8806m = i6;
        this.f8807n = i7;
        this.f8808o = j6;
        this.f8809p = j7;
        this.f8810q = o0Arr;
    }
}
