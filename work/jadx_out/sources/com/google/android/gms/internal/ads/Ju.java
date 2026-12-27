package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Ju extends AbstractC1191ru {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Ku f8959m;

    public Ju(Ku ku) {
        this.f8959m = ku;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i6) {
        Ku ku = this.f8959m;
        Ct.k(i6, ku.f9114p);
        int i7 = i6 + i6;
        Object[] objArr = ku.f9113o;
        Object obj = objArr[i7];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i7 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8959m.f9114p;
    }
}
