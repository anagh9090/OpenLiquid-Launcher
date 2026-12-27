package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.ads.h6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0723h6 extends X1.a {
    public static final Parcelable.Creator<C0723h6> CREATOR = new C0(20);

    /* renamed from: k, reason: collision with root package name */
    public ParcelFileDescriptor f12343k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f12344l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f12345m;

    /* renamed from: n, reason: collision with root package name */
    public final long f12346n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f12347o;

    public C0723h6(ParcelFileDescriptor parcelFileDescriptor, boolean z5, boolean z6, long j6, boolean z7) {
        this.f12343k = parcelFileDescriptor;
        this.f12344l = z5;
        this.f12345m = z6;
        this.f12346n = j6;
        this.f12347o = z7;
    }

    public final synchronized long b() {
        return this.f12346n;
    }

    public final synchronized ParcelFileDescriptor.AutoCloseInputStream c() {
        if (this.f12343k == null) {
            return null;
        }
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.f12343k);
        this.f12343k = null;
        return autoCloseInputStream;
    }

    public final synchronized boolean d() {
        return this.f12344l;
    }

    public final synchronized boolean e() {
        return this.f12343k != null;
    }

    public final synchronized boolean f() {
        return this.f12345m;
    }

    public final synchronized boolean g() {
        return this.f12347o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        ParcelFileDescriptor parcelFileDescriptor;
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        synchronized (this) {
            parcelFileDescriptor = this.f12343k;
        }
        android.support.v4.media.session.i.V(parcel, 2, parcelFileDescriptor, i6);
        boolean d6 = d();
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(d6 ? 1 : 0);
        boolean f6 = f();
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(f6 ? 1 : 0);
        long b2 = b();
        android.support.v4.media.session.i.f0(parcel, 5, 8);
        parcel.writeLong(b2);
        boolean g = g();
        android.support.v4.media.session.i.f0(parcel, 6, 4);
        parcel.writeInt(g ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    public C0723h6() {
        this(null, false, false, 0L, false);
    }
}
