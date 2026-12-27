package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONArray;

/* renamed from: com.google.android.gms.internal.ads.yc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1481yc extends X1.a {
    public static final Parcelable.Creator<C1481yc> CREATOR = new C0351Qb(7);

    /* renamed from: k, reason: collision with root package name */
    public final String f15538k;

    /* renamed from: l, reason: collision with root package name */
    public final int f15539l;

    public C1481yc(String str, int i6) {
        this.f15538k = str;
        this.f15539l = i6;
    }

    public static C1481yc b(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            return new C1481yc(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C1481yc)) {
            C1481yc c1481yc = (C1481yc) obj;
            if (W1.w.g(this.f15538k, c1481yc.f15538k) && W1.w.g(Integer.valueOf(this.f15539l), Integer.valueOf(c1481yc.f15539l))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15538k, Integer.valueOf(this.f15539l)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 2, this.f15538k);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f15539l);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
