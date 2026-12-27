package com.google.android.gms.ads.internal.util;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.ads.internal.util.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0245n extends X1.a {
    public static final Parcelable.Creator<C0245n> CREATOR = new android.support.v4.media.session.h(11);

    /* renamed from: k, reason: collision with root package name */
    public final String f7049k;

    /* renamed from: l, reason: collision with root package name */
    public final int f7050l;

    public C0245n(String str, int i6) {
        this.f7049k = str == null ? "" : str;
        this.f7050l = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f7049k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f7050l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
