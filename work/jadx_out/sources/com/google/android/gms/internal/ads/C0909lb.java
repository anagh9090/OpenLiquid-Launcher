package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.lb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0909lb extends X1.a {
    public static final Parcelable.Creator<C0909lb> CREATOR = new C0(29);

    /* renamed from: k, reason: collision with root package name */
    public final int f12927k;

    /* renamed from: l, reason: collision with root package name */
    public final int f12928l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12929m;

    public C0909lb(int i6, int i7, int i8) {
        this.f12927k = i6;
        this.f12928l = i7;
        this.f12929m = i8;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C0909lb)) {
            C0909lb c0909lb = (C0909lb) obj;
            if (c0909lb.f12929m == this.f12929m && c0909lb.f12928l == this.f12928l && c0909lb.f12927k == this.f12927k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.f12927k, this.f12928l, this.f12929m});
    }

    public final String toString() {
        return this.f12927k + "." + this.f12928l + "." + this.f12929m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f12927k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f12928l);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f12929m);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
