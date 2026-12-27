package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes.dex */
public class Wt extends Rt implements SortedMap {

    /* renamed from: o, reason: collision with root package name */
    public SortedSet f10874o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Eu f10875p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Wt(Eu eu, SortedMap sortedMap) {
        super(eu, sortedMap);
        this.f10875p = eu;
    }

    public SortedMap b() {
        return (SortedMap) this.f10028m;
    }

    public SortedSet c() {
        return new Xt(this.f10875p, b());
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return b().comparator();
    }

    @Override // com.google.android.gms.internal.ads.Rt, java.util.AbstractMap, java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f10874o;
        if (sortedSet == null) {
            SortedSet c6 = c();
            this.f10874o = c6;
            return c6;
        }
        return sortedSet;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return b().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new Wt(this.f10875p, b().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return b().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new Wt(this.f10875p, b().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new Wt(this.f10875p, b().tailMap(obj));
    }
}
