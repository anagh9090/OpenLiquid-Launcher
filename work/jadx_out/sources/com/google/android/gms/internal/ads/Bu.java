package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class Bu extends AbstractSequentialList implements Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final AbstractCollection f7417k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC1542zt f7418l;

    /* JADX WARN: Multi-variable type inference failed */
    public Bu(List list, InterfaceC1542zt interfaceC1542zt) {
        list.getClass();
        this.f7417k = (AbstractCollection) list;
        this.f7418l = interfaceC1542zt;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f7417k.isEmpty();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i6) {
        return new C1543zu(this, this.f7417k.listIterator(i6), 1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractList
    public final void removeRange(int i6, int i7) {
        this.f7417k.subList(i6, i7).clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7417k.size();
    }
}
