package x4;

import com.google.android.gms.internal.ads.Up;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import w4.AbstractC2207d;
import w4.AbstractC2210g;

/* renamed from: x4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2243c extends AbstractC2207d implements RandomAccess, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public static final C2243c f25050n;

    /* renamed from: k, reason: collision with root package name */
    public Object[] f25051k;

    /* renamed from: l, reason: collision with root package name */
    public int f25052l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f25053m;

    static {
        C2243c c2243c = new C2243c(0);
        c2243c.f25053m = true;
        f25050n = c2243c;
    }

    public C2243c(int i6) {
        if (i6 >= 0) {
            this.f25051k = new Object[i6];
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        i();
        int i6 = this.f25052l;
        ((AbstractList) this).modCount++;
        j(i6, 1);
        this.f25051k[i6] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        I4.d.e(collection, "elements");
        i();
        int size = collection.size();
        g(this.f25052l, collection, size);
        return size > 0;
    }

    @Override // w4.AbstractC2207d
    public final int c() {
        return this.f25052l;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        i();
        l(0, this.f25052l);
    }

    @Override // w4.AbstractC2207d
    public final Object d(int i6) {
        i();
        int i7 = this.f25052l;
        if (i6 >= 0 && i6 < i7) {
            return k(i6);
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                if (e2.e.a(this.f25051k, 0, this.f25052l, (List) obj)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void g(int i6, Collection collection, int i7) {
        ((AbstractList) this).modCount++;
        j(i6, i7);
        Iterator it = collection.iterator();
        for (int i8 = 0; i8 < i7; i8++) {
            this.f25051k[i6 + i8] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        int i7 = this.f25052l;
        if (i6 >= 0 && i6 < i7) {
            return this.f25051k[i6];
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    public final void h(int i6, Object obj) {
        ((AbstractList) this).modCount++;
        j(i6, 1);
        this.f25051k[i6] = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6;
        Object[] objArr = this.f25051k;
        int i7 = this.f25052l;
        int i8 = 1;
        for (int i9 = 0; i9 < i7; i9++) {
            Object obj = objArr[i9];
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
        if (!this.f25053m) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i6 = 0; i6 < this.f25052l; i6++) {
            if (I4.d.a(this.f25051k[i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (this.f25052l == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i6, int i7) {
        int i8 = this.f25052l + i7;
        if (i8 >= 0) {
            Object[] objArr = this.f25051k;
            if (i8 > objArr.length) {
                int length = objArr.length;
                int i9 = length + (length >> 1);
                if (i9 - i8 < 0) {
                    i9 = i8;
                }
                if (i9 - 2147483639 > 0) {
                    if (i8 > 2147483639) {
                        i9 = Integer.MAX_VALUE;
                    } else {
                        i9 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr, i9);
                I4.d.d(copyOf, "copyOf(...)");
                this.f25051k = copyOf;
            }
            Object[] objArr2 = this.f25051k;
            AbstractC2210g.Z(i6 + i7, i6, this.f25052l, objArr2, objArr2);
            this.f25052l += i7;
            return;
        }
        throw new OutOfMemoryError();
    }

    public final Object k(int i6) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f25051k;
        Object obj = objArr[i6];
        AbstractC2210g.Z(i6, i6 + 1, this.f25052l, objArr, objArr);
        Object[] objArr2 = this.f25051k;
        int i7 = this.f25052l - 1;
        I4.d.e(objArr2, "<this>");
        objArr2[i7] = null;
        this.f25052l--;
        return obj;
    }

    public final void l(int i6, int i7) {
        if (i7 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f25051k;
        AbstractC2210g.Z(i6, i6 + i7, this.f25052l, objArr, objArr);
        Object[] objArr2 = this.f25051k;
        int i8 = this.f25052l;
        e2.e.J(i8 - i7, i8, objArr2);
        this.f25052l -= i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i6 = this.f25052l - 1; i6 >= 0; i6--) {
            if (I4.d.a(this.f25051k[i6], obj)) {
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
        int i8 = 0;
        int i9 = 0;
        while (i8 < i7) {
            int i10 = i6 + i8;
            if (collection.contains(this.f25051k[i10]) == z5) {
                Object[] objArr = this.f25051k;
                i8++;
                objArr[i9 + i6] = objArr[i10];
                i9++;
            } else {
                i8++;
            }
        }
        int i11 = i7 - i9;
        Object[] objArr2 = this.f25051k;
        AbstractC2210g.Z(i6 + i9, i7 + i6, this.f25052l, objArr2, objArr2);
        Object[] objArr3 = this.f25051k;
        int i12 = this.f25052l;
        e2.e.J(i12 - i11, i12, objArr3);
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f25052l -= i11;
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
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
        i();
        if (m(0, this.f25052l, collection, false) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        I4.d.e(collection, "elements");
        i();
        if (m(0, this.f25052l, collection, true) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        i();
        int i7 = this.f25052l;
        if (i6 >= 0 && i6 < i7) {
            Object[] objArr = this.f25051k;
            Object obj2 = objArr[i6];
            objArr[i6] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i6, int i7) {
        e2.e.e(i6, i7, this.f25052l);
        return new C2242b(this.f25051k, i6, i7 - i6, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        I4.d.e(objArr, "array");
        int length = objArr.length;
        int i6 = this.f25052l;
        if (length < i6) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f25051k, 0, i6, objArr.getClass());
            I4.d.d(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        AbstractC2210g.Z(0, 0, i6, this.f25051k, objArr);
        int i7 = this.f25052l;
        if (i7 < objArr.length) {
            objArr[i7] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return e2.e.b(this.f25051k, 0, this.f25052l, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i6) {
        int i7 = this.f25052l;
        if (i6 >= 0 && i6 <= i7) {
            return new C2241a(this, i6);
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i6, Collection collection) {
        I4.d.e(collection, "elements");
        i();
        int i7 = this.f25052l;
        if (i6 >= 0 && i6 <= i7) {
            int size = collection.size();
            g(i6, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        i();
        int i7 = this.f25052l;
        if (i6 >= 0 && i6 <= i7) {
            ((AbstractList) this).modCount++;
            j(i6, 1);
            this.f25051k[i6] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return AbstractC2210g.b0(0, this.f25052l, this.f25051k);
    }
}
