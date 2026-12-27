package B1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class a1 extends X1.a {
    public static final Parcelable.Creator<a1> CREATOR = new C0022i0(10);

    /* renamed from: k, reason: collision with root package name */
    public final String f382k;

    /* renamed from: l, reason: collision with root package name */
    public long f383l;

    /* renamed from: m, reason: collision with root package name */
    public A0 f384m;

    /* renamed from: n, reason: collision with root package name */
    public final Bundle f385n;

    /* renamed from: o, reason: collision with root package name */
    public final String f386o;

    /* renamed from: p, reason: collision with root package name */
    public final String f387p;

    /* renamed from: q, reason: collision with root package name */
    public final String f388q;

    /* renamed from: r, reason: collision with root package name */
    public final String f389r;

    public a1(String str, long j6, A0 a02, Bundle bundle, String str2, String str3, String str4, String str5) {
        this.f382k = str;
        this.f383l = j6;
        this.f384m = a02;
        this.f385n = bundle;
        this.f386o = str2;
        this.f387p = str3;
        this.f388q = str4;
        this.f389r = str5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 1, this.f382k);
        long j6 = this.f383l;
        android.support.v4.media.session.i.f0(parcel, 2, 8);
        parcel.writeLong(j6);
        android.support.v4.media.session.i.V(parcel, 3, this.f384m, i6);
        android.support.v4.media.session.i.S(parcel, 4, this.f385n);
        android.support.v4.media.session.i.W(parcel, 5, this.f386o);
        android.support.v4.media.session.i.W(parcel, 6, this.f387p);
        android.support.v4.media.session.i.W(parcel, 7, this.f388q);
        android.support.v4.media.session.i.W(parcel, 8, this.f389r);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
