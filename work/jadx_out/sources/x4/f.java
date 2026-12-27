package x4;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class f implements Map, Serializable {

    /* renamed from: x, reason: collision with root package name */
    public static final f f25058x;

    /* renamed from: k, reason: collision with root package name */
    public Object[] f25059k;

    /* renamed from: l, reason: collision with root package name */
    public Object[] f25060l;

    /* renamed from: m, reason: collision with root package name */
    public int[] f25061m;

    /* renamed from: n, reason: collision with root package name */
    public int[] f25062n;

    /* renamed from: o, reason: collision with root package name */
    public int f25063o;

    /* renamed from: p, reason: collision with root package name */
    public int f25064p;

    /* renamed from: q, reason: collision with root package name */
    public int f25065q;

    /* renamed from: r, reason: collision with root package name */
    public int f25066r;

    /* renamed from: s, reason: collision with root package name */
    public int f25067s;

    /* renamed from: t, reason: collision with root package name */
    public g f25068t;

    /* renamed from: u, reason: collision with root package name */
    public h f25069u;

    /* renamed from: v, reason: collision with root package name */
    public g f25070v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f25071w;

    static {
        f fVar = new f(0);
        fVar.f25071w = true;
        f25058x = fVar;
    }

    public f() {
        this(8);
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int j6 = j(obj);
            int i6 = this.f25063o * 2;
            int length = this.f25062n.length / 2;
            if (i6 > length) {
                i6 = length;
            }
            int i7 = 0;
            while (true) {
                int[] iArr = this.f25062n;
                int i8 = iArr[j6];
                if (i8 <= 0) {
                    int i9 = this.f25064p;
                    Object[] objArr = this.f25059k;
                    if (i9 >= objArr.length) {
                        g(1);
                    } else {
                        int i10 = i9 + 1;
                        this.f25064p = i10;
                        objArr[i9] = obj;
                        this.f25061m[i9] = j6;
                        iArr[j6] = i10;
                        this.f25067s++;
                        this.f25066r++;
                        if (i7 > this.f25063o) {
                            this.f25063o = i7;
                        }
                        return i9;
                    }
                } else {
                    if (I4.d.a(this.f25059k[i8 - 1], obj)) {
                        return -i8;
                    }
                    i7++;
                    if (i7 > i6) {
                        k(this.f25062n.length * 2);
                        break;
                    }
                    int i11 = j6 - 1;
                    if (j6 == 0) {
                        j6 = this.f25062n.length - 1;
                    } else {
                        j6 = i11;
                    }
                }
            }
        }
    }

    public final f b() {
        c();
        this.f25071w = true;
        if (this.f25067s > 0) {
            return this;
        }
        f fVar = f25058x;
        I4.d.c(fVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return fVar;
    }

    public final void c() {
        if (!this.f25071w) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i6 = this.f25064p - 1;
        if (i6 >= 0) {
            int i7 = 0;
            while (true) {
                int[] iArr = this.f25061m;
                int i8 = iArr[i7];
                if (i8 >= 0) {
                    this.f25062n[i8] = 0;
                    iArr[i7] = -1;
                }
                if (i7 == i6) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        e2.e.J(0, this.f25064p, this.f25059k);
        Object[] objArr = this.f25060l;
        if (objArr != null) {
            e2.e.J(0, this.f25064p, objArr);
        }
        this.f25067s = 0;
        this.f25064p = 0;
        this.f25066r++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (h(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (i(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final void d(boolean z5) {
        int i6;
        Object[] objArr = this.f25060l;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i6 = this.f25064p;
            if (i7 >= i6) {
                break;
            }
            int[] iArr = this.f25061m;
            int i9 = iArr[i7];
            if (i9 >= 0) {
                Object[] objArr2 = this.f25059k;
                objArr2[i8] = objArr2[i7];
                if (objArr != null) {
                    objArr[i8] = objArr[i7];
                }
                if (z5) {
                    iArr[i8] = i9;
                    this.f25062n[i9] = i8 + 1;
                }
                i8++;
            }
            i7++;
        }
        e2.e.J(i8, i6, this.f25059k);
        if (objArr != null) {
            e2.e.J(i8, this.f25064p, objArr);
        }
        this.f25064p = i8;
    }

    public final boolean e(Collection collection) {
        I4.d.e(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        g gVar = this.f25070v;
        if (gVar == null) {
            g gVar2 = new g(this, 0);
            this.f25070v = gVar2;
            return gVar2;
        }
        return gVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f25067s != map.size() || !e(map.entrySet())) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean f(Map.Entry entry) {
        I4.d.e(entry, "entry");
        int h6 = h(entry.getKey());
        if (h6 < 0) {
            return false;
        }
        Object[] objArr = this.f25060l;
        I4.d.b(objArr);
        return I4.d.a(objArr[h6], entry.getValue());
    }

    public final void g(int i6) {
        Object[] objArr;
        Object[] objArr2 = this.f25059k;
        int length = objArr2.length;
        int i7 = this.f25064p;
        int i8 = length - i7;
        int i9 = i7 - this.f25067s;
        int i10 = 1;
        if (i8 < i6 && i8 + i9 >= i6 && i9 >= objArr2.length / 4) {
            d(true);
            return;
        }
        int i11 = i7 + i6;
        if (i11 >= 0) {
            if (i11 > objArr2.length) {
                int length2 = objArr2.length;
                int i12 = length2 + (length2 >> 1);
                if (i12 - i11 < 0) {
                    i12 = i11;
                }
                if (i12 - 2147483639 > 0) {
                    if (i11 > 2147483639) {
                        i12 = Integer.MAX_VALUE;
                    } else {
                        i12 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr2, i12);
                I4.d.d(copyOf, "copyOf(...)");
                this.f25059k = copyOf;
                Object[] objArr3 = this.f25060l;
                if (objArr3 != null) {
                    objArr = Arrays.copyOf(objArr3, i12);
                    I4.d.d(objArr, "copyOf(...)");
                } else {
                    objArr = null;
                }
                this.f25060l = objArr;
                int[] copyOf2 = Arrays.copyOf(this.f25061m, i12);
                I4.d.d(copyOf2, "copyOf(...)");
                this.f25061m = copyOf2;
                if (i12 >= 1) {
                    i10 = i12;
                }
                int highestOneBit = Integer.highestOneBit(i10 * 3);
                if (highestOneBit > this.f25062n.length) {
                    k(highestOneBit);
                    return;
                }
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int h6 = h(obj);
        if (h6 < 0) {
            return null;
        }
        Object[] objArr = this.f25060l;
        I4.d.b(objArr);
        return objArr[h6];
    }

    public final int h(Object obj) {
        int j6 = j(obj);
        int i6 = this.f25063o;
        while (true) {
            int i7 = this.f25062n[j6];
            if (i7 == 0) {
                return -1;
            }
            if (i7 > 0) {
                int i8 = i7 - 1;
                if (I4.d.a(this.f25059k[i8], obj)) {
                    return i8;
                }
            }
            i6--;
            if (i6 < 0) {
                return -1;
            }
            int i9 = j6 - 1;
            if (j6 == 0) {
                j6 = this.f25062n.length - 1;
            } else {
                j6 = i9;
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i6;
        int i7;
        C2244d c2244d = new C2244d(this, 0);
        int i8 = 0;
        while (c2244d.hasNext()) {
            int i9 = c2244d.f2202k;
            f fVar = (f) c2244d.f2205n;
            if (i9 < fVar.f25064p) {
                c2244d.f2202k = i9 + 1;
                c2244d.f2203l = i9;
                Object obj = fVar.f25059k[i9];
                if (obj != null) {
                    i6 = obj.hashCode();
                } else {
                    i6 = 0;
                }
                Object[] objArr = fVar.f25060l;
                I4.d.b(objArr);
                Object obj2 = objArr[c2244d.f2203l];
                if (obj2 != null) {
                    i7 = obj2.hashCode();
                } else {
                    i7 = 0;
                }
                c2244d.e();
                i8 += i6 ^ i7;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i8;
    }

    public final int i(Object obj) {
        int i6 = this.f25064p;
        while (true) {
            i6--;
            if (i6 < 0) {
                return -1;
            }
            if (this.f25061m[i6] >= 0) {
                Object[] objArr = this.f25060l;
                I4.d.b(objArr);
                if (I4.d.a(objArr[i6], obj)) {
                    return i6;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (this.f25067s == 0) {
            return true;
        }
        return false;
    }

    public final int j(Object obj) {
        int i6;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        return (i6 * (-1640531527)) >>> this.f25065q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f25061m[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(int i6) {
        this.f25066r++;
        int i7 = 0;
        if (this.f25064p > this.f25067s) {
            d(false);
        }
        this.f25062n = new int[i6];
        this.f25065q = Integer.numberOfLeadingZeros(i6) + 1;
        while (i7 < this.f25064p) {
            int i8 = i7 + 1;
            int j6 = j(this.f25059k[i7]);
            int i9 = this.f25063o;
            while (true) {
                int[] iArr = this.f25062n;
                if (iArr[j6] == 0) {
                    break;
                }
                i9--;
                if (i9 >= 0) {
                    int i10 = j6 - 1;
                    if (j6 == 0) {
                        j6 = iArr.length - 1;
                    } else {
                        j6 = i10;
                    }
                } else {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
            }
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        g gVar = this.f25068t;
        if (gVar == null) {
            g gVar2 = new g(this, 1);
            this.f25068t = gVar2;
            return gVar2;
        }
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0024->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i6) {
        Object[] objArr = this.f25059k;
        I4.d.e(objArr, "<this>");
        objArr[i6] = null;
        Object[] objArr2 = this.f25060l;
        if (objArr2 != null) {
            objArr2[i6] = null;
        }
        int i7 = this.f25061m[i6];
        int i8 = this.f25063o * 2;
        int length = this.f25062n.length / 2;
        if (i8 > length) {
            i8 = length;
        }
        int i9 = i8;
        int i10 = 0;
        int i11 = i7;
        while (true) {
            int i12 = i7 - 1;
            if (i7 == 0) {
                i7 = this.f25062n.length - 1;
            } else {
                i7 = i12;
            }
            i10++;
            if (i10 > this.f25063o) {
                this.f25062n[i11] = 0;
                break;
            }
            int[] iArr = this.f25062n;
            int i13 = iArr[i7];
            if (i13 == 0) {
                iArr[i11] = 0;
                break;
            }
            if (i13 < 0) {
                iArr[i11] = -1;
            } else {
                int i14 = i13 - 1;
                int j6 = j(this.f25059k[i14]) - i7;
                int[] iArr2 = this.f25062n;
                if ((j6 & (iArr2.length - 1)) >= i10) {
                    iArr2[i11] = i13;
                    this.f25061m[i14] = i11;
                }
                i9--;
                if (i9 >= 0) {
                    this.f25062n[i11] = -1;
                    break;
                }
            }
            i11 = i7;
            i10 = 0;
            i9--;
            if (i9 >= 0) {
            }
        }
        this.f25061m[i6] = -1;
        this.f25067s--;
        this.f25066r++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int a6 = a(obj);
        Object[] objArr = this.f25060l;
        if (objArr == null) {
            int length = this.f25059k.length;
            if (length >= 0) {
                objArr = new Object[length];
                this.f25060l = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        if (a6 < 0) {
            int i6 = (-a6) - 1;
            Object obj3 = objArr[i6];
            objArr[i6] = obj2;
            return obj3;
        }
        objArr[a6] = obj2;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        I4.d.e(map, "from");
        c();
        Set<Map.Entry> entrySet = map.entrySet();
        if (!entrySet.isEmpty()) {
            g(entrySet.size());
            for (Map.Entry entry : entrySet) {
                int a6 = a(entry.getKey());
                Object[] objArr = this.f25060l;
                if (objArr == null) {
                    int length = this.f25059k.length;
                    if (length >= 0) {
                        objArr = new Object[length];
                        this.f25060l = objArr;
                    } else {
                        throw new IllegalArgumentException("capacity must be non-negative.");
                    }
                }
                if (a6 >= 0) {
                    objArr[a6] = entry.getValue();
                } else {
                    int i6 = (-a6) - 1;
                    if (!I4.d.a(entry.getValue(), objArr[i6])) {
                        objArr[i6] = entry.getValue();
                    }
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int h6 = h(obj);
        if (h6 < 0) {
            return null;
        }
        Object[] objArr = this.f25060l;
        I4.d.b(objArr);
        Object obj2 = objArr[h6];
        l(h6);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f25067s;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f25067s * 3) + 2);
        sb.append("{");
        C2244d c2244d = new C2244d(this, 0);
        int i6 = 0;
        while (c2244d.hasNext()) {
            if (i6 > 0) {
                sb.append(", ");
            }
            int i7 = c2244d.f2202k;
            f fVar = (f) c2244d.f2205n;
            if (i7 < fVar.f25064p) {
                c2244d.f2202k = i7 + 1;
                c2244d.f2203l = i7;
                Object obj = fVar.f25059k[i7];
                if (obj == fVar) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj);
                }
                sb.append('=');
                Object[] objArr = fVar.f25060l;
                I4.d.b(objArr);
                Object obj2 = objArr[c2244d.f2203l];
                if (obj2 == fVar) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj2);
                }
                c2244d.e();
                i6++;
            } else {
                throw new NoSuchElementException();
            }
        }
        sb.append("}");
        String sb2 = sb.toString();
        I4.d.d(sb2, "toString(...)");
        return sb2;
    }

    @Override // java.util.Map
    public final Collection values() {
        h hVar = this.f25069u;
        if (hVar == null) {
            h hVar2 = new h(this);
            this.f25069u = hVar2;
            return hVar2;
        }
        return hVar;
    }

    public f(int i6) {
        if (i6 >= 0) {
            Object[] objArr = new Object[i6];
            int[] iArr = new int[i6];
            int highestOneBit = Integer.highestOneBit((i6 < 1 ? 1 : i6) * 3);
            this.f25059k = objArr;
            this.f25060l = null;
            this.f25061m = iArr;
            this.f25062n = new int[highestOneBit];
            this.f25063o = 2;
            this.f25064p = 0;
            this.f25065q = Integer.numberOfLeadingZeros(highestOneBit) + 1;
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }
}
