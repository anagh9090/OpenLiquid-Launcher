package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Hs extends X1.a {
    public static final Parcelable.Creator<Hs> CREATOR = new C0351Qb(16);

    /* renamed from: k, reason: collision with root package name */
    public final int f8664k;

    /* renamed from: l, reason: collision with root package name */
    public final String f8665l;

    /* renamed from: m, reason: collision with root package name */
    public final String f8666m;

    public Hs(int i6, String str, String str2) {
        this.f8664k = i6;
        this.f8665l = str;
        this.f8666m = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f8664k);
        android.support.v4.media.session.i.W(parcel, 2, this.f8665l);
        android.support.v4.media.session.i.W(parcel, 3, this.f8666m);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
