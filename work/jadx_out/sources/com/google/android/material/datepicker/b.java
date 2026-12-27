package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new android.support.v4.media.session.h(12);

    /* renamed from: k, reason: collision with root package name */
    public final q f16165k;

    /* renamed from: l, reason: collision with root package name */
    public final q f16166l;

    /* renamed from: m, reason: collision with root package name */
    public final d f16167m;

    /* renamed from: n, reason: collision with root package name */
    public final q f16168n;

    /* renamed from: o, reason: collision with root package name */
    public final int f16169o;

    /* renamed from: p, reason: collision with root package name */
    public final int f16170p;

    public b(q qVar, q qVar2, d dVar, q qVar3) {
        this.f16165k = qVar;
        this.f16166l = qVar2;
        this.f16168n = qVar3;
        this.f16167m = dVar;
        if (qVar3 != null && qVar.f16224k.compareTo(qVar3.f16224k) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (qVar3 != null && qVar3.compareTo(qVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f16170p = qVar.g(qVar2) + 1;
        this.f16169o = (qVar2.f16226m - qVar.f16226m) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f16165k.equals(bVar.f16165k) && this.f16166l.equals(bVar.f16166l) && Objects.equals(this.f16168n, bVar.f16168n) && this.f16167m.equals(bVar.f16167m)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f16165k, this.f16166l, this.f16168n, this.f16167m});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f16165k, 0);
        parcel.writeParcelable(this.f16166l, 0);
        parcel.writeParcelable(this.f16168n, 0);
        parcel.writeParcelable(this.f16167m, 0);
    }
}
