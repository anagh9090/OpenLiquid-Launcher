package r;

import com.google.android.gms.internal.ads.Up;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import s.AbstractC2098a;
import w4.AbstractC2210g;

/* renamed from: r.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2044j {

    /* renamed from: k, reason: collision with root package name */
    public int[] f23573k;

    /* renamed from: l, reason: collision with root package name */
    public Object[] f23574l;

    /* renamed from: m, reason: collision with root package name */
    public int f23575m;

    public C2044j(int i6) {
        int[] iArr;
        Object[] objArr;
        if (i6 == 0) {
            iArr = AbstractC2098a.f23910a;
        } else {
            iArr = new int[i6];
        }
        this.f23573k = iArr;
        if (i6 == 0) {
            objArr = AbstractC2098a.f23911b;
        } else {
            objArr = new Object[i6 << 1];
        }
        this.f23574l = objArr;
    }

    public final int a(Object obj) {
        int i6 = this.f23575m * 2;
        Object[] objArr = this.f23574l;
        if (obj == null) {
            for (int i7 = 1; i7 < i6; i7 += 2) {
                if (objArr[i7] == null) {
                    return i7 >> 1;
                }
            }
            return -1;
        }
        for (int i8 = 1; i8 < i6; i8 += 2) {
            if (obj.equals(objArr[i8])) {
                return i8 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i6) {
        int i7 = this.f23575m;
        int[] iArr = this.f23573k;
        if (iArr.length < i6) {
            int[] copyOf = Arrays.copyOf(iArr, i6);
            I4.d.d(copyOf, "copyOf(this, newSize)");
            this.f23573k = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23574l, i6 * 2);
            I4.d.d(copyOf2, "copyOf(this, newSize)");
            this.f23574l = copyOf2;
        }
        if (this.f23575m == i7) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i6, Object obj) {
        int i7 = this.f23575m;
        if (i7 == 0) {
            return -1;
        }
        int a6 = AbstractC2098a.a(i7, i6, this.f23573k);
        if (a6 < 0 || I4.d.a(obj, this.f23574l[a6 << 1])) {
            return a6;
        }
        int i8 = a6 + 1;
        while (i8 < i7 && this.f23573k[i8] == i6) {
            if (I4.d.a(obj, this.f23574l[i8 << 1])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = a6 - 1; i9 >= 0 && this.f23573k[i9] == i6; i9--) {
            if (I4.d.a(obj, this.f23574l[i9 << 1])) {
                return i9;
            }
        }
        return ~i8;
    }

    public void clear() {
        if (this.f23575m > 0) {
            this.f23573k = AbstractC2098a.f23910a;
            this.f23574l = AbstractC2098a.f23911b;
            this.f23575m = 0;
        }
        if (this.f23575m <= 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        if (d(obj) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(Object obj) {
        if (a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final int d(Object obj) {
        if (obj == null) {
            return e();
        }
        return c(obj.hashCode(), obj);
    }

    public final int e() {
        int i6 = this.f23575m;
        if (i6 == 0) {
            return -1;
        }
        int a6 = AbstractC2098a.a(i6, 0, this.f23573k);
        if (a6 < 0 || this.f23574l[a6 << 1] == null) {
            return a6;
        }
        int i7 = a6 + 1;
        while (i7 < i6 && this.f23573k[i7] == 0) {
            if (this.f23574l[i7 << 1] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = a6 - 1; i8 >= 0 && this.f23573k[i8] == 0; i8--) {
            if (this.f23574l[i8 << 1] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C2044j) {
                int i6 = this.f23575m;
                if (i6 != ((C2044j) obj).f23575m) {
                    return false;
                }
                C2044j c2044j = (C2044j) obj;
                for (int i7 = 0; i7 < i6; i7++) {
                    Object f6 = f(i7);
                    Object j6 = j(i7);
                    Object obj2 = c2044j.get(f6);
                    if (j6 == null) {
                        if (obj2 != null || !c2044j.containsKey(f6)) {
                            return false;
                        }
                    } else if (!j6.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f23575m != ((Map) obj).size()) {
                return false;
            }
            int i8 = this.f23575m;
            for (int i9 = 0; i9 < i8; i9++) {
                Object f7 = f(i9);
                Object j7 = j(i9);
                Object obj3 = ((Map) obj).get(f7);
                if (j7 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(f7)) {
                        return false;
                    }
                } else if (!j7.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i6) {
        if (i6 >= 0 && i6 < this.f23575m) {
            return this.f23574l[i6 << 1];
        }
        throw new IllegalArgumentException(Up.j(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public void g(C2044j c2044j) {
        int i6 = c2044j.f23575m;
        b(this.f23575m + i6);
        if (this.f23575m == 0) {
            if (i6 > 0) {
                AbstractC2210g.Y(0, 0, i6, c2044j.f23573k, this.f23573k);
                AbstractC2210g.Z(0, 0, i6 << 1, c2044j.f23574l, this.f23574l);
                this.f23575m = i6;
                return;
            }
            return;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            put(c2044j.f(i7), c2044j.j(i7));
        }
    }

    public Object get(Object obj) {
        int d6 = d(obj);
        if (d6 >= 0) {
            return this.f23574l[(d6 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d6 = d(obj);
        if (d6 >= 0) {
            return this.f23574l[(d6 << 1) + 1];
        }
        return obj2;
    }

    public Object h(int i6) {
        int i7;
        if (i6 >= 0 && i6 < (i7 = this.f23575m)) {
            Object[] objArr = this.f23574l;
            int i8 = i6 << 1;
            Object obj = objArr[i8 + 1];
            if (i7 <= 1) {
                clear();
                return obj;
            }
            int i9 = i7 - 1;
            int[] iArr = this.f23573k;
            int i10 = 8;
            if (iArr.length > 8 && i7 < iArr.length / 3) {
                if (i7 > 8) {
                    i10 = i7 + (i7 >> 1);
                }
                int[] copyOf = Arrays.copyOf(iArr, i10);
                I4.d.d(copyOf, "copyOf(this, newSize)");
                this.f23573k = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.f23574l, i10 << 1);
                I4.d.d(copyOf2, "copyOf(this, newSize)");
                this.f23574l = copyOf2;
                if (i7 == this.f23575m) {
                    if (i6 > 0) {
                        AbstractC2210g.Y(0, 0, i6, iArr, this.f23573k);
                        AbstractC2210g.Z(0, 0, i8, objArr, this.f23574l);
                    }
                    if (i6 < i9) {
                        int i11 = i6 + 1;
                        AbstractC2210g.Y(i6, i11, i7, iArr, this.f23573k);
                        AbstractC2210g.Z(i8, i11 << 1, i7 << 1, objArr, this.f23574l);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i6 < i9) {
                    int i12 = i6 + 1;
                    AbstractC2210g.Y(i6, i12, i7, iArr, iArr);
                    Object[] objArr2 = this.f23574l;
                    AbstractC2210g.Z(i8, i12 << 1, i7 << 1, objArr2, objArr2);
                }
                Object[] objArr3 = this.f23574l;
                int i13 = i9 << 1;
                objArr3[i13] = null;
                objArr3[i13 + 1] = null;
            }
            if (i7 == this.f23575m) {
                this.f23575m = i9;
                return obj;
            }
            throw new ConcurrentModificationException();
        }
        throw new IllegalArgumentException(Up.j(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public int hashCode() {
        int i6;
        int[] iArr = this.f23573k;
        Object[] objArr = this.f23574l;
        int i7 = this.f23575m;
        int i8 = 1;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            Object obj = objArr[i8];
            int i11 = iArr[i9];
            if (obj != null) {
                i6 = obj.hashCode();
            } else {
                i6 = 0;
            }
            i10 += i6 ^ i11;
            i9++;
            i8 += 2;
        }
        return i10;
    }

    public Object i(int i6, Object obj) {
        if (i6 >= 0 && i6 < this.f23575m) {
            int i7 = (i6 << 1) + 1;
            Object[] objArr = this.f23574l;
            Object obj2 = objArr[i7];
            objArr[i7] = obj;
            return obj2;
        }
        throw new IllegalArgumentException(Up.j(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public final boolean isEmpty() {
        if (this.f23575m <= 0) {
            return true;
        }
        return false;
    }

    public final Object j(int i6) {
        if (i6 >= 0 && i6 < this.f23575m) {
            return this.f23574l[(i6 << 1) + 1];
        }
        throw new IllegalArgumentException(Up.j(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public Object put(Object obj, Object obj2) {
        int i6;
        int e;
        int i7 = this.f23575m;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        if (obj != null) {
            e = c(i6, obj);
        } else {
            e = e();
        }
        if (e >= 0) {
            int i8 = (e << 1) + 1;
            Object[] objArr = this.f23574l;
            Object obj3 = objArr[i8];
            objArr[i8] = obj2;
            return obj3;
        }
        int i9 = ~e;
        int[] iArr = this.f23573k;
        if (i7 >= iArr.length) {
            int i10 = 8;
            if (i7 >= 8) {
                i10 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i10 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i10);
            I4.d.d(copyOf, "copyOf(this, newSize)");
            this.f23573k = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23574l, i10 << 1);
            I4.d.d(copyOf2, "copyOf(this, newSize)");
            this.f23574l = copyOf2;
            if (i7 != this.f23575m) {
                throw new ConcurrentModificationException();
            }
        }
        if (i9 < i7) {
            int[] iArr2 = this.f23573k;
            int i11 = i9 + 1;
            AbstractC2210g.Y(i11, i9, i7, iArr2, iArr2);
            Object[] objArr2 = this.f23574l;
            AbstractC2210g.Z(i11 << 1, i9 << 1, this.f23575m << 1, objArr2, objArr2);
        }
        int i12 = this.f23575m;
        if (i7 == i12) {
            int[] iArr3 = this.f23573k;
            if (i9 < iArr3.length) {
                iArr3[i9] = i6;
                Object[] objArr3 = this.f23574l;
                int i13 = i9 << 1;
                objArr3[i13] = obj;
                objArr3[i13 + 1] = obj2;
                this.f23575m = i12 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 == null) {
            return put(obj, obj2);
        }
        return obj3;
    }

    public Object remove(Object obj) {
        int d6 = d(obj);
        if (d6 >= 0) {
            return h(d6);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d6 = d(obj);
        if (d6 >= 0) {
            return i(d6, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f23575m;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f23575m * 28);
        sb.append('{');
        int i6 = this.f23575m;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            Object f6 = f(i7);
            if (f6 != sb) {
                sb.append(f6);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object j6 = j(i7);
            if (j6 != sb) {
                sb.append(j6);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        I4.d.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public final boolean remove(Object obj, Object obj2) {
        int d6 = d(obj);
        if (d6 < 0 || !I4.d.a(obj2, j(d6))) {
            return false;
        }
        h(d6);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d6 = d(obj);
        if (d6 < 0 || !I4.d.a(obj2, j(d6))) {
            return false;
        }
        i(d6, obj3);
        return true;
    }

    public C2044j(C2044j c2044j) {
        this(0);
        g(c2044j);
    }
}
