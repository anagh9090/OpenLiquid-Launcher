package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes.dex */
public class Xt extends St implements SortedSet {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Eu f10976m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Xt(Eu eu, SortedMap sortedMap) {
        super(eu, sortedMap);
        this.f10976m = eu;
    }

    public SortedMap c() {
        return (SortedMap) this.f10252k;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return c().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return c().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new Xt(this.f10976m, c().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return c().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new Xt(this.f10976m, c().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new Xt(this.f10976m, c().tailMap(obj));
    }
}
