package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.ads.q8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1119q8 extends X1.a {
    public static final Parcelable.Creator<C1119q8> CREATOR = new C0(22);

    /* renamed from: k, reason: collision with root package name */
    public final int f13772k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f13773l;

    /* renamed from: m, reason: collision with root package name */
    public final int f13774m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f13775n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13776o;

    /* renamed from: p, reason: collision with root package name */
    public final B1.S0 f13777p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f13778q;

    /* renamed from: r, reason: collision with root package name */
    public final int f13779r;

    /* renamed from: s, reason: collision with root package name */
    public final int f13780s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f13781t;

    /* renamed from: u, reason: collision with root package name */
    public final int f13782u;

    public C1119q8(int i6, boolean z5, int i7, boolean z6, int i8, B1.S0 s02, boolean z7, int i9, int i10, boolean z8, int i11) {
        this.f13772k = i6;
        this.f13773l = z5;
        this.f13774m = i7;
        this.f13775n = z6;
        this.f13776o = i8;
        this.f13777p = s02;
        this.f13778q = z7;
        this.f13779r = i9;
        this.f13781t = z8;
        this.f13780s = i10;
        this.f13782u = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.f0(parcel, 1, 4);
        parcel.writeInt(this.f13772k);
        android.support.v4.media.session.i.f0(parcel, 2, 4);
        parcel.writeInt(this.f13773l ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f13774m);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f13775n ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f13776o);
        android.support.v4.media.session.i.V(parcel, 6, this.f13777p, i6);
        android.support.v4.media.session.i.f0(parcel, 7, 4);
        parcel.writeInt(this.f13778q ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 8, 4);
        parcel.writeInt(this.f13779r);
        android.support.v4.media.session.i.f0(parcel, 9, 4);
        parcel.writeInt(this.f13780s);
        android.support.v4.media.session.i.f0(parcel, 10, 4);
        parcel.writeInt(this.f13781t ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 11, 4);
        parcel.writeInt(this.f13782u);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1119q8(x1.c cVar) {
        this(4, cVar.f25020a, cVar.f25021b, cVar.f25023d, cVar.e, r0 != null ? new B1.S0(r0) : null, cVar.g, cVar.f25022c, 0, false, 0);
        Z0.h hVar = (Z0.h) cVar.f25024f;
    }
}
