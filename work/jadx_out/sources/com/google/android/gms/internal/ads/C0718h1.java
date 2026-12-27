package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.math.RoundingMode;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0718h1 implements F {
    public H e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC0455b0 f12320f;

    /* renamed from: h, reason: collision with root package name */
    public int f12321h;

    /* renamed from: i, reason: collision with root package name */
    public C1471y9 f12322i;

    /* renamed from: k, reason: collision with root package name */
    public long f12324k;

    /* renamed from: l, reason: collision with root package name */
    public long f12325l;

    /* renamed from: m, reason: collision with root package name */
    public int f12326m;

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC0804j1 f12327n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f12328o;

    /* renamed from: a, reason: collision with root package name */
    public final C0660fo f12316a = new C0660fo(10);

    /* renamed from: b, reason: collision with root package name */
    public final C0629f0 f12317b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final P f12318c = new P();

    /* renamed from: j, reason: collision with root package name */
    public long f12323j = -9223372036854775807L;

    /* renamed from: d, reason: collision with root package name */
    public final O4 f12319d = new O4(2);
    public InterfaceC0455b0 g = new E();

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.a() > (r2 - 4)) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(B b2) {
        InterfaceC0804j1 interfaceC0804j1 = this.f12327n;
        if (interfaceC0804j1 != null) {
            long j6 = interfaceC0804j1.j();
            if (j6 != -1) {
            }
        }
        if (!b2.D(this.f12316a.f12171a, 0, 4, true)) {
            return true;
        }
        return false;
    }

    public final boolean b(B b2, boolean z5) {
        int i6;
        int i7;
        int e;
        int i8;
        b2.f7259p = 0;
        if (b2.f7257n == 0) {
            C1471y9 a6 = this.f12319d.a(b2, null);
            this.f12322i = a6;
            if (a6 != null) {
                this.f12318c.a(a6);
            }
            i7 = (int) b2.a();
            if (!z5) {
                b2.h(i7);
            }
            i6 = 0;
        } else {
            i6 = 0;
            i7 = 0;
        }
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (a(b2)) {
                if (i9 <= 0) {
                    throw new EOFException();
                }
            } else {
                C0660fo c0660fo = this.f12316a;
                c0660fo.i(0);
                int p5 = c0660fo.p();
                if ((i6 != 0 && ((-128000) & p5) != (i6 & (-128000))) || (e = AbstractC0821jb.e(p5)) == -1) {
                    if (true != z5) {
                        i8 = 131072;
                    } else {
                        i8 = 32768;
                    }
                    int i11 = i10 + 1;
                    if (i10 == i8) {
                        if (z5) {
                            return false;
                        }
                        throw C1303ua.a(null, "Searched too many bytes.");
                    }
                    if (z5) {
                        b2.f7259p = 0;
                        b2.g(i7 + i11, false);
                    } else {
                        b2.h(1);
                    }
                    i10 = i11;
                    i6 = 0;
                    i9 = 0;
                } else {
                    i9++;
                    if (i9 == 1) {
                        this.f12317b.l(p5);
                        i6 = p5;
                    } else if (i9 == 4) {
                        break;
                    }
                    b2.g(e - 4, false);
                }
            }
        }
        if (z5) {
            b2.h(i7 + i10);
        } else {
            b2.f7259p = 0;
        }
        this.f12321h = i6;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        this.f12321h = 0;
        this.f12323j = -9223372036854775807L;
        this.f12324k = 0L;
        this.f12326m = 0;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0381  */
    /* JADX WARN: Type inference failed for: r1v39, types: [com.google.android.gms.internal.ads.M] */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        C0660fo c0660fo;
        long j7;
        int i6;
        int i7;
        P p5;
        C0660fo c0660fo2;
        int p6;
        int i8;
        long j8;
        long[] jArr;
        int i9;
        int i10;
        long j9;
        long j10;
        long j11;
        long j12;
        InterfaceC0804j1 c0630f1;
        long j13;
        long j14;
        C1471y9 c1471y9;
        C0674g1 c0674g1;
        InterfaceC0804j1 c0630f12;
        long j15;
        int i11;
        int u4;
        C0718h1 c0718h1 = this;
        K.w(c0718h1.f12320f);
        int i12 = AbstractC1230sp.f14158a;
        if (c0718h1.f12321h == 0) {
            try {
                c0718h1.b((B) g, false);
            } catch (EOFException unused) {
            }
        }
        InterfaceC0804j1 interfaceC0804j1 = c0718h1.f12327n;
        C0629f0 c0629f0 = c0718h1.f12317b;
        C0660fo c0660fo3 = c0718h1.f12316a;
        if (interfaceC0804j1 == null) {
            j7 = 1000000;
            C0660fo c0660fo4 = new C0660fo(c0629f0.f12087c);
            ((B) g).D(c0660fo4.f12171a, 0, c0629f0.f12087c, false);
            if ((c0629f0.f12086b & 1) != 0) {
                if (c0629f0.e != 1) {
                    i6 = 36;
                    if (c0660fo4.f12173c >= i6 + 4) {
                        c0660fo4.i(i6);
                        i7 = c0660fo4.p();
                        if (i7 != 1483304551) {
                            if (i7 == 1231971951) {
                                i7 = 1231971951;
                            }
                        }
                        p5 = c0718h1.f12318c;
                        InterfaceC0804j1 interfaceC0804j12 = null;
                        if (i7 != 1231971951) {
                            if (i7 != 1447187017) {
                                if (i7 != 1483304551) {
                                    ((B) g).f7259p = 0;
                                    c0660fo2 = c0660fo3;
                                    c0630f1 = null;
                                    c1471y9 = c0718h1.f12322i;
                                    long j16 = ((B) g).f7257n;
                                    if (c1471y9 != null) {
                                        InterfaceC1032o9[] interfaceC1032o9Arr = c1471y9.f15512k;
                                        for (InterfaceC1032o9 interfaceC1032o9 : interfaceC1032o9Arr) {
                                            if (interfaceC1032o9 instanceof R0) {
                                                R0 r02 = (R0) interfaceC1032o9;
                                                int length = interfaceC1032o9Arr.length;
                                                int i13 = 0;
                                                while (true) {
                                                    if (i13 < length) {
                                                        InterfaceC1032o9 interfaceC1032o92 = interfaceC1032o9Arr[i13];
                                                        if (interfaceC1032o92 instanceof T0) {
                                                            T0 t02 = (T0) interfaceC1032o92;
                                                            if (t02.f9531k.equals("TLEN")) {
                                                                j15 = AbstractC1230sp.u(Long.parseLong((String) t02.f10263m.get(0)));
                                                                break;
                                                            }
                                                        }
                                                        i13++;
                                                    } else {
                                                        j15 = -9223372036854775807L;
                                                        break;
                                                    }
                                                }
                                                int length2 = r02.f9927o.length;
                                                int i14 = length2 + 1;
                                                long[] jArr2 = new long[i14];
                                                long[] jArr3 = new long[i14];
                                                jArr2[0] = j16;
                                                jArr3[0] = 0;
                                                long j17 = 0;
                                                for (int i15 = 1; i15 <= length2; i15++) {
                                                    int i16 = i15 - 1;
                                                    j16 += r02.f9925m + r02.f9927o[i16];
                                                    j17 += r02.f9926n + r02.f9928p[i16];
                                                    jArr2[i15] = j16;
                                                    jArr3[i15] = j17;
                                                }
                                                c0674g1 = new C0674g1(j15, jArr2, jArr3);
                                                if (c0718h1.f12328o) {
                                                    c0630f12 = new M(-9223372036854775807L, 0L);
                                                } else {
                                                    if (c0674g1 != null) {
                                                        interfaceC0804j12 = c0674g1;
                                                    } else if (c0630f1 != null) {
                                                        interfaceC0804j12 = c0630f1;
                                                    }
                                                    if (interfaceC0804j12 != null) {
                                                        interfaceC0804j12.g();
                                                        c0630f12 = interfaceC0804j12;
                                                    } else {
                                                        c0660fo = c0660fo2;
                                                        ((B) g).D(c0660fo.f12171a, 0, 4, false);
                                                        c0660fo.i(0);
                                                        c0629f0.l(c0660fo.p());
                                                        B b2 = (B) g;
                                                        c0630f12 = new C0630f1(c0629f0.f12089f, c0629f0.f12087c, b2.f7256m, b2.f7257n);
                                                        c0718h1.f12327n = c0630f12;
                                                        c0718h1.e.t(c0630f12);
                                                        S s4 = new S();
                                                        s4.b((String) c0629f0.f12085a);
                                                        s4.f10053m = 4096;
                                                        s4.f10065y = c0629f0.e;
                                                        s4.f10066z = c0629f0.f12088d;
                                                        s4.f10038B = p5.f9680a;
                                                        s4.f10039C = p5.f9681b;
                                                        s4.f10050j = c0718h1.f12322i;
                                                        if (c0718h1.f12327n.f() != -2147483647) {
                                                            s4.g = c0718h1.f12327n.f();
                                                        }
                                                        c0718h1.g.c(new A0(s4));
                                                        c0718h1.f12325l = ((B) g).f7257n;
                                                    }
                                                }
                                                c0660fo = c0660fo2;
                                                c0718h1.f12327n = c0630f12;
                                                c0718h1.e.t(c0630f12);
                                                S s42 = new S();
                                                s42.b((String) c0629f0.f12085a);
                                                s42.f10053m = 4096;
                                                s42.f10065y = c0629f0.e;
                                                s42.f10066z = c0629f0.f12088d;
                                                s42.f10038B = p5.f9680a;
                                                s42.f10039C = p5.f9681b;
                                                s42.f10050j = c0718h1.f12322i;
                                                if (c0718h1.f12327n.f() != -2147483647) {
                                                }
                                                c0718h1.g.c(new A0(s42));
                                                c0718h1.f12325l = ((B) g).f7257n;
                                            }
                                        }
                                    }
                                    c0674g1 = null;
                                    if (c0718h1.f12328o) {
                                    }
                                    c0660fo = c0660fo2;
                                    c0718h1.f12327n = c0630f12;
                                    c0718h1.e.t(c0630f12);
                                    S s422 = new S();
                                    s422.b((String) c0629f0.f12085a);
                                    s422.f10053m = 4096;
                                    s422.f10065y = c0629f0.e;
                                    s422.f10066z = c0629f0.f12088d;
                                    s422.f10038B = p5.f9680a;
                                    s422.f10039C = p5.f9681b;
                                    s422.f10050j = c0718h1.f12322i;
                                    if (c0718h1.f12327n.f() != -2147483647) {
                                    }
                                    c0718h1.g.c(new A0(s422));
                                    c0718h1.f12325l = ((B) g).f7257n;
                                }
                            } else {
                                long j18 = ((B) g).f7256m;
                                long j19 = ((B) g).f7257n;
                                c0660fo4.j(10);
                                int p7 = c0660fo4.p();
                                if (p7 <= 0) {
                                    c0660fo2 = c0660fo3;
                                } else {
                                    int i17 = c0629f0.f12088d;
                                    if (i17 >= 32000) {
                                        i11 = 1152;
                                    } else {
                                        i11 = 576;
                                    }
                                    long w5 = AbstractC1230sp.w(p7, i11 * 1000000, i17, RoundingMode.FLOOR);
                                    int y5 = c0660fo4.y();
                                    int y6 = c0660fo4.y();
                                    int y7 = c0660fo4.y();
                                    c0660fo4.j(2);
                                    long j20 = j19 + c0629f0.f12087c;
                                    long[] jArr4 = new long[y5];
                                    long[] jArr5 = new long[y5];
                                    c0660fo2 = c0660fo3;
                                    long j21 = j19;
                                    int i18 = 0;
                                    while (i18 < y5) {
                                        jArr4[i18] = (i18 * w5) / y5;
                                        jArr5[i18] = Math.max(j21, j20);
                                        if (y7 != 1) {
                                            if (y7 != 2) {
                                                if (y7 != 3) {
                                                    if (y7 == 4) {
                                                        u4 = c0660fo4.x();
                                                    }
                                                } else {
                                                    u4 = c0660fo4.w();
                                                }
                                            } else {
                                                u4 = c0660fo4.y();
                                            }
                                        } else {
                                            u4 = c0660fo4.u();
                                        }
                                        j21 += u4 * y6;
                                        i18++;
                                        y7 = y7;
                                        jArr4 = jArr4;
                                    }
                                    long[] jArr6 = jArr4;
                                    if (j18 != -1 && j18 != j21) {
                                        AbstractC0821jb.x("VBRI data size mismatch: " + j18 + ", " + j21);
                                    }
                                    c0630f1 = new C0848k1(jArr6, jArr5, w5, j21, c0629f0.f12089f);
                                    ((B) g).h(c0629f0.f12087c);
                                    c0718h1 = this;
                                    c1471y9 = c0718h1.f12322i;
                                    long j162 = ((B) g).f7257n;
                                    if (c1471y9 != null) {
                                    }
                                    c0674g1 = null;
                                    if (c0718h1.f12328o) {
                                    }
                                    c0660fo = c0660fo2;
                                    c0718h1.f12327n = c0630f12;
                                    c0718h1.e.t(c0630f12);
                                    S s4222 = new S();
                                    s4222.b((String) c0629f0.f12085a);
                                    s4222.f10053m = 4096;
                                    s4222.f10065y = c0629f0.e;
                                    s4222.f10066z = c0629f0.f12088d;
                                    s4222.f10038B = p5.f9680a;
                                    s4222.f10039C = p5.f9681b;
                                    s4222.f10050j = c0718h1.f12322i;
                                    if (c0718h1.f12327n.f() != -2147483647) {
                                    }
                                    c0718h1.g.c(new A0(s4222));
                                    c0718h1.f12325l = ((B) g).f7257n;
                                }
                                c0630f1 = null;
                                ((B) g).h(c0629f0.f12087c);
                                c0718h1 = this;
                                c1471y9 = c0718h1.f12322i;
                                long j1622 = ((B) g).f7257n;
                                if (c1471y9 != null) {
                                }
                                c0674g1 = null;
                                if (c0718h1.f12328o) {
                                }
                                c0660fo = c0660fo2;
                                c0718h1.f12327n = c0630f12;
                                c0718h1.e.t(c0630f12);
                                S s42222 = new S();
                                s42222.b((String) c0629f0.f12085a);
                                s42222.f10053m = 4096;
                                s42222.f10065y = c0629f0.e;
                                s42222.f10066z = c0629f0.f12088d;
                                s42222.f10038B = p5.f9680a;
                                s42222.f10039C = p5.f9681b;
                                s42222.f10050j = c0718h1.f12322i;
                                if (c0718h1.f12327n.f() != -2147483647) {
                                }
                                c0718h1.g.c(new A0(s42222));
                                c0718h1.f12325l = ((B) g).f7257n;
                            }
                        }
                        c0660fo2 = c0660fo3;
                        p6 = c0660fo4.p();
                        if ((p6 & 1) == 0) {
                            i8 = c0660fo4.x();
                        } else {
                            i8 = -1;
                        }
                        if ((p6 & 2) == 0) {
                            j8 = c0660fo4.C();
                        } else {
                            j8 = -1;
                        }
                        if ((p6 & 4) != 4) {
                            long[] jArr7 = new long[100];
                            for (int i19 = 0; i19 < 100; i19++) {
                                jArr7[i19] = c0660fo4.u();
                            }
                            jArr = jArr7;
                        } else {
                            jArr = null;
                        }
                        if ((p6 & 8) != 0) {
                            c0660fo4.j(4);
                        }
                        if (c0660fo4.n() < 24) {
                            c0660fo4.j(21);
                            int w6 = c0660fo4.w();
                            i10 = w6 >> 12;
                            i9 = w6 & 4095;
                        } else {
                            i9 = -1;
                            i10 = -1;
                        }
                        long j22 = i8;
                        int i20 = c0629f0.f12087c;
                        int i21 = c0629f0.f12088d;
                        int i22 = c0629f0.f12089f;
                        int i23 = c0629f0.g;
                        if ((p5.f9680a != -1 || p5.f9681b == -1) && i10 != -1 && i9 != -1) {
                            p5.f9680a = i10;
                            p5.f9681b = i9;
                        }
                        j9 = ((B) g).f7257n;
                        j10 = ((B) g).f7256m;
                        if (j10 != -1 && j8 != -1) {
                            j14 = j9 + j8;
                            if (j10 != j14) {
                                AbstractC0821jb.v("Data size mismatch between stream (" + j10 + ") and Xing frame (" + j14 + "), using Xing value.");
                            }
                        }
                        ((B) g).h(c0629f0.f12087c);
                        if (i7 != 1483304551) {
                            if (j22 != -1 && j22 != 0) {
                                j13 = AbstractC1230sp.v(i21, (j22 * i23) - 1);
                            } else {
                                j13 = -9223372036854775807L;
                            }
                            if (j13 == -9223372036854775807L) {
                                c0630f1 = null;
                            } else if (j8 != -1 && jArr != null) {
                                c0630f1 = new C0892l1(j9, i20, j13, i22, j8, jArr);
                            } else {
                                c0630f1 = new C0892l1(j9, i20, j13, i22, -1L, null);
                            }
                            c0718h1 = this;
                            c1471y9 = c0718h1.f12322i;
                            long j16222 = ((B) g).f7257n;
                            if (c1471y9 != null) {
                            }
                            c0674g1 = null;
                            if (c0718h1.f12328o) {
                            }
                            c0660fo = c0660fo2;
                            c0718h1.f12327n = c0630f12;
                            c0718h1.e.t(c0630f12);
                            S s422222 = new S();
                            s422222.b((String) c0629f0.f12085a);
                            s422222.f10053m = 4096;
                            s422222.f10065y = c0629f0.e;
                            s422222.f10066z = c0629f0.f12088d;
                            s422222.f10038B = p5.f9680a;
                            s422222.f10039C = p5.f9681b;
                            s422222.f10050j = c0718h1.f12322i;
                            if (c0718h1.f12327n.f() != -2147483647) {
                            }
                            c0718h1.g.c(new A0(s422222));
                            c0718h1.f12325l = ((B) g).f7257n;
                        } else {
                            if (j22 != -1 && j22 != 0) {
                                j11 = AbstractC1230sp.v(i21, (i23 * j22) - 1);
                            } else {
                                j11 = -9223372036854775807L;
                            }
                            if (j11 != -9223372036854775807L) {
                                if (j8 != -1) {
                                    j10 = j9 + j8;
                                    j12 = j8 - i20;
                                } else if (j10 != -1) {
                                    j12 = (j10 - j9) - i20;
                                }
                                long j23 = j10;
                                long j24 = j12;
                                RoundingMode roundingMode = RoundingMode.HALF_UP;
                                c0718h1 = this;
                                c0630f1 = new C0630f1(At.q(AbstractC1230sp.w(j24, 8000000L, j11, roundingMode)), At.q(At.t(j24, j22, roundingMode)), j23, j9 + i20);
                                c1471y9 = c0718h1.f12322i;
                                long j162222 = ((B) g).f7257n;
                                if (c1471y9 != null) {
                                }
                                c0674g1 = null;
                                if (c0718h1.f12328o) {
                                }
                                c0660fo = c0660fo2;
                                c0718h1.f12327n = c0630f12;
                                c0718h1.e.t(c0630f12);
                                S s4222222 = new S();
                                s4222222.b((String) c0629f0.f12085a);
                                s4222222.f10053m = 4096;
                                s4222222.f10065y = c0629f0.e;
                                s4222222.f10066z = c0629f0.f12088d;
                                s4222222.f10038B = p5.f9680a;
                                s4222222.f10039C = p5.f9681b;
                                s4222222.f10050j = c0718h1.f12322i;
                                if (c0718h1.f12327n.f() != -2147483647) {
                                }
                                c0718h1.g.c(new A0(s4222222));
                                c0718h1.f12325l = ((B) g).f7257n;
                            }
                            c0718h1 = this;
                            c0630f1 = null;
                            c1471y9 = c0718h1.f12322i;
                            long j1622222 = ((B) g).f7257n;
                            if (c1471y9 != null) {
                            }
                            c0674g1 = null;
                            if (c0718h1.f12328o) {
                            }
                            c0660fo = c0660fo2;
                            c0718h1.f12327n = c0630f12;
                            c0718h1.e.t(c0630f12);
                            S s42222222 = new S();
                            s42222222.b((String) c0629f0.f12085a);
                            s42222222.f10053m = 4096;
                            s42222222.f10065y = c0629f0.e;
                            s42222222.f10066z = c0629f0.f12088d;
                            s42222222.f10038B = p5.f9680a;
                            s42222222.f10039C = p5.f9681b;
                            s42222222.f10050j = c0718h1.f12322i;
                            if (c0718h1.f12327n.f() != -2147483647) {
                            }
                            c0718h1.g.c(new A0(s42222222));
                            c0718h1.f12325l = ((B) g).f7257n;
                        }
                    }
                    if (c0660fo4.f12173c >= 40) {
                        c0660fo4.i(36);
                        if (c0660fo4.p() == 1447187017) {
                            i7 = 1447187017;
                            p5 = c0718h1.f12318c;
                            InterfaceC0804j1 interfaceC0804j122 = null;
                            if (i7 != 1231971951) {
                            }
                            c0660fo2 = c0660fo3;
                            p6 = c0660fo4.p();
                            if ((p6 & 1) == 0) {
                            }
                            if ((p6 & 2) == 0) {
                            }
                            if ((p6 & 4) != 4) {
                            }
                            if ((p6 & 8) != 0) {
                            }
                            if (c0660fo4.n() < 24) {
                            }
                            long j222 = i8;
                            int i202 = c0629f0.f12087c;
                            int i212 = c0629f0.f12088d;
                            int i222 = c0629f0.f12089f;
                            int i232 = c0629f0.g;
                            if (p5.f9680a != -1) {
                            }
                            p5.f9680a = i10;
                            p5.f9681b = i9;
                            j9 = ((B) g).f7257n;
                            j10 = ((B) g).f7256m;
                            if (j10 != -1) {
                                j14 = j9 + j8;
                                if (j10 != j14) {
                                }
                            }
                            ((B) g).h(c0629f0.f12087c);
                            if (i7 != 1483304551) {
                            }
                        }
                    }
                    i7 = 0;
                    p5 = c0718h1.f12318c;
                    InterfaceC0804j1 interfaceC0804j1222 = null;
                    if (i7 != 1231971951) {
                    }
                    c0660fo2 = c0660fo3;
                    p6 = c0660fo4.p();
                    if ((p6 & 1) == 0) {
                    }
                    if ((p6 & 2) == 0) {
                    }
                    if ((p6 & 4) != 4) {
                    }
                    if ((p6 & 8) != 0) {
                    }
                    if (c0660fo4.n() < 24) {
                    }
                    long j2222 = i8;
                    int i2022 = c0629f0.f12087c;
                    int i2122 = c0629f0.f12088d;
                    int i2222 = c0629f0.f12089f;
                    int i2322 = c0629f0.g;
                    if (p5.f9680a != -1) {
                    }
                    p5.f9680a = i10;
                    p5.f9681b = i9;
                    j9 = ((B) g).f7257n;
                    j10 = ((B) g).f7256m;
                    if (j10 != -1) {
                    }
                    ((B) g).h(c0629f0.f12087c);
                    if (i7 != 1483304551) {
                    }
                }
                i6 = 21;
                if (c0660fo4.f12173c >= i6 + 4) {
                }
                if (c0660fo4.f12173c >= 40) {
                }
                i7 = 0;
                p5 = c0718h1.f12318c;
                InterfaceC0804j1 interfaceC0804j12222 = null;
                if (i7 != 1231971951) {
                }
                c0660fo2 = c0660fo3;
                p6 = c0660fo4.p();
                if ((p6 & 1) == 0) {
                }
                if ((p6 & 2) == 0) {
                }
                if ((p6 & 4) != 4) {
                }
                if ((p6 & 8) != 0) {
                }
                if (c0660fo4.n() < 24) {
                }
                long j22222 = i8;
                int i20222 = c0629f0.f12087c;
                int i21222 = c0629f0.f12088d;
                int i22222 = c0629f0.f12089f;
                int i23222 = c0629f0.g;
                if (p5.f9680a != -1) {
                }
                p5.f9680a = i10;
                p5.f9681b = i9;
                j9 = ((B) g).f7257n;
                j10 = ((B) g).f7256m;
                if (j10 != -1) {
                }
                ((B) g).h(c0629f0.f12087c);
                if (i7 != 1483304551) {
                }
            } else {
                if (c0629f0.e == 1) {
                    i6 = 13;
                    if (c0660fo4.f12173c >= i6 + 4) {
                    }
                    if (c0660fo4.f12173c >= 40) {
                    }
                    i7 = 0;
                    p5 = c0718h1.f12318c;
                    InterfaceC0804j1 interfaceC0804j122222 = null;
                    if (i7 != 1231971951) {
                    }
                    c0660fo2 = c0660fo3;
                    p6 = c0660fo4.p();
                    if ((p6 & 1) == 0) {
                    }
                    if ((p6 & 2) == 0) {
                    }
                    if ((p6 & 4) != 4) {
                    }
                    if ((p6 & 8) != 0) {
                    }
                    if (c0660fo4.n() < 24) {
                    }
                    long j222222 = i8;
                    int i202222 = c0629f0.f12087c;
                    int i212222 = c0629f0.f12088d;
                    int i222222 = c0629f0.f12089f;
                    int i232222 = c0629f0.g;
                    if (p5.f9680a != -1) {
                    }
                    p5.f9680a = i10;
                    p5.f9681b = i9;
                    j9 = ((B) g).f7257n;
                    j10 = ((B) g).f7256m;
                    if (j10 != -1) {
                    }
                    ((B) g).h(c0629f0.f12087c);
                    if (i7 != 1483304551) {
                    }
                }
                i6 = 21;
                if (c0660fo4.f12173c >= i6 + 4) {
                }
                if (c0660fo4.f12173c >= 40) {
                }
                i7 = 0;
                p5 = c0718h1.f12318c;
                InterfaceC0804j1 interfaceC0804j1222222 = null;
                if (i7 != 1231971951) {
                }
                c0660fo2 = c0660fo3;
                p6 = c0660fo4.p();
                if ((p6 & 1) == 0) {
                }
                if ((p6 & 2) == 0) {
                }
                if ((p6 & 4) != 4) {
                }
                if ((p6 & 8) != 0) {
                }
                if (c0660fo4.n() < 24) {
                }
                long j2222222 = i8;
                int i2022222 = c0629f0.f12087c;
                int i2122222 = c0629f0.f12088d;
                int i2222222 = c0629f0.f12089f;
                int i2322222 = c0629f0.g;
                if (p5.f9680a != -1) {
                }
                p5.f9680a = i10;
                p5.f9681b = i9;
                j9 = ((B) g).f7257n;
                j10 = ((B) g).f7256m;
                if (j10 != -1) {
                }
                ((B) g).h(c0629f0.f12087c);
                if (i7 != 1483304551) {
                }
            }
        } else {
            c0660fo = c0660fo3;
            j7 = 1000000;
            long j25 = c0718h1.f12325l;
            if (j25 != 0) {
                long j26 = ((B) g).f7257n;
                if (j26 < j25) {
                    ((B) g).h((int) (j25 - j26));
                }
            }
        }
        int i24 = c0718h1.f12326m;
        if (i24 == 0) {
            ((B) g).f7259p = 0;
            B b6 = (B) g;
            if (!c0718h1.a(b6)) {
                c0660fo.i(0);
                int p8 = c0660fo.p();
                if (((-128000) & p8) == (c0718h1.f12321h & (-128000)) && AbstractC0821jb.e(p8) != -1) {
                    c0629f0.l(p8);
                    if (c0718h1.f12323j == -9223372036854775807L) {
                        c0718h1.f12323j = c0718h1.f12327n.a(b6.f7257n);
                    }
                    i24 = c0629f0.f12087c;
                    c0718h1.f12326m = i24;
                } else {
                    ((B) g).h(1);
                    c0718h1.f12321h = 0;
                    return 0;
                }
            }
            return -1;
        }
        int d6 = c0718h1.g.d(g, i24, true);
        if (d6 == -1) {
            return -1;
        }
        int i25 = c0718h1.f12326m - d6;
        c0718h1.f12326m = i25;
        if (i25 > 0) {
            return 0;
        }
        c0718h1.g.e(c0718h1.f12323j + ((c0718h1.f12324k * j7) / c0629f0.f12088d), 1, c0629f0.f12087c, 0, null);
        c0718h1.f12324k += c0629f0.g;
        c0718h1.f12326m = 0;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.e = h6;
        InterfaceC0455b0 r5 = h6.r(0, 1);
        this.f12320f = r5;
        this.g = r5;
        this.e.q();
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        return b((B) g, true);
    }
}
