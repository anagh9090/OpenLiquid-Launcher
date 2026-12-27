package com.google.android.gms.common.api;

import A1.j;
import X1.a;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* loaded from: classes.dex */
public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new j(14);

    /* renamed from: k, reason: collision with root package name */
    public final int f7098k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7099l;

    public Scope(int i6, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f7098k = i6;
            this.f7099l = str;
            return;
        }
        throw new IllegalArgumentException("scopeUri must not be null or empty");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f7099l.equals(((Scope) obj).f7099l);
    }

    public final int hashCode() {
        return this.f7099l.hashCode();
    }

    public final String toString() {
        return this.f7099l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.f0(parcel, 1, 4);
        parcel.writeInt(this.f7098k);
        i.W(parcel, 2, this.f7099l);
        i.d0(parcel, b02);
    }
}
