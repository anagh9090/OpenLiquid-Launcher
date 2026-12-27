package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Ks extends X1.a {
    public static final Parcelable.Creator<Ks> CREATOR = new C0351Qb(18);

    /* renamed from: k, reason: collision with root package name */
    public final int f9107k;

    /* renamed from: l, reason: collision with root package name */
    public final int f9108l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9109m;

    /* renamed from: n, reason: collision with root package name */
    public final String f9110n;

    /* renamed from: o, reason: collision with root package name */
    public final int f9111o;

    public Ks(int i6, int i7, int i8, String str, String str2) {
        this.f9107k = i6;
        this.f9108l = i7;
        this.f9109m = str;
        this.f9110n = str2;
        this.f9111o = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f9107k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f9108l);
        android.support.v4.media.session.i.W(parcel, 3, this.f9109m);
        android.support.v4.media.session.i.W(parcel, 4, this.f9110n);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f9111o);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
