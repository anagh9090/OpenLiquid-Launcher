package r;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: r.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2036b implements Set {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2039e f23551k;

    public C2036b(C2039e c2039e) {
        this.f23551k = c2039e;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f23551k.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f23551k.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f23551k.k(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                C2039e c2039e = this.f23551k;
                try {
                    if (c2039e.f23575m == set.size()) {
                        if (c2039e.k(set)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        int hashCode;
        C2039e c2039e = this.f23551k;
        int i6 = 0;
        for (int i7 = c2039e.f23575m - 1; i7 >= 0; i7--) {
            Object f6 = c2039e.f(i7);
            if (f6 == null) {
                hashCode = 0;
            } else {
                hashCode = f6.hashCode();
            }
            i6 += hashCode;
        }
        return i6;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f23551k.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C2035a(this.f23551k, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C2039e c2039e = this.f23551k;
        int d6 = c2039e.d(obj);
        if (d6 >= 0) {
            c2039e.h(d6);
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f23551k.l(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C2039e c2039e = this.f23551k;
        int i6 = c2039e.f23575m;
        for (int i7 = i6 - 1; i7 >= 0; i7--) {
            if (!collection.contains(c2039e.f(i7))) {
                c2039e.h(i7);
            }
        }
        if (i6 != c2039e.f23575m) {
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f23551k.f23575m;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C2039e c2039e = this.f23551k;
        int i6 = c2039e.f23575m;
        Object[] objArr = new Object[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = c2039e.f(i7);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C2039e c2039e = this.f23551k;
        int i6 = c2039e.f23575m;
        if (objArr.length < i6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        }
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = c2039e.f(i7);
        }
        if (objArr.length > i6) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
