package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: classes.dex */
public final class Iu extends AbstractC1191ru {

    /* renamed from: o, reason: collision with root package name */
    public static final Iu f8795o = new Iu(0, new Object[0]);

    /* renamed from: m, reason: collision with root package name */
    public final transient Object[] f8796m;

    /* renamed from: n, reason: collision with root package name */
    public final transient int f8797n;

    public Iu(int i6, Object[] objArr) {
        this.f8796m = objArr;
        this.f8797n = i6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1191ru, com.google.android.gms.internal.ads.AbstractC0972mu
    public final int c(int i6, Object[] objArr) {
        Object[] objArr2 = this.f8796m;
        int i7 = this.f8797n;
        System.arraycopy(objArr2, 0, objArr, i6, i7);
        return i6 + i7;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int d() {
        return this.f8797n;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int e() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        Ct.k(i6, this.f8797n);
        Object obj = this.f8796m[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final boolean i() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final Object[] j() {
        return this.f8796m;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8797n;
    }
}
