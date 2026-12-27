package r;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import s.AbstractC2098a;
import w4.AbstractC2210g;

/* renamed from: r.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2040f implements Collection, Set {

    /* renamed from: k, reason: collision with root package name */
    public int[] f23560k = AbstractC2098a.f23910a;

    /* renamed from: l, reason: collision with root package name */
    public Object[] f23561l = AbstractC2098a.f23911b;

    /* renamed from: m, reason: collision with root package name */
    public int f23562m;

    public C2040f(int i6) {
        if (i6 > 0) {
            AbstractC2043i.a(this, i6);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i6;
        int b2;
        int i7 = this.f23562m;
        if (obj == null) {
            b2 = AbstractC2043i.b(this, null, 0);
            i6 = 0;
        } else {
            int hashCode = obj.hashCode();
            i6 = hashCode;
            b2 = AbstractC2043i.b(this, obj, hashCode);
        }
        if (b2 >= 0) {
            return false;
        }
        int i8 = ~b2;
        int[] iArr = this.f23560k;
        if (i7 >= iArr.length) {
            int i9 = 8;
            if (i7 >= 8) {
                i9 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i9 = 4;
            }
            Object[] objArr = this.f23561l;
            AbstractC2043i.a(this, i9);
            if (i7 == this.f23562m) {
                int[] iArr2 = this.f23560k;
                if (iArr2.length != 0) {
                    AbstractC2210g.Y(0, 0, iArr.length, iArr, iArr2);
                    AbstractC2210g.a0(0, objArr.length, 6, objArr, this.f23561l);
                }
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i8 < i7) {
            int[] iArr3 = this.f23560k;
            int i10 = i8 + 1;
            AbstractC2210g.Y(i10, i8, i7, iArr3, iArr3);
            Object[] objArr2 = this.f23561l;
            AbstractC2210g.Z(i10, i8, i7, objArr2, objArr2);
        }
        int i11 = this.f23562m;
        if (i7 == i11) {
            int[] iArr4 = this.f23560k;
            if (i8 < iArr4.length) {
                iArr4[i8] = i6;
                this.f23561l[i8] = obj;
                this.f23562m = i11 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        I4.d.e(collection, "elements");
        int size = collection.size() + this.f23562m;
        int i6 = this.f23562m;
        int[] iArr = this.f23560k;
        boolean z5 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f23561l;
            AbstractC2043i.a(this, size);
            int i7 = this.f23562m;
            if (i7 > 0) {
                AbstractC2210g.Y(0, 0, i7, iArr, this.f23560k);
                AbstractC2210g.a0(0, this.f23562m, 6, objArr, this.f23561l);
            }
        }
        if (this.f23562m == i6) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z5 |= add(it.next());
            }
            return z5;
        }
        throw new ConcurrentModificationException();
    }

    public final void c(int i6) {
        int i7 = this.f23562m;
        Object[] objArr = this.f23561l;
        Object obj = objArr[i6];
        if (i7 <= 1) {
            clear();
            return;
        }
        int i8 = i7 - 1;
        int[] iArr = this.f23560k;
        int i9 = 8;
        if (iArr.length > 8 && i7 < iArr.length / 3) {
            if (i7 > 8) {
                i9 = i7 + (i7 >> 1);
            }
            AbstractC2043i.a(this, i9);
            if (i6 > 0) {
                AbstractC2210g.Y(0, 0, i6, iArr, this.f23560k);
                AbstractC2210g.a0(0, i6, 6, objArr, this.f23561l);
            }
            if (i6 < i8) {
                int i10 = i6 + 1;
                AbstractC2210g.Y(i6, i10, i7, iArr, this.f23560k);
                AbstractC2210g.Z(i6, i10, i7, objArr, this.f23561l);
            }
        } else {
            if (i6 < i8) {
                int i11 = i6 + 1;
                AbstractC2210g.Y(i6, i11, i7, iArr, iArr);
                Object[] objArr2 = this.f23561l;
                AbstractC2210g.Z(i6, i11, i7, objArr2, objArr2);
            }
            this.f23561l[i8] = null;
        }
        if (i7 == this.f23562m) {
            this.f23562m = i8;
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f23562m != 0) {
            this.f23560k = AbstractC2098a.f23910a;
            this.f23561l = AbstractC2098a.f23911b;
            this.f23562m = 0;
        }
        if (this.f23562m == 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int b2;
        if (obj == null) {
            b2 = AbstractC2043i.b(this, null, 0);
        } else {
            b2 = AbstractC2043i.b(this, obj, obj.hashCode());
        }
        if (b2 < 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        I4.d.e(collection, "elements");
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
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f23562m != ((Set) obj).size()) {
            return false;
        }
        try {
            int i6 = this.f23562m;
            for (int i7 = 0; i7 < i6; i7++) {
                if (!((Set) obj).contains(this.f23561l[i7])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f23560k;
        int i6 = this.f23562m;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += iArr[i8];
        }
        return i7;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.f23562m <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C2035a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int b2;
        if (obj == null) {
            b2 = AbstractC2043i.b(this, null, 0);
        } else {
            b2 = AbstractC2043i.b(this, obj, obj.hashCode());
        }
        if (b2 < 0) {
            return false;
        }
        c(b2);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        I4.d.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            z5 |= remove(it.next());
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z5;
        I4.d.e(collection, "elements");
        int i6 = this.f23562m - 1;
        boolean z6 = false;
        while (true) {
            int i7 = -1;
            if (-1 < i6) {
                Collection collection2 = collection;
                Object obj = this.f23561l[i6];
                if (collection2 instanceof Collection) {
                    z5 = collection2.contains(obj);
                } else {
                    if (collection2 instanceof List) {
                        i7 = ((List) collection2).indexOf(obj);
                    } else {
                        Iterator it = collection2.iterator();
                        int i8 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (i8 >= 0) {
                                if (I4.d.a(obj, next)) {
                                    i7 = i8;
                                    break;
                                }
                                i8++;
                            } else {
                                throw new ArithmeticException("Index overflow has happened.");
                            }
                        }
                    }
                    if (i7 >= 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
                if (!z5) {
                    c(i6);
                    z6 = true;
                }
                i6--;
            } else {
                return z6;
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f23562m;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC2210g.b0(0, this.f23562m, this.f23561l);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f23562m * 14);
        sb.append('{');
        int i6 = this.f23562m;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            Object obj = this.f23561l[i7];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        I4.d.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        I4.d.e(objArr, "array");
        int i6 = this.f23562m;
        if (objArr.length < i6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        } else if (objArr.length > i6) {
            objArr[i6] = null;
        }
        AbstractC2210g.Z(0, 0, this.f23562m, this.f23561l, objArr);
        return objArr;
    }
}
