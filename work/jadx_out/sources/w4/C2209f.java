package w4;

import com.google.android.gms.internal.ads.Up;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: w4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2209f extends AbstractC2207d {

    /* renamed from: n, reason: collision with root package name */
    public static final Object[] f24940n = new Object[0];

    /* renamed from: k, reason: collision with root package name */
    public int f24941k;

    /* renamed from: l, reason: collision with root package name */
    public Object[] f24942l = f24940n;

    /* renamed from: m, reason: collision with root package name */
    public int f24943m;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i6, Object obj) {
        int i7;
        int i8 = this.f24943m;
        if (i6 < 0 || i6 > i8) {
            throw new IndexOutOfBoundsException(Up.i(i6, i8, "index: ", ", size: "));
        }
        if (i6 == i8) {
            addLast(obj);
            return;
        }
        if (i6 == 0) {
            addFirst(obj);
            return;
        }
        l();
        g(this.f24943m + 1);
        int k5 = k(this.f24941k + i6);
        int i9 = this.f24943m;
        if (i6 < ((i9 + 1) >> 1)) {
            if (k5 == 0) {
                Object[] objArr = this.f24942l;
                I4.d.e(objArr, "<this>");
                k5 = objArr.length;
            }
            int i10 = k5 - 1;
            int i11 = this.f24941k;
            if (i11 == 0) {
                Object[] objArr2 = this.f24942l;
                I4.d.e(objArr2, "<this>");
                i7 = objArr2.length - 1;
            } else {
                i7 = i11 - 1;
            }
            int i12 = this.f24941k;
            if (i10 >= i12) {
                Object[] objArr3 = this.f24942l;
                objArr3[i7] = objArr3[i12];
                AbstractC2210g.Z(i12, i12 + 1, i10 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f24942l;
                AbstractC2210g.Z(i12 - 1, i12, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f24942l;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC2210g.Z(0, 1, i10 + 1, objArr5, objArr5);
            }
            this.f24942l[i10] = obj;
            this.f24941k = i7;
        } else {
            int k6 = k(i9 + this.f24941k);
            if (k5 < k6) {
                Object[] objArr6 = this.f24942l;
                AbstractC2210g.Z(k5 + 1, k5, k6, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f24942l;
                AbstractC2210g.Z(1, 0, k6, objArr7, objArr7);
                Object[] objArr8 = this.f24942l;
                objArr8[0] = objArr8[objArr8.length - 1];
                AbstractC2210g.Z(k5 + 1, k5, objArr8.length - 1, objArr8, objArr8);
            }
            this.f24942l[k5] = obj;
        }
        this.f24943m++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i6, Collection collection) {
        I4.d.e(collection, "elements");
        int i7 = this.f24943m;
        if (i6 >= 0 && i6 <= i7) {
            if (collection.isEmpty()) {
                return false;
            }
            if (i6 == this.f24943m) {
                return addAll(collection);
            }
            l();
            g(collection.size() + this.f24943m);
            int k5 = k(this.f24943m + this.f24941k);
            int k6 = k(this.f24941k + i6);
            int size = collection.size();
            if (i6 < ((this.f24943m + 1) >> 1)) {
                int i8 = this.f24941k;
                int i9 = i8 - size;
                if (k6 < i8) {
                    Object[] objArr = this.f24942l;
                    AbstractC2210g.Z(i9, i8, objArr.length, objArr, objArr);
                    if (size >= k6) {
                        Object[] objArr2 = this.f24942l;
                        AbstractC2210g.Z(objArr2.length - size, 0, k6, objArr2, objArr2);
                    } else {
                        Object[] objArr3 = this.f24942l;
                        AbstractC2210g.Z(objArr3.length - size, 0, size, objArr3, objArr3);
                        Object[] objArr4 = this.f24942l;
                        AbstractC2210g.Z(0, size, k6, objArr4, objArr4);
                    }
                } else if (i9 >= 0) {
                    Object[] objArr5 = this.f24942l;
                    AbstractC2210g.Z(i9, i8, k6, objArr5, objArr5);
                } else {
                    Object[] objArr6 = this.f24942l;
                    i9 += objArr6.length;
                    int i10 = k6 - i8;
                    int length = objArr6.length - i9;
                    if (length >= i10) {
                        AbstractC2210g.Z(i9, i8, k6, objArr6, objArr6);
                    } else {
                        AbstractC2210g.Z(i9, i8, i8 + length, objArr6, objArr6);
                        Object[] objArr7 = this.f24942l;
                        AbstractC2210g.Z(0, this.f24941k + length, k6, objArr7, objArr7);
                    }
                }
                this.f24941k = i9;
                e(i(k6 - size), collection);
                return true;
            }
            int i11 = k6 + size;
            if (k6 < k5) {
                int i12 = size + k5;
                Object[] objArr8 = this.f24942l;
                if (i12 <= objArr8.length) {
                    AbstractC2210g.Z(i11, k6, k5, objArr8, objArr8);
                } else if (i11 >= objArr8.length) {
                    AbstractC2210g.Z(i11 - objArr8.length, k6, k5, objArr8, objArr8);
                } else {
                    int length2 = k5 - (i12 - objArr8.length);
                    AbstractC2210g.Z(0, length2, k5, objArr8, objArr8);
                    Object[] objArr9 = this.f24942l;
                    AbstractC2210g.Z(i11, k6, length2, objArr9, objArr9);
                }
            } else {
                Object[] objArr10 = this.f24942l;
                AbstractC2210g.Z(size, 0, k5, objArr10, objArr10);
                Object[] objArr11 = this.f24942l;
                if (i11 >= objArr11.length) {
                    AbstractC2210g.Z(i11 - objArr11.length, k6, objArr11.length, objArr11, objArr11);
                } else {
                    AbstractC2210g.Z(0, objArr11.length - size, objArr11.length, objArr11, objArr11);
                    Object[] objArr12 = this.f24942l;
                    AbstractC2210g.Z(i11, k6, objArr12.length - size, objArr12, objArr12);
                }
            }
            e(k6, collection);
            return true;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    public final void addFirst(Object obj) {
        l();
        g(this.f24943m + 1);
        int i6 = this.f24941k;
        if (i6 == 0) {
            Object[] objArr = this.f24942l;
            I4.d.e(objArr, "<this>");
            i6 = objArr.length;
        }
        int i7 = i6 - 1;
        this.f24941k = i7;
        this.f24942l[i7] = obj;
        this.f24943m++;
    }

    public final void addLast(Object obj) {
        l();
        g(c() + 1);
        this.f24942l[k(c() + this.f24941k)] = obj;
        this.f24943m = c() + 1;
    }

    @Override // w4.AbstractC2207d
    public final int c() {
        return this.f24943m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            l();
            j(this.f24941k, k(c() + this.f24941k));
        }
        this.f24941k = 0;
        this.f24943m = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // w4.AbstractC2207d
    public final Object d(int i6) {
        int i7 = this.f24943m;
        if (i6 >= 0 && i6 < i7) {
            if (i6 == AbstractC2212i.p0(this)) {
                return removeLast();
            }
            if (i6 == 0) {
                return removeFirst();
            }
            l();
            int k5 = k(this.f24941k + i6);
            Object[] objArr = this.f24942l;
            Object obj = objArr[k5];
            if (i6 < (this.f24943m >> 1)) {
                int i8 = this.f24941k;
                if (k5 >= i8) {
                    AbstractC2210g.Z(i8 + 1, i8, k5, objArr, objArr);
                } else {
                    AbstractC2210g.Z(1, 0, k5, objArr, objArr);
                    Object[] objArr2 = this.f24942l;
                    objArr2[0] = objArr2[objArr2.length - 1];
                    int i9 = this.f24941k;
                    AbstractC2210g.Z(i9 + 1, i9, objArr2.length - 1, objArr2, objArr2);
                }
                Object[] objArr3 = this.f24942l;
                int i10 = this.f24941k;
                objArr3[i10] = null;
                this.f24941k = h(i10);
            } else {
                int k6 = k(AbstractC2212i.p0(this) + this.f24941k);
                if (k5 <= k6) {
                    Object[] objArr4 = this.f24942l;
                    AbstractC2210g.Z(k5, k5 + 1, k6 + 1, objArr4, objArr4);
                } else {
                    Object[] objArr5 = this.f24942l;
                    AbstractC2210g.Z(k5, k5 + 1, objArr5.length, objArr5, objArr5);
                    Object[] objArr6 = this.f24942l;
                    objArr6[objArr6.length - 1] = objArr6[0];
                    AbstractC2210g.Z(0, 1, k6 + 1, objArr6, objArr6);
                }
                this.f24942l[k6] = null;
            }
            this.f24943m--;
            return obj;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, i7, "index: ", ", size: "));
    }

    public final void e(int i6, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f24942l.length;
        while (i6 < length && it.hasNext()) {
            this.f24942l[i6] = it.next();
            i6++;
        }
        int i7 = this.f24941k;
        for (int i8 = 0; i8 < i7 && it.hasNext(); i8++) {
            this.f24942l[i8] = it.next();
        }
        this.f24943m = collection.size() + this.f24943m;
    }

    public final void g(int i6) {
        if (i6 >= 0) {
            Object[] objArr = this.f24942l;
            if (i6 <= objArr.length) {
                return;
            }
            if (objArr == f24940n) {
                if (i6 < 10) {
                    i6 = 10;
                }
                this.f24942l = new Object[i6];
                return;
            }
            int length = objArr.length;
            int i7 = length + (length >> 1);
            if (i7 - i6 < 0) {
                i7 = i6;
            }
            if (i7 - 2147483639 > 0) {
                if (i6 > 2147483639) {
                    i7 = Integer.MAX_VALUE;
                } else {
                    i7 = 2147483639;
                }
            }
            Object[] objArr2 = new Object[i7];
            AbstractC2210g.Z(0, this.f24941k, objArr.length, objArr, objArr2);
            Object[] objArr3 = this.f24942l;
            int length2 = objArr3.length;
            int i8 = this.f24941k;
            AbstractC2210g.Z(length2 - i8, 0, i8, objArr3, objArr2);
            this.f24941k = 0;
            this.f24942l = objArr2;
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        int c6 = c();
        if (i6 >= 0 && i6 < c6) {
            return this.f24942l[k(this.f24941k + i6)];
        }
        throw new IndexOutOfBoundsException(Up.i(i6, c6, "index: ", ", size: "));
    }

    public final int h(int i6) {
        I4.d.e(this.f24942l, "<this>");
        if (i6 == r0.length - 1) {
            return 0;
        }
        return i6 + 1;
    }

    public final int i(int i6) {
        if (i6 < 0) {
            return i6 + this.f24942l.length;
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i6;
        int k5 = k(c() + this.f24941k);
        int i7 = this.f24941k;
        if (i7 < k5) {
            while (i7 < k5) {
                if (I4.d.a(obj, this.f24942l[i7])) {
                    i6 = this.f24941k;
                } else {
                    i7++;
                }
            }
            return -1;
        }
        if (i7 >= k5) {
            int length = this.f24942l.length;
            while (true) {
                if (i7 < length) {
                    if (I4.d.a(obj, this.f24942l[i7])) {
                        i6 = this.f24941k;
                        break;
                    }
                    i7++;
                } else {
                    for (int i8 = 0; i8 < k5; i8++) {
                        if (I4.d.a(obj, this.f24942l[i8])) {
                            i7 = i8 + this.f24942l.length;
                            i6 = this.f24941k;
                        }
                    }
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return i7 - i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (c() == 0) {
            return true;
        }
        return false;
    }

    public final void j(int i6, int i7) {
        if (i6 < i7) {
            Object[] objArr = this.f24942l;
            I4.d.e(objArr, "<this>");
            Arrays.fill(objArr, i6, i7, (Object) null);
        } else {
            Object[] objArr2 = this.f24942l;
            Arrays.fill(objArr2, i6, objArr2.length, (Object) null);
            Object[] objArr3 = this.f24942l;
            I4.d.e(objArr3, "<this>");
            Arrays.fill(objArr3, 0, i7, (Object) null);
        }
    }

    public final int k(int i6) {
        Object[] objArr = this.f24942l;
        if (i6 >= objArr.length) {
            return i6 - objArr.length;
        }
        return i6;
    }

    public final void l() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i6;
        int k5 = k(this.f24943m + this.f24941k);
        int i7 = this.f24941k;
        if (i7 < k5) {
            length = k5 - 1;
            if (i7 <= length) {
                while (!I4.d.a(obj, this.f24942l[length])) {
                    if (length != i7) {
                        length--;
                    }
                }
                i6 = this.f24941k;
                return length - i6;
            }
            return -1;
        }
        if (i7 > k5) {
            int i8 = k5 - 1;
            while (true) {
                if (-1 < i8) {
                    if (I4.d.a(obj, this.f24942l[i8])) {
                        length = i8 + this.f24942l.length;
                        i6 = this.f24941k;
                        break;
                    }
                    i8--;
                } else {
                    Object[] objArr = this.f24942l;
                    I4.d.e(objArr, "<this>");
                    length = objArr.length - 1;
                    int i9 = this.f24941k;
                    if (i9 <= length) {
                        while (!I4.d.a(obj, this.f24942l[length])) {
                            if (length != i9) {
                                length--;
                            }
                        }
                        i6 = this.f24941k;
                    }
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        d(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int k5;
        I4.d.e(collection, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty() && this.f24942l.length != 0) {
            int k6 = k(this.f24943m + this.f24941k);
            int i6 = this.f24941k;
            if (i6 < k6) {
                k5 = i6;
                while (i6 < k6) {
                    Object obj = this.f24942l[i6];
                    if (!collection.contains(obj)) {
                        this.f24942l[k5] = obj;
                        k5++;
                    } else {
                        z5 = true;
                    }
                    i6++;
                }
                Object[] objArr = this.f24942l;
                I4.d.e(objArr, "<this>");
                Arrays.fill(objArr, k5, k6, (Object) null);
            } else {
                int length = this.f24942l.length;
                int i7 = i6;
                boolean z6 = false;
                while (i6 < length) {
                    Object[] objArr2 = this.f24942l;
                    Object obj2 = objArr2[i6];
                    objArr2[i6] = null;
                    if (!collection.contains(obj2)) {
                        this.f24942l[i7] = obj2;
                        i7++;
                    } else {
                        z6 = true;
                    }
                    i6++;
                }
                k5 = k(i7);
                for (int i8 = 0; i8 < k6; i8++) {
                    Object[] objArr3 = this.f24942l;
                    Object obj3 = objArr3[i8];
                    objArr3[i8] = null;
                    if (!collection.contains(obj3)) {
                        this.f24942l[k5] = obj3;
                        k5 = h(k5);
                    } else {
                        z6 = true;
                    }
                }
                z5 = z6;
            }
            if (z5) {
                l();
                this.f24943m = i(k5 - this.f24941k);
            }
        }
        return z5;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            l();
            Object[] objArr = this.f24942l;
            int i6 = this.f24941k;
            Object obj = objArr[i6];
            objArr[i6] = null;
            this.f24941k = h(i6);
            this.f24943m = c() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            l();
            int k5 = k(AbstractC2212i.p0(this) + this.f24941k);
            Object[] objArr = this.f24942l;
            Object obj = objArr[k5];
            objArr[k5] = null;
            this.f24943m--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i6, int i7) {
        e2.e.e(i6, i7, this.f24943m);
        int i8 = i7 - i6;
        if (i8 == 0) {
            return;
        }
        if (i8 == this.f24943m) {
            clear();
            return;
        }
        if (i8 == 1) {
            d(i6);
            return;
        }
        l();
        if (i6 < this.f24943m - i7) {
            int k5 = k(this.f24941k + (i6 - 1));
            int k6 = k(this.f24941k + (i7 - 1));
            while (i6 > 0) {
                int i9 = k5 + 1;
                int min = Math.min(i6, Math.min(i9, k6 + 1));
                Object[] objArr = this.f24942l;
                int i10 = k6 - min;
                int i11 = k5 - min;
                AbstractC2210g.Z(i10 + 1, i11 + 1, i9, objArr, objArr);
                k5 = i(i11);
                k6 = i(i10);
                i6 -= min;
            }
            int k7 = k(this.f24941k + i8);
            j(this.f24941k, k7);
            this.f24941k = k7;
        } else {
            int k8 = k(this.f24941k + i7);
            int k9 = k(this.f24941k + i6);
            int i12 = this.f24943m;
            while (true) {
                i12 -= i7;
                if (i12 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f24942l;
                i7 = Math.min(i12, Math.min(objArr2.length - k8, objArr2.length - k9));
                Object[] objArr3 = this.f24942l;
                int i13 = k8 + i7;
                AbstractC2210g.Z(k9, k8, i13, objArr3, objArr3);
                k8 = k(i13);
                k9 = k(k9 + i7);
            }
            int k10 = k(this.f24943m + this.f24941k);
            j(i(k10 - i8), k10);
        }
        this.f24943m -= i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int k5;
        I4.d.e(collection, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty() && this.f24942l.length != 0) {
            int k6 = k(this.f24943m + this.f24941k);
            int i6 = this.f24941k;
            if (i6 < k6) {
                k5 = i6;
                while (i6 < k6) {
                    Object obj = this.f24942l[i6];
                    if (collection.contains(obj)) {
                        this.f24942l[k5] = obj;
                        k5++;
                    } else {
                        z5 = true;
                    }
                    i6++;
                }
                Object[] objArr = this.f24942l;
                I4.d.e(objArr, "<this>");
                Arrays.fill(objArr, k5, k6, (Object) null);
            } else {
                int length = this.f24942l.length;
                int i7 = i6;
                boolean z6 = false;
                while (i6 < length) {
                    Object[] objArr2 = this.f24942l;
                    Object obj2 = objArr2[i6];
                    objArr2[i6] = null;
                    if (collection.contains(obj2)) {
                        this.f24942l[i7] = obj2;
                        i7++;
                    } else {
                        z6 = true;
                    }
                    i6++;
                }
                k5 = k(i7);
                for (int i8 = 0; i8 < k6; i8++) {
                    Object[] objArr3 = this.f24942l;
                    Object obj3 = objArr3[i8];
                    objArr3[i8] = null;
                    if (collection.contains(obj3)) {
                        this.f24942l[k5] = obj3;
                        k5 = h(k5);
                    } else {
                        z6 = true;
                    }
                }
                z5 = z6;
            }
            if (z5) {
                l();
                this.f24943m = i(k5 - this.f24941k);
            }
        }
        return z5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        int c6 = c();
        if (i6 >= 0 && i6 < c6) {
            int k5 = k(this.f24941k + i6);
            Object[] objArr = this.f24942l;
            Object obj2 = objArr[k5];
            objArr[k5] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, c6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[c()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        I4.d.e(objArr, "array");
        int length = objArr.length;
        int i6 = this.f24943m;
        if (length < i6) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i6);
            I4.d.c(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int k5 = k(this.f24943m + this.f24941k);
        int i7 = this.f24941k;
        if (i7 < k5) {
            AbstractC2210g.a0(i7, k5, 2, this.f24942l, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f24942l;
            AbstractC2210g.Z(0, this.f24941k, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f24942l;
            AbstractC2210g.Z(objArr3.length - this.f24941k, 0, k5, objArr3, objArr);
        }
        int i8 = this.f24943m;
        if (i8 < objArr.length) {
            objArr[i8] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        I4.d.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        l();
        g(collection.size() + c());
        e(k(c() + this.f24941k), collection);
        return true;
    }
}
