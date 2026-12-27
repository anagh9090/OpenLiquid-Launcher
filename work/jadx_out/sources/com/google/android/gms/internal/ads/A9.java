package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class A9 extends X1.a {
    public static final Parcelable.Creator<A9> CREATOR = new C0(25);

    /* renamed from: k, reason: collision with root package name */
    public final boolean f7158k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7159l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7160m;

    /* renamed from: n, reason: collision with root package name */
    public final byte[] f7161n;

    /* renamed from: o, reason: collision with root package name */
    public final String[] f7162o;

    /* renamed from: p, reason: collision with root package name */
    public final String[] f7163p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f7164q;

    /* renamed from: r, reason: collision with root package name */
    public final long f7165r;

    public A9(boolean z5, String str, int i6, byte[] bArr, String[] strArr, String[] strArr2, boolean z6, long j6) {
        this.f7158k = z5;
        this.f7159l = str;
        this.f7160m = i6;
        this.f7161n = bArr;
        this.f7162o = strArr;
        this.f7163p = strArr2;
        this.f7164q = z6;
        this.f7165r = j6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f7158k ? 1 : 0);
        android.support.v4.media.session.i.W(parcel, 2, this.f7159l);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f7160m);
        android.support.v4.media.session.i.T(parcel, 4, this.f7161n);
        android.support.v4.media.session.i.X(parcel, 5, this.f7162o);
        android.support.v4.media.session.i.X(parcel, 6, this.f7163p);
        android.support.v4.media.session.i.f0(parcel, 7, 4);
        parcel.writeInt(this.f7164q ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 8, 8);
        parcel.writeLong(this.f7165r);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
