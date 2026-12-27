package Z4;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final d5.f f4407a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4409c;

    /* renamed from: b, reason: collision with root package name */
    public int f4408b = Integer.MAX_VALUE;
    public b[] e = new b[8];

    /* renamed from: f, reason: collision with root package name */
    public int f4411f = 7;
    public int g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f4412h = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f4410d = 4096;

    public d(d5.f fVar) {
        this.f4407a = fVar;
    }

    public final void a(int i6) {
        int i7;
        if (i6 > 0) {
            int length = this.e.length - 1;
            int i8 = 0;
            while (true) {
                i7 = this.f4411f;
                if (length < i7 || i6 <= 0) {
                    break;
                }
                int i9 = this.e[length].f4400c;
                i6 -= i9;
                this.f4412h -= i9;
                this.g--;
                i8++;
                length--;
            }
            b[] bVarArr = this.e;
            int i10 = i7 + 1;
            System.arraycopy(bVarArr, i10, bVarArr, i10 + i8, this.g);
            b[] bVarArr2 = this.e;
            int i11 = this.f4411f + 1;
            Arrays.fill(bVarArr2, i11, i11 + i8, (Object) null);
            this.f4411f += i8;
        }
    }

    public final void b(b bVar) {
        int i6 = this.f4410d;
        int i7 = bVar.f4400c;
        if (i7 > i6) {
            Arrays.fill(this.e, (Object) null);
            this.f4411f = this.e.length - 1;
            this.g = 0;
            this.f4412h = 0;
            return;
        }
        a((this.f4412h + i7) - i6);
        int i8 = this.g + 1;
        b[] bVarArr = this.e;
        if (i8 > bVarArr.length) {
            b[] bVarArr2 = new b[bVarArr.length * 2];
            System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
            this.f4411f = this.e.length - 1;
            this.e = bVarArr2;
        }
        int i9 = this.f4411f;
        this.f4411f = i9 - 1;
        this.e[i9] = bVar;
        this.g++;
        this.f4412h += i7;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [d5.f, java.lang.Object] */
    public final void c(d5.i iVar) {
        y.f4514d.getClass();
        long j6 = 0;
        long j7 = 0;
        for (int i6 = 0; i6 < iVar.i(); i6++) {
            j7 += y.f4513c[iVar.d(i6) & 255];
        }
        int i7 = (int) ((j7 + 7) >> 3);
        int i8 = iVar.i();
        d5.f fVar = this.f4407a;
        if (i7 < i8) {
            ?? obj = new Object();
            y.f4514d.getClass();
            int i9 = 0;
            for (int i10 = 0; i10 < iVar.i(); i10++) {
                int d6 = iVar.d(i10) & 255;
                int i11 = y.f4512b[d6];
                byte b2 = y.f4513c[d6];
                j6 = (j6 << b2) | i11;
                i9 += b2;
                while (i9 >= 8) {
                    i9 -= 8;
                    obj.O((int) (j6 >> i9));
                }
            }
            if (i9 > 0) {
                obj.O((int) ((j6 << (8 - i9)) | (255 >>> i9)));
            }
            try {
                byte[] D5 = obj.D(obj.f21220l);
                d5.i iVar2 = new d5.i(D5);
                e(D5.length, 127, 128);
                iVar2.m(fVar);
                return;
            } catch (EOFException e) {
                throw new AssertionError(e);
            }
        }
        e(iVar.i(), 127, 0);
        iVar.m(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList) {
        int i6;
        int i7;
        if (this.f4409c) {
            int i8 = this.f4408b;
            if (i8 < this.f4410d) {
                e(i8, 31, 32);
            }
            this.f4409c = false;
            this.f4408b = Integer.MAX_VALUE;
            e(this.f4410d, 31, 32);
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            b bVar = (b) arrayList.get(i9);
            d5.i k5 = bVar.f4398a.k();
            Integer num = (Integer) e.f4414b.get(k5);
            d5.i iVar = bVar.f4399b;
            if (num != null) {
                int intValue = num.intValue();
                i7 = intValue + 1;
                if (i7 > 1 && i7 < 8) {
                    b[] bVarArr = e.f4413a;
                    if (Objects.equals(bVarArr[intValue].f4399b, iVar)) {
                        i6 = i7;
                    } else if (Objects.equals(bVarArr[i7].f4399b, iVar)) {
                        i7 = intValue + 2;
                        i6 = i7;
                    }
                    if (i7 == -1) {
                        int i10 = this.f4411f + 1;
                        int length = this.e.length;
                        while (true) {
                            if (i10 >= length) {
                                break;
                            }
                            if (Objects.equals(this.e[i10].f4398a, k5)) {
                                if (Objects.equals(this.e[i10].f4399b, iVar)) {
                                    i7 = (i10 - this.f4411f) + e.f4413a.length;
                                    break;
                                } else if (i6 == -1) {
                                    i6 = (i10 - this.f4411f) + e.f4413a.length;
                                }
                            }
                            i10++;
                        }
                    }
                    if (i7 == -1) {
                        e(i7, 127, 128);
                    } else if (i6 == -1) {
                        this.f4407a.O(64);
                        c(k5);
                        c(iVar);
                        b(bVar);
                    } else {
                        d5.i iVar2 = b.f4394d;
                        k5.getClass();
                        if (k5.h(iVar2, iVar2.i()) && !b.f4397i.equals(k5)) {
                            e(i6, 15, 0);
                            c(iVar);
                        } else {
                            e(i6, 63, 64);
                            c(iVar);
                            b(bVar);
                        }
                    }
                }
                i6 = i7;
            } else {
                i6 = -1;
            }
            i7 = -1;
            if (i7 == -1) {
            }
            if (i7 == -1) {
            }
        }
    }

    public final void e(int i6, int i7, int i8) {
        d5.f fVar = this.f4407a;
        if (i6 < i7) {
            fVar.O(i6 | i8);
            return;
        }
        fVar.O(i8 | i7);
        int i9 = i6 - i7;
        while (i9 >= 128) {
            fVar.O(128 | (i9 & 127));
            i9 >>>= 7;
        }
        fVar.O(i9);
    }
}
