package x4;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import w4.AbstractC2208e;

/* loaded from: classes.dex */
public final class i extends AbstractC2208e implements Serializable {

    /* renamed from: l, reason: collision with root package name */
    public static final i f25075l;

    /* renamed from: k, reason: collision with root package name */
    public final f f25076k;

    static {
        f fVar = f.f25058x;
        f25075l = new i(f.f25058x);
    }

    public i(f fVar) {
        I4.d.e(fVar, "backing");
        this.f25076k = fVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        if (this.f25076k.a(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        I4.d.e(collection, "elements");
        this.f25076k.c();
        return super.addAll(collection);
    }

    @Override // w4.AbstractC2208e
    public final int c() {
        return this.f25076k.f25067s;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f25076k.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f25076k.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f25076k.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        f fVar = this.f25076k;
        fVar.getClass();
        return new C2244d(fVar, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        f fVar = this.f25076k;
        fVar.c();
        int h6 = fVar.h(obj);
        if (h6 < 0) {
            return false;
        }
        fVar.l(h6);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        I4.d.e(collection, "elements");
        this.f25076k.c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        I4.d.e(collection, "elements");
        this.f25076k.c();
        return super.retainAll(collection);
    }

    public i() {
        this(new f());
    }
}
