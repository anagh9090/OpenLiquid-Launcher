package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.Xb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0393Xb extends X1.a {
    public static final Parcelable.Creator<C0393Xb> CREATOR = new C0351Qb(2);

    /* renamed from: k, reason: collision with root package name */
    public final ApplicationInfo f10932k;

    /* renamed from: l, reason: collision with root package name */
    public final String f10933l;

    /* renamed from: m, reason: collision with root package name */
    public final PackageInfo f10934m;

    /* renamed from: n, reason: collision with root package name */
    public final String f10935n;

    /* renamed from: o, reason: collision with root package name */
    public final int f10936o;

    /* renamed from: p, reason: collision with root package name */
    public final String f10937p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f10938q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f10939r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f10940s;

    public C0393Xb(ApplicationInfo applicationInfo, String str, PackageInfo packageInfo, String str2, int i6, String str3, ArrayList arrayList, boolean z5, boolean z6) {
        this.f10933l = str;
        this.f10932k = applicationInfo;
        this.f10934m = packageInfo;
        this.f10935n = str2;
        this.f10936o = i6;
        this.f10937p = str3;
        this.f10938q = arrayList;
        this.f10939r = z5;
        this.f10940s = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.V(parcel, 1, this.f10932k, i6);
        android.support.v4.media.session.i.W(parcel, 2, this.f10933l);
        android.support.v4.media.session.i.V(parcel, 3, this.f10934m, i6);
        android.support.v4.media.session.i.W(parcel, 4, this.f10935n);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f10936o);
        android.support.v4.media.session.i.W(parcel, 6, this.f10937p);
        android.support.v4.media.session.i.Y(parcel, 7, this.f10938q);
        android.support.v4.media.session.i.f0(parcel, 8, 4);
        parcel.writeInt(this.f10939r ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 9, 4);
        parcel.writeInt(this.f10940s ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
