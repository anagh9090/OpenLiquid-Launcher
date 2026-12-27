package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.e3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0588e3 implements F {
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11947f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public long f11948h;

    /* renamed from: i, reason: collision with root package name */
    public C1154r0 f11949i;

    /* renamed from: j, reason: collision with root package name */
    public H f11950j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11951k;

    /* renamed from: a, reason: collision with root package name */
    public final C1055op f11943a = new C1055op();

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f11945c = new C0660fo(4096);

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f11944b = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final C0501c3 f11946d = new C0501c3(0);

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r0 != r7) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[LOOP:0: B:13:0x002d->B:15:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j6, long j7) {
        C1154r0 c1154r0;
        int i6;
        SparseArray sparseArray;
        C1055op c1055op = this.f11943a;
        if (c1055op.e() != -9223372036854775807L) {
            long d6 = c1055op.d();
            if (d6 != -9223372036854775807L) {
                if (d6 != 0) {
                }
            }
            c1154r0 = this.f11949i;
            if (c1154r0 != null) {
                c1154r0.b(j7);
            }
            i6 = 0;
            while (true) {
                sparseArray = this.f11944b;
                if (i6 >= sparseArray.size()) {
                    C0545d3 c0545d3 = (C0545d3) sparseArray.valueAt(i6);
                    c0545d3.f11751f = false;
                    c0545d3.f11747a.a();
                    i6++;
                } else {
                    return;
                }
            }
        }
        c1055op.f(j7);
        c1154r0 = this.f11949i;
        if (c1154r0 != null) {
        }
        i6 = 0;
        while (true) {
            sparseArray = this.f11944b;
            if (i6 >= sparseArray.size()) {
            }
            C0545d3 c0545d32 = (C0545d3) sparseArray.valueAt(i6);
            c0545d32.f11751f = false;
            c0545d32.f11747a.a();
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023a  */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        long j7;
        long j8;
        long j9;
        C1055op c1055op;
        M2 o22;
        K.w(this.f11950j);
        long j10 = ((B) g).f7256m;
        long j11 = -9223372036854775807L;
        C0501c3 c0501c3 = this.f11946d;
        if (j10 != -1 && !c0501c3.f11599c) {
            boolean z5 = c0501c3.e;
            C0660fo c0660fo = c0501c3.f11598b;
            if (!z5) {
                B b2 = (B) g;
                long j12 = b2.f7256m;
                int min = (int) Math.min(20000L, j12);
                long j13 = j12 - min;
                if (b2.f7257n != j13) {
                    j6.f8804k = j13;
                    return 1;
                }
                c0660fo.f(min);
                b2.f7259p = 0;
                ((B) g).D(c0660fo.f12171a, 0, min, false);
                int i6 = c0660fo.f12172b;
                int i7 = c0660fo.f12173c - 4;
                while (true) {
                    if (i7 < i6) {
                        break;
                    }
                    if (C0501c3.c(i7, c0660fo.f12171a) == 442) {
                        c0660fo.i(i7 + 4);
                        long a6 = C0501c3.a(c0660fo);
                        if (a6 != -9223372036854775807L) {
                            j11 = a6;
                            break;
                        }
                    }
                    i7--;
                }
                c0501c3.g = j11;
                c0501c3.e = true;
                return 0;
            }
            if (c0501c3.g == -9223372036854775807L) {
                byte[] bArr = AbstractC1230sp.f14162f;
                int length = bArr.length;
                c0660fo.g(0, bArr);
                c0501c3.f11599c = true;
                ((B) g).f7259p = 0;
                return 0;
            }
            if (!c0501c3.f11600d) {
                B b6 = (B) g;
                int min2 = (int) Math.min(20000L, b6.f7256m);
                if (b6.f7257n != 0) {
                    j6.f8804k = 0L;
                    return 1;
                }
                c0660fo.f(min2);
                b6.f7259p = 0;
                ((B) g).D(c0660fo.f12171a, 0, min2, false);
                int i8 = c0660fo.f12172b;
                int i9 = c0660fo.f12173c;
                while (true) {
                    if (i8 >= i9 - 3) {
                        break;
                    }
                    if (C0501c3.c(i8, c0660fo.f12171a) == 442) {
                        c0660fo.i(i8 + 4);
                        long a7 = C0501c3.a(c0660fo);
                        if (a7 != -9223372036854775807L) {
                            j11 = a7;
                            break;
                        }
                    }
                    i8++;
                }
                c0501c3.f11601f = j11;
                c0501c3.f11600d = true;
                return 0;
            }
            long j14 = c0501c3.f11601f;
            if (j14 == -9223372036854775807L) {
                byte[] bArr2 = AbstractC1230sp.f14162f;
                int length2 = bArr2.length;
                c0660fo.g(0, bArr2);
                c0501c3.f11599c = true;
                ((B) g).f7259p = 0;
                return 0;
            }
            C1055op c1055op2 = c0501c3.f11597a;
            c0501c3.f11602h = c1055op2.c(c0501c3.g) - c1055op2.b(j14);
            byte[] bArr3 = AbstractC1230sp.f14162f;
            int length3 = bArr3.length;
            c0660fo.g(0, bArr3);
            c0501c3.f11599c = true;
            ((B) g).f7259p = 0;
            return 0;
        }
        if (!this.f11951k) {
            this.f11951k = true;
            long j15 = c0501c3.f11602h;
            if (j15 != -9223372036854775807L) {
                C1154r0 c1154r0 = new C1154r0(new C1110q(10), new C0339Ob(c0501c3.f11597a), j15, 1 + j15, 0L, j10, 188L, 1000);
                this.f11949i = c1154r0;
                this.f11950j.t(c1154r0.f13915a);
            } else {
                this.f11950j.t(new M(j15, 0L));
            }
        }
        C1154r0 c1154r02 = this.f11949i;
        if (c1154r02 != null && c1154r02.f13917c != null) {
            return c1154r02.a((B) g, j6);
        }
        B b7 = (B) g;
        b7.f7259p = 0;
        if (j10 != -1) {
            j7 = j10 - b7.a();
        } else {
            j7 = -1;
        }
        if (j7 == -1 || j7 >= 4) {
            C0660fo c0660fo2 = this.f11945c;
            if (b7.D(c0660fo2.f12171a, 0, 4, true)) {
                c0660fo2.i(0);
                int p5 = c0660fo2.p();
                if (p5 == 441) {
                    return -1;
                }
                if (p5 == 442) {
                    B b8 = (B) g;
                    b8.D(c0660fo2.f12171a, 0, 10, false);
                    c0660fo2.i(9);
                    b8.h((c0660fo2.u() & 7) + 14);
                    return 0;
                }
                if (p5 == 443) {
                    B b9 = (B) g;
                    b9.D(c0660fo2.f12171a, 0, 2, false);
                    c0660fo2.i(0);
                    b9.h(c0660fo2.y() + 6);
                    return 0;
                }
                if ((p5 >> 8) != 1) {
                    ((B) g).h(1);
                    return 0;
                }
                int i10 = p5 & 255;
                SparseArray sparseArray = this.f11944b;
                C0545d3 c0545d3 = (C0545d3) sparseArray.get(i10);
                if (!this.e) {
                    if (c0545d3 == null) {
                        M2 m22 = null;
                        if (i10 == 189) {
                            o22 = new H2(null, 0, 0);
                            this.f11947f = true;
                            this.f11948h = b7.f7257n;
                        } else if ((p5 & 224) == 192) {
                            o22 = new X2(null, 0);
                            this.f11947f = true;
                            this.f11948h = b7.f7257n;
                        } else {
                            if ((p5 & 240) == 224) {
                                o22 = new O2(null);
                                this.g = true;
                                this.f11948h = b7.f7257n;
                            }
                            if (m22 != null) {
                                m22.e(this.f11950j, new C0850k3(Integer.MIN_VALUE, i10, 256));
                                c0545d3 = new C0545d3(m22, this.f11943a);
                                sparseArray.put(i10, c0545d3);
                            }
                        }
                        m22 = o22;
                        if (m22 != null) {
                        }
                    }
                    long j16 = 1048576;
                    if (this.f11947f && this.g) {
                        j16 = this.f11948h + 8192;
                    }
                    if (b7.f7257n > j16) {
                        this.e = true;
                        this.f11950j.q();
                    }
                }
                B b10 = (B) g;
                b10.D(c0660fo2.f12171a, 0, 2, false);
                c0660fo2.i(0);
                int y5 = c0660fo2.y() + 6;
                if (c0545d3 == null) {
                    b10.h(y5);
                    return 0;
                }
                c0660fo2.f(y5);
                b10.C(c0660fo2.f12171a, 0, y5, false);
                c0660fo2.i(6);
                C0542d0 c0542d0 = c0545d3.f11749c;
                c0660fo2.e(c0542d0.f11680b, 0, 3);
                c0542d0.r(0);
                c0542d0.t(8);
                c0545d3.f11750d = c0542d0.v();
                c0545d3.e = c0542d0.v();
                c0542d0.t(6);
                c0660fo2.e(c0542d0.f11680b, 0, c0542d0.f(8));
                c0542d0.r(0);
                if (c0545d3.f11750d) {
                    c0542d0.t(4);
                    long f6 = c0542d0.f(3);
                    c0542d0.t(1);
                    int f7 = c0542d0.f(15) << 15;
                    c0542d0.t(1);
                    long f8 = c0542d0.f(15);
                    c0542d0.t(1);
                    boolean z6 = c0545d3.f11751f;
                    C1055op c1055op3 = c0545d3.f11748b;
                    if (!z6 && c0545d3.e) {
                        c0542d0.t(4);
                        j9 = f6;
                        c0542d0.t(1);
                        int f9 = c0542d0.f(15) << 15;
                        c0542d0.t(1);
                        c1055op = c1055op3;
                        long f10 = c0542d0.f(15);
                        c0542d0.t(1);
                        c1055op.b(f9 | (c0542d0.f(3) << 30) | f10);
                        c0545d3.f11751f = true;
                    } else {
                        j9 = f6;
                        c1055op = c1055op3;
                    }
                    j8 = c1055op.b((j9 << 30) | f7 | f8);
                } else {
                    j8 = 0;
                }
                M2 m23 = c0545d3.f11747a;
                m23.f(4, j8);
                m23.c(c0660fo2);
                m23.d(false);
                c0660fo2.h(c0660fo2.f12171a.length);
                return 0;
            }
            return -1;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.f11950j = h6;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        byte[] bArr = new byte[14];
        B b2 = (B) g;
        b2.D(bArr, 0, 14, false);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) == 442 && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            b2.g(bArr[13] & 7, false);
            b2.D(bArr, 0, 3, false);
            if ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255)) == 1) {
                return true;
            }
        }
        return false;
    }
}
