package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class Ku extends AbstractC1323uu {

    /* renamed from: n, reason: collision with root package name */
    public final transient Nu f9112n;

    /* renamed from: o, reason: collision with root package name */
    public final transient Object[] f9113o;

    /* renamed from: p, reason: collision with root package name */
    public final transient int f9114p;

    public Ku(Nu nu, Object[] objArr, int i6) {
        this.f9112n = nu;
        this.f9113o = objArr;
        this.f9114p = i6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int c(int i6, Object[] objArr) {
        return g().c(i6, objArr);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f9112n.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final Wu h() {
        return g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1323uu
    public final AbstractC1191ru l() {
        return new Ju(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f9114p;
    }
}
