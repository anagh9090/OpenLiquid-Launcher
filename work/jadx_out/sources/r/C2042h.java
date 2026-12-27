package r;

import com.google.android.gms.internal.ads.Up;
import java.util.Arrays;
import s.AbstractC2098a;
import w4.AbstractC2210g;

/* renamed from: r.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2042h implements Cloneable {

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ boolean f23567k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ long[] f23568l;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object[] f23569m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ int f23570n;

    public C2042h() {
        int i6;
        int i7 = 4;
        while (true) {
            i6 = 80;
            if (i7 >= 32) {
                break;
            }
            int i8 = (1 << i7) - 12;
            if (80 <= i8) {
                i6 = i8;
                break;
            }
            i7++;
        }
        int i9 = i6 / 8;
        this.f23568l = new long[i9];
        this.f23569m = new Object[i9];
    }

    public final void a(long j6, Long l2) {
        int i6 = this.f23570n;
        if (i6 != 0 && j6 <= this.f23568l[i6 - 1]) {
            i(j6, l2);
            return;
        }
        if (this.f23567k) {
            long[] jArr = this.f23568l;
            if (i6 >= jArr.length) {
                Object[] objArr = this.f23569m;
                int i7 = 0;
                for (int i8 = 0; i8 < i6; i8++) {
                    Object obj = objArr[i8];
                    if (obj != AbstractC2043i.f23571a) {
                        if (i8 != i7) {
                            jArr[i7] = jArr[i8];
                            objArr[i7] = obj;
                            objArr[i8] = null;
                        }
                        i7++;
                    }
                }
                this.f23567k = false;
                this.f23570n = i7;
            }
        }
        int i9 = this.f23570n;
        if (i9 >= this.f23568l.length) {
            int i10 = (i9 + 1) * 8;
            int i11 = 4;
            while (true) {
                if (i11 >= 32) {
                    break;
                }
                int i12 = (1 << i11) - 12;
                if (i10 <= i12) {
                    i10 = i12;
                    break;
                }
                i11++;
            }
            int i13 = i10 / 8;
            long[] copyOf = Arrays.copyOf(this.f23568l, i13);
            I4.d.d(copyOf, "copyOf(this, newSize)");
            this.f23568l = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23569m, i13);
            I4.d.d(copyOf2, "copyOf(this, newSize)");
            this.f23569m = copyOf2;
        }
        this.f23568l[i9] = j6;
        this.f23569m[i9] = l2;
        this.f23570n = i9 + 1;
    }

    public final void b() {
        int i6 = this.f23570n;
        Object[] objArr = this.f23569m;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f23570n = 0;
        this.f23567k = false;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C2042h clone() {
        Object clone = super.clone();
        I4.d.c(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C2042h c2042h = (C2042h) clone;
        c2042h.f23568l = (long[]) this.f23568l.clone();
        c2042h.f23569m = (Object[]) this.f23569m.clone();
        return c2042h;
    }

    public final Object e(long j6) {
        Object obj;
        int b2 = AbstractC2098a.b(this.f23568l, this.f23570n, j6);
        if (b2 >= 0 && (obj = this.f23569m[b2]) != AbstractC2043i.f23571a) {
            return obj;
        }
        return null;
    }

    public final Object f(long j6) {
        Object obj;
        int b2 = AbstractC2098a.b(this.f23568l, this.f23570n, j6);
        if (b2 < 0 || (obj = this.f23569m[b2]) == AbstractC2043i.f23571a) {
            return -1L;
        }
        return obj;
    }

    public final long h(int i6) {
        int i7;
        if (i6 >= 0 && i6 < (i7 = this.f23570n)) {
            if (this.f23567k) {
                long[] jArr = this.f23568l;
                Object[] objArr = this.f23569m;
                int i8 = 0;
                for (int i9 = 0; i9 < i7; i9++) {
                    Object obj = objArr[i9];
                    if (obj != AbstractC2043i.f23571a) {
                        if (i9 != i8) {
                            jArr[i8] = jArr[i9];
                            objArr[i8] = obj;
                            objArr[i9] = null;
                        }
                        i8++;
                    }
                }
                this.f23567k = false;
                this.f23570n = i8;
            }
            return this.f23568l[i6];
        }
        throw new IllegalArgumentException(Up.j(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public final void i(long j6, Object obj) {
        int b2 = AbstractC2098a.b(this.f23568l, this.f23570n, j6);
        if (b2 >= 0) {
            this.f23569m[b2] = obj;
            return;
        }
        int i6 = ~b2;
        int i7 = this.f23570n;
        Object obj2 = AbstractC2043i.f23571a;
        if (i6 < i7) {
            Object[] objArr = this.f23569m;
            if (objArr[i6] == obj2) {
                this.f23568l[i6] = j6;
                objArr[i6] = obj;
                return;
            }
        }
        if (this.f23567k) {
            long[] jArr = this.f23568l;
            if (i7 >= jArr.length) {
                Object[] objArr2 = this.f23569m;
                int i8 = 0;
                for (int i9 = 0; i9 < i7; i9++) {
                    Object obj3 = objArr2[i9];
                    if (obj3 != obj2) {
                        if (i9 != i8) {
                            jArr[i8] = jArr[i9];
                            objArr2[i8] = obj3;
                            objArr2[i9] = null;
                        }
                        i8++;
                    }
                }
                this.f23567k = false;
                this.f23570n = i8;
                i6 = ~AbstractC2098a.b(this.f23568l, i8, j6);
            }
        }
        int i10 = this.f23570n;
        if (i10 >= this.f23568l.length) {
            int i11 = (i10 + 1) * 8;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 8;
            long[] copyOf = Arrays.copyOf(this.f23568l, i14);
            I4.d.d(copyOf, "copyOf(this, newSize)");
            this.f23568l = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23569m, i14);
            I4.d.d(copyOf2, "copyOf(this, newSize)");
            this.f23569m = copyOf2;
        }
        int i15 = this.f23570n - i6;
        if (i15 != 0) {
            long[] jArr2 = this.f23568l;
            int i16 = i6 + 1;
            I4.d.e(jArr2, "<this>");
            System.arraycopy(jArr2, i6, jArr2, i16, i15);
            Object[] objArr3 = this.f23569m;
            AbstractC2210g.Z(i16, i6, this.f23570n, objArr3, objArr3);
        }
        this.f23568l[i6] = j6;
        this.f23569m[i6] = obj;
        this.f23570n++;
    }

    public final int k() {
        if (this.f23567k) {
            int i6 = this.f23570n;
            long[] jArr = this.f23568l;
            Object[] objArr = this.f23569m;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj = objArr[i8];
                if (obj != AbstractC2043i.f23571a) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f23567k = false;
            this.f23570n = i7;
        }
        return this.f23570n;
    }

    public final Object m(int i6) {
        int i7;
        if (i6 >= 0 && i6 < (i7 = this.f23570n)) {
            if (this.f23567k) {
                long[] jArr = this.f23568l;
                Object[] objArr = this.f23569m;
                int i8 = 0;
                for (int i9 = 0; i9 < i7; i9++) {
                    Object obj = objArr[i9];
                    if (obj != AbstractC2043i.f23571a) {
                        if (i9 != i8) {
                            jArr[i8] = jArr[i9];
                            objArr[i8] = obj;
                            objArr[i9] = null;
                        }
                        i8++;
                    }
                }
                this.f23567k = false;
                this.f23570n = i8;
            }
            return this.f23569m[i6];
        }
        throw new IllegalArgumentException(Up.j(i6, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public final String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f23570n * 28);
        sb.append('{');
        int i6 = this.f23570n;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            sb.append(h(i7));
            sb.append('=');
            Object m5 = m(i7);
            if (m5 != sb) {
                sb.append(m5);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        I4.d.d(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }
}
