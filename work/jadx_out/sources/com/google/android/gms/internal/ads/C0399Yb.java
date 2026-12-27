package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.Yb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0399Yb extends X1.a {
    public static final Parcelable.Creator<C0399Yb> CREATOR = new C0351Qb(3);

    /* renamed from: k, reason: collision with root package name */
    public final boolean f11043k;

    /* renamed from: l, reason: collision with root package name */
    public final List f11044l;

    public C0399Yb(boolean z5, List list) {
        this.f11043k = z5;
        this.f11044l = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f11043k ? 1 : 0);
        android.support.v4.media.session.i.Y(parcel, 3, this.f11044l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
