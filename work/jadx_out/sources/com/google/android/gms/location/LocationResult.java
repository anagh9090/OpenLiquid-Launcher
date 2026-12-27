package com.google.android.gms.location;

import X1.a;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.h;
import android.support.v4.media.session.i;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class LocationResult extends a implements ReflectedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public final List f16037k;

    /* renamed from: l, reason: collision with root package name */
    public static final List f16036l = Collections.EMPTY_LIST;

    @RecentlyNonNull
    public static final Parcelable.Creator<LocationResult> CREATOR = new h(22);

    public LocationResult(List list) {
        this.f16037k = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        int size = locationResult.f16037k.size();
        List list = this.f16037k;
        if (size != list.size()) {
            return false;
        }
        Iterator it = locationResult.f16037k.iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (((Location) it2.next()).getTime() != ((Location) it.next()).getTime()) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator it = this.f16037k.iterator();
        int i6 = 17;
        while (it.hasNext()) {
            long time = ((Location) it.next()).getTime();
            i6 = (i6 * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i6;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f16037k);
        StringBuilder sb = new StringBuilder(valueOf.length() + 27);
        sb.append("LocationResult[locations: ");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = i.b0(parcel, 20293);
        i.a0(parcel, 1, this.f16037k);
        i.d0(parcel, b02);
    }
}
