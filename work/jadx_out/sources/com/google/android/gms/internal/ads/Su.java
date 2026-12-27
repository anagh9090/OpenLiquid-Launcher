package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* loaded from: classes.dex */
public final class Su extends Ru implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f10030k).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f10030k.iterator();
        it.getClass();
        Et et = this.f10031l;
        et.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (et.k(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Ru, java.util.SortedSet] */
    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new Ru(((SortedSet) this.f10030k).headSet(obj), this.f10031l);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.f10030k;
        while (true) {
            Object last = sortedSet.last();
            if (this.f10031l.k(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Ru, java.util.SortedSet] */
    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new Ru(((SortedSet) this.f10030k).subSet(obj, obj2), this.f10031l);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.Ru, java.util.SortedSet] */
    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new Ru(((SortedSet) this.f10030k).tailSet(obj), this.f10031l);
    }
}
