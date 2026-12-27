package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class K9 extends X1.a {
    public static final Parcelable.Creator<K9> CREATOR = new C0(27);

    /* renamed from: k, reason: collision with root package name */
    public final String f9042k;

    /* renamed from: l, reason: collision with root package name */
    public final Bundle f9043l;

    public K9(String str, Bundle bundle) {
        this.f9042k = str;
        this.f9043l = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f9042k);
        android.support.v4.media.session.i.S(parcel, 2, this.f9043l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
