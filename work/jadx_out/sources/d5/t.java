package d5;

import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class t extends i {

    /* renamed from: p, reason: collision with root package name */
    public final transient byte[][] f21254p;

    /* renamed from: q, reason: collision with root package name */
    public final transient int[] f21255q;

    public t(f fVar, int i6) {
        super(null);
        y.a(fVar.f21220l, 0L, i6);
        r rVar = fVar.f21219k;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            int i10 = rVar.f21248c;
            int i11 = rVar.f21247b;
            if (i10 != i11) {
                i8 += i10 - i11;
                i9++;
                rVar = rVar.f21250f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f21254p = new byte[i9];
        this.f21255q = new int[i9 * 2];
        r rVar2 = fVar.f21219k;
        int i12 = 0;
        while (i7 < i6) {
            byte[][] bArr = this.f21254p;
            bArr[i12] = rVar2.f21246a;
            int i13 = rVar2.f21248c;
            int i14 = rVar2.f21247b;
            int i15 = (i13 - i14) + i7;
            if (i15 > i6) {
                i7 = i6;
            } else {
                i7 = i15;
            }
            int[] iArr = this.f21255q;
            iArr[i12] = i7;
            iArr[bArr.length + i12] = i14;
            rVar2.f21249d = true;
            i12++;
            rVar2 = rVar2.f21250f;
        }
    }

    @Override // d5.i
    public final byte d(int i6) {
        int i7;
        byte[][] bArr = this.f21254p;
        int length = bArr.length - 1;
        int[] iArr = this.f21255q;
        y.a(iArr[length], i6, 1L);
        int n2 = n(i6);
        if (n2 == 0) {
            i7 = 0;
        } else {
            i7 = iArr[n2 - 1];
        }
        return bArr[n2][(i6 - i7) + iArr[bArr.length + n2]];
    }

    @Override // d5.i
    public final String e() {
        return o().e();
    }

    @Override // d5.i
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof i) {
                i iVar = (i) obj;
                if (iVar.i() == i() && h(iVar, i())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // d5.i
    public final boolean g(int i6, int i7, int i8, byte[] bArr) {
        int i9;
        if (i6 >= 0 && i6 <= i() - i8 && i7 >= 0 && i7 <= bArr.length - i8) {
            int n2 = n(i6);
            while (i8 > 0) {
                int[] iArr = this.f21255q;
                if (n2 == 0) {
                    i9 = 0;
                } else {
                    i9 = iArr[n2 - 1];
                }
                int min = Math.min(i8, ((iArr[n2] - i9) + i9) - i6);
                byte[][] bArr2 = this.f21254p;
                int i10 = (i6 - i9) + iArr[bArr2.length + n2];
                byte[] bArr3 = bArr2[n2];
                Charset charset = y.f21260a;
                for (int i11 = 0; i11 < min; i11++) {
                    if (bArr3[i11 + i10] == bArr[i11 + i7]) {
                    }
                }
                i6 += min;
                i7 += min;
                i8 -= min;
                n2++;
            }
            return true;
        }
        return false;
    }

    @Override // d5.i
    public final boolean h(i iVar, int i6) {
        int i7;
        if (i() - i6 >= 0) {
            int n2 = n(0);
            int i8 = 0;
            int i9 = 0;
            while (i6 > 0) {
                int[] iArr = this.f21255q;
                if (n2 == 0) {
                    i7 = 0;
                } else {
                    i7 = iArr[n2 - 1];
                }
                int min = Math.min(i6, ((iArr[n2] - i7) + i7) - i8);
                byte[][] bArr = this.f21254p;
                if (iVar.g(i9, (i8 - i7) + iArr[bArr.length + n2], min, bArr[n2])) {
                    i8 += min;
                    i9 += min;
                    i6 -= min;
                    n2++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // d5.i
    public final int hashCode() {
        int i6 = this.f21224l;
        if (i6 != 0) {
            return i6;
        }
        byte[][] bArr = this.f21254p;
        int length = bArr.length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1;
        while (i7 < length) {
            byte[] bArr2 = bArr[i7];
            int[] iArr = this.f21255q;
            int i10 = iArr[length + i7];
            int i11 = iArr[i7];
            int i12 = (i11 - i8) + i10;
            while (i10 < i12) {
                i9 = (i9 * 31) + bArr2[i10];
                i10++;
            }
            i7++;
            i8 = i11;
        }
        this.f21224l = i9;
        return i9;
    }

    @Override // d5.i
    public final int i() {
        return this.f21255q[this.f21254p.length - 1];
    }

    @Override // d5.i
    public final i j() {
        return o().j();
    }

    @Override // d5.i
    public final i k() {
        return o().k();
    }

    @Override // d5.i
    public final String l() {
        return o().l();
    }

    @Override // d5.i
    public final void m(f fVar) {
        byte[][] bArr = this.f21254p;
        int length = bArr.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int[] iArr = this.f21255q;
            int i8 = iArr[length + i6];
            int i9 = iArr[i6];
            r rVar = new r(bArr[i6], i8, (i8 + i9) - i7);
            r rVar2 = fVar.f21219k;
            if (rVar2 == null) {
                rVar.g = rVar;
                rVar.f21250f = rVar;
                fVar.f21219k = rVar;
            } else {
                rVar2.g.b(rVar);
            }
            i6++;
            i7 = i9;
        }
        fVar.f21220l += i7;
    }

    public final int n(int i6) {
        int binarySearch = Arrays.binarySearch(this.f21255q, 0, this.f21254p.length, i6 + 1);
        if (binarySearch >= 0) {
            return binarySearch;
        }
        return ~binarySearch;
    }

    public final i o() {
        byte[][] bArr = this.f21254p;
        int length = bArr.length - 1;
        int[] iArr = this.f21255q;
        byte[] bArr2 = new byte[iArr[length]];
        int length2 = bArr.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length2) {
            int i8 = iArr[length2 + i6];
            int i9 = iArr[i6];
            System.arraycopy(bArr[i6], i8, bArr2, i7, i9 - i7);
            i6++;
            i7 = i9;
        }
        return new i(bArr2);
    }

    @Override // d5.i
    public final String toString() {
        return o().toString();
    }
}
