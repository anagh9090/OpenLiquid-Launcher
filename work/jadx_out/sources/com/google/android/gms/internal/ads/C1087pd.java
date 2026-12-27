package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.ads.pd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1087pd extends X1.a {
    public static final Parcelable.Creator<C1087pd> CREATOR = new C0351Qb(10);

    /* renamed from: k, reason: collision with root package name */
    public final String f13550k;

    /* renamed from: l, reason: collision with root package name */
    public final String f13551l;

    /* renamed from: m, reason: collision with root package name */
    public final B1.Y0 f13552m;

    /* renamed from: n, reason: collision with root package name */
    public final B1.V0 f13553n;

    public C1087pd(String str, String str2, B1.Y0 y02, B1.V0 v02) {
        this.f13550k = str;
        this.f13551l = str2;
        this.f13552m = y02;
        this.f13553n = v02;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f13550k);
        android.support.v4.media.session.i.W(parcel, 2, this.f13551l);
        android.support.v4.media.session.i.V(parcel, 3, this.f13552m, i6);
        android.support.v4.media.session.i.V(parcel, 4, this.f13553n, i6);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
