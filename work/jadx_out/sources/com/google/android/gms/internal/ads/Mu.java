package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: classes.dex */
public final class Mu extends AbstractC1191ru {

    /* renamed from: m, reason: collision with root package name */
    public final transient Object[] f9387m;

    /* renamed from: n, reason: collision with root package name */
    public final transient int f9388n;

    /* renamed from: o, reason: collision with root package name */
    public final transient int f9389o;

    public Mu(int i6, int i7, Object[] objArr) {
        this.f9387m = objArr;
        this.f9388n = i6;
        this.f9389o = i7;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        Ct.k(i6, this.f9389o);
        Object obj = this.f9387m[i6 + i6 + this.f9388n];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9389o;
    }
}
