package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class Ou extends AbstractC1323uu {

    /* renamed from: s, reason: collision with root package name */
    public static final Object[] f9668s;

    /* renamed from: t, reason: collision with root package name */
    public static final Ou f9669t;

    /* renamed from: n, reason: collision with root package name */
    public final transient Object[] f9670n;

    /* renamed from: o, reason: collision with root package name */
    public final transient int f9671o;

    /* renamed from: p, reason: collision with root package name */
    public final transient Object[] f9672p;

    /* renamed from: q, reason: collision with root package name */
    public final transient int f9673q;

    /* renamed from: r, reason: collision with root package name */
    public final transient int f9674r;

    static {
        Object[] objArr = new Object[0];
        f9668s = objArr;
        f9669t = new Ou(0, 0, 0, objArr, objArr);
    }

    public Ou(int i6, int i7, int i8, Object[] objArr, Object[] objArr2) {
        this.f9670n = objArr;
        this.f9671o = i6;
        this.f9672p = objArr2;
        this.f9673q = i7;
        this.f9674r = i8;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int c(int i6, Object[] objArr) {
        Object[] objArr2 = this.f9670n;
        int i7 = this.f9674r;
        System.arraycopy(objArr2, 0, objArr, i6, i7);
        return i6 + i7;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f9672p;
            if (objArr.length != 0) {
                int r5 = At.r(obj);
                while (true) {
                    int i6 = r5 & this.f9673q;
                    Object obj2 = objArr[i6];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    r5 = i6 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int d() {
        return this.f9674r;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int e() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final Wu h() {
        return g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1323uu, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f9671o;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final Object[] j() {
        return this.f9670n;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1323uu
    public final AbstractC1191ru l() {
        return AbstractC1191ru.l(this.f9674r, this.f9670n);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9674r;
    }
}
