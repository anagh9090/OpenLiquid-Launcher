package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes.dex */
public final class Ut extends Xt implements NavigableSet {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Eu f10478n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ut(Eu eu, NavigableMap navigableMap) {
        super(eu, navigableMap);
        this.f10478n = eu;
    }

    @Override // com.google.android.gms.internal.ads.Xt
    public final /* synthetic */ SortedMap c() {
        return (NavigableMap) ((SortedMap) this.f10252k);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f10252k)).ceilingKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((St) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new Ut(this.f10478n, ((NavigableMap) ((SortedMap) this.f10252k)).descendingMap());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f10252k)).floorKey(obj);
    }

    @Override // com.google.android.gms.internal.ads.Xt, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f10252k)).higherKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f10252k)).lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        Qt qt = (Qt) iterator();
        if (qt.hasNext()) {
            Object next = qt.next();
            qt.remove();
            return next;
        }
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        Iterator descendingIterator = descendingIterator();
        if (descendingIterator.hasNext()) {
            Object next = descendingIterator.next();
            descendingIterator.remove();
            return next;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.Xt, java.util.SortedSet, java.util.NavigableSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // com.google.android.gms.internal.ads.Xt, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z5) {
        return new Ut(this.f10478n, ((NavigableMap) ((SortedMap) this.f10252k)).headMap(obj, z5));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z5, Object obj2, boolean z6) {
        return new Ut(this.f10478n, ((NavigableMap) ((SortedMap) this.f10252k)).subMap(obj, z5, obj2, z6));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z5) {
        return new Ut(this.f10478n, ((NavigableMap) ((SortedMap) this.f10252k)).tailMap(obj, z5));
    }
}
