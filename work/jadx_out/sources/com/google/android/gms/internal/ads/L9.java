package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class L9 extends X1.a {
    public static final Parcelable.Creator<L9> CREATOR = new C0(28);

    /* renamed from: k, reason: collision with root package name */
    public final int f9148k;

    /* renamed from: l, reason: collision with root package name */
    public final int f9149l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9150m;

    /* renamed from: n, reason: collision with root package name */
    public final int f9151n;

    public L9(int i6, int i7, int i8, String str) {
        this.f9148k = i6;
        this.f9149l = i7;
        this.f9150m = str;
        this.f9151n = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f9149l);
        android.support.v4.media.session.i.W(parcel, 2, this.f9150m);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f9151n);
        android.support.v4.media.session.i.f0(parcel, 1000, 4);
        parcel.writeInt(this.f9148k);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
