package B1;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class V0 extends X1.a {
    public static final Parcelable.Creator<V0> CREATOR = new C0022i0(7);

    /* renamed from: A, reason: collision with root package name */
    public final String f336A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f337B;

    /* renamed from: C, reason: collision with root package name */
    public final N f338C;

    /* renamed from: D, reason: collision with root package name */
    public final int f339D;

    /* renamed from: E, reason: collision with root package name */
    public final String f340E;

    /* renamed from: F, reason: collision with root package name */
    public final List f341F;

    /* renamed from: G, reason: collision with root package name */
    public final int f342G;

    /* renamed from: H, reason: collision with root package name */
    public final String f343H;

    /* renamed from: I, reason: collision with root package name */
    public final int f344I;

    /* renamed from: J, reason: collision with root package name */
    public final long f345J;

    /* renamed from: k, reason: collision with root package name */
    public final int f346k;

    /* renamed from: l, reason: collision with root package name */
    public final long f347l;

    /* renamed from: m, reason: collision with root package name */
    public final Bundle f348m;

    /* renamed from: n, reason: collision with root package name */
    public final int f349n;

    /* renamed from: o, reason: collision with root package name */
    public final List f350o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f351p;

    /* renamed from: q, reason: collision with root package name */
    public final int f352q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f353r;

    /* renamed from: s, reason: collision with root package name */
    public final String f354s;

    /* renamed from: t, reason: collision with root package name */
    public final R0 f355t;

    /* renamed from: u, reason: collision with root package name */
    public final Location f356u;

    /* renamed from: v, reason: collision with root package name */
    public final String f357v;

    /* renamed from: w, reason: collision with root package name */
    public final Bundle f358w;

    /* renamed from: x, reason: collision with root package name */
    public final Bundle f359x;

    /* renamed from: y, reason: collision with root package name */
    public final List f360y;

    /* renamed from: z, reason: collision with root package name */
    public final String f361z;

    public V0(int i6, long j6, Bundle bundle, int i7, List list, boolean z5, int i8, boolean z6, String str, R0 r02, Location location, String str2, Bundle bundle2, Bundle bundle3, List list2, String str3, String str4, boolean z7, N n2, int i9, String str5, List list3, int i10, String str6, int i11, long j7) {
        this.f346k = i6;
        this.f347l = j6;
        this.f348m = bundle == null ? new Bundle() : bundle;
        this.f349n = i7;
        this.f350o = list;
        this.f351p = z5;
        this.f352q = i8;
        this.f353r = z6;
        this.f354s = str;
        this.f355t = r02;
        this.f356u = location;
        this.f357v = str2;
        this.f358w = bundle2 == null ? new Bundle() : bundle2;
        this.f359x = bundle3;
        this.f360y = list2;
        this.f361z = str3;
        this.f336A = str4;
        this.f337B = z7;
        this.f338C = n2;
        this.f339D = i9;
        this.f340E = str5;
        this.f341F = list3 == null ? new ArrayList() : list3;
        this.f342G = i10;
        this.f343H = str6;
        this.f344I = i11;
        this.f345J = j7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof V0)) {
            return false;
        }
        V0 v02 = (V0) obj;
        if (this.f346k != v02.f346k || this.f347l != v02.f347l || !E1.k.a(this.f348m, v02.f348m) || this.f349n != v02.f349n || !W1.w.g(this.f350o, v02.f350o) || this.f351p != v02.f351p || this.f352q != v02.f352q || this.f353r != v02.f353r || !W1.w.g(this.f354s, v02.f354s) || !W1.w.g(this.f355t, v02.f355t) || !W1.w.g(this.f356u, v02.f356u) || !W1.w.g(this.f357v, v02.f357v) || !E1.k.a(this.f358w, v02.f358w) || !E1.k.a(this.f359x, v02.f359x) || !W1.w.g(this.f360y, v02.f360y) || !W1.w.g(this.f361z, v02.f361z) || !W1.w.g(this.f336A, v02.f336A) || this.f337B != v02.f337B || this.f339D != v02.f339D || !W1.w.g(this.f340E, v02.f340E) || !W1.w.g(this.f341F, v02.f341F) || this.f342G != v02.f342G || !W1.w.g(this.f343H, v02.f343H) || this.f344I != v02.f344I || this.f345J != v02.f345J) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f346k), Long.valueOf(this.f347l), this.f348m, Integer.valueOf(this.f349n), this.f350o, Boolean.valueOf(this.f351p), Integer.valueOf(this.f352q), Boolean.valueOf(this.f353r), this.f354s, this.f355t, this.f356u, this.f357v, this.f358w, this.f359x, this.f360y, this.f361z, this.f336A, Boolean.valueOf(this.f337B), Integer.valueOf(this.f339D), this.f340E, this.f341F, Integer.valueOf(this.f342G), this.f343H, Integer.valueOf(this.f344I), Long.valueOf(this.f345J)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f346k);
        android.support.v4.media.session.i.f0(parcel, 2, 8);
        parcel.writeLong(this.f347l);
        android.support.v4.media.session.i.S(parcel, 3, this.f348m);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f349n);
        android.support.v4.media.session.i.Y(parcel, 5, this.f350o);
        android.support.v4.media.session.i.f0(parcel, 6, 4);
        parcel.writeInt(this.f351p ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 7, 4);
        parcel.writeInt(this.f352q);
        android.support.v4.media.session.i.f0(parcel, 8, 4);
        parcel.writeInt(this.f353r ? 1 : 0);
        android.support.v4.media.session.i.W(parcel, 9, this.f354s);
        android.support.v4.media.session.i.V(parcel, 10, this.f355t, i6);
        android.support.v4.media.session.i.V(parcel, 11, this.f356u, i6);
        android.support.v4.media.session.i.W(parcel, 12, this.f357v);
        android.support.v4.media.session.i.S(parcel, 13, this.f358w);
        android.support.v4.media.session.i.S(parcel, 14, this.f359x);
        android.support.v4.media.session.i.Y(parcel, 15, this.f360y);
        android.support.v4.media.session.i.W(parcel, 16, this.f361z);
        android.support.v4.media.session.i.W(parcel, 17, this.f336A);
        android.support.v4.media.session.i.f0(parcel, 18, 4);
        parcel.writeInt(this.f337B ? 1 : 0);
        android.support.v4.media.session.i.V(parcel, 19, this.f338C, i6);
        android.support.v4.media.session.i.f0(parcel, 20, 4);
        parcel.writeInt(this.f339D);
        android.support.v4.media.session.i.W(parcel, 21, this.f340E);
        android.support.v4.media.session.i.Y(parcel, 22, this.f341F);
        android.support.v4.media.session.i.f0(parcel, 23, 4);
        parcel.writeInt(this.f342G);
        android.support.v4.media.session.i.W(parcel, 24, this.f343H);
        android.support.v4.media.session.i.f0(parcel, 25, 4);
        parcel.writeInt(this.f344I);
        android.support.v4.media.session.i.f0(parcel, 26, 8);
        parcel.writeLong(this.f345J);
        android.support.v4.media.session.i.d0(parcel, b02);
    }
}
