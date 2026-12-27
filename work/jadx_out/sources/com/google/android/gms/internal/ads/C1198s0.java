package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1198s0 implements F {

    /* renamed from: d, reason: collision with root package name */
    public H f14050d;
    public InterfaceC0455b0 e;
    public C1471y9 g;

    /* renamed from: h, reason: collision with root package name */
    public N f14052h;

    /* renamed from: i, reason: collision with root package name */
    public int f14053i;

    /* renamed from: j, reason: collision with root package name */
    public int f14054j;

    /* renamed from: k, reason: collision with root package name */
    public C1154r0 f14055k;

    /* renamed from: l, reason: collision with root package name */
    public int f14056l;

    /* renamed from: m, reason: collision with root package name */
    public long f14057m;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f14047a = new byte[42];

    /* renamed from: b, reason: collision with root package name */
    public final C0660fo f14048b = new C0660fo(0, new byte[32768]);

    /* renamed from: c, reason: collision with root package name */
    public final J f14049c = new Object();

    /* renamed from: f, reason: collision with root package name */
    public int f14051f = 0;

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        long j8 = 0;
        if (j6 == 0) {
            this.f14051f = 0;
        } else {
            C1154r0 c1154r0 = this.f14055k;
            if (c1154r0 != null) {
                c1154r0.b(j7);
            }
        }
        if (j7 != 0) {
            j8 = -1;
        }
        this.f14057m = j8;
        this.f14056l = 0;
        this.f14048b.f(0);
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7 A[LOOP:0: B:27:0x006b->B:34:0x00a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac A[EDGE_INSN: B:35:0x00ac->B:36:0x00ac BREAK  A[LOOP:0: B:27:0x006b->B:34:0x00a7], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, boolean] */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        N n2;
        int i6;
        V m5;
        int i7;
        O4 o42;
        long j7;
        boolean z5;
        long j8;
        boolean z6;
        boolean z7;
        boolean z8;
        int min;
        ?? r22 = 0;
        int i8 = this.f14051f;
        C1471y9 c1471y9 = null;
        if (i8 != 0) {
            byte[] bArr = this.f14047a;
            if (i8 != 1) {
                if (i8 != 2) {
                    int i9 = 7;
                    if (i8 != 3) {
                        long j9 = 0;
                        if (i8 != 4) {
                            this.e.getClass();
                            this.f14052h.getClass();
                            C1154r0 c1154r0 = this.f14055k;
                            if (c1154r0 != null && c1154r0.f13917c != null) {
                                return c1154r0.a((B) g, j6);
                            }
                            if (this.f14057m == -1) {
                                ((B) g).f7259p = 0;
                                B b2 = (B) g;
                                b2.g(1, false);
                                byte[] bArr2 = new byte[1];
                                b2.D(bArr2, 0, 1, false);
                                int i10 = bArr2[0] & 1;
                                if (1 != i10) {
                                    z7 = false;
                                } else {
                                    z7 = true;
                                }
                                b2.g(2, false);
                                if (1 != i10) {
                                    i9 = 6;
                                }
                                C0660fo c0660fo = new C0660fo(i9);
                                byte[] bArr3 = c0660fo.f12171a;
                                B b6 = (B) g;
                                int i11 = 0;
                                while (i11 < i9) {
                                    int i12 = i9 - i11;
                                    b6.l(i12);
                                    int i13 = b6.f7260q;
                                    int i14 = b6.f7259p;
                                    int i15 = i13 - i14;
                                    if (i15 == 0) {
                                        min = b6.k(b6.f7258o, i14, i12, 0, true);
                                        if (min == -1) {
                                            min = -1;
                                            if (min != -1) {
                                                break;
                                            }
                                            i11 += min;
                                        } else {
                                            b6.f7260q += min;
                                        }
                                    } else {
                                        min = Math.min(i12, i15);
                                    }
                                    System.arraycopy(b6.f7258o, b6.f7259p, bArr3, i11, min);
                                    b6.f7259p += min;
                                    if (min != -1) {
                                    }
                                }
                                c0660fo.h(i11);
                                b6.f7259p = 0;
                                try {
                                    long E5 = c0660fo.E();
                                    if (!z7) {
                                        E5 *= r1.f9398b;
                                    }
                                    j9 = E5;
                                    z8 = true;
                                } catch (NumberFormatException unused) {
                                    z8 = false;
                                }
                                if (z8) {
                                    this.f14057m = j9;
                                } else {
                                    throw C1303ua.a(null, null);
                                }
                            } else {
                                C0660fo c0660fo2 = this.f14048b;
                                int i16 = c0660fo2.f12173c;
                                if (i16 < 32768) {
                                    int e = ((B) g).e(c0660fo2.f12171a, i16, 32768 - i16);
                                    if (e == -1) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (!z5) {
                                        c0660fo2.h(i16 + e);
                                    } else if (c0660fo2.n() == 0) {
                                        long j10 = this.f14057m * 1000000;
                                        N n5 = this.f14052h;
                                        int i17 = AbstractC1230sp.f14158a;
                                        this.e.e(j10 / n5.e, 1, this.f14056l, 0, null);
                                        return -1;
                                    }
                                } else {
                                    z5 = false;
                                }
                                int i18 = c0660fo2.f12172b;
                                int i19 = this.f14056l;
                                int i20 = this.f14053i;
                                if (i19 < i20) {
                                    c0660fo2.j(Math.min(i20 - i19, c0660fo2.n()));
                                }
                                this.f14052h.getClass();
                                int i21 = c0660fo2.f12172b;
                                while (true) {
                                    int i22 = c0660fo2.f12173c - 16;
                                    J j11 = this.f14049c;
                                    if (i21 <= i22) {
                                        c0660fo2.i(i21);
                                        if (K.F(c0660fo2, this.f14052h, this.f14054j, j11)) {
                                            c0660fo2.i(i21);
                                            j8 = j11.f8804k;
                                            break;
                                        }
                                        i21++;
                                    } else {
                                        if (z5) {
                                            while (true) {
                                                int i23 = c0660fo2.f12173c;
                                                if (i21 <= i23 - this.f14053i) {
                                                    c0660fo2.i(i21);
                                                    try {
                                                        z6 = K.F(c0660fo2, this.f14052h, this.f14054j, j11);
                                                    } catch (IndexOutOfBoundsException unused2) {
                                                        z6 = false;
                                                    }
                                                    if (c0660fo2.f12172b <= c0660fo2.f12173c && z6) {
                                                        c0660fo2.i(i21);
                                                        j8 = j11.f8804k;
                                                        break;
                                                    }
                                                    i21++;
                                                } else {
                                                    c0660fo2.i(i23);
                                                    break;
                                                }
                                            }
                                        } else {
                                            c0660fo2.i(i21);
                                        }
                                        j8 = -1;
                                    }
                                }
                                int i24 = c0660fo2.f12172b - i18;
                                c0660fo2.i(i18);
                                this.e.f(i24, c0660fo2);
                                int i25 = this.f14056l + i24;
                                this.f14056l = i25;
                                if (j8 != -1) {
                                    long j12 = this.f14057m * 1000000;
                                    N n6 = this.f14052h;
                                    int i26 = AbstractC1230sp.f14158a;
                                    this.e.e(j12 / n6.e, 1, i25, 0, null);
                                    this.f14056l = 0;
                                    this.f14057m = j8;
                                }
                                if (c0660fo2.n() < 16) {
                                    int n7 = c0660fo2.n();
                                    byte[] bArr4 = c0660fo2.f12171a;
                                    System.arraycopy(bArr4, c0660fo2.f12172b, bArr4, 0, n7);
                                    c0660fo2.i(0);
                                    c0660fo2.h(n7);
                                    return 0;
                                }
                            }
                            return 0;
                        }
                        ((B) g).f7259p = 0;
                        C0660fo c0660fo3 = new C0660fo(2);
                        ((B) g).D(c0660fo3.f12171a, 0, 2, false);
                        int y5 = c0660fo3.y();
                        if ((y5 >> 2) == 16382) {
                            B b7 = (B) g;
                            b7.f7259p = 0;
                            this.f14054j = y5;
                            H h6 = this.f14050d;
                            int i27 = AbstractC1230sp.f14158a;
                            long j13 = b7.f7257n;
                            N n8 = this.f14052h;
                            n8.getClass();
                            if (n8.f9405k != null) {
                                m5 = new M(n8, j13, 0);
                                i6 = 0;
                            } else {
                                long j14 = b7.f7256m;
                                if (j14 != -1 && n8.f9404j > 0) {
                                    int i28 = this.f14054j;
                                    O4 o43 = new O4(3, n8);
                                    O3 o32 = new O3(n8, i28);
                                    long a6 = n8.a();
                                    int i29 = n8.f9399c;
                                    int i30 = n8.f9400d;
                                    if (i30 > 0) {
                                        i7 = i29;
                                        i6 = 0;
                                        j7 = ((i30 + i29) / 2) + 1;
                                        o42 = o43;
                                    } else {
                                        i7 = i29;
                                        i6 = 0;
                                        int i31 = n8.f9398b;
                                        long j15 = 4096;
                                        int i32 = n8.f9397a;
                                        if (i32 == i31 && i32 > 0) {
                                            j15 = i32;
                                        }
                                        o42 = o43;
                                        j7 = 64 + (((j15 * n8.g) * n8.f9402h) / 8);
                                    }
                                    long j16 = j7;
                                    C1154r0 c1154r02 = new C1154r0(o42, o32, a6, n8.f9404j, j13, j14, j16, Math.max(6, i7));
                                    this.f14055k = c1154r02;
                                    m5 = c1154r02.f13915a;
                                } else {
                                    i6 = 0;
                                    m5 = new M(n8.a(), 0L);
                                }
                            }
                            h6.t(m5);
                            this.f14051f = 5;
                            return i6;
                        }
                        ((B) g).f7259p = 0;
                        throw C1303ua.a(null, "First frame does not start with sync code.");
                    }
                    N n9 = this.f14052h;
                    while (true) {
                        ((B) g).f7259p = r22;
                        byte[] bArr5 = new byte[4];
                        C0542d0 c0542d0 = new C0542d0(4, bArr5);
                        B b8 = (B) g;
                        b8.D(bArr5, r22, 4, r22);
                        boolean v5 = c0542d0.v();
                        int f6 = c0542d0.f(7);
                        int f7 = c0542d0.f(24) + 4;
                        if (f6 == 0) {
                            byte[] bArr6 = new byte[38];
                            b8.C(bArr6, r22, 38, r22);
                            n9 = new N(4, bArr6);
                        } else if (n9 != null) {
                            if (f6 == 3) {
                                C0660fo c0660fo4 = new C0660fo(f7);
                                b8.C(c0660fo4.f12171a, r22, f7, r22);
                                n2 = new N(n9.f9397a, n9.f9398b, n9.f9399c, n9.f9400d, n9.e, n9.g, n9.f9402h, n9.f9404j, L.C(c0660fo4), n9.f9406l);
                            } else {
                                C1471y9 c1471y92 = n9.f9406l;
                                if (f6 == 4) {
                                    C0660fo c0660fo5 = new C0660fo(f7);
                                    b8.C(c0660fo5.f12171a, 0, f7, false);
                                    c0660fo5.j(4);
                                    C1471y9 B5 = L.B(Arrays.asList((String[]) L.N(c0660fo5, false, false).f13024l));
                                    if (c1471y92 != null) {
                                        B5 = c1471y92.c(B5);
                                    }
                                    n2 = new N(n9.f9397a, n9.f9398b, n9.f9399c, n9.f9400d, n9.e, n9.g, n9.f9402h, n9.f9404j, n9.f9405k, B5);
                                } else if (f6 == 6) {
                                    C0660fo c0660fo6 = new C0660fo(f7);
                                    b8.C(c0660fo6.f12171a, 0, f7, false);
                                    c0660fo6.j(4);
                                    C1471y9 c1471y93 = new C1471y9(AbstractC1191ru.o(E0.b(c0660fo6)));
                                    if (c1471y92 != null) {
                                        c1471y93 = c1471y92.c(c1471y93);
                                    }
                                    n2 = new N(n9.f9397a, n9.f9398b, n9.f9399c, n9.f9400d, n9.e, n9.g, n9.f9402h, n9.f9404j, n9.f9405k, c1471y93);
                                } else {
                                    b8.h(f7);
                                }
                            }
                            n9 = n2;
                        } else {
                            throw new IllegalArgumentException();
                        }
                        int i33 = AbstractC1230sp.f14158a;
                        this.f14052h = n9;
                        if (v5) {
                            this.f14053i = Math.max(n9.f9399c, 6);
                            this.e.c(this.f14052h.b(bArr, this.g));
                            this.f14051f = 4;
                            return 0;
                        }
                        r22 = 0;
                    }
                } else {
                    C0660fo c0660fo7 = new C0660fo(4);
                    ((B) g).C(c0660fo7.f12171a, 0, 4, false);
                    if (c0660fo7.C() == 1716281667) {
                        this.f14051f = 3;
                        return 0;
                    }
                    throw C1303ua.a(null, "Failed to read FLAC stream marker.");
                }
            } else {
                ((B) g).D(bArr, 0, 42, false);
                ((B) g).f7259p = 0;
                this.f14051f = 2;
                return 0;
            }
        } else {
            ((B) g).f7259p = 0;
            B b9 = (B) g;
            long a7 = b9.a();
            C1471y9 a8 = new O4(2).a(b9, null);
            if (a8 != null && a8.f15512k.length != 0) {
                c1471y9 = a8;
            }
            ((B) g).h((int) (b9.a() - a7));
            this.g = c1471y9;
            this.f14051f = 1;
            return 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.f14050d = h6;
        this.e = h6.r(0, 1);
        h6.q();
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        C1110q c1110q = AbstractC0821jb.f12658k;
        C1471y9 a6 = new O4(2).a((B) g, c1110q);
        if (a6 != null) {
            int length = a6.f15512k.length;
        }
        C0660fo c0660fo = new C0660fo(4);
        ((B) g).D(c0660fo.f12171a, 0, 4, false);
        if (c0660fo.C() != 1716281667) {
            return false;
        }
        return true;
    }
}
