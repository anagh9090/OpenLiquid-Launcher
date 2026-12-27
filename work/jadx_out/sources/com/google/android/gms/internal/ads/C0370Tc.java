package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.Tc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0370Tc extends X1.a {
    public static final Parcelable.Creator<C0370Tc> CREATOR = new C0351Qb(9);

    /* renamed from: k, reason: collision with root package name */
    public final String f10302k;

    /* renamed from: l, reason: collision with root package name */
    public final String f10303l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f10304m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f10305n;

    /* renamed from: o, reason: collision with root package name */
    public final List f10306o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f10307p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f10308q;

    /* renamed from: r, reason: collision with root package name */
    public final List f10309r;

    public C0370Tc(String str, String str2, boolean z5, boolean z6, List list, boolean z7, boolean z8, List list2) {
        this.f10302k = str;
        this.f10303l = str2;
        this.f10304m = z5;
        this.f10305n = z6;
        this.f10306o = list;
        this.f10307p = z7;
        this.f10308q = z8;
        this.f10309r = list2 == null ? new ArrayList() : list2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 2, this.f10302k);
        android.support.v4.media.session.i.W(parcel, 3, this.f10303l);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f10304m ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f10305n ? 1 : 0);
        android.support.v4.media.session.i.Y(parcel, 6, this.f10306o);
        android.support.v4.media.session.i.f0(parcel, 7, 4);
        parcel.writeInt(this.f10307p ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 8, 4);
        parcel.writeInt(this.f10308q ? 1 : 0);
        android.support.v4.media.session.i.Y(parcel, 9, this.f10309r);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
