package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class M1 implements F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9274a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9275b;

    /* renamed from: c, reason: collision with root package name */
    public Object f9276c;

    /* renamed from: d, reason: collision with root package name */
    public Object f9277d;

    public M1(int i6) {
        this.f9274a = i6;
        switch (i6) {
            case 1:
                this.f9276c = new H2(null, 0, 0);
                this.f9277d = new C0660fo(2786);
                return;
            case 2:
                this.f9276c = new H2(null, 0, 1);
                this.f9277d = new C0660fo(16384);
                return;
            default:
                return;
        }
    }

    public boolean a(B b2) {
        O1 o12 = new O1();
        if (o12.a(b2, true) && (o12.f9532a & 2) == 2) {
            int min = Math.min(o12.e, 8);
            C0660fo c0660fo = new C0660fo(min);
            b2.D(c0660fo.f12171a, 0, min, false);
            c0660fo.i(0);
            if (c0660fo.n() >= 5 && c0660fo.u() == 127 && c0660fo.C() == 1179402563) {
                this.f9277d = new R1();
                return true;
            }
            c0660fo.i(0);
            try {
                if (L.V(1, c0660fo, true)) {
                    this.f9277d = new R1();
                    return true;
                }
            } catch (C1303ua unused) {
            }
            c0660fo.i(0);
            if (Q1.e(c0660fo, Q1.f9811o)) {
                this.f9277d = new R1();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
        int i6 = this.f9274a;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        switch (this.f9274a) {
            case 0:
                R1 r12 = (R1) this.f9277d;
                if (r12 != null) {
                    N1 n12 = r12.f9929a;
                    O1 o12 = n12.f9410a;
                    o12.f9532a = 0;
                    o12.f9533b = 0L;
                    o12.f9534c = 0;
                    o12.f9535d = 0;
                    o12.e = 0;
                    n12.f9411b.f(0);
                    n12.f9412c = -1;
                    n12.e = false;
                    if (j6 == 0) {
                        r12.b(!r12.f9938l);
                        return;
                    }
                    if (r12.f9934h != 0) {
                        long j8 = (r12.f9935i * j7) / 1000000;
                        r12.e = j8;
                        P1 p12 = r12.f9932d;
                        int i6 = AbstractC1230sp.f14158a;
                        p12.d(j8);
                        r12.f9934h = 2;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                this.f9275b = false;
                ((H2) this.f9276c).a();
                return;
            default:
                this.f9275b = false;
                ((H2) this.f9276c).a();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        int i6 = this.f9274a;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01e0  */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        boolean z5;
        int i6;
        byte[] bArr;
        switch (this.f9274a) {
            case 0:
                K.w((H) this.f9276c);
                if (((R1) this.f9277d) == null) {
                    B b2 = (B) g;
                    if (a(b2)) {
                        b2.f7259p = 0;
                    } else {
                        throw C1303ua.a(null, "Failed to determine bitstream type");
                    }
                }
                if (!this.f9275b) {
                    InterfaceC0455b0 r5 = ((H) this.f9276c).r(0, 1);
                    ((H) this.f9276c).q();
                    R1 r12 = (R1) this.f9277d;
                    r12.f9931c = (H) this.f9276c;
                    r12.f9930b = r5;
                    r12.b(true);
                    this.f9275b = true;
                }
                R1 r13 = (R1) this.f9277d;
                K.w(r13.f9930b);
                int i7 = AbstractC1230sp.f14158a;
                int i8 = r13.f9934h;
                N1 n12 = r13.f9929a;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            B b6 = (B) g;
                            long g5 = r13.f9932d.g(b6);
                            if (g5 >= 0) {
                                j6.f8804k = g5;
                                return 1;
                            }
                            if (g5 < -1) {
                                r13.d(-(g5 + 2));
                            }
                            if (!r13.f9938l) {
                                V a6 = r13.f9932d.a();
                                K.w(a6);
                                r13.f9931c.t(a6);
                                r13.f9938l = true;
                            }
                            if (r13.f9937k <= 0 && !n12.a(b6)) {
                                r13.f9934h = 3;
                            } else {
                                r13.f9937k = 0L;
                                C0660fo c0660fo = n12.f9411b;
                                long a7 = r13.a(c0660fo);
                                if (a7 >= 0) {
                                    long j7 = r13.g;
                                    if (j7 + a7 >= r13.e) {
                                        r13.f9930b.f(c0660fo.f12173c, c0660fo);
                                        r13.f9930b.e((j7 * 1000000) / r13.f9935i, 1, c0660fo.f12173c, 0, null);
                                        r13.e = -1L;
                                    }
                                }
                                r13.g += a7;
                            }
                        }
                        return -1;
                    }
                    ((B) g).h((int) r13.f9933f);
                    r13.f9934h = 2;
                    return 0;
                }
                while (true) {
                    B b7 = (B) g;
                    if (!n12.a(b7)) {
                        r13.f9934h = 3;
                    } else {
                        long j8 = b7.f7257n;
                        long j9 = r13.f9933f;
                        r13.f9937k = j8 - j9;
                        C0339Ob c0339Ob = r13.f9936j;
                        C0660fo c0660fo2 = n12.f9411b;
                        if (r13.c(c0660fo2, j9, c0339Ob)) {
                            r13.f9933f = ((B) g).f7257n;
                        } else {
                            A0 a02 = (A0) r13.f9936j.f9613l;
                            r13.f9935i = a02.f7112A;
                            if (!r13.f9939m) {
                                r13.f9930b.c(a02);
                                r13.f9939m = true;
                            }
                            C1112q1 c1112q1 = (C1112q1) r13.f9936j.f9614m;
                            if (c1112q1 != null) {
                                r13.f9932d = c1112q1;
                            } else {
                                long j10 = ((B) g).f7256m;
                                if (j10 == -1) {
                                    r13.f9932d = new C1110q(18);
                                } else {
                                    O1 o12 = n12.f9410a;
                                    if ((o12.f9532a & 4) != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    i6 = 2;
                                    r13.f9932d = new K1(r13, r13.f9933f, j10, o12.f9535d + o12.e, o12.f9533b, z5);
                                    r13.f9934h = i6;
                                    bArr = c0660fo2.f12171a;
                                    if (bArr.length != 65025) {
                                        c0660fo2.g(c0660fo2.f12173c, Arrays.copyOf(bArr, Math.max(65025, c0660fo2.f12173c)));
                                    }
                                }
                            }
                            i6 = 2;
                            r13.f9934h = i6;
                            bArr = c0660fo2.f12171a;
                            if (bArr.length != 65025) {
                            }
                        }
                    }
                }
                return -1;
            case 1:
                C0660fo c0660fo3 = (C0660fo) this.f9277d;
                int e = ((B) g).e(c0660fo3.f12171a, 0, 2786);
                if (e == -1) {
                    return -1;
                }
                c0660fo3.i(0);
                c0660fo3.h(e);
                boolean z6 = this.f9275b;
                H2 h22 = (H2) this.f9276c;
                if (!z6) {
                    h22.f8521n = 0L;
                    this.f9275b = true;
                }
                h22.c(c0660fo3);
                return 0;
            default:
                C0660fo c0660fo4 = (C0660fo) this.f9277d;
                int e4 = ((B) g).e(c0660fo4.f12171a, 0, 16384);
                if (e4 == -1) {
                    return -1;
                }
                c0660fo4.i(0);
                c0660fo4.h(e4);
                boolean z7 = this.f9275b;
                H2 h23 = (H2) this.f9276c;
                if (!z7) {
                    h23.f8521n = 0L;
                    this.f9275b = true;
                }
                h23.c(c0660fo4);
                return 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        switch (this.f9274a) {
            case 0:
                this.f9276c = h6;
                return;
            case 1:
                ((H2) this.f9276c).e(h6, new C0850k3(Integer.MIN_VALUE, 0, 1));
                h6.q();
                h6.t(new M(-9223372036854775807L, 0L));
                return;
            default:
                ((H2) this.f9276c).e(h6, new C0850k3(Integer.MIN_VALUE, 0, 1));
                h6.q();
                h6.t(new M(-9223372036854775807L, 0L));
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        switch (this.f9274a) {
            case 0:
                C1104pu c1104pu = AbstractC1191ru.f14031l;
                return Iu.f8795o;
            case 1:
                C1104pu c1104pu2 = AbstractC1191ru.f14031l;
                return Iu.f8795o;
            default:
                C1104pu c1104pu3 = AbstractC1191ru.f14031l;
                return Iu.f8795o;
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        int f6;
        int i6;
        int i7;
        int i8;
        switch (this.f9274a) {
            case 0:
                try {
                    return a((B) g);
                } catch (C1303ua unused) {
                    return false;
                }
            case 1:
                C0660fo c0660fo = new C0660fo(10);
                int i9 = 0;
                while (true) {
                    B b2 = (B) g;
                    b2.D(c0660fo.f12171a, 0, 10, false);
                    c0660fo.i(0);
                    if (c0660fo.w() != 4801587) {
                        B b6 = (B) g;
                        b6.f7259p = 0;
                        b2.g(i9, false);
                        int i10 = i9;
                        while (true) {
                            int i11 = 0;
                            while (true) {
                                b2.D(c0660fo.f12171a, 0, 6, false);
                                c0660fo.i(0);
                                if (c0660fo.y() != 2935) {
                                    b6.f7259p = 0;
                                    i10++;
                                    if (i10 - i9 >= 8192) {
                                        return false;
                                    }
                                    b2.g(i10, false);
                                } else {
                                    i11++;
                                    if (i11 >= 4) {
                                        return true;
                                    }
                                    byte[] bArr = c0660fo.f12171a;
                                    if (bArr.length < 6) {
                                        f6 = -1;
                                    } else if (((bArr[5] & 248) >> 3) > 10) {
                                        int i12 = (((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1;
                                        f6 = i12 + i12;
                                    } else {
                                        byte b7 = bArr[4];
                                        f6 = GA.f((b7 & 192) >> 6, b7 & 63);
                                    }
                                    if (f6 == -1) {
                                        return false;
                                    }
                                    b2.g(f6 - 6, false);
                                }
                            }
                        }
                    } else {
                        c0660fo.j(3);
                        int t5 = c0660fo.t();
                        i9 += t5 + 10;
                        b2.g(t5, false);
                    }
                }
            default:
                C0660fo c0660fo2 = new C0660fo(10);
                int i13 = 0;
                while (true) {
                    B b8 = (B) g;
                    b8.D(c0660fo2.f12171a, 0, 10, false);
                    c0660fo2.i(0);
                    if (c0660fo2.w() != 4801587) {
                        B b9 = (B) g;
                        b9.f7259p = 0;
                        b8.g(i13, false);
                        int i14 = i13;
                        while (true) {
                            int i15 = 0;
                            while (true) {
                                b8.D(c0660fo2.f12171a, 0, 7, false);
                                c0660fo2.i(0);
                                int y5 = c0660fo2.y();
                                if (y5 != 44096 && y5 != 44097) {
                                    b9.f7259p = 0;
                                    i14++;
                                    if (i14 - i13 >= 8192) {
                                        return false;
                                    }
                                    b8.g(i14, false);
                                } else {
                                    i15++;
                                    if (i15 >= 4) {
                                        return true;
                                    }
                                    byte[] bArr2 = c0660fo2.f12171a;
                                    if (bArr2.length < 7) {
                                        i8 = -1;
                                    } else {
                                        int i16 = (bArr2[3] & 255) | ((bArr2[2] & 255) << 8);
                                        if (i16 == 65535) {
                                            i6 = ((bArr2[4] & 255) << 16) | ((bArr2[5] & 255) << 8) | (bArr2[6] & 255);
                                            i7 = 7;
                                        } else {
                                            i6 = i16;
                                            i7 = 4;
                                        }
                                        if (y5 == 44097) {
                                            i7 += 2;
                                        }
                                        i8 = i6 + i7;
                                    }
                                    if (i8 == -1) {
                                        return false;
                                    }
                                    b8.g(i8 - 7, false);
                                }
                            }
                        }
                    } else {
                        c0660fo2.j(3);
                        int t6 = c0660fo2.t();
                        i13 += t6 + 10;
                        b8.g(t6, false);
                    }
                }
        }
    }

    private final void b() {
    }

    private final void d() {
    }

    private final void g() {
    }
}
