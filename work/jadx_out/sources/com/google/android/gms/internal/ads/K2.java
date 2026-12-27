package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class K2 implements M2 {

    /* renamed from: a, reason: collision with root package name */
    public final C0660fo f8986a;

    /* renamed from: c, reason: collision with root package name */
    public final String f8988c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8989d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC0455b0 f8990f;

    /* renamed from: h, reason: collision with root package name */
    public int f8991h;

    /* renamed from: i, reason: collision with root package name */
    public int f8992i;

    /* renamed from: j, reason: collision with root package name */
    public long f8993j;

    /* renamed from: k, reason: collision with root package name */
    public A0 f8994k;

    /* renamed from: l, reason: collision with root package name */
    public int f8995l;

    /* renamed from: m, reason: collision with root package name */
    public int f8996m;
    public int g = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f8999p = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f8987b = new AtomicInteger();

    /* renamed from: n, reason: collision with root package name */
    public int f8997n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f8998o = -1;

    public K2(String str, int i6, int i7) {
        this.f8986a = new C0660fo(new byte[i7]);
        this.f8988c = str;
        this.f8989d = i6;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        this.g = 0;
        this.f8991h = 0;
        this.f8992i = 0;
        this.f8999p = -9223372036854775807L;
        this.f8987b.set(0);
    }

    public final void b(C1241t c1241t) {
        int i6;
        S s4;
        int i7 = c1241t.f14181b;
        if (i7 != -2147483647 && (i6 = c1241t.f14182c) != -1) {
            A0 a02 = this.f8994k;
            String str = c1241t.f14180a;
            if (a02 == null || i6 != a02.f7143z || i7 != a02.f7112A || !str.equals(a02.f7130m)) {
                A0 a03 = this.f8994k;
                if (a03 == null) {
                    s4 = new S();
                } else {
                    s4 = new S(a03);
                }
                s4.f10043a = this.e;
                s4.b(str);
                s4.f10065y = i6;
                s4.f10066z = i7;
                s4.f10046d = this.f8988c;
                s4.f10047f = this.f8989d;
                A0 a04 = new A0(s4);
                this.f8994k = a04;
                this.f8990f.c(a04);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void c(C0660fo c0660fo) {
        int i6;
        int i7;
        boolean z5;
        int i8;
        byte b2;
        int i9;
        byte b6;
        int i10;
        int i11;
        byte b7;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        long j6;
        long j7;
        int i21;
        boolean z6;
        int i22;
        char c6;
        long j8;
        int i23;
        long j9;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28 = 4;
        K.w(this.f8990f);
        while (c0660fo.n() > 0) {
            int i29 = this.g;
            C0660fo c0660fo2 = this.f8986a;
            if (i29 == 0) {
                while (true) {
                    if (c0660fo.n() <= 0) {
                        break;
                    }
                    int i30 = this.f8992i << 8;
                    this.f8992i = i30;
                    int u4 = i30 | c0660fo.u();
                    this.f8992i = u4;
                    if (u4 == 2147385345 || u4 == -25230976 || u4 == 536864768 || u4 == -14745368) {
                        i6 = 1;
                    } else if (u4 == 1683496997 || u4 == 622876772) {
                        i6 = 2;
                    } else if (u4 == 1078008818 || u4 == -233094848) {
                        i6 = 3;
                    } else if (u4 == 1908687592 || u4 == -398277519) {
                        i6 = 4;
                    } else {
                        i6 = 0;
                    }
                    this.f8996m = i6;
                    if (i6 != 0) {
                        byte[] bArr = c0660fo2.f12171a;
                        bArr[0] = (byte) ((u4 >> 24) & 255);
                        bArr[1] = (byte) ((u4 >> 16) & 255);
                        bArr[2] = (byte) ((u4 >> 8) & 255);
                        bArr[3] = (byte) (u4 & 255);
                        this.f8991h = 4;
                        this.f8992i = 0;
                        if (i6 != 3 && i6 != 4) {
                            if (i6 == 1) {
                                this.g = 1;
                            } else {
                                this.g = 2;
                            }
                        } else {
                            this.g = 4;
                        }
                    }
                }
            } else if (i29 != 1) {
                if (i29 != 2) {
                    if (i29 != 3) {
                        if (i29 != i28) {
                            if (i29 != 5) {
                                int min = Math.min(c0660fo.n(), this.f8995l - this.f8991h);
                                this.f8990f.f(min, c0660fo);
                                int i31 = this.f8991h + min;
                                this.f8991h = i31;
                                if (i31 == this.f8995l) {
                                    if (this.f8999p != -9223372036854775807L) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    K.W(z6);
                                    InterfaceC0455b0 interfaceC0455b0 = this.f8990f;
                                    long j10 = this.f8999p;
                                    if (this.f8996m == i28) {
                                        i22 = 0;
                                    } else {
                                        i22 = 1;
                                    }
                                    interfaceC0455b0.e(j10, i22, this.f8995l, 0, null);
                                    this.f8999p += this.f8993j;
                                    this.g = 0;
                                }
                            } else if (g(c0660fo, c0660fo2.f12171a, this.f8998o)) {
                                AtomicInteger atomicInteger = this.f8987b;
                                byte[] bArr2 = c0660fo2.f12171a;
                                C0542d0 h6 = GA.h(bArr2);
                                int f6 = h6.f(32);
                                int g = GA.g(h6, GA.f8296k);
                                int i32 = g + 1;
                                if (f6 == 1078008818) {
                                    c6 = 1;
                                } else {
                                    c6 = 0;
                                }
                                if (c6 != 0) {
                                    if (h6.v()) {
                                        int i33 = g - 1;
                                        int i34 = bArr2[i33] << 8;
                                        int i35 = bArr2[g] & 255;
                                        int i36 = AbstractC1230sp.f14158a;
                                        char c7 = 65535;
                                        for (int i37 = 0; i37 < i33; i37++) {
                                            byte b8 = bArr2[i37];
                                            int[] iArr = AbstractC1230sp.f14167l;
                                            char c8 = (char) (iArr[(c7 >> '\f') ^ ((b8 & 255) >> 4)] ^ ((char) (c7 << 4)));
                                            c7 = (char) (((char) (c8 << 4)) ^ iArr[(b8 & 15) ^ (c8 >> '\f')]);
                                        }
                                        if ((((char) i34) | i35) == c7) {
                                            int f7 = h6.f(2);
                                            if (f7 != 0) {
                                                if (f7 != 1) {
                                                    if (f7 == 2) {
                                                        i26 = 384;
                                                    } else {
                                                        throw C1303ua.a(null, "Unsupported base duration index in DTS UHD header: " + f7);
                                                    }
                                                } else {
                                                    i26 = 480;
                                                }
                                                i25 = 3;
                                            } else {
                                                i25 = 3;
                                                i26 = 512;
                                            }
                                            int f8 = h6.f(i25) + 1;
                                            int f9 = h6.f(2);
                                            if (f9 != 0) {
                                                if (f9 != 1) {
                                                    if (f9 == 2) {
                                                        i27 = 48000;
                                                    } else {
                                                        throw C1303ua.a(null, "Unsupported clock rate index in DTS UHD header: " + f9);
                                                    }
                                                } else {
                                                    i27 = 44100;
                                                }
                                            } else {
                                                i27 = 32000;
                                            }
                                            if (h6.v()) {
                                                h6.t(36);
                                            }
                                            int f10 = i27 * (1 << h6.f(2));
                                            j8 = AbstractC1230sp.w(i26 * f8, 1000000L, i27, RoundingMode.FLOOR);
                                            i23 = f10;
                                        } else {
                                            throw C1303ua.a(null, "CRC check failed");
                                        }
                                    } else {
                                        throw C1303ua.b("Only supports full channel mask-based audio presentation");
                                    }
                                } else {
                                    j8 = -9223372036854775807L;
                                    i23 = -2147483647;
                                }
                                int i38 = 0;
                                for (char c9 = 0; c9 < c6; c9 = 1) {
                                    i38 += GA.g(h6, GA.f8297l);
                                }
                                for (int i39 = 0; i39 <= 0; i39++) {
                                    if (c6 != 0) {
                                        atomicInteger.set(GA.g(h6, GA.f8298m));
                                    }
                                    if (atomicInteger.get() != 0) {
                                        i24 = GA.g(h6, GA.f8299n);
                                    } else {
                                        i24 = 0;
                                    }
                                    i38 += i24;
                                }
                                int i40 = i32 + i38;
                                C1241t c1241t = new C1241t("audio/vnd.dts.uhd;profile=p2", 2, i23, i40, j8);
                                if (this.f8996m == 3) {
                                    b(c1241t);
                                }
                                this.f8995l = i40;
                                if (j8 == -9223372036854775807L) {
                                    j9 = 0;
                                } else {
                                    j9 = j8;
                                }
                                this.f8993j = j9;
                                c0660fo2.i(0);
                                this.f8990f.f(this.f8998o, c0660fo2);
                                this.g = 6;
                            } else {
                                continue;
                            }
                        } else if (g(c0660fo, c0660fo2.f12171a, 6)) {
                            C0542d0 h7 = GA.h(c0660fo2.f12171a);
                            h7.t(32);
                            int g5 = GA.g(h7, GA.f8300o) + 1;
                            this.f8998o = g5;
                            int i41 = this.f8991h;
                            if (i41 > g5) {
                                int i42 = i41 - g5;
                                this.f8991h = i41 - i42;
                                c0660fo.i(c0660fo.f12172b - i42);
                            }
                            this.g = 5;
                        }
                    } else if (g(c0660fo, c0660fo2.f12171a, this.f8997n)) {
                        C0542d0 h8 = GA.h(c0660fo2.f12171a);
                        h8.t(40);
                        int f11 = h8.f(2);
                        boolean v5 = h8.v();
                        if (true != v5) {
                            i15 = 16;
                        } else {
                            i15 = 20;
                        }
                        if (true != v5) {
                            i16 = 8;
                        } else {
                            i16 = 12;
                        }
                        h8.t(i16);
                        int f12 = h8.f(i15) + 1;
                        boolean v6 = h8.v();
                        if (v6) {
                            i18 = h8.f(2);
                            int f13 = h8.f(3) + 1;
                            if (h8.v()) {
                                h8.t(36);
                            }
                            int f14 = h8.f(3) + 1;
                            int f15 = h8.f(3) + 1;
                            if (f14 == 1 && f15 == 1) {
                                int i43 = f11 + 1;
                                int f16 = h8.f(i43);
                                for (int i44 = 0; i44 < i43; i44++) {
                                    if (((f16 >> i44) & 1) == 1) {
                                        h8.t(8);
                                    }
                                }
                                i17 = f13 * 512;
                                if (h8.v()) {
                                    h8.t(2);
                                    int f17 = (h8.f(2) + 1) << 2;
                                    int f18 = h8.f(2) + 1;
                                    for (int i45 = 0; i45 < f18; i45++) {
                                        h8.t(f17);
                                    }
                                }
                            } else {
                                throw C1303ua.b("Multiple audio presentations or assets not supported");
                            }
                        } else {
                            i17 = 0;
                            i18 = -1;
                        }
                        h8.t(i15);
                        h8.t(12);
                        if (v6) {
                            if (h8.v()) {
                                h8.t(4);
                            }
                            if (h8.v()) {
                                h8.t(24);
                            }
                            if (h8.v()) {
                                h8.u(h8.f(10) + 1);
                            }
                            h8.t(5);
                            int i46 = GA.f8295j[h8.f(4)];
                            i19 = h8.f(8) + 1;
                            i20 = i46;
                        } else {
                            i19 = -1;
                            i20 = -2147483647;
                        }
                        if (v6) {
                            if (i18 != 0) {
                                if (i18 != 1) {
                                    if (i18 == 2) {
                                        i21 = 48000;
                                    } else {
                                        throw C1303ua.a(null, "Unsupported reference clock code in DTS HD header: " + i18);
                                    }
                                } else {
                                    i21 = 44100;
                                }
                            } else {
                                i21 = 32000;
                            }
                            j6 = AbstractC1230sp.w(i17, 1000000L, i21, RoundingMode.FLOOR);
                        } else {
                            j6 = -9223372036854775807L;
                        }
                        b(new C1241t("audio/vnd.dts.hd;profile=lbr", i19, i20, f12, j6));
                        this.f8995l = f12;
                        if (j6 == -9223372036854775807L) {
                            j7 = 0;
                        } else {
                            j7 = j6;
                        }
                        this.f8993j = j7;
                        c0660fo2.i(0);
                        this.f8990f.f(this.f8997n, c0660fo2);
                        this.g = 6;
                    }
                } else if (g(c0660fo, c0660fo2.f12171a, 7)) {
                    C0542d0 h9 = GA.h(c0660fo2.f12171a);
                    h9.t(42);
                    if (true != h9.v()) {
                        i14 = 8;
                    } else {
                        i14 = 12;
                    }
                    this.f8997n = h9.f(i14) + 1;
                    this.g = 3;
                }
            } else if (g(c0660fo, c0660fo2.f12171a, 18)) {
                byte[] bArr3 = c0660fo2.f12171a;
                if (this.f8994k == null) {
                    String str = this.e;
                    C0542d0 h10 = GA.h(bArr3);
                    h10.t(60);
                    int i47 = GA.g[h10.f(6)];
                    int i48 = GA.f8293h[h10.f(4)];
                    int f19 = h10.f(5);
                    if (f19 >= 29) {
                        i12 = -1;
                    } else {
                        i12 = (GA.f8294i[f19] * 1000) / 2;
                    }
                    h10.t(10);
                    if (h10.f(2) > 0) {
                        i13 = 1;
                    } else {
                        i13 = 0;
                    }
                    int i49 = i47 + i13;
                    S s4 = new S();
                    s4.f10043a = str;
                    s4.b("audio/vnd.dts");
                    s4.g = i12;
                    s4.f10065y = i49;
                    s4.f10066z = i48;
                    s4.f10055o = null;
                    s4.f10046d = this.f8988c;
                    s4.f10047f = this.f8989d;
                    A0 a02 = new A0(s4);
                    this.f8994k = a02;
                    this.f8990f.c(a02);
                }
                byte b9 = bArr3[0];
                if (b9 != -2) {
                    if (b9 != -1) {
                        if (b9 != 31) {
                            i7 = (((bArr3[5] & 3) << 12) | ((bArr3[6] & 255) << 4) | ((bArr3[7] & 240) >> 4)) + 1;
                            z5 = false;
                        } else {
                            i10 = (bArr3[6] & 3) << 12;
                            i11 = (bArr3[7] & 255) << 4;
                            b7 = bArr3[8];
                        }
                    } else {
                        i10 = (bArr3[7] & 3) << 12;
                        i11 = (bArr3[6] & 255) << 4;
                        b7 = bArr3[9];
                    }
                    i7 = (i10 | i11 | ((b7 & 60) >> 2)) + 1;
                    z5 = true;
                } else {
                    i7 = (((bArr3[4] & 3) << 12) | ((bArr3[7] & 255) << 4) | ((bArr3[6] & 240) >> 4)) + 1;
                    z5 = false;
                }
                if (z5) {
                    i7 = (i7 * 16) / 14;
                }
                this.f8995l = i7;
                if (b9 != -2) {
                    if (b9 != -1) {
                        if (b9 != 31) {
                            i8 = (bArr3[4] & 1) << 6;
                            b2 = bArr3[5];
                        } else {
                            i8 = (bArr3[5] & 7) << 4;
                            b6 = bArr3[6];
                        }
                    } else {
                        i8 = (bArr3[4] & 7) << 4;
                        b6 = bArr3[7];
                    }
                    i9 = b6 & 60;
                    this.f8993j = At.q(AbstractC1230sp.v(this.f8994k.f7112A, (((i9 >> 2) | i8) + 1) * 32));
                    c0660fo2.i(0);
                    this.f8990f.f(18, c0660fo2);
                    this.g = 6;
                } else {
                    i8 = (bArr3[5] & 1) << 6;
                    b2 = bArr3[4];
                }
                i9 = b2 & 252;
                this.f8993j = At.q(AbstractC1230sp.v(this.f8994k.f7112A, (((i9 >> 2) | i8) + 1) * 32));
                c0660fo2.i(0);
                this.f8990f.f(18, c0660fo2);
                this.g = 6;
            }
            i28 = 4;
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
        this.f8990f = h6.r(c0850k3.f12752c, 1);
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        this.f8999p = j6;
    }

    public final boolean g(C0660fo c0660fo, byte[] bArr, int i6) {
        int min = Math.min(c0660fo.n(), i6 - this.f8991h);
        c0660fo.e(bArr, this.f8991h, min);
        int i7 = this.f8991h + min;
        this.f8991h = i7;
        if (i7 == i6) {
            return true;
        }
        return false;
    }
}
