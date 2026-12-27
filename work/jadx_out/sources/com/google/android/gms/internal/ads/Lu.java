package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class Lu extends AbstractC1323uu {

    /* renamed from: n, reason: collision with root package name */
    public final transient Nu f9258n;

    /* renamed from: o, reason: collision with root package name */
    public final transient Mu f9259o;

    public Lu(Nu nu, Mu mu) {
        this.f9258n = nu;
        this.f9259o = mu;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int c(int i6, Object[] objArr) {
        return this.f9259o.c(i6, objArr);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (this.f9258n.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1323uu, com.google.android.gms.internal.ads.AbstractC0972mu
    public final AbstractC1191ru g() {
        return this.f9259o;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final Wu h() {
        return this.f9259o.listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f9259o.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9258n.f9522p;
    }
}
