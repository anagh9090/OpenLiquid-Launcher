package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Is extends X1.a {
    public static final Parcelable.Creator<Is> CREATOR = new C0351Qb(17);

    /* renamed from: k, reason: collision with root package name */
    public final int f8792k;

    /* renamed from: l, reason: collision with root package name */
    public C1115q4 f8793l = null;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f8794m;

    public Is(int i6, byte[] bArr) {
        this.f8792k = i6;
        this.f8794m = bArr;
        b();
    }

    public final void b() {
        C1115q4 c1115q4 = this.f8793l;
        if (c1115q4 != null || this.f8794m == null) {
            if (c1115q4 != null && this.f8794m == null) {
                return;
            }
            if (c1115q4 != null && this.f8794m != null) {
                throw new IllegalStateException("Invalid internal representation - full");
            }
            if (c1115q4 == null && this.f8794m == null) {
                throw new IllegalStateException("Invalid internal representation - empty");
            }
            throw new IllegalStateException("Impossible");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f8792k);
        byte[] bArr = this.f8794m;
        if (bArr == null) {
            bArr = this.f8793l.d();
        }
        android.support.v4.media.session.i.T(parcel, 2, bArr);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
