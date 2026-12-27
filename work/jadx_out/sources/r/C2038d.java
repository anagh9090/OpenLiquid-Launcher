package r;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: r.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2038d implements Collection {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2039e f23556k;

    public C2038d(C2039e c2039e) {
        this.f23556k = c2039e;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f23556k.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (this.f23556k.a(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f23556k.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C2035a(this.f23556k, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C2039e c2039e = this.f23556k;
        int a6 = c2039e.a(obj);
        if (a6 >= 0) {
            c2039e.h(a6);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C2039e c2039e = this.f23556k;
        int i6 = c2039e.f23575m;
        int i7 = 0;
        boolean z5 = false;
        while (i7 < i6) {
            if (collection.contains(c2039e.j(i7))) {
                c2039e.h(i7);
                i7--;
                i6--;
                z5 = true;
            }
            i7++;
        }
        return z5;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C2039e c2039e = this.f23556k;
        int i6 = c2039e.f23575m;
        int i7 = 0;
        boolean z5 = false;
        while (i7 < i6) {
            if (!collection.contains(c2039e.j(i7))) {
                c2039e.h(i7);
                i7--;
                i6--;
                z5 = true;
            }
            i7++;
        }
        return z5;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f23556k.f23575m;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C2039e c2039e = this.f23556k;
        int i6 = c2039e.f23575m;
        Object[] objArr = new Object[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = c2039e.j(i7);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C2039e c2039e = this.f23556k;
        int i6 = c2039e.f23575m;
        if (objArr.length < i6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        }
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = c2039e.j(i7);
        }
        if (objArr.length > i6) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
