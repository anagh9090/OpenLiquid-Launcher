package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* loaded from: classes.dex */
public class Ru extends AbstractCollection implements Set {

    /* renamed from: k, reason: collision with root package name */
    public final Set f10030k;

    /* renamed from: l, reason: collision with root package name */
    public final Et f10031l;

    public Ru(Set set, Et et) {
        this.f10030k = set;
        this.f10031l = et;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        if (this.f10031l.k(obj)) {
            return this.f10030k.add(obj);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f10031l.k(it.next())) {
                throw new IllegalArgumentException();
            }
        }
        return this.f10030k.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Set set = this.f10030k;
        boolean z5 = set instanceof RandomAccess;
        Et et = this.f10031l;
        if (z5 && (set instanceof List)) {
            List list = (List) set;
            et.getClass();
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                Object obj = list.get(i7);
                if (!et.k(obj)) {
                    if (i7 > i6) {
                        try {
                            list.set(i6, obj);
                        } catch (IllegalArgumentException unused) {
                            Ct.L(list, et, i6, i7);
                            return;
                        } catch (UnsupportedOperationException unused2) {
                            Ct.L(list, et, i6, i7);
                            return;
                        }
                    }
                    i6++;
                }
            }
            list.subList(i6, list.size()).clear();
            return;
        }
        Iterator it = set.iterator();
        et.getClass();
        while (it.hasNext()) {
            if (et.k(it.next())) {
                it.remove();
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean z5;
        Set set = this.f10030k;
        set.getClass();
        try {
            z5 = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            z5 = false;
        }
        if (!z5) {
            return false;
        }
        return this.f10031l.k(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return At.F(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return At.b(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        Iterator it = this.f10030k.iterator();
        Et et = this.f10031l;
        Ct.K(et, "predicate");
        int i6 = 0;
        while (it.hasNext()) {
            if (et.k(it.next())) {
                if (i6 != -1) {
                    return false;
                }
                return true;
            }
            i6++;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Iterator it = this.f10030k.iterator();
        it.getClass();
        Et et = this.f10031l;
        et.getClass();
        return new C1367vu(it, et);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (contains(obj) && this.f10030k.remove(obj)) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = this.f10030k.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f10031l.k(next) && collection.contains(next)) {
                it.remove();
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        Iterator it = this.f10030k.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f10031l.k(next) && !collection.contains(next)) {
                it.remove();
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f10030k.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            if (this.f10031l.k(it.next())) {
                i6++;
            }
        }
        return i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        C1367vu c1367vu = (C1367vu) it;
        while (c1367vu.hasNext()) {
            arrayList.add(c1367vu.next());
        }
        return arrayList.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        C1367vu c1367vu = (C1367vu) it;
        while (c1367vu.hasNext()) {
            arrayList.add(c1367vu.next());
        }
        return arrayList.toArray(objArr);
    }
}
