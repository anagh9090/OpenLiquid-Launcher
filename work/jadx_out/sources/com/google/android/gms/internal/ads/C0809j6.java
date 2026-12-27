package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.j6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0809j6 extends X1.a {
    public static final Parcelable.Creator<C0809j6> CREATOR = new C0(21);

    /* renamed from: k, reason: collision with root package name */
    public final String f12594k;

    /* renamed from: l, reason: collision with root package name */
    public final long f12595l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12596m;

    /* renamed from: n, reason: collision with root package name */
    public final String f12597n;

    /* renamed from: o, reason: collision with root package name */
    public final String f12598o;

    /* renamed from: p, reason: collision with root package name */
    public final Bundle f12599p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f12600q;

    /* renamed from: r, reason: collision with root package name */
    public long f12601r;

    /* renamed from: s, reason: collision with root package name */
    public String f12602s;

    /* renamed from: t, reason: collision with root package name */
    public int f12603t;

    public C0809j6(String str, long j6, String str2, String str3, String str4, Bundle bundle, boolean z5, long j7, String str5, int i6) {
        this.f12594k = str;
        this.f12595l = j6;
        this.f12596m = str2 == null ? "" : str2;
        this.f12597n = str3 == null ? "" : str3;
        this.f12598o = str4 == null ? "" : str4;
        this.f12599p = bundle == null ? new Bundle() : bundle;
        this.f12600q = z5;
        this.f12601r = j7;
        this.f12602s = str5;
        this.f12603t = i6;
    }

    public static C0809j6 b(Uri uri) {
        long parseLong;
        try {
            if (!"gcache".equals(uri.getScheme())) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2) {
                E1.k.h("Expected 2 path parts for namespace and id, found :" + pathSegments.size());
                return null;
            }
            String str = pathSegments.get(0);
            String str2 = pathSegments.get(1);
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter("url");
            boolean equals = "1".equals(uri.getQueryParameter("read_only"));
            String queryParameter2 = uri.getQueryParameter("expiration");
            if (queryParameter2 == null) {
                parseLong = 0;
            } else {
                parseLong = Long.parseLong(queryParameter2);
            }
            long j6 = parseLong;
            Bundle bundle = new Bundle();
            for (String str3 : uri.getQueryParameterNames()) {
                if (str3.startsWith("tag.")) {
                    bundle.putString(str3.substring(4), uri.getQueryParameter(str3));
                }
            }
            return new C0809j6(queryParameter, j6, host, str, str2, bundle, equals, 0L, "", 0);
        } catch (NullPointerException | NumberFormatException unused) {
            E1.k.j(5);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 2, this.f12594k);
        android.support.v4.media.session.i.f0(parcel, 3, 8);
        parcel.writeLong(this.f12595l);
        android.support.v4.media.session.i.W(parcel, 4, this.f12596m);
        android.support.v4.media.session.i.W(parcel, 5, this.f12597n);
        android.support.v4.media.session.i.W(parcel, 6, this.f12598o);
        android.support.v4.media.session.i.S(parcel, 7, this.f12599p);
        android.support.v4.media.session.i.f0(parcel, 8, 4);
        parcel.writeInt(this.f12600q ? 1 : 0);
        long j6 = this.f12601r;
        android.support.v4.media.session.i.f0(parcel, 9, 8);
        parcel.writeLong(j6);
        android.support.v4.media.session.i.W(parcel, 10, this.f12602s);
        int i7 = this.f12603t;
        android.support.v4.media.session.i.f0(parcel, 11, 4);
        parcel.writeInt(i7);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
