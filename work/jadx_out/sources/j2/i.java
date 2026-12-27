package j2;

import W1.w;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class i extends X1.a {

    /* renamed from: k, reason: collision with root package name */
    public final LocationRequest f21878k;

    /* renamed from: l, reason: collision with root package name */
    public final List f21879l;

    /* renamed from: m, reason: collision with root package name */
    public final String f21880m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f21881n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f21882o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f21883p;

    /* renamed from: q, reason: collision with root package name */
    public final String f21884q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f21885r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f21886s;

    /* renamed from: t, reason: collision with root package name */
    public String f21887t;

    /* renamed from: u, reason: collision with root package name */
    public long f21888u;

    /* renamed from: v, reason: collision with root package name */
    public static final List f21877v = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<i> CREATOR = new android.support.v4.media.session.h(16);

    public i(LocationRequest locationRequest, List list, String str, boolean z5, boolean z6, boolean z7, String str2, boolean z8, boolean z9, String str3, long j6) {
        this.f21878k = locationRequest;
        this.f21879l = list;
        this.f21880m = str;
        this.f21881n = z5;
        this.f21882o = z6;
        this.f21883p = z7;
        this.f21884q = str2;
        this.f21885r = z8;
        this.f21886s = z9;
        this.f21887t = str3;
        this.f21888u = j6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (w.g(this.f21878k, iVar.f21878k) && w.g(this.f21879l, iVar.f21879l) && w.g(this.f21880m, iVar.f21880m) && this.f21881n == iVar.f21881n && this.f21882o == iVar.f21882o && this.f21883p == iVar.f21883p && w.g(this.f21884q, iVar.f21884q) && this.f21885r == iVar.f21885r && this.f21886s == iVar.f21886s && w.g(this.f21887t, iVar.f21887t)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f21878k.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f21878k);
        String str = this.f21880m;
        if (str != null) {
            sb.append(" tag=");
            sb.append(str);
        }
        String str2 = this.f21884q;
        if (str2 != null) {
            sb.append(" moduleId=");
            sb.append(str2);
        }
        if (this.f21887t != null) {
            sb.append(" contextAttributionTag=");
            sb.append(this.f21887t);
        }
        sb.append(" hideAppOps=");
        sb.append(this.f21881n);
        sb.append(" clients=");
        sb.append(this.f21879l);
        sb.append(" forceCoarseLocation=");
        sb.append(this.f21882o);
        if (this.f21883p) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        if (this.f21885r) {
            sb.append(" locationSettingsIgnored");
        }
        if (this.f21886s) {
            sb.append(" inaccurateLocationsDelayed");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.V(parcel, 1, this.f21878k, i6);
        android.support.v4.media.session.i.a0(parcel, 5, this.f21879l);
        android.support.v4.media.session.i.W(parcel, 6, this.f21880m);
        android.support.v4.media.session.i.f0(parcel, 7, 4);
        parcel.writeInt(this.f21881n ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 8, 4);
        parcel.writeInt(this.f21882o ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 9, 4);
        parcel.writeInt(this.f21883p ? 1 : 0);
        android.support.v4.media.session.i.W(parcel, 10, this.f21884q);
        android.support.v4.media.session.i.f0(parcel, 11, 4);
        parcel.writeInt(this.f21885r ? 1 : 0);
        boolean z5 = this.f21886s;
        android.support.v4.media.session.i.f0(parcel, 12, 4);
        parcel.writeInt(z5 ? 1 : 0);
        android.support.v4.media.session.i.W(parcel, 13, this.f21887t);
        long j6 = this.f21888u;
        android.support.v4.media.session.i.f0(parcel, 14, 8);
        parcel.writeLong(j6);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
