package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class X0 implements InterfaceC1032o9 {
    public static final Parcelable.Creator<X0> CREATOR = new C0(16);

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f10885k;

    public X0(ArrayList arrayList) {
        this.f10885k = arrayList;
        boolean z5 = false;
        if (!arrayList.isEmpty()) {
            long j6 = ((W0) arrayList.get(0)).f10752l;
            int i6 = 1;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                if (((W0) arrayList.get(i6)).f10751k < j6) {
                    z5 = true;
                    break;
                } else {
                    j6 = ((W0) arrayList.get(i6)).f10752l;
                    i6++;
                }
            }
        }
        K.M(!z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1032o9
    public final /* synthetic */ void a(C1338v8 c1338v8) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && X0.class == obj.getClass()) {
            return this.f10885k.equals(((X0) obj).f10885k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10885k.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.f10885k.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeList(this.f10885k);
    }
}
