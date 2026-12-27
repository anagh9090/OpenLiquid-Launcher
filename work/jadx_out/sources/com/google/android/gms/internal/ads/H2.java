package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class H2 implements M2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8510a;

    /* renamed from: b, reason: collision with root package name */
    public final C0542d0 f8511b;

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f8512c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8513d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public String f8514f;
    public InterfaceC0455b0 g;

    /* renamed from: h, reason: collision with root package name */
    public int f8515h;

    /* renamed from: i, reason: collision with root package name */
    public int f8516i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f8517j;

    /* renamed from: k, reason: collision with root package name */
    public long f8518k;

    /* renamed from: l, reason: collision with root package name */
    public A0 f8519l;

    /* renamed from: m, reason: collision with root package name */
    public int f8520m;

    /* renamed from: n, reason: collision with root package name */
    public long f8521n;

    public H2(String str, int i6, int i7) {
        this.f8510a = i7;
        switch (i7) {
            case 1:
                C0542d0 c0542d0 = new C0542d0(16, new byte[16]);
                this.f8511b = c0542d0;
                this.f8512c = new C0660fo(c0542d0.f11680b);
                this.f8515h = 0;
                this.f8516i = 0;
                this.f8517j = false;
                this.f8521n = -9223372036854775807L;
                this.f8513d = str;
                this.e = i6;
                return;
            default:
                C0542d0 c0542d02 = new C0542d0(128, new byte[128]);
                this.f8511b = c0542d02;
                this.f8512c = new C0660fo(c0542d02.f11680b);
                this.f8515h = 0;
                this.f8521n = -9223372036854775807L;
                this.f8513d = str;
                this.e = i6;
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        switch (this.f8510a) {
            case 0:
                this.f8515h = 0;
                this.f8516i = 0;
                this.f8517j = false;
                this.f8521n = -9223372036854775807L;
                return;
            default:
                this.f8515h = 0;
                this.f8516i = 0;
                this.f8517j = false;
                this.f8521n = -9223372036854775807L;
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x039e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03bb  */
    @Override // com.google.android.gms.internal.ads.M2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C0660fo c0660fo) {
        String str;
        int i6;
        int f6;
        int i7;
        int i8;
        int i9;
        int i10;
        String str2;
        int i11;
        char c6;
        int f7;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        switch (this.f8510a) {
            case 0:
                K.w(this.g);
                while (c0660fo.n() > 0) {
                    int i21 = this.f8515h;
                    boolean z9 = true;
                    C0660fo c0660fo2 = this.f8512c;
                    if (i21 == 0) {
                        while (true) {
                            if (c0660fo.n() <= 0) {
                                break;
                            }
                            if (!this.f8517j) {
                                if (c0660fo.u() == 11) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                this.f8517j = z5;
                            } else {
                                int u4 = c0660fo.u();
                                if (u4 == 119) {
                                    this.f8517j = false;
                                    this.f8515h = 1;
                                    byte[] bArr = c0660fo2.f12171a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.f8516i = 2;
                                } else {
                                    if (u4 == 11) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    this.f8517j = z6;
                                }
                            }
                        }
                    } else if (i21 != 1) {
                        int min = Math.min(c0660fo.n(), this.f8520m - this.f8516i);
                        this.g.f(min, c0660fo);
                        int i22 = this.f8516i + min;
                        this.f8516i = i22;
                        if (i22 == this.f8520m) {
                            if (this.f8521n == -9223372036854775807L) {
                                z9 = false;
                            }
                            K.W(z9);
                            this.g.e(this.f8521n, 1, this.f8520m, 0, null);
                            this.f8521n += this.f8518k;
                            this.f8515h = 0;
                        }
                    } else {
                        byte[] bArr2 = c0660fo2.f12171a;
                        int min2 = Math.min(c0660fo.n(), 128 - this.f8516i);
                        c0660fo.e(bArr2, this.f8516i, min2);
                        int i23 = this.f8516i + min2;
                        this.f8516i = i23;
                        if (i23 == 128) {
                            C0542d0 c0542d0 = this.f8511b;
                            c0542d0.r(0);
                            int i24 = (c0542d0.f11681c * 8) + c0542d0.f11682d;
                            c0542d0.t(40);
                            int f8 = c0542d0.f(5);
                            c0542d0.r(i24);
                            int[] iArr = GA.f8291d;
                            int[] iArr2 = GA.f8289b;
                            if (f8 > 10) {
                                c0542d0.t(16);
                                int f9 = c0542d0.f(2);
                                if (f9 != 0) {
                                    if (f9 != 1) {
                                        if (f9 != 2) {
                                            c6 = 65535;
                                        } else {
                                            c6 = 2;
                                        }
                                    } else {
                                        c6 = 1;
                                    }
                                } else {
                                    c6 = 0;
                                }
                                c0542d0.t(3);
                                int f10 = c0542d0.f(11) + 1;
                                int f11 = c0542d0.f(2);
                                if (f11 == 3) {
                                    i11 = GA.f8290c[c0542d0.f(2)];
                                    i12 = 6;
                                    f7 = 3;
                                } else {
                                    f7 = c0542d0.f(2);
                                    int i25 = GA.f8288a[f7];
                                    i11 = iArr2[f11];
                                    i12 = i25;
                                }
                                f6 = f10 + f10;
                                int i26 = (f6 * i11) / (i12 * 32);
                                int f12 = c0542d0.f(3);
                                boolean v5 = c0542d0.v();
                                i9 = iArr[f12] + (v5 ? 1 : 0);
                                c0542d0.t(10);
                                if (c0542d0.v()) {
                                    c0542d0.t(8);
                                }
                                if (f12 == 0) {
                                    c0542d0.t(5);
                                    if (c0542d0.v()) {
                                        c0542d0.t(8);
                                    }
                                    i13 = 0;
                                    f12 = 0;
                                } else {
                                    i13 = f12;
                                }
                                if (c6 == 1) {
                                    if (c0542d0.v()) {
                                        c0542d0.t(16);
                                    }
                                    c6 = 1;
                                }
                                if (c0542d0.v()) {
                                    if (i13 > 2) {
                                        c0542d0.t(2);
                                    }
                                    if ((i13 & 1) != 0 && i13 > 2) {
                                        i17 = 6;
                                        c0542d0.t(6);
                                    } else {
                                        i17 = 6;
                                    }
                                    if ((i13 & 4) != 0) {
                                        c0542d0.t(i17);
                                    }
                                    if (v5 && c0542d0.v()) {
                                        c0542d0.t(5);
                                    }
                                    if (c6 == 0) {
                                        if (c0542d0.v()) {
                                            i18 = 6;
                                            c0542d0.t(6);
                                        } else {
                                            i18 = 6;
                                        }
                                        if (i13 == 0 && c0542d0.v()) {
                                            c0542d0.t(i18);
                                        }
                                        if (c0542d0.v()) {
                                            c0542d0.t(i18);
                                        }
                                        int f13 = c0542d0.f(2);
                                        if (f13 == 1) {
                                            c0542d0.t(5);
                                        } else if (f13 == 2) {
                                            c0542d0.t(12);
                                        } else if (f13 == 3) {
                                            int f14 = c0542d0.f(5);
                                            if (c0542d0.v()) {
                                                c0542d0.t(5);
                                                if (c0542d0.v()) {
                                                    i20 = 4;
                                                    c0542d0.t(4);
                                                } else {
                                                    i20 = 4;
                                                }
                                                if (c0542d0.v()) {
                                                    c0542d0.t(i20);
                                                }
                                                if (c0542d0.v()) {
                                                    c0542d0.t(i20);
                                                }
                                                if (c0542d0.v()) {
                                                    c0542d0.t(i20);
                                                }
                                                if (c0542d0.v()) {
                                                    c0542d0.t(i20);
                                                }
                                                if (c0542d0.v()) {
                                                    c0542d0.t(i20);
                                                }
                                                if (c0542d0.v()) {
                                                    c0542d0.t(i20);
                                                }
                                                if (c0542d0.v()) {
                                                    if (c0542d0.v()) {
                                                        c0542d0.t(i20);
                                                    }
                                                    if (c0542d0.v()) {
                                                        c0542d0.t(i20);
                                                    }
                                                }
                                            }
                                            if (c0542d0.v()) {
                                                c0542d0.t(5);
                                                if (c0542d0.v()) {
                                                    c0542d0.t(7);
                                                    if (c0542d0.v()) {
                                                        c0542d0.t(8);
                                                    }
                                                }
                                            }
                                            i19 = 2;
                                            c0542d0.t((f14 + 2) * 8);
                                            c0542d0.k();
                                            if (i13 < i19) {
                                                if (c0542d0.v()) {
                                                    c0542d0.t(14);
                                                }
                                                if (f12 == 0 && c0542d0.v()) {
                                                    c0542d0.t(14);
                                                }
                                            }
                                            if (c0542d0.v()) {
                                                if (f7 == 0) {
                                                    c0542d0.t(5);
                                                    i14 = 0;
                                                    c6 = 0;
                                                    if (c0542d0.v()) {
                                                        c0542d0.t(5);
                                                        if (i13 == 2) {
                                                            c0542d0.t(4);
                                                            i13 = 2;
                                                        }
                                                        if (i13 >= 6) {
                                                            c0542d0.t(2);
                                                        }
                                                        if (c0542d0.v()) {
                                                            i16 = 8;
                                                            c0542d0.t(8);
                                                        } else {
                                                            i16 = 8;
                                                        }
                                                        if (i13 == 0 && c0542d0.v()) {
                                                            c0542d0.t(i16);
                                                        }
                                                        if (f11 < 3) {
                                                            c0542d0.s();
                                                        }
                                                    }
                                                    if (c6 == 0 && i14 != 3) {
                                                        c0542d0.s();
                                                    }
                                                    if (c6 != 2 && (i14 == 3 || c0542d0.v())) {
                                                        i15 = 6;
                                                        c0542d0.t(6);
                                                    } else {
                                                        i15 = 6;
                                                    }
                                                    if (!c0542d0.v() && c0542d0.f(i15) == 1 && c0542d0.f(8) == 1) {
                                                        str2 = "audio/eac3-joc";
                                                    } else {
                                                        str2 = "audio/eac3";
                                                    }
                                                    i10 = i12 * 256;
                                                    i6 = i26;
                                                } else {
                                                    for (int i27 = 0; i27 < i12; i27++) {
                                                        if (c0542d0.v()) {
                                                            c0542d0.t(5);
                                                        }
                                                    }
                                                }
                                            }
                                            i14 = f7;
                                            c6 = 0;
                                            if (c0542d0.v()) {
                                            }
                                            if (c6 == 0) {
                                                c0542d0.s();
                                            }
                                            if (c6 != 2) {
                                            }
                                            i15 = 6;
                                            if (!c0542d0.v()) {
                                            }
                                            str2 = "audio/eac3";
                                            i10 = i12 * 256;
                                            i6 = i26;
                                        }
                                        i19 = 2;
                                        if (i13 < i19) {
                                        }
                                        if (c0542d0.v()) {
                                        }
                                        i14 = f7;
                                        c6 = 0;
                                        if (c0542d0.v()) {
                                        }
                                        if (c6 == 0) {
                                        }
                                        if (c6 != 2) {
                                        }
                                        i15 = 6;
                                        if (!c0542d0.v()) {
                                        }
                                        str2 = "audio/eac3";
                                        i10 = i12 * 256;
                                        i6 = i26;
                                    }
                                }
                                i14 = f7;
                                if (c0542d0.v()) {
                                }
                                if (c6 == 0) {
                                }
                                if (c6 != 2) {
                                }
                                i15 = 6;
                                if (!c0542d0.v()) {
                                }
                                str2 = "audio/eac3";
                                i10 = i12 * 256;
                                i6 = i26;
                            } else {
                                c0542d0.t(32);
                                int f15 = c0542d0.f(2);
                                if (f15 != 3) {
                                    str = "audio/ac3";
                                } else {
                                    str = null;
                                }
                                int f16 = c0542d0.f(6);
                                i6 = GA.e[f16 / 2] * 1000;
                                f6 = GA.f(f15, f16);
                                c0542d0.t(8);
                                int f17 = c0542d0.f(3);
                                if ((f17 & 1) != 0 && f17 != 1) {
                                    i7 = 2;
                                    c0542d0.t(2);
                                } else {
                                    i7 = 2;
                                }
                                if ((f17 & 4) != 0) {
                                    c0542d0.t(i7);
                                }
                                if (f17 == i7) {
                                    c0542d0.t(i7);
                                }
                                if (f15 < 3) {
                                    i8 = iArr2[f15];
                                } else {
                                    i8 = -1;
                                }
                                i9 = iArr[f17] + (c0542d0.v() ? 1 : 0);
                                i10 = 1536;
                                str2 = str;
                                i11 = i8;
                            }
                            A0 a02 = this.f8519l;
                            if (a02 == null || i9 != a02.f7143z || i11 != a02.f7112A || !AbstractC1230sp.c(str2, a02.f7130m)) {
                                S s4 = new S();
                                s4.f10043a = this.f8514f;
                                s4.b(str2);
                                s4.f10065y = i9;
                                s4.f10066z = i11;
                                s4.f10046d = this.f8513d;
                                s4.f10047f = this.e;
                                s4.f10048h = i6;
                                if ("audio/ac3".equals(str2)) {
                                    s4.g = i6;
                                }
                                A0 a03 = new A0(s4);
                                this.f8519l = a03;
                                this.g.c(a03);
                            }
                            this.f8520m = f6;
                            this.f8518k = (i10 * 1000000) / this.f8519l.f7112A;
                            c0660fo2.i(0);
                            this.g.f(128, c0660fo2);
                            this.f8515h = 2;
                        }
                    }
                }
                return;
            default:
                K.w(this.g);
                while (c0660fo.n() > 0) {
                    int i28 = this.f8515h;
                    C0660fo c0660fo3 = this.f8512c;
                    boolean z10 = true;
                    if (i28 != 0) {
                        if (i28 != 1) {
                            int min3 = Math.min(c0660fo.n(), this.f8520m - this.f8516i);
                            this.g.f(min3, c0660fo);
                            int i29 = this.f8516i + min3;
                            this.f8516i = i29;
                            if (i29 == this.f8520m) {
                                if (this.f8521n == -9223372036854775807L) {
                                    z10 = false;
                                }
                                K.W(z10);
                                this.g.e(this.f8521n, 1, this.f8520m, 0, null);
                                this.f8521n += this.f8518k;
                                this.f8515h = 0;
                            }
                        } else {
                            byte[] bArr3 = c0660fo3.f12171a;
                            int min4 = Math.min(c0660fo.n(), 16 - this.f8516i);
                            c0660fo.e(bArr3, this.f8516i, min4);
                            int i30 = this.f8516i + min4;
                            this.f8516i = i30;
                            if (i30 == 16) {
                                C0542d0 c0542d02 = this.f8511b;
                                c0542d02.r(0);
                                I2.F b2 = AbstractC0821jb.b(c0542d02);
                                A0 a04 = this.f8519l;
                                int i31 = b2.f1553a;
                                if (a04 == null || a04.f7143z != 2 || i31 != a04.f7112A || !"audio/ac4".equals(a04.f7130m)) {
                                    S s5 = new S();
                                    s5.f10043a = this.f8514f;
                                    s5.b("audio/ac4");
                                    s5.f10065y = 2;
                                    s5.f10066z = i31;
                                    s5.f10046d = this.f8513d;
                                    s5.f10047f = this.e;
                                    A0 a05 = new A0(s5);
                                    this.f8519l = a05;
                                    this.g.c(a05);
                                }
                                this.f8520m = b2.f1554b;
                                this.f8518k = (b2.f1555c * 1000000) / this.f8519l.f7112A;
                                c0660fo3.i(0);
                                this.g.f(16, c0660fo3);
                                this.f8515h = 2;
                            }
                        }
                    } else {
                        while (c0660fo.n() > 0) {
                            if (!this.f8517j) {
                                if (c0660fo.u() == 172) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                this.f8517j = z7;
                            } else {
                                int u5 = c0660fo.u();
                                if (u5 == 172) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                this.f8517j = z8;
                                byte b6 = 64;
                                if (u5 != 64) {
                                    if (u5 == 65) {
                                        u5 = 65;
                                    }
                                }
                                this.f8515h = 1;
                                byte[] bArr4 = c0660fo3.f12171a;
                                bArr4[0] = -84;
                                if (u5 == 65) {
                                    b6 = 65;
                                }
                                bArr4[1] = b6;
                                this.f8516i = 2;
                            }
                        }
                    }
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void d(boolean z5) {
        int i6 = this.f8510a;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void e(H h6, C0850k3 c0850k3) {
        switch (this.f8510a) {
            case 0:
                c0850k3.b();
                c0850k3.c();
                this.f8514f = (String) c0850k3.e;
                c0850k3.c();
                this.g = h6.r(c0850k3.f12752c, 1);
                return;
            default:
                c0850k3.b();
                c0850k3.c();
                this.f8514f = (String) c0850k3.e;
                c0850k3.c();
                this.g = h6.r(c0850k3.f12752c, 1);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        switch (this.f8510a) {
            case 0:
                this.f8521n = j6;
                return;
            default:
                this.f8521n = j6;
                return;
        }
    }

    private final void b(boolean z5) {
    }

    private final void g(boolean z5) {
    }
}
