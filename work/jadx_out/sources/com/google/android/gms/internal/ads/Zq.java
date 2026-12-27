package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Zq extends X1.a {
    public static final Parcelable.Creator<Zq> CREATOR = new C0351Qb(14);

    /* renamed from: k, reason: collision with root package name */
    public final Context f11246k;

    /* renamed from: l, reason: collision with root package name */
    public final int f11247l;

    /* renamed from: m, reason: collision with root package name */
    public final Yq f11248m;

    /* renamed from: n, reason: collision with root package name */
    public final int f11249n;

    /* renamed from: o, reason: collision with root package name */
    public final int f11250o;

    /* renamed from: p, reason: collision with root package name */
    public final int f11251p;

    /* renamed from: q, reason: collision with root package name */
    public final String f11252q;

    /* renamed from: r, reason: collision with root package name */
    public final int f11253r;

    /* renamed from: s, reason: collision with root package name */
    public final int f11254s;

    /* renamed from: t, reason: collision with root package name */
    public final int f11255t;

    public Zq(int i6, int i7, int i8, int i9, String str, int i10, int i11) {
        Yq[] values = Yq.values();
        this.f11246k = null;
        this.f11247l = i6;
        this.f11248m = values[i6];
        this.f11249n = i7;
        this.f11250o = i8;
        this.f11251p = i9;
        this.f11252q = str;
        this.f11253r = i10;
        this.f11255t = new int[]{1, 2, 3}[i10];
        this.f11254s = i11;
        int i12 = new int[]{1}[i11];
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f11247l);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f11249n);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f11250o);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f11251p);
        android.support.v4.media.session.i.W(parcel, 5, this.f11252q);
        android.support.v4.media.session.i.f0(parcel, 6, 4);
        parcel.writeInt(this.f11253r);
        android.support.v4.media.session.i.f0(parcel, 7, 4);
        parcel.writeInt(this.f11254s);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    public Zq(Context context, Yq yq, int i6, int i7, int i8, String str, String str2, String str3) {
        int i9;
        Yq.values();
        this.f11246k = context;
        this.f11247l = yq.ordinal();
        this.f11248m = yq;
        this.f11249n = i6;
        this.f11250o = i7;
        this.f11251p = i8;
        this.f11252q = str;
        if ("oldest".equals(str2)) {
            i9 = 1;
        } else {
            i9 = (!"lru".equals(str2) && "lfu".equals(str2)) ? 3 : 2;
        }
        this.f11255t = i9;
        this.f11253r = i9 - 1;
        "onAdClosed".equals(str3);
        this.f11254s = 0;
    }
}
