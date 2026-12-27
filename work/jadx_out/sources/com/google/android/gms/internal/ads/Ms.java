package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Ms extends X1.a {
    public static final Parcelable.Creator<Ms> CREATOR = new C0351Qb(19);

    /* renamed from: k, reason: collision with root package name */
    public final int f9381k;

    /* renamed from: l, reason: collision with root package name */
    public final byte[] f9382l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9383m;

    public Ms(byte[] bArr, int i6, int i7) {
        byte[] copyOf;
        this.f9381k = i6;
        if (bArr == null) {
            copyOf = null;
        } else {
            copyOf = Arrays.copyOf(bArr, bArr.length);
        }
        this.f9382l = copyOf;
        this.f9383m = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f9381k);
        android.support.v4.media.session.i.T(parcel, 2, this.f9382l);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f9383m);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
