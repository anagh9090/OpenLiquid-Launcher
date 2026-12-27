package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class I0 extends O0 {
    public static final Parcelable.Creator<I0> CREATOR = new C0(5);

    /* renamed from: l, reason: collision with root package name */
    public final byte[] f8682l;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public I0(Parcel parcel) {
        super(r0);
        String readString = parcel.readString();
        int i6 = AbstractC1230sp.f14158a;
        this.f8682l = parcel.createByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && I0.class == obj.getClass()) {
            I0 i02 = (I0) obj;
            if (this.f9531k.equals(i02.f9531k) && Arrays.equals(this.f8682l, i02.f8682l)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8682l) + ((this.f9531k.hashCode() + 527) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f9531k);
        parcel.writeByteArray(this.f8682l);
    }

    public I0(String str, byte[] bArr) {
        super(str);
        this.f8682l = bArr;
    }
}
