package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class O2 implements M2 {

    /* renamed from: q, reason: collision with root package name */
    public static final double[] f9537q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a, reason: collision with root package name */
    public String f9538a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0455b0 f9539b;

    /* renamed from: c, reason: collision with root package name */
    public final C0720h3 f9540c;

    /* renamed from: d, reason: collision with root package name */
    public final C0660fo f9541d;
    public final C0414a3 e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f9542f = new boolean[4];
    public final N2 g;

    /* renamed from: h, reason: collision with root package name */
    public long f9543h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f9544i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9545j;

    /* renamed from: k, reason: collision with root package name */
    public long f9546k;

    /* renamed from: l, reason: collision with root package name */
    public long f9547l;

    /* renamed from: m, reason: collision with root package name */
    public long f9548m;

    /* renamed from: n, reason: collision with root package name */
    public long f9549n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f9550o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9551p;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.N2, java.lang.Object] */
    public O2(C0720h3 c0720h3) {
        C0660fo c0660fo;
        this.f9540c = c0720h3;
        ?? obj = new Object();
        obj.f9417d = new byte[128];
        this.g = obj;
        if (c0720h3 != null) {
            this.e = new C0414a3(178);
            c0660fo = new C0660fo();
        } else {
            c0660fo = null;
            this.e = null;
        }
        this.f9541d = c0660fo;
        this.f9547l = -9223372036854775807L;
        this.f9549n = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        AbstractC0821jb.y(this.f9542f);
        N2 n2 = this.g;
        n2.f9414a = false;
        n2.f9415b = 0;
        n2.f9416c = 0;
        C0414a3 c0414a3 = this.e;
        if (c0414a3 != null) {
            c0414a3.f();
        }
        this.f9543h = 0L;
        this.f9544i = false;
        this.f9547l = -9223372036854775807L;
        this.f9549n = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ef  */
    @Override // com.google.android.gms.internal.ads.M2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C0660fo c0660fo) {
        N2 n2;
        C0414a3 c0414a3;
        int i6;
        long j6;
        boolean z5;
        long j7;
        int i7;
        int i8;
        float f6;
        int i9;
        int i10;
        K.w(this.f9539b);
        int i11 = c0660fo.f12172b;
        int i12 = c0660fo.f12173c;
        byte[] bArr = c0660fo.f12171a;
        this.f9543h += c0660fo.n();
        this.f9539b.f(c0660fo.n(), c0660fo);
        while (true) {
            int a6 = AbstractC0821jb.a(bArr, i11, i12, this.f9542f);
            n2 = this.g;
            c0414a3 = this.e;
            if (a6 == i12) {
                break;
            }
            int i13 = a6 + 3;
            int i14 = c0660fo.f12171a[i13] & 255;
            int i15 = a6 - i11;
            if (!this.f9545j) {
                if (i15 > 0) {
                    n2.a(bArr, i11, a6);
                }
                if (i15 < 0) {
                    i8 = -i15;
                } else {
                    i8 = 0;
                }
                if (n2.f9414a) {
                    int i16 = n2.f9415b - i8;
                    n2.f9415b = i16;
                    if (n2.f9416c == 0 && i14 == 181) {
                        n2.f9416c = i16;
                    } else {
                        n2.f9414a = false;
                        String str = this.f9538a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(n2.f9417d, n2.f9415b);
                        int i17 = copyOf[4] & 255;
                        byte b2 = copyOf[5];
                        int i18 = copyOf[6] & 255;
                        int i19 = (i17 << 4) | ((b2 & 255) >> 4);
                        int i20 = (copyOf[7] & 240) >> 4;
                        int i21 = ((b2 & 15) << 8) | i18;
                        if (i20 != 2) {
                            if (i20 != 3) {
                                if (i20 != 4) {
                                    f6 = 1.0f;
                                } else {
                                    i9 = i21 * 121;
                                    i10 = i19 * 100;
                                }
                            } else {
                                i9 = i21 * 16;
                                i10 = i19 * 9;
                            }
                            f6 = i9 / i10;
                        } else {
                            f6 = (i21 * 4) / (i19 * 3);
                        }
                        S s4 = new S();
                        s4.f10043a = str;
                        s4.b("video/mpeg2");
                        s4.f10057q = i19;
                        s4.f10058r = i21;
                        s4.f10061u = f6;
                        s4.f10054n = Collections.singletonList(copyOf);
                        A0 a02 = new A0(s4);
                        int i22 = (copyOf[7] & 15) - 1;
                        long j8 = 0;
                        if (i22 >= 0 && i22 < 8) {
                            double d6 = f9537q[i22];
                            byte b6 = copyOf[n2.f9416c + 9];
                            int i23 = (b6 & 96) >> 5;
                            if (i23 != (b6 & 31)) {
                                d6 = ((i23 + 1.0d) / (r5 + 1)) * d6;
                            }
                            j8 = (long) (1000000.0d / d6);
                        }
                        Pair create = Pair.create(a02, Long.valueOf(j8));
                        this.f9539b.c((A0) create.first);
                        this.f9546k = ((Long) create.second).longValue();
                        this.f9545j = true;
                    }
                } else if (i14 == 179) {
                    n2.f9414a = true;
                }
                n2.a(N2.e, 0, 3);
            }
            if (c0414a3 != null) {
                if (i15 > 0) {
                    c0414a3.e(bArr, i11, a6);
                    i7 = 0;
                } else {
                    i7 = -i15;
                }
                if (c0414a3.h(i7)) {
                    int f7 = AbstractC0821jb.f(c0414a3.f11294c, (byte[]) c0414a3.f11296f);
                    int i24 = AbstractC1230sp.f14158a;
                    byte[] bArr2 = (byte[]) c0414a3.f11296f;
                    C0660fo c0660fo2 = this.f9541d;
                    c0660fo2.g(f7, bArr2);
                    this.f9540c.a(this.f9549n, c0660fo2);
                }
                if (i14 == 178) {
                    if (c0660fo.f12171a[a6 + 2] == 1) {
                        c0414a3.g(178);
                    }
                    i14 = 178;
                    if (i14 == 0 && i14 != 179) {
                        if (i14 == 184) {
                            this.f9550o = true;
                        }
                    } else {
                        i6 = i12 - a6;
                        if (this.f9551p && this.f9545j) {
                            j7 = this.f9549n;
                            if (j7 != -9223372036854775807L) {
                                this.f9539b.e(j7, this.f9550o ? 1 : 0, ((int) (this.f9543h - this.f9548m)) - i6, i6, null);
                            }
                        }
                        if (!this.f9544i && !this.f9551p) {
                            z5 = false;
                        } else {
                            this.f9548m = this.f9543h - i6;
                            j6 = this.f9547l;
                            if (j6 == -9223372036854775807L) {
                                long j9 = this.f9549n;
                                if (j9 != -9223372036854775807L) {
                                    j6 = j9 + this.f9546k;
                                } else {
                                    j6 = -9223372036854775807L;
                                }
                            }
                            this.f9549n = j6;
                            z5 = false;
                            this.f9550o = false;
                            this.f9547l = -9223372036854775807L;
                            this.f9544i = true;
                        }
                        if (i14 == 0) {
                            z5 = true;
                        }
                        this.f9551p = z5;
                    }
                    i11 = i13;
                }
            }
            if (i14 == 0) {
            }
            i6 = i12 - a6;
            if (this.f9551p) {
                j7 = this.f9549n;
                if (j7 != -9223372036854775807L) {
                }
            }
            if (!this.f9544i) {
            }
            this.f9548m = this.f9543h - i6;
            j6 = this.f9547l;
            if (j6 == -9223372036854775807L) {
            }
            this.f9549n = j6;
            z5 = false;
            this.f9550o = false;
            this.f9547l = -9223372036854775807L;
            this.f9544i = true;
            if (i14 == 0) {
            }
            this.f9551p = z5;
            i11 = i13;
        }
        if (!this.f9545j) {
            n2.a(bArr, i11, i12);
        }
        if (c0414a3 != null) {
            c0414a3.e(bArr, i11, i12);
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void d(boolean z5) {
        K.w(this.f9539b);
        if (z5) {
            boolean z6 = this.f9550o;
            long j6 = this.f9543h - this.f9548m;
            this.f9539b.e(this.f9549n, z6 ? 1 : 0, (int) j6, 0, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void e(H h6, C0850k3 c0850k3) {
        c0850k3.b();
        c0850k3.c();
        this.f9538a = (String) c0850k3.e;
        c0850k3.c();
        this.f9539b = h6.r(c0850k3.f12752c, 2);
        C0720h3 c0720h3 = this.f9540c;
        if (c0720h3 != null) {
            c0720h3.b(h6, c0850k3);
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        this.f9547l = j6;
    }
}
