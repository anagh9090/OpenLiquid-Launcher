package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.ads.uc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1305uc extends X1.a {
    public static final Parcelable.Creator<C1305uc> CREATOR = new C0351Qb(6);

    /* renamed from: k, reason: collision with root package name */
    public final B1.V0 f14789k;

    /* renamed from: l, reason: collision with root package name */
    public final String f14790l;

    public C1305uc(B1.V0 v02, String str) {
        this.f14789k = v02;
        this.f14790l = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.V(parcel, 2, this.f14789k, i6);
        android.support.v4.media.session.i.W(parcel, 3, this.f14790l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
