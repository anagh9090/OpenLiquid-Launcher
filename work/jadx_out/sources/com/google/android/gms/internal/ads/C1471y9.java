package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.y9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1471y9 implements Parcelable {
    public static final Parcelable.Creator<C1471y9> CREATOR = new C0(23);

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC1032o9[] f15512k;

    /* renamed from: l, reason: collision with root package name */
    public final long f15513l;

    public C1471y9(long j6, InterfaceC1032o9... interfaceC1032o9Arr) {
        this.f15513l = j6;
        this.f15512k = interfaceC1032o9Arr;
    }

    public final C1471y9 b(InterfaceC1032o9... interfaceC1032o9Arr) {
        int length = interfaceC1032o9Arr.length;
        if (length == 0) {
            return this;
        }
        int i6 = AbstractC1230sp.f14158a;
        InterfaceC1032o9[] interfaceC1032o9Arr2 = this.f15512k;
        int length2 = interfaceC1032o9Arr2.length;
        Object[] copyOf = Arrays.copyOf(interfaceC1032o9Arr2, length2 + length);
        System.arraycopy(interfaceC1032o9Arr, 0, copyOf, length2, length);
        return new C1471y9(this.f15513l, (InterfaceC1032o9[]) copyOf);
    }

    public final C1471y9 c(C1471y9 c1471y9) {
        if (c1471y9 == null) {
            return this;
        }
        return b(c1471y9.f15512k);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1471y9.class == obj.getClass()) {
            C1471y9 c1471y9 = (C1471y9) obj;
            if (Arrays.equals(this.f15512k, c1471y9.f15512k) && this.f15513l == c1471y9.f15513l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f15512k) * 31;
        long j6 = this.f15513l;
        return hashCode + ((int) (j6 ^ (j6 >>> 32)));
    }

    public final String toString() {
        String m5;
        long j6 = this.f15513l;
        String arrays = Arrays.toString(this.f15512k);
        if (j6 == -9223372036854775807L) {
            m5 = "";
        } else {
            m5 = Up.m(", presentationTimeUs=", j6);
        }
        return AbstractC1854a.o("entries=", arrays, m5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        InterfaceC1032o9[] interfaceC1032o9Arr = this.f15512k;
        parcel.writeInt(interfaceC1032o9Arr.length);
        for (InterfaceC1032o9 interfaceC1032o9 : interfaceC1032o9Arr) {
            parcel.writeParcelable(interfaceC1032o9, 0);
        }
        parcel.writeLong(this.f15513l);
    }

    public C1471y9(Parcel parcel) {
        this.f15512k = new InterfaceC1032o9[parcel.readInt()];
        int i6 = 0;
        while (true) {
            InterfaceC1032o9[] interfaceC1032o9Arr = this.f15512k;
            if (i6 < interfaceC1032o9Arr.length) {
                interfaceC1032o9Arr[i6] = (InterfaceC1032o9) parcel.readParcelable(InterfaceC1032o9.class.getClassLoader());
                i6++;
            } else {
                this.f15513l = parcel.readLong();
                return;
            }
        }
    }

    public C1471y9(List list) {
        this(-9223372036854775807L, (InterfaceC1032o9[]) list.toArray(new InterfaceC1032o9[0]));
    }
}
