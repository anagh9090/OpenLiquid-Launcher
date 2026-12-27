package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.ads.Oc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0340Oc extends X1.a {
    public static final Parcelable.Creator<C0340Oc> CREATOR = new C0351Qb(8);

    /* renamed from: k, reason: collision with root package name */
    public final String f9615k;

    /* renamed from: l, reason: collision with root package name */
    public final String f9616l;

    public C0340Oc(String str, String str2) {
        this.f9615k = str;
        this.f9616l = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f9615k);
        android.support.v4.media.session.i.W(parcel, 2, this.f9616l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
