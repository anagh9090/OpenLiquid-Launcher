package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.ads.Zb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0405Zb extends X1.a {
    public static final Parcelable.Creator<C0405Zb> CREATOR = new C0351Qb(4);

    /* renamed from: k, reason: collision with root package name */
    public final String f11195k;

    /* renamed from: l, reason: collision with root package name */
    public final int f11196l;

    /* renamed from: m, reason: collision with root package name */
    public final Bundle f11197m;

    /* renamed from: n, reason: collision with root package name */
    public final byte[] f11198n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f11199o;

    /* renamed from: p, reason: collision with root package name */
    public final String f11200p;

    /* renamed from: q, reason: collision with root package name */
    public final String f11201q;

    public C0405Zb(String str, int i6, Bundle bundle, byte[] bArr, boolean z5, String str2, String str3) {
        this.f11195k = str;
        this.f11196l = i6;
        this.f11197m = bundle;
        this.f11198n = bArr;
        this.f11199o = z5;
        this.f11200p = str2;
        this.f11201q = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f11195k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f11196l);
        android.support.v4.media.session.i.S(parcel, 3, this.f11197m);
        android.support.v4.media.session.i.T(parcel, 4, this.f11198n);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f11199o ? 1 : 0);
        android.support.v4.media.session.i.W(parcel, 6, this.f11200p);
        android.support.v4.media.session.i.W(parcel, 7, this.f11201q);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
