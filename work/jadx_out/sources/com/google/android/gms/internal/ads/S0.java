package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class S0 extends O0 {
    public static final Parcelable.Creator<S0> CREATOR = new C0(12);

    /* renamed from: l, reason: collision with root package name */
    public final String f10067l;

    /* renamed from: m, reason: collision with root package name */
    public final byte[] f10068m;

    public S0(Parcel parcel) {
        super("PRIV");
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f10067l = readString;
        this.f10068m = parcel.createByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && S0.class == obj.getClass()) {
            S0 s02 = (S0) obj;
            if (AbstractC1230sp.c(this.f10067l, s02.f10067l) && Arrays.equals(this.f10068m, s02.f10068m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        String str = this.f10067l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return Arrays.hashCode(this.f10068m) + ((i6 + 527) * 31);
    }

    @Override // com.google.android.gms.internal.ads.O0
    public final String toString() {
        return this.f9531k + ": owner=" + this.f10067l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f10067l);
        parcel.writeByteArray(this.f10068m);
    }

    public S0(String str, byte[] bArr) {
        super("PRIV");
        this.f10067l = str;
        this.f10068m = bArr;
    }
}
