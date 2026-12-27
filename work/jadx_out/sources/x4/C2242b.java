package x4;

import com.google.android.gms.internal.ads.Up;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import w4.AbstractC2207d;
import w4.AbstractC2210g;

/* renamed from: x4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2242b extends AbstractC2207d implements RandomAccess, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public Object[] f25045k;

    /* renamed from: l, reason: collision with root package name */
    public final int f25046l;

    /* renamed from: m, reason: collision with root package name */
    public int f25047m;

    /* renamed from: n, reason: collision with root package name */
    public final C2242b f25048n;

    /* renamed from: o, reason: collision with root package name */
    public final C2243c f25049o;

    public C2242b(Object[] objArr, int i6, int i7, C2242b c2242b, C2243c c2243c) {
        int i8;
        I4.d.e(objArr, "backing");
        I4.d.e(c2243c, "root");
        this.f25045k = objArr;
        this.f25046l = i6;
        this.f25047m = i7;
        this.f25048n = c2242b;
        this.f25049o = c2243c;
        i8 = ((AbstractList) c2243c).modCount;
        ((AbstractList) this).modCount = i8;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        j();
        i();
        h(this.f25046l + this.f25047m, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        I4.d.e(collection, "elements");
        j();
        i();
        int size = collection.size();
        g(this.f25046l + this.f25047m, collection, size);
        return size > 0;
    }

    @Override // w4.AbstractC2207d
    public final int c() {
        i();
        return this.f25047m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        j();
        i();
        l(this.f25046l, this.f25047m);
    }

    @Override // w4.AbstractC2207d
    public final Object d(int i6) {
        j();
        i();
        int i7 = this.f25047m;
        if (i6 >= 0 && i6 < i7) {
            return k(this.f25046l + i6);
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        i();
        if (obj != this) {
            if (obj instanceof List) {
                if (!e2.e.a(this.f25045k, this.f25046l, this.f25047m, (List) obj)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void g(int i6, Collection collection, int i7) {
        ((AbstractList) this).modCount++;
        C2243c c2243c = this.f25049o;
        C2242b c2242b = this.f25048n;
        if (c2242b != null) {
            c2242b.g(i6, collection, i7);
        } else {
            C2243c c2243c2 = C2243c.f25050n;
            c2243c.g(i6, collection, i7);
        }
        this.f25045k = c2243c.f25051k;
        this.f25047m += i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        i();
        int i7 = this.f25047m;
        if (i6 >= 0 && i6 < i7) {
            return this.f25045k[this.f25046l + i6];
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    public final void h(int i6, Object obj) {
        ((AbstractList) this).modCount++;
        C2243c c2243c = this.f25049o;
        C2242b c2242b = this.f25048n;
        if (c2242b != null) {
            c2242b.h(i6, obj);
        } else {
            C2243c c2243c2 = C2243c.f25050n;
            c2243c.h(i6, obj);
        }
        this.f25045k = c2243c.f25051k;
        this.f25047m++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6;
        i();
        Object[] objArr = this.f25045k;
        int i7 = this.f25047m;
        int i8 = 1;
        for (int i9 = 0; i9 < i7; i9++) {
            Object obj = objArr[this.f25046l + i9];
            int i10 = i8 * 31;
            if (obj != null) {
                i6 = obj.hashCode();
            } else {
                i6 = 0;
            }
            i8 = i10 + i6;
        }
        return i8;
    }

    public final void i() {
        int i6;
        i6 = ((AbstractList) this.f25049o).modCount;
        if (i6 == ((AbstractList) this).modCount) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        i();
        for (int i6 = 0; i6 < this.f25047m; i6++) {
            if (I4.d.a(this.f25045k[this.f25046l + i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        i();
        if (this.f25047m == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (!this.f25049o.f25053m) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final Object k(int i6) {
        Object k5;
        ((AbstractList) this).modCount++;
        C2242b c2242b = this.f25048n;
        if (c2242b != null) {
            k5 = c2242b.k(i6);
        } else {
            C2243c c2243c = C2243c.f25050n;
            k5 = this.f25049o.k(i6);
        }
        this.f25047m--;
        return k5;
    }

    public final void l(int i6, int i7) {
        if (i7 > 0) {
            ((AbstractList) this).modCount++;
        }
        C2242b c2242b = this.f25048n;
        if (c2242b != null) {
            c2242b.l(i6, i7);
        } else {
            C2243c c2243c = C2243c.f25050n;
            this.f25049o.l(i6, i7);
        }
        this.f25047m -= i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        i();
        for (int i6 = this.f25047m - 1; i6 >= 0; i6--) {
            if (I4.d.a(this.f25045k[this.f25046l + i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final int m(int i6, int i7, Collection collection, boolean z5) {
        int m5;
        C2242b c2242b = this.f25048n;
        if (c2242b != null) {
            m5 = c2242b.m(i6, i7, collection, z5);
        } else {
            C2243c c2243c = C2243c.f25050n;
            m5 = this.f25049o.m(i6, i7, collection, z5);
        }
        if (m5 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f25047m -= m5;
        return m5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        j();
        i();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            d(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        I4.d.e(collection, "elements");
        j();
        i();
        if (m(this.f25046l, this.f25047m, collection, false) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        I4.d.e(collection, "elements");
        j();
        i();
        if (m(this.f25046l, this.f25047m, collection, true) > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        j();
        i();
        int i7 = this.f25047m;
        if (i6 >= 0 && i6 < i7) {
            Object[] objArr = this.f25045k;
            int i8 = this.f25046l;
            Object obj2 = objArr[i8 + i6];
            objArr[i8 + i6] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i6, int i7) {
        e2.e.e(i6, i7, this.f25047m);
        return new C2242b(this.f25045k, this.f25046l + i6, i7 - i6, this, this.f25049o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        I4.d.e(objArr, "array");
        i();
        int length = objArr.length;
        int i6 = this.f25047m;
        int i7 = this.f25046l;
        if (length < i6) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f25045k, i7, i6 + i7, objArr.getClass());
            I4.d.d(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        AbstractC2210g.Z(0, i7, i6 + i7, this.f25045k, objArr);
        int i8 = this.f25047m;
        if (i8 < objArr.length) {
            objArr[i8] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        i();
        return e2.e.b(this.f25045k, this.f25046l, this.f25047m, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i6) {
        i();
        int i7 = this.f25047m;
        if (i6 >= 0 && i6 <= i7) {
            return new C2241a(this, i6);
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        j();
        i();
        int i7 = this.f25047m;
        if (i6 >= 0 && i6 <= i7) {
            h(this.f25046l + i6, obj);
            return;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i6, Collection collection) {
        I4.d.e(collection, "elements");
        j();
        i();
        int i7 = this.f25047m;
        if (i6 >= 0 && i6 <= i7) {
            int size = collection.size();
            g(this.f25046l + i6, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        i();
        Object[] objArr = this.f25045k;
        int i6 = this.f25047m;
        int i7 = this.f25046l;
        return AbstractC2210g.b0(i7, i6 + i7, objArr);
    }
}
