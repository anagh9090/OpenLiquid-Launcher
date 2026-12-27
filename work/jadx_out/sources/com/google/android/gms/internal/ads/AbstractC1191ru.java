package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.ads.ru, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1191ru extends AbstractC0972mu implements List, RandomAccess {

    /* renamed from: l, reason: collision with root package name */
    public static final C1104pu f14031l = new C1104pu(Iu.f8795o, 0);

    public static Iu l(int i6, Object[] objArr) {
        if (i6 == 0) {
            return Iu.f8795o;
        }
        return new Iu(i6, objArr);
    }

    public static AbstractC1191ru m(Collection collection) {
        if (collection instanceof AbstractC0972mu) {
            AbstractC1191ru g = ((AbstractC0972mu) collection).g();
            if (g.i()) {
                Object[] array = g.toArray(AbstractC0972mu.f13175k);
                return l(array.length, array);
            }
            return g;
        }
        Object[] array2 = collection.toArray();
        int length = array2.length;
        Ct.A(length, array2);
        return l(length, array2);
    }

    public static Iu n(Object[] objArr) {
        if (objArr.length == 0) {
            return Iu.f8795o;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        Ct.A(length, objArr2);
        return l(length, objArr2);
    }

    public static Iu o(Object obj) {
        Object[] objArr = {obj};
        Ct.A(1, objArr);
        return l(1, objArr);
    }

    public static Iu p(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        Ct.A(2, objArr);
        return l(2, objArr);
    }

    public static Iu q(Long l2, Long l5, Long l6, Long l7, Long l8) {
        Object[] objArr = {l2, l5, l6, l7, l8};
        Ct.A(5, objArr);
        return l(5, objArr);
    }

    @Override // java.util.List
    public final void add(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public int c(int i6, Object[] objArr) {
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            objArr[i6 + i7] = get(i7);
        }
        return i6 + size;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (list instanceof RandomAccess) {
                        for (int i6 = 0; i6 < size; i6++) {
                            if (Ct.u(get(i6), list.get(i6))) {
                            }
                        }
                        return true;
                    }
                    C1104pu listIterator = listIterator(0);
                    Iterator it = list.iterator();
                    while (true) {
                        if (listIterator.hasNext()) {
                            if (!it.hasNext() || !Ct.u(listIterator.next(), it.next())) {
                                break;
                            }
                        } else if (!it.hasNext()) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final AbstractC1191ru g() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0972mu
    public final Wu h() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i6 = 1;
        for (int i7 = 0; i7 < size; i7++) {
            i6 = (i6 * 31) + get(i7).hashCode();
        }
        return i6;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (obj.equals(get(i6))) {
                return i6;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC1191ru subList(int i6, int i7) {
        Ct.V(i6, i7, size());
        int i8 = i7 - i6;
        if (i8 == size()) {
            return this;
        }
        if (i8 == 0) {
            return Iu.f8795o;
        }
        return new C1148qu(this, i6, i8);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final C1104pu listIterator(int i6) {
        Ct.z(i6, size());
        if (isEmpty()) {
            return f14031l;
        }
        return new C1104pu(this, i6);
    }

    @Override // java.util.List
    public final Object remove(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }
}
