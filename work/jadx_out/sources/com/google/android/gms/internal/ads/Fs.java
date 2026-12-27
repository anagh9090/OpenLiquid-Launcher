package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Fs extends X1.a {
    public static final Parcelable.Creator<Fs> CREATOR = new C0351Qb(15);

    /* renamed from: k, reason: collision with root package name */
    public final int f8227k;

    /* renamed from: l, reason: collision with root package name */
    public final byte[] f8228l;

    public Fs(int i6, byte[] bArr) {
        this.f8227k = i6;
        this.f8228l = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f8227k);
        android.support.v4.media.session.i.T(parcel, 2, this.f8228l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
