package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.ads.z9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1515z9 extends X1.a {
    public static final Parcelable.Creator<C1515z9> CREATOR = new C0(24);

    /* renamed from: k, reason: collision with root package name */
    public final String f15752k;

    /* renamed from: l, reason: collision with root package name */
    public final String[] f15753l;

    /* renamed from: m, reason: collision with root package name */
    public final String[] f15754m;

    public C1515z9(String str, String[] strArr, String[] strArr2) {
        this.f15752k = str;
        this.f15753l = strArr;
        this.f15754m = strArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f15752k);
        android.support.v4.media.session.i.X(parcel, 2, this.f15753l);
        android.support.v4.media.session.i.X(parcel, 3, this.f15754m);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
