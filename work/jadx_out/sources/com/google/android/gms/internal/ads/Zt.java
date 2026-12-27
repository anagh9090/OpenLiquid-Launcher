package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public class Zt extends AbstractCollection implements List {

    /* renamed from: k, reason: collision with root package name */
    public final Object f11264k;

    /* renamed from: l, reason: collision with root package name */
    public Collection f11265l;

    /* renamed from: m, reason: collision with root package name */
    public final Zt f11266m;

    /* renamed from: n, reason: collision with root package name */
    public final Collection f11267n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Eu f11268o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Eu f11269p;

    public Zt(Eu eu, Object obj, List list, Zt zt) {
        Collection collection;
        this.f11269p = eu;
        this.f11268o = eu;
        this.f11264k = obj;
        this.f11265l = list;
        this.f11266m = zt;
        if (zt == null) {
            collection = null;
        } else {
            collection = zt.f11265l;
        }
        this.f11267n = collection;
    }

    @Override // java.util.List
    public final void add(int i6, Object obj) {
        d();
        boolean isEmpty = this.f11265l.isEmpty();
        ((List) this.f11265l).add(i6, obj);
        this.f11269p.f7935o++;
        if (isEmpty) {
            c();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i6, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f11265l).addAll(i6, collection);
        if (!addAll) {
            return addAll;
        }
        this.f11269p.f7935o += this.f11265l.size() - size;
        if (size != 0) {
            return addAll;
        }
        c();
        return true;
    }

    public final void c() {
        Zt zt = this.f11266m;
        if (zt != null) {
            zt.c();
            return;
        }
        this.f11268o.f7934n.put(this.f11264k, this.f11265l);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f11265l.clear();
        this.f11268o.f7935o -= size;
        e();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        d();
        return this.f11265l.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        d();
        return this.f11265l.containsAll(collection);
    }

    public final void d() {
        Collection collection;
        Zt zt = this.f11266m;
        if (zt != null) {
            zt.d();
            if (zt.f11265l != this.f11267n) {
                throw new ConcurrentModificationException();
            }
        } else if (this.f11265l.isEmpty() && (collection = (Collection) this.f11268o.f7934n.get(this.f11264k)) != null) {
            this.f11265l = collection;
        }
    }

    public final void e() {
        Zt zt = this.f11266m;
        if (zt != null) {
            zt.e();
        } else if (this.f11265l.isEmpty()) {
            this.f11268o.f7934n.remove(this.f11264k);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        d();
        return this.f11265l.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i6) {
        d();
        return ((List) this.f11265l).get(i6);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        d();
        return this.f11265l.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        d();
        return ((List) this.f11265l).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        d();
        return new Qt(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d();
        return ((List) this.f11265l).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        d();
        return new Yt(this);
    }

    @Override // java.util.List
    public final Object remove(int i6) {
        d();
        Object remove = ((List) this.f11265l).remove(i6);
        Eu eu = this.f11269p;
        eu.f7935o--;
        e();
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f11265l.removeAll(collection);
        if (removeAll) {
            this.f11268o.f7935o += this.f11265l.size() - size;
            e();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.f11265l.retainAll(collection);
        if (retainAll) {
            this.f11268o.f7935o += this.f11265l.size() - size;
            e();
        }
        return retainAll;
    }

    @Override // java.util.List
    public final Object set(int i6, Object obj) {
        d();
        return ((List) this.f11265l).set(i6, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        d();
        return this.f11265l.size();
    }

    @Override // java.util.List
    public final List subList(int i6, int i7) {
        d();
        List subList = ((List) this.f11265l).subList(i6, i7);
        Zt zt = this.f11266m;
        if (zt == null) {
            zt = this;
        }
        Eu eu = this.f11269p;
        eu.getClass();
        boolean z5 = subList instanceof RandomAccess;
        Object obj = this.f11264k;
        if (z5) {
            return new Zt(eu, obj, subList, zt);
        }
        return new Zt(eu, obj, subList, zt);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        d();
        return this.f11265l.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i6) {
        d();
        return new Yt(this, i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        boolean remove = this.f11265l.remove(obj);
        if (remove) {
            Eu eu = this.f11268o;
            eu.f7935o--;
            e();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        boolean isEmpty = this.f11265l.isEmpty();
        boolean add = this.f11265l.add(obj);
        if (add) {
            this.f11268o.f7935o++;
            if (isEmpty) {
                c();
                return true;
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f11265l.addAll(collection);
        if (!addAll) {
            return addAll;
        }
        this.f11268o.f7935o += this.f11265l.size() - size;
        if (size != 0) {
            return addAll;
        }
        c();
        return true;
    }
}
