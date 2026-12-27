package com.google.android.gms.internal.ads;

import java.util.Iterator;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Uu extends AbstractC1323uu {

    /* renamed from: n, reason: collision with root package name */
    public final transient Object f10479n;

    public Uu(Object obj) {
        obj.getClass();
        this.f10479n = obj;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final int c(int i6, Object[] objArr) {
        objArr[i6] = this.f10479n;
        return i6 + 1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f10479n.equals(obj);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1323uu, com.google.android.gms.internal.ads.AbstractC0972mu
    public final AbstractC1191ru g() {
        return AbstractC1191ru.o(this.f10479n);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final Wu h() {
        return new C1499yu(this.f10479n);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1323uu, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f10479n.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new C1499yu(this.f10479n);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC1854a.o("[", this.f10479n.toString(), "]");
    }
}
