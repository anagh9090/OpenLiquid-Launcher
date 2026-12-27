package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Pp implements InterfaceC1032o9 {
    public static final Parcelable.Creator<Pp> CREATOR = new C0351Qb(11);

    /* renamed from: k, reason: collision with root package name */
    public final String f9781k;

    /* renamed from: l, reason: collision with root package name */
    public final byte[] f9782l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9783m;

    /* renamed from: n, reason: collision with root package name */
    public final int f9784n;

    public Pp(String str, byte[] bArr, int i6, int i7) {
        this.f9781k = str;
        this.f9782l = bArr;
        this.f9783m = i6;
        this.f9784n = i7;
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
        if (obj != null && Pp.class == obj.getClass()) {
            Pp pp = (Pp) obj;
            if (this.f9781k.equals(pp.f9781k) && Arrays.equals(this.f9782l, pp.f9782l) && this.f9783m == pp.f9783m && this.f9784n == pp.f9784n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f9782l) + ((this.f9781k.hashCode() + 527) * 31)) * 31) + this.f9783m) * 31) + this.f9784n;
    }

    public final String toString() {
        String str;
        byte[] bArr = this.f9782l;
        int i6 = this.f9784n;
        if (i6 != 1) {
            if (i6 != 23) {
                if (i6 != 67) {
                    int length = bArr.length;
                    StringBuilder sb = new StringBuilder(length + length);
                    for (int i7 = 0; i7 < bArr.length; i7++) {
                        sb.append(Character.forDigit((bArr[i7] >> 4) & 15, 16));
                        sb.append(Character.forDigit(bArr[i7] & 15, 16));
                    }
                    str = sb.toString();
                } else {
                    str = String.valueOf(At.C(bArr));
                }
            } else {
                str = String.valueOf(Float.intBitsToFloat(At.C(bArr)));
            }
        } else {
            int i8 = AbstractC1230sp.f14158a;
            str = new String(bArr, AbstractC1498yt.f15670c);
        }
        return "mdta: key=" + this.f9781k + ", value=" + str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f9781k);
        parcel.writeByteArray(this.f9782l);
        parcel.writeInt(this.f9783m);
        parcel.writeInt(this.f9784n);
    }

    public /* synthetic */ Pp(Parcel parcel) {
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f9781k = readString;
        this.f9782l = parcel.createByteArray();
        this.f9783m = parcel.readInt();
        this.f9784n = parcel.readInt();
    }
}
