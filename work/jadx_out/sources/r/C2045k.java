package r;

import java.util.Arrays;
import s.AbstractC2098a;
import w4.AbstractC2210g;

/* renamed from: r.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2045k implements Cloneable {

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ int[] f23576k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object[] f23577l;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ int f23578m;

    public C2045k() {
        int i6;
        int i7 = 4;
        while (true) {
            i6 = 40;
            if (i7 >= 32) {
                break;
            }
            int i8 = (1 << i7) - 12;
            if (40 <= i8) {
                i6 = i8;
                break;
            }
            i7++;
        }
        int i9 = i6 / 4;
        this.f23576k = new int[i9];
        this.f23577l = new Object[i9];
    }

    public final void a(int i6, Object obj) {
        int i7 = this.f23578m;
        if (i7 != 0 && i6 <= this.f23576k[i7 - 1]) {
            e(i6, obj);
            return;
        }
        if (i7 >= this.f23576k.length) {
            int i8 = (i7 + 1) * 4;
            int i9 = 4;
            while (true) {
                if (i9 >= 32) {
                    break;
                }
                int i10 = (1 << i9) - 12;
                if (i8 <= i10) {
                    i8 = i10;
                    break;
                }
                i9++;
            }
            int i11 = i8 / 4;
            int[] copyOf = Arrays.copyOf(this.f23576k, i11);
            I4.d.d(copyOf, "copyOf(this, newSize)");
            this.f23576k = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23577l, i11);
            I4.d.d(copyOf2, "copyOf(this, newSize)");
            this.f23577l = copyOf2;
        }
        this.f23576k[i7] = i6;
        this.f23577l[i7] = obj;
        this.f23578m = i7 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C2045k clone() {
        Object clone = super.clone();
        I4.d.c(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C2045k c2045k = (C2045k) clone;
        c2045k.f23576k = (int[]) this.f23576k.clone();
        c2045k.f23577l = (Object[]) this.f23577l.clone();
        return c2045k;
    }

    public final Object d(int i6) {
        Object obj;
        int a6 = AbstractC2098a.a(this.f23578m, i6, this.f23576k);
        if (a6 >= 0 && (obj = this.f23577l[a6]) != AbstractC2043i.f23572b) {
            return obj;
        }
        return null;
    }

    public final void e(int i6, Object obj) {
        int a6 = AbstractC2098a.a(this.f23578m, i6, this.f23576k);
        if (a6 >= 0) {
            this.f23577l[a6] = obj;
            return;
        }
        int i7 = ~a6;
        int i8 = this.f23578m;
        if (i7 < i8) {
            Object[] objArr = this.f23577l;
            if (objArr[i7] == AbstractC2043i.f23572b) {
                this.f23576k[i7] = i6;
                objArr[i7] = obj;
                return;
            }
        }
        if (i8 >= this.f23576k.length) {
            int i9 = (i8 + 1) * 4;
            int i10 = 4;
            while (true) {
                if (i10 >= 32) {
                    break;
                }
                int i11 = (1 << i10) - 12;
                if (i9 <= i11) {
                    i9 = i11;
                    break;
                }
                i10++;
            }
            int i12 = i9 / 4;
            int[] copyOf = Arrays.copyOf(this.f23576k, i12);
            I4.d.d(copyOf, "copyOf(this, newSize)");
            this.f23576k = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23577l, i12);
            I4.d.d(copyOf2, "copyOf(this, newSize)");
            this.f23577l = copyOf2;
        }
        int i13 = this.f23578m;
        if (i13 - i7 != 0) {
            int[] iArr = this.f23576k;
            int i14 = i7 + 1;
            AbstractC2210g.Y(i14, i7, i13, iArr, iArr);
            Object[] objArr2 = this.f23577l;
            AbstractC2210g.Z(i14, i7, this.f23578m, objArr2, objArr2);
        }
        this.f23576k[i7] = i6;
        this.f23577l[i7] = obj;
        this.f23578m++;
    }

    public final String toString() {
        int i6 = this.f23578m;
        if (i6 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i6 * 28);
        sb.append('{');
        int i7 = this.f23578m;
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(this.f23576k[i8]);
            sb.append('=');
            Object obj = this.f23577l[i8];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        I4.d.d(sb2, "buffer.toString()");
        return sb2;
    }
}
