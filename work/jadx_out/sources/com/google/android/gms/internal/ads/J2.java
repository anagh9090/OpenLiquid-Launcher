package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class J2 implements M2 {

    /* renamed from: w, reason: collision with root package name */
    public static final byte[] f8812w = {73, 68, 51};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8813a;

    /* renamed from: d, reason: collision with root package name */
    public final String f8816d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public String f8817f;
    public InterfaceC0455b0 g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC0455b0 f8818h;

    /* renamed from: l, reason: collision with root package name */
    public boolean f8822l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8823m;

    /* renamed from: p, reason: collision with root package name */
    public int f8826p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f8827q;

    /* renamed from: s, reason: collision with root package name */
    public int f8829s;

    /* renamed from: u, reason: collision with root package name */
    public InterfaceC0455b0 f8831u;

    /* renamed from: v, reason: collision with root package name */
    public long f8832v;

    /* renamed from: b, reason: collision with root package name */
    public final C0542d0 f8814b = new C0542d0(7, new byte[7]);

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f8815c = new C0660fo(Arrays.copyOf(f8812w, 10));

    /* renamed from: i, reason: collision with root package name */
    public int f8819i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f8820j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f8821k = 256;

    /* renamed from: n, reason: collision with root package name */
    public int f8824n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f8825o = -1;

    /* renamed from: r, reason: collision with root package name */
    public long f8828r = -9223372036854775807L;

    /* renamed from: t, reason: collision with root package name */
    public long f8830t = -9223372036854775807L;

    public J2(int i6, String str, boolean z5) {
        this.f8813a = z5;
        this.f8816d = str;
        this.e = i6;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        this.f8830t = -9223372036854775807L;
        this.f8823m = false;
        this.f8819i = 0;
        this.f8820j = 0;
        this.f8821k = 256;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02fe  */
    @Override // com.google.android.gms.internal.ads.M2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C0660fo c0660fo) {
        boolean z5;
        int i6;
        int i7;
        byte b2;
        int i8;
        int i9;
        boolean z6;
        int i10;
        boolean z7 = 0;
        int i11 = -1;
        int i12 = 2;
        boolean z8 = 1;
        this.g.getClass();
        int i13 = AbstractC1230sp.f14158a;
        while (c0660fo.n() > 0) {
            int i14 = this.f8819i;
            C0542d0 c0542d0 = this.f8814b;
            int i15 = 4;
            C0660fo c0660fo2 = this.f8815c;
            if (i14 != 0) {
                if (i14 != z8) {
                    if (i14 != i12) {
                        if (i14 != 3) {
                            int min = Math.min(c0660fo.n(), this.f8829s - this.f8820j);
                            this.f8831u.f(min, c0660fo);
                            int i16 = this.f8820j + min;
                            this.f8820j = i16;
                            if (i16 == this.f8829s) {
                                if (this.f8830t != -9223372036854775807L) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                K.W(z5);
                                this.f8831u.e(this.f8830t, 1, this.f8829s, 0, null);
                                this.f8830t += this.f8832v;
                                this.f8819i = z7 ? 1 : 0;
                                this.f8820j = z7 ? 1 : 0;
                                this.f8821k = 256;
                            }
                        } else {
                            if (z8 != this.f8822l) {
                                i6 = 5;
                            } else {
                                i6 = 7;
                            }
                            byte[] bArr = c0542d0.f11680b;
                            int min2 = Math.min(c0660fo.n(), i6 - this.f8820j);
                            c0660fo.e(bArr, this.f8820j, min2);
                            int i17 = this.f8820j + min2;
                            this.f8820j = i17;
                            if (i17 == i6) {
                                c0542d0.r(z7 ? 1 : 0);
                                if (!this.f8827q) {
                                    int f6 = c0542d0.f(i12) + (z8 ? 1 : 0);
                                    if (f6 != i12) {
                                        AbstractC0821jb.x("Detected audio object type: " + f6 + ", but assuming AAC LC.");
                                    }
                                    c0542d0.t(5);
                                    int f7 = c0542d0.f(3);
                                    int i18 = this.f8825o;
                                    byte b6 = (byte) (((i18 >> 1) & 7) | 16);
                                    byte b7 = (byte) (((f7 << 3) & 120) | ((i18 << 7) & 128));
                                    byte[] bArr2 = new byte[i12];
                                    bArr2[z7 ? 1 : 0] = b6;
                                    bArr2[z8 ? 1 : 0] = b7;
                                    C1241t g = AbstractC0821jb.g(new C0542d0(i12, bArr2), z7);
                                    S s4 = new S();
                                    s4.f10043a = this.f8817f;
                                    s4.b("audio/mp4a-latm");
                                    s4.f10049i = g.f14180a;
                                    s4.f10065y = g.f14182c;
                                    s4.f10066z = g.f14181b;
                                    s4.f10054n = Collections.singletonList(bArr2);
                                    s4.f10046d = this.f8816d;
                                    s4.f10047f = this.e;
                                    A0 a02 = new A0(s4);
                                    this.f8828r = 1024000000 / a02.f7112A;
                                    this.g.c(a02);
                                    this.f8827q = z8;
                                } else {
                                    c0542d0.t(10);
                                }
                                c0542d0.t(4);
                                int f8 = c0542d0.f(13);
                                int i19 = f8 - 7;
                                if (this.f8822l) {
                                    i19 = f8 - 9;
                                }
                                InterfaceC0455b0 interfaceC0455b0 = this.g;
                                long j6 = this.f8828r;
                                this.f8819i = 4;
                                this.f8820j = z7 ? 1 : 0;
                                this.f8831u = interfaceC0455b0;
                                this.f8832v = j6;
                                this.f8829s = i19;
                            }
                        }
                    } else {
                        byte[] bArr3 = c0660fo2.f12171a;
                        int min3 = Math.min(c0660fo.n(), 10 - this.f8820j);
                        c0660fo.e(bArr3, this.f8820j, min3);
                        int i20 = this.f8820j + min3;
                        this.f8820j = i20;
                        if (i20 == 10) {
                            this.f8818h.f(10, c0660fo2);
                            c0660fo2.i(6);
                            InterfaceC0455b0 interfaceC0455b02 = this.f8818h;
                            int t5 = c0660fo2.t() + 10;
                            this.f8819i = 4;
                            this.f8820j = 10;
                            this.f8831u = interfaceC0455b02;
                            this.f8832v = 0L;
                            this.f8829s = t5;
                        }
                    }
                } else if (c0660fo.n() != 0) {
                    c0542d0.f11680b[z7 ? 1 : 0] = c0660fo.f12171a[c0660fo.f12172b];
                    c0542d0.r(i12);
                    int f9 = c0542d0.f(4);
                    int i21 = this.f8825o;
                    if (i21 != i11 && f9 != i21) {
                        this.f8823m = z7;
                        this.f8819i = z7 ? 1 : 0;
                        this.f8820j = z7 ? 1 : 0;
                        this.f8821k = 256;
                    } else {
                        if (!this.f8823m) {
                            this.f8823m = z8;
                            this.f8824n = this.f8826p;
                            this.f8825o = f9;
                        }
                        this.f8819i = 3;
                        this.f8820j = z7 ? 1 : 0;
                    }
                }
            } else {
                byte[] bArr4 = c0660fo.f12171a;
                int i22 = c0660fo.f12172b;
                int i23 = c0660fo.f12173c;
                int i24 = z7;
                int i25 = z8;
                while (true) {
                    if (i22 < i23) {
                        i7 = i22 + 1;
                        b2 = bArr4[i22];
                        int i26 = b2 & 255;
                        if (this.f8821k == 512 && (((((byte) i26) & 255) | 65280) & 65526) == 65520) {
                            if (!this.f8823m) {
                                int i27 = i22 - 1;
                                c0660fo.i(i22);
                                byte[] bArr5 = c0542d0.f11680b;
                                if (c0660fo.n() >= i25) {
                                    c0660fo.e(bArr5, i24, i25);
                                    c0542d0.r(i15);
                                    int f10 = c0542d0.f(i25);
                                    int i28 = this.f8824n;
                                    if (i28 == -1 || f10 == i28) {
                                        if (this.f8825o != -1) {
                                            byte[] bArr6 = c0542d0.f11680b;
                                            if (c0660fo.n() < i25) {
                                                break;
                                            }
                                            c0660fo.e(bArr6, i24, i25);
                                            c0542d0.r(2);
                                            i10 = 4;
                                            if (c0542d0.f(4) == this.f8825o) {
                                                c0660fo.i(i7);
                                            }
                                        } else {
                                            i10 = 4;
                                        }
                                        byte[] bArr7 = c0542d0.f11680b;
                                        if (c0660fo.n() >= i10) {
                                            c0660fo.e(bArr7, i24, i10);
                                            c0542d0.r(14);
                                            int f11 = c0542d0.f(13);
                                            if (f11 >= 7) {
                                                byte[] bArr8 = c0660fo.f12171a;
                                                int i29 = c0660fo.f12173c;
                                                int i30 = i27 + f11;
                                                if (i30 >= i29) {
                                                    break;
                                                }
                                                byte b8 = bArr8[i30];
                                                if (b8 == -1) {
                                                    int i31 = i30 + 1;
                                                    if (i31 == i29) {
                                                        break;
                                                    }
                                                    byte b9 = bArr8[i31];
                                                    if ((((b9 & 255) | 65280) & 65526) == 65520 && ((b9 & 8) >> 3) == f10) {
                                                        break;
                                                    }
                                                    int i32 = this.f8821k;
                                                    i8 = i32 | i26;
                                                    if (i8 != 329) {
                                                        if (i8 != 511) {
                                                            if (i8 != 836) {
                                                                if (i8 != 1075) {
                                                                    if (i32 != 256) {
                                                                        this.f8821k = 256;
                                                                        i24 = 0;
                                                                        i25 = 1;
                                                                        i15 = 4;
                                                                    } else {
                                                                        i22 = i7;
                                                                        i24 = 0;
                                                                        i25 = 1;
                                                                        i15 = 4;
                                                                    }
                                                                } else {
                                                                    this.f8819i = 2;
                                                                    this.f8820j = 3;
                                                                    this.f8829s = 0;
                                                                    c0660fo2.i(0);
                                                                    c0660fo.i(i7);
                                                                    break;
                                                                }
                                                            } else {
                                                                i9 = 1024;
                                                            }
                                                        } else {
                                                            i9 = 512;
                                                        }
                                                    } else {
                                                        i9 = 768;
                                                    }
                                                    this.f8821k = i9;
                                                    i22 = i7;
                                                    i24 = 0;
                                                    i25 = 1;
                                                    i15 = 4;
                                                } else {
                                                    if (b8 == 73) {
                                                        int i33 = i30 + 1;
                                                        if (i33 == i29) {
                                                            break;
                                                        }
                                                        if (bArr8[i33] == 68) {
                                                            int i34 = i30 + 2;
                                                            if (i34 == i29) {
                                                                break;
                                                            } else if (bArr8[i34] == 51) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    int i322 = this.f8821k;
                                                    i8 = i322 | i26;
                                                    if (i8 != 329) {
                                                    }
                                                    this.f8821k = i9;
                                                    i22 = i7;
                                                    i24 = 0;
                                                    i25 = 1;
                                                    i15 = 4;
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                break;
                            }
                        }
                        int i3222 = this.f8821k;
                        i8 = i3222 | i26;
                        if (i8 != 329) {
                        }
                        this.f8821k = i9;
                        i22 = i7;
                        i24 = 0;
                        i25 = 1;
                        i15 = 4;
                    } else {
                        c0660fo.i(i22);
                        break;
                    }
                }
                this.f8826p = (b2 & 8) >> 3;
                if (1 != ((b2 & 1) ^ 1)) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                this.f8822l = z6;
                if (!this.f8823m) {
                    this.f8819i = 1;
                    this.f8820j = 0;
                } else {
                    this.f8819i = 3;
                    this.f8820j = 0;
                }
                c0660fo.i(i7);
                z7 = 0;
                i11 = -1;
                i12 = 2;
                z8 = 1;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void d(boolean z5) {
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void e(H h6, C0850k3 c0850k3) {
        c0850k3.b();
        c0850k3.c();
        this.f8817f = (String) c0850k3.e;
        c0850k3.c();
        InterfaceC0455b0 r5 = h6.r(c0850k3.f12752c, 1);
        this.g = r5;
        this.f8831u = r5;
        if (this.f8813a) {
            c0850k3.b();
            c0850k3.c();
            InterfaceC0455b0 r6 = h6.r(c0850k3.f12752c, 5);
            this.f8818h = r6;
            S s4 = new S();
            c0850k3.c();
            s4.f10043a = (String) c0850k3.e;
            s4.b("application/id3");
            r6.c(new A0(s4));
            return;
        }
        this.f8818h = new E();
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        this.f8830t = j6;
    }
}
