package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.lc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0910lc extends X1.a {
    public static final Parcelable.Creator<C0910lc> CREATOR = new C0351Qb(5);

    /* renamed from: k, reason: collision with root package name */
    public final Bundle f12930k;

    /* renamed from: l, reason: collision with root package name */
    public final E1.a f12931l;

    /* renamed from: m, reason: collision with root package name */
    public final ApplicationInfo f12932m;

    /* renamed from: n, reason: collision with root package name */
    public final String f12933n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f12934o;

    /* renamed from: p, reason: collision with root package name */
    public final PackageInfo f12935p;

    /* renamed from: q, reason: collision with root package name */
    public final String f12936q;

    /* renamed from: r, reason: collision with root package name */
    public final String f12937r;

    /* renamed from: s, reason: collision with root package name */
    public Zq f12938s;

    /* renamed from: t, reason: collision with root package name */
    public String f12939t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f12940u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f12941v;

    /* renamed from: w, reason: collision with root package name */
    public final Bundle f12942w;

    public C0910lc(Bundle bundle, E1.a aVar, ApplicationInfo applicationInfo, String str, ArrayList arrayList, PackageInfo packageInfo, String str2, String str3, Zq zq, String str4, boolean z5, boolean z6, Bundle bundle2) {
        this.f12930k = bundle;
        this.f12931l = aVar;
        this.f12933n = str;
        this.f12932m = applicationInfo;
        this.f12934o = arrayList;
        this.f12935p = packageInfo;
        this.f12936q = str2;
        this.f12937r = str3;
        this.f12938s = zq;
        this.f12939t = str4;
        this.f12940u = z5;
        this.f12941v = z6;
        this.f12942w = bundle2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.S(parcel, 1, this.f12930k);
        android.support.v4.media.session.i.V(parcel, 2, this.f12931l, i6);
        android.support.v4.media.session.i.V(parcel, 3, this.f12932m, i6);
        android.support.v4.media.session.i.W(parcel, 4, this.f12933n);
        android.support.v4.media.session.i.Y(parcel, 5, this.f12934o);
        android.support.v4.media.session.i.V(parcel, 6, this.f12935p, i6);
        android.support.v4.media.session.i.W(parcel, 7, this.f12936q);
        android.support.v4.media.session.i.W(parcel, 9, this.f12937r);
        android.support.v4.media.session.i.V(parcel, 10, this.f12938s, i6);
        android.support.v4.media.session.i.W(parcel, 11, this.f12939t);
        android.support.v4.media.session.i.f0(parcel, 12, 4);
        parcel.writeInt(this.f12940u ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 13, 4);
        parcel.writeInt(this.f12941v ? 1 : 0);
        android.support.v4.media.session.i.S(parcel, 14, this.f12942w);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
