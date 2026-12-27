package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class F9 extends X1.a {
    public static final Parcelable.Creator<F9> CREATOR = new C0(26);

    /* renamed from: k, reason: collision with root package name */
    public final String f8153k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f8154l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8155m;

    /* renamed from: n, reason: collision with root package name */
    public final String f8156n;

    public F9(String str, int i6, String str2, boolean z5) {
        this.f8153k = str;
        this.f8154l = z5;
        this.f8155m = i6;
        this.f8156n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f8153k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f8154l ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f8155m);
        android.support.v4.media.session.i.W(parcel, 4, this.f8156n);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
