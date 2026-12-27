package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.wF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1389wF {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15144a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15145b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15146c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15147d;
    public final int e;

    public C1389wF(Object obj, int i6, int i7, long j6, int i8) {
        this.f15144a = obj;
        this.f15145b = i6;
        this.f15146c = i7;
        this.f15147d = j6;
        this.e = i8;
    }

    public final C1389wF a(Object obj) {
        if (this.f15144a.equals(obj)) {
            return this;
        }
        return new C1389wF(obj, this.f15145b, this.f15146c, this.f15147d, this.e);
    }

    public final boolean b() {
        return this.f15145b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389wF)) {
            return false;
        }
        C1389wF c1389wF = (C1389wF) obj;
        if (this.f15144a.equals(c1389wF.f15144a) && this.f15145b == c1389wF.f15145b && this.f15146c == c1389wF.f15146c && this.f15147d == c1389wF.f15147d && this.e == c1389wF.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f15144a.hashCode() + 527) * 31) + this.f15145b) * 31) + this.f15146c) * 31) + ((int) this.f15147d)) * 31) + this.e;
    }

    public C1389wF(long j6, Object obj) {
        this(obj, -1, -1, j6, -1);
    }

    public C1389wF(Object obj, long j6, int i6) {
        this(obj, -1, -1, j6, i6);
    }
}
