package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Y2 implements M2 {
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC0455b0 f10990f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10992i;

    /* renamed from: k, reason: collision with root package name */
    public int f10994k;

    /* renamed from: l, reason: collision with root package name */
    public int f10995l;

    /* renamed from: n, reason: collision with root package name */
    public int f10997n;

    /* renamed from: o, reason: collision with root package name */
    public int f10998o;

    /* renamed from: s, reason: collision with root package name */
    public int f11002s;

    /* renamed from: u, reason: collision with root package name */
    public boolean f11004u;

    /* renamed from: d, reason: collision with root package name */
    public int f10989d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C0660fo f10986a = new C0660fo(2, new byte[15]);

    /* renamed from: b, reason: collision with root package name */
    public final C0542d0 f10987b = new C0542d0();

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f10988c = new C0660fo();

    /* renamed from: p, reason: collision with root package name */
    public final Z2 f10999p = new Object();

    /* renamed from: q, reason: collision with root package name */
    public int f11000q = -2147483647;

    /* renamed from: r, reason: collision with root package name */
    public int f11001r = -1;

    /* renamed from: t, reason: collision with root package name */
    public long f11003t = -1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10993j = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10996m = true;
    public double g = -9.223372036854776E18d;

    /* renamed from: h, reason: collision with root package name */
    public double f10991h = -9.223372036854776E18d;

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        this.f10989d = 0;
        this.f10995l = 0;
        this.f10986a.f(2);
        this.f10997n = 0;
        this.f10998o = 0;
        this.f11000q = -2147483647;
        this.f11001r = -1;
        this.f11002s = 0;
        this.f11003t = -1L;
        this.f11004u = false;
        this.f10992i = false;
        this.f10996m = true;
        this.f10993j = true;
        this.g = -9.223372036854776E18d;
        this.f10991h = -9.223372036854776E18d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:114:0x0298. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x042b  */
    @Override // com.google.android.gms.internal.ads.M2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C0660fo c0660fo) {
        boolean z5;
        long j6;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        char c6;
        byte[] bArr;
        long j7;
        long j8;
        Iu iu;
        int i11;
        int i12;
        char c7;
        int i13 = 4;
        int i14 = 8;
        int i15 = 1;
        K.w(this.f10990f);
        while (c0660fo.n() > 0) {
            int i16 = this.f10989d;
            if (i16 != 0) {
                C0660fo c0660fo2 = this.f10988c;
                Z2 z22 = this.f10999p;
                if (i16 != i15) {
                    int i17 = z22.f11105a;
                    if (i17 == i15 || i17 == 17) {
                        int i18 = c0660fo.f12172b;
                        int min = Math.min(c0660fo.n(), c0660fo2.n());
                        c0660fo.e(c0660fo2.f12171a, c0660fo2.f12172b, min);
                        c0660fo2.j(min);
                        c0660fo.i(i18);
                    }
                    int min2 = Math.min(c0660fo.n(), z22.f11107c - this.f10997n);
                    this.f10990f.f(min2, c0660fo);
                    int i19 = this.f10997n + min2;
                    this.f10997n = i19;
                    if (i19 != z22.f11107c) {
                        continue;
                    } else {
                        int i20 = z22.f11105a;
                        if (i20 == i15) {
                            byte[] bArr2 = c0660fo2.f12171a;
                            C0542d0 c0542d0 = new C0542d0(bArr2.length, bArr2);
                            int f6 = c0542d0.f(i14);
                            int f7 = c0542d0.f(5);
                            if (f7 == 31) {
                                i9 = c0542d0.f(24);
                            } else {
                                switch (f7) {
                                    case 0:
                                        i9 = 96000;
                                        break;
                                    case 1:
                                        i9 = 88200;
                                        break;
                                    case 2:
                                        i9 = 64000;
                                        break;
                                    case 3:
                                        i9 = 48000;
                                        break;
                                    case 4:
                                        i9 = 44100;
                                        break;
                                    case 5:
                                        i9 = 32000;
                                        break;
                                    case 6:
                                        i9 = 24000;
                                        break;
                                    case 7:
                                        i9 = 22050;
                                        break;
                                    case 8:
                                        i9 = 16000;
                                        break;
                                    case 9:
                                        i9 = 12000;
                                        break;
                                    case 10:
                                        i9 = 11025;
                                        break;
                                    case 11:
                                        i9 = 8000;
                                        break;
                                    case 12:
                                        i9 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw C1303ua.b("Unsupported sampling rate index " + f7);
                                    case 15:
                                        i9 = 57600;
                                        break;
                                    case 16:
                                        i9 = 51200;
                                        break;
                                    case 17:
                                        i9 = 40000;
                                        break;
                                    case 18:
                                        i9 = 38400;
                                        break;
                                    case 19:
                                        i9 = 34150;
                                        break;
                                    case 20:
                                        i9 = 28800;
                                        break;
                                    case C0898l7.zzm /* 21 */:
                                        i9 = 25600;
                                        break;
                                    case 22:
                                        i9 = 20000;
                                        break;
                                    case 23:
                                        i9 = 19200;
                                        break;
                                    case 24:
                                        i9 = 17075;
                                        break;
                                    case 25:
                                        i9 = 14400;
                                        break;
                                    case 26:
                                        i9 = 12800;
                                        break;
                                    case 27:
                                        i9 = 9600;
                                        break;
                                }
                            }
                            int f8 = c0542d0.f(3);
                            if (f8 != 0) {
                                if (f8 != i15) {
                                    if (f8 != 2 && f8 != 3) {
                                        if (f8 == i13) {
                                            i10 = 4096;
                                        } else {
                                            throw C1303ua.b("Unsupported coreSbrFrameLengthIndex " + f8);
                                        }
                                    } else {
                                        i10 = 2048;
                                    }
                                } else {
                                    i10 = 1024;
                                }
                            } else {
                                i10 = 768;
                            }
                            if (f8 != 0 && f8 != i15) {
                                if (f8 != 2) {
                                    if (f8 != 3) {
                                        if (f8 == i13) {
                                            c6 = 1;
                                        } else {
                                            throw C1303ua.b("Unsupported coreSbrFrameLengthIndex " + f8);
                                        }
                                    } else {
                                        c6 = 3;
                                    }
                                } else {
                                    c6 = 2;
                                }
                            } else {
                                c6 = 0;
                            }
                            c0542d0.t(2);
                            K.R(c0542d0);
                            int f9 = c0542d0.f(5);
                            int i21 = 0;
                            int i22 = 0;
                            while (true) {
                                int i23 = 16;
                                if (i21 < f9 + 1) {
                                    int f10 = c0542d0.f(3);
                                    i22 = K.y(c0542d0, 5, i14, 16) + 1 + i22;
                                    if ((f10 == 0 || f10 == 2) && c0542d0.v()) {
                                        K.R(c0542d0);
                                    }
                                    i21++;
                                } else {
                                    int y5 = K.y(c0542d0, i13, i14, 16) + 1;
                                    c0542d0.s();
                                    int i24 = 0;
                                    while (true) {
                                        double d6 = 2.0d;
                                        if (i24 < y5) {
                                            int f11 = c0542d0.f(2);
                                            if (f11 != 0) {
                                                if (f11 != 1) {
                                                    if (f11 == 3) {
                                                        K.y(c0542d0, i13, i14, i23);
                                                        int y6 = K.y(c0542d0, i13, i14, i23);
                                                        if (c0542d0.v()) {
                                                            K.y(c0542d0, i14, i23, 0);
                                                        }
                                                        c0542d0.s();
                                                        if (y6 > 0) {
                                                            c0542d0.t(y6 * 8);
                                                        }
                                                    }
                                                    i11 = i9;
                                                } else {
                                                    c0542d0.t(3);
                                                    boolean v5 = c0542d0.v();
                                                    if (v5) {
                                                        c0542d0.t(13);
                                                    }
                                                    if (v5) {
                                                        c0542d0.s();
                                                    }
                                                    if (c6 > 0) {
                                                        K.L(c0542d0);
                                                        i12 = c0542d0.f(2);
                                                        c7 = c6;
                                                    } else {
                                                        i12 = 0;
                                                        c7 = 0;
                                                    }
                                                    if (i12 > 0) {
                                                        c0542d0.t(6);
                                                        int f12 = c0542d0.f(2);
                                                        c0542d0.t(i13);
                                                        if (c0542d0.v()) {
                                                            c0542d0.t(5);
                                                        }
                                                        if (i12 == 2 || i12 == 3) {
                                                            c0542d0.t(6);
                                                        }
                                                        if (f12 == 2) {
                                                            c0542d0.s();
                                                        }
                                                    }
                                                    i11 = i9;
                                                    int floor = ((int) Math.floor(Math.log(i22 - 1) / Math.log(2.0d))) + 1;
                                                    int f13 = c0542d0.f(2);
                                                    if (f13 > 0 && c0542d0.v()) {
                                                        c0542d0.t(floor);
                                                    }
                                                    if (c0542d0.v()) {
                                                        c0542d0.t(floor);
                                                    }
                                                    if (c7 == 0 && f13 == 0) {
                                                        c0542d0.s();
                                                    }
                                                }
                                            } else {
                                                i11 = i9;
                                                c0542d0.t(3);
                                                if (c0542d0.v()) {
                                                    c0542d0.t(13);
                                                }
                                                if (c6 > 0) {
                                                    K.L(c0542d0);
                                                }
                                            }
                                            i24++;
                                            i9 = i11;
                                            i13 = 4;
                                            i14 = 8;
                                            i23 = 16;
                                        } else {
                                            int i25 = i9;
                                            if (c0542d0.v()) {
                                                int i26 = 8;
                                                int i27 = 4;
                                                int y7 = K.y(c0542d0, 2, 4, 8) + 1;
                                                int i28 = 0;
                                                bArr = null;
                                                while (i28 < y7) {
                                                    int y8 = K.y(c0542d0, i27, i26, 16);
                                                    int y9 = K.y(c0542d0, i27, i26, 16);
                                                    if (y8 == 7) {
                                                        int f14 = c0542d0.f(i27) + 1;
                                                        c0542d0.t(i27);
                                                        byte[] bArr3 = new byte[f14];
                                                        for (int i29 = 0; i29 < f14; i29++) {
                                                            bArr3[i29] = (byte) c0542d0.f(i26);
                                                        }
                                                        bArr = bArr3;
                                                    } else {
                                                        c0542d0.t(y9 * 8);
                                                    }
                                                    i28++;
                                                    i26 = 8;
                                                    i27 = 4;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (i25) {
                                                case 14700:
                                                case 16000:
                                                    d6 = 3.0d;
                                                    this.f11000q = (int) (i25 * d6);
                                                    this.f11001r = (int) (i10 * d6);
                                                    j7 = this.f11003t;
                                                    j8 = z22.f11106b;
                                                    if (j7 != j8) {
                                                        this.f11003t = j8;
                                                        String str = "mhm1";
                                                        if (f6 != -1) {
                                                            str = "mhm1".concat(String.format(".%02X", Integer.valueOf(f6)));
                                                        }
                                                        if (bArr != null && bArr.length > 0) {
                                                            iu = AbstractC1191ru.p(AbstractC1230sp.f14162f, bArr);
                                                        } else {
                                                            iu = null;
                                                        }
                                                        S s4 = new S();
                                                        s4.f10043a = this.e;
                                                        s4.b("audio/mhm1");
                                                        s4.f10066z = this.f11000q;
                                                        s4.f10049i = str;
                                                        s4.f10054n = iu;
                                                        this.f10990f.c(new A0(s4));
                                                    }
                                                    i7 = 1;
                                                    this.f11004u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.f11000q = (int) (i25 * d6);
                                                    this.f11001r = (int) (i10 * d6);
                                                    j7 = this.f11003t;
                                                    j8 = z22.f11106b;
                                                    if (j7 != j8) {
                                                    }
                                                    i7 = 1;
                                                    this.f11004u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d6 = 1.5d;
                                                    this.f11000q = (int) (i25 * d6);
                                                    this.f11001r = (int) (i10 * d6);
                                                    j7 = this.f11003t;
                                                    j8 = z22.f11106b;
                                                    if (j7 != j8) {
                                                    }
                                                    i7 = 1;
                                                    this.f11004u = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d6 = 1.0d;
                                                    this.f11000q = (int) (i25 * d6);
                                                    this.f11001r = (int) (i10 * d6);
                                                    j7 = this.f11003t;
                                                    j8 = z22.f11106b;
                                                    if (j7 != j8) {
                                                    }
                                                    i7 = 1;
                                                    this.f11004u = true;
                                                    break;
                                                default:
                                                    throw C1303ua.b("Unsupported sampling rate " + i25);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i20 == 17) {
                                byte[] bArr4 = c0660fo2.f12171a;
                                C0542d0 c0542d02 = new C0542d0(bArr4.length, bArr4);
                                if (c0542d02.v()) {
                                    c0542d02.t(2);
                                    i8 = c0542d02.f(13);
                                } else {
                                    i8 = 0;
                                }
                                this.f11002s = i8;
                            } else if (i20 == 2) {
                                if (this.f11004u) {
                                    this.f10993j = false;
                                    i6 = 1;
                                } else {
                                    i6 = 0;
                                }
                                int i30 = this.f11001r - this.f11002s;
                                double d7 = this.f11000q;
                                long round = Math.round(this.g);
                                if (this.f10992i) {
                                    this.f10992i = false;
                                    this.g = this.f10991h;
                                } else {
                                    this.g += (i30 * 1000000.0d) / d7;
                                }
                                this.f10990f.e(round, i6, this.f10998o, 0, null);
                                this.f11004u = false;
                                this.f11002s = 0;
                                this.f10998o = 0;
                            }
                            i7 = 1;
                        }
                        this.f10989d = i7;
                    }
                } else {
                    int n2 = c0660fo.n();
                    C0660fo c0660fo3 = this.f10986a;
                    int min3 = Math.min(n2, c0660fo3.n());
                    c0660fo.e(c0660fo3.f12171a, c0660fo3.f12172b, min3);
                    c0660fo3.j(min3);
                    if (c0660fo3.n() == 0) {
                        int i31 = c0660fo3.f12173c;
                        byte[] bArr5 = c0660fo3.f12171a;
                        C0542d0 c0542d03 = this.f10987b;
                        c0542d03.f11680b = bArr5;
                        c0542d03.f11681c = 0;
                        c0542d03.f11682d = 0;
                        c0542d03.e = i31;
                        c0542d03.c();
                        int y10 = K.y(c0542d03, 3, 8, 8);
                        z22.f11105a = y10;
                        if (y10 != -1) {
                            if (Math.max(Math.max(2, 8), 32) <= 63) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            K.M(z5);
                            At.d(At.d(3L, 255L), 4294967296L);
                            if (c0542d03.a() >= 2) {
                                long i32 = c0542d03.i(2);
                                if (i32 == 3) {
                                    if (c0542d03.a() >= 8) {
                                        long i33 = c0542d03.i(8);
                                        long j9 = i33 + 3;
                                        if (i33 == 255) {
                                            if (c0542d03.a() >= 32) {
                                                i32 = c0542d03.i(32) + j9;
                                            }
                                        } else {
                                            i32 = j9;
                                        }
                                    }
                                }
                                j6 = i32;
                                z22.f11106b = j6;
                                if (j6 != -1) {
                                    if (j6 <= 16) {
                                        if (j6 == 0) {
                                            int i34 = z22.f11105a;
                                            if (i34 != 1) {
                                                if (i34 != 2) {
                                                    if (i34 == 17) {
                                                        throw C1303ua.a(null, "AudioTruncation packet with invalid packet label 0");
                                                    }
                                                } else {
                                                    throw C1303ua.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                                }
                                            } else {
                                                throw C1303ua.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                            }
                                        }
                                        int y11 = K.y(c0542d03, 11, 24, 24);
                                        z22.f11107c = y11;
                                        if (y11 != -1) {
                                            this.f10997n = 0;
                                            this.f10998o = y11 + i31 + this.f10998o;
                                            c0660fo3.i(0);
                                            this.f10990f.f(c0660fo3.f12173c, c0660fo3);
                                            c0660fo3.f(2);
                                            c0660fo2.f(z22.f11107c);
                                            this.f10996m = true;
                                            this.f10989d = 2;
                                        }
                                    } else {
                                        throw C1303ua.b("Contains sub-stream with an invalid packet label " + j6);
                                    }
                                }
                            }
                            j6 = -1;
                            z22.f11106b = j6;
                            if (j6 != -1) {
                            }
                        }
                        int i35 = c0660fo3.f12173c;
                        if (i35 < 15) {
                            c0660fo3.h(i35 + 1);
                        }
                    }
                    this.f10996m = false;
                }
            } else {
                int i36 = this.f10994k;
                if ((i36 & 2) == 0) {
                    c0660fo.i(c0660fo.f12173c);
                } else {
                    if ((i36 & 4) != 0) {
                        this.f10989d = 1;
                    }
                    while (c0660fo.n() > 0) {
                        int i37 = this.f10995l << 8;
                        this.f10995l = i37;
                        int u4 = i37 | c0660fo.u();
                        this.f10995l = u4;
                        if ((u4 & 16777215) == 12583333) {
                            c0660fo.i(c0660fo.f12172b - 3);
                            this.f10995l = 0;
                            this.f10989d = 1;
                        }
                    }
                }
            }
            i13 = 4;
            i14 = 8;
            i15 = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void d(boolean z5) {
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void e(H h6, C0850k3 c0850k3) {
        c0850k3.b();
        c0850k3.c();
        this.e = (String) c0850k3.e;
        c0850k3.c();
        this.f10990f = h6.r(c0850k3.f12752c, 1);
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        this.f10994k = i6;
        if (!this.f10993j && (this.f10998o != 0 || !this.f10996m)) {
            this.f10992i = true;
        }
        if (j6 != -9223372036854775807L) {
            double d6 = j6;
            if (this.f10992i) {
                this.f10991h = d6;
            } else {
                this.g = d6;
            }
        }
    }
}
