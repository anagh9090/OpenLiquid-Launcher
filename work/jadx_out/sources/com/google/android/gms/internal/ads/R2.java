package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class R2 implements M2 {

    /* renamed from: l, reason: collision with root package name */
    public static final float[] f9940l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final C0720h3 f9941a;

    /* renamed from: b, reason: collision with root package name */
    public final C0660fo f9942b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean[] f9943c = new boolean[4];

    /* renamed from: d, reason: collision with root package name */
    public final P2 f9944d;
    public final C0414a3 e;

    /* renamed from: f, reason: collision with root package name */
    public Q2 f9945f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public String f9946h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC0455b0 f9947i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9948j;

    /* renamed from: k, reason: collision with root package name */
    public long f9949k;

    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.android.gms.internal.ads.P2, java.lang.Object] */
    public R2(C0720h3 c0720h3) {
        this.f9941a = c0720h3;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.f9944d = obj;
        this.f9949k = -9223372036854775807L;
        this.e = new C0414a3(178);
        this.f9942b = new C0660fo();
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        AbstractC0821jb.y(this.f9943c);
        P2 p22 = this.f9944d;
        p22.f9684a = false;
        p22.f9686c = 0;
        p22.f9685b = 0;
        Q2 q22 = this.f9945f;
        if (q22 != null) {
            q22.f9815b = false;
            q22.f9816c = false;
            q22.f9817d = false;
            q22.e = -1;
        }
        C0414a3 c0414a3 = this.e;
        if (c0414a3 != null) {
            c0414a3.f();
        }
        this.g = 0L;
        this.f9949k = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013c  */
    @Override // com.google.android.gms.internal.ads.M2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C0660fo c0660fo) {
        P2 p22;
        C0414a3 c0414a3;
        int i6;
        boolean z5;
        boolean z6;
        int i7;
        int i8;
        float f6;
        int i9 = 1;
        K.w(this.f9945f);
        K.w(this.f9947i);
        int i10 = c0660fo.f12172b;
        int i11 = c0660fo.f12173c;
        byte[] bArr = c0660fo.f12171a;
        this.g += c0660fo.n();
        this.f9947i.f(c0660fo.n(), c0660fo);
        while (true) {
            int a6 = AbstractC0821jb.a(bArr, i10, i11, this.f9943c);
            p22 = this.f9944d;
            c0414a3 = this.e;
            if (a6 == i11) {
                break;
            }
            int i12 = a6 + 3;
            byte b2 = c0660fo.f12171a[i12];
            int i13 = b2 & 255;
            int i14 = a6 - i10;
            if (!this.f9948j) {
                if (i14 > 0) {
                    p22.a(bArr, i10, a6);
                }
                if (i14 < 0) {
                    i8 = -i14;
                } else {
                    i8 = 0;
                }
                int i15 = p22.f9685b;
                if (i15 != 0) {
                    if (i15 != i9) {
                        if (i15 != 2) {
                            if (i15 != 3) {
                                if (i13 != 179 && i13 != 181) {
                                    i6 = i11;
                                } else {
                                    p22.f9686c -= i8;
                                    p22.f9684a = false;
                                    InterfaceC0455b0 interfaceC0455b0 = this.f9947i;
                                    int i16 = p22.f9687d;
                                    String str = this.f9946h;
                                    str.getClass();
                                    byte[] copyOf = Arrays.copyOf(p22.e, p22.f9686c);
                                    C0542d0 c0542d0 = new C0542d0(copyOf.length, copyOf);
                                    c0542d0.u(i16);
                                    c0542d0.u(4);
                                    c0542d0.s();
                                    c0542d0.t(8);
                                    if (c0542d0.v()) {
                                        c0542d0.t(4);
                                        c0542d0.t(3);
                                    }
                                    int f7 = c0542d0.f(4);
                                    if (f7 == 15) {
                                        int f8 = c0542d0.f(8);
                                        int f9 = c0542d0.f(8);
                                        if (f9 == 0) {
                                            AbstractC0821jb.x("Invalid aspect ratio");
                                            f6 = 1.0f;
                                            if (c0542d0.v()) {
                                                c0542d0.t(2);
                                                c0542d0.t(1);
                                                if (c0542d0.v()) {
                                                    c0542d0.t(15);
                                                    c0542d0.s();
                                                    c0542d0.t(15);
                                                    c0542d0.s();
                                                    c0542d0.t(15);
                                                    c0542d0.s();
                                                    c0542d0.t(3);
                                                    c0542d0.t(11);
                                                    c0542d0.s();
                                                    c0542d0.t(15);
                                                    c0542d0.s();
                                                }
                                            }
                                            if (c0542d0.f(2) != 0) {
                                                AbstractC0821jb.x("Unhandled video object layer shape");
                                            }
                                            c0542d0.s();
                                            int f10 = c0542d0.f(16);
                                            c0542d0.s();
                                            if (c0542d0.v()) {
                                                if (f10 == 0) {
                                                    AbstractC0821jb.x("Invalid vop_increment_time_resolution");
                                                } else {
                                                    int i17 = f10 - 1;
                                                    int i18 = 0;
                                                    while (i17 > 0) {
                                                        i17 >>= 1;
                                                        i18++;
                                                    }
                                                    c0542d0.t(i18);
                                                }
                                            }
                                            c0542d0.s();
                                            i6 = i11;
                                            int f11 = c0542d0.f(13);
                                            c0542d0.s();
                                            int f12 = c0542d0.f(13);
                                            c0542d0.s();
                                            c0542d0.s();
                                            S s4 = new S();
                                            s4.f10043a = str;
                                            s4.b("video/mp4v-es");
                                            s4.f10057q = f11;
                                            s4.f10058r = f12;
                                            s4.f10061u = f6;
                                            s4.f10054n = Collections.singletonList(copyOf);
                                            interfaceC0455b0.c(new A0(s4));
                                            this.f9948j = true;
                                        } else {
                                            f6 = f8 / f9;
                                            if (c0542d0.v()) {
                                            }
                                            if (c0542d0.f(2) != 0) {
                                            }
                                            c0542d0.s();
                                            int f102 = c0542d0.f(16);
                                            c0542d0.s();
                                            if (c0542d0.v()) {
                                            }
                                            c0542d0.s();
                                            i6 = i11;
                                            int f112 = c0542d0.f(13);
                                            c0542d0.s();
                                            int f122 = c0542d0.f(13);
                                            c0542d0.s();
                                            c0542d0.s();
                                            S s42 = new S();
                                            s42.f10043a = str;
                                            s42.b("video/mp4v-es");
                                            s42.f10057q = f112;
                                            s42.f10058r = f122;
                                            s42.f10061u = f6;
                                            s42.f10054n = Collections.singletonList(copyOf);
                                            interfaceC0455b0.c(new A0(s42));
                                            this.f9948j = true;
                                        }
                                    } else if (f7 < 7) {
                                        f6 = f9940l[f7];
                                        if (c0542d0.v()) {
                                        }
                                        if (c0542d0.f(2) != 0) {
                                        }
                                        c0542d0.s();
                                        int f1022 = c0542d0.f(16);
                                        c0542d0.s();
                                        if (c0542d0.v()) {
                                        }
                                        c0542d0.s();
                                        i6 = i11;
                                        int f1122 = c0542d0.f(13);
                                        c0542d0.s();
                                        int f1222 = c0542d0.f(13);
                                        c0542d0.s();
                                        c0542d0.s();
                                        S s422 = new S();
                                        s422.f10043a = str;
                                        s422.b("video/mp4v-es");
                                        s422.f10057q = f1122;
                                        s422.f10058r = f1222;
                                        s422.f10061u = f6;
                                        s422.f10054n = Collections.singletonList(copyOf);
                                        interfaceC0455b0.c(new A0(s422));
                                        this.f9948j = true;
                                    } else {
                                        AbstractC0821jb.x("Invalid aspect ratio");
                                        f6 = 1.0f;
                                        if (c0542d0.v()) {
                                        }
                                        if (c0542d0.f(2) != 0) {
                                        }
                                        c0542d0.s();
                                        int f10222 = c0542d0.f(16);
                                        c0542d0.s();
                                        if (c0542d0.v()) {
                                        }
                                        c0542d0.s();
                                        i6 = i11;
                                        int f11222 = c0542d0.f(13);
                                        c0542d0.s();
                                        int f12222 = c0542d0.f(13);
                                        c0542d0.s();
                                        c0542d0.s();
                                        S s4222 = new S();
                                        s4222.f10043a = str;
                                        s4222.b("video/mp4v-es");
                                        s4222.f10057q = f11222;
                                        s4222.f10058r = f12222;
                                        s4222.f10061u = f6;
                                        s4222.f10054n = Collections.singletonList(copyOf);
                                        interfaceC0455b0.c(new A0(s4222));
                                        this.f9948j = true;
                                    }
                                }
                            } else {
                                i6 = i11;
                                if ((b2 & 240) != 32) {
                                    AbstractC0821jb.x("Unexpected start code value");
                                    p22.f9684a = false;
                                    p22.f9686c = 0;
                                    p22.f9685b = 0;
                                } else {
                                    p22.f9687d = p22.f9686c;
                                    p22.f9685b = 4;
                                }
                            }
                        } else {
                            i6 = i11;
                            if (i13 > 31) {
                                AbstractC0821jb.x("Unexpected start code value");
                                p22.f9684a = false;
                                p22.f9686c = 0;
                                p22.f9685b = 0;
                            } else {
                                p22.f9685b = 3;
                            }
                        }
                    } else {
                        i6 = i11;
                        if (i13 != 181) {
                            AbstractC0821jb.x("Unexpected start code value");
                            p22.f9684a = false;
                            p22.f9686c = 0;
                            p22.f9685b = 0;
                        } else {
                            p22.f9685b = 2;
                        }
                    }
                } else {
                    i6 = i11;
                    if (i13 == 176) {
                        p22.f9685b = 1;
                        p22.f9684a = true;
                    }
                }
                p22.a(P2.f9683f, 0, 3);
                this.f9945f.a(bArr, i10, a6);
                if (c0414a3 != null) {
                    if (i14 > 0) {
                        c0414a3.e(bArr, i10, a6);
                        i7 = 0;
                    } else {
                        i7 = -i14;
                    }
                    if (c0414a3.h(i7)) {
                        int f13 = AbstractC0821jb.f(c0414a3.f11294c, (byte[]) c0414a3.f11296f);
                        int i19 = AbstractC1230sp.f14158a;
                        byte[] bArr2 = (byte[]) c0414a3.f11296f;
                        C0660fo c0660fo2 = this.f9942b;
                        c0660fo2.g(f13, bArr2);
                        this.f9941a.a(this.f9949k, c0660fo2);
                    }
                    if (i13 == 178) {
                        i9 = 1;
                        if (c0660fo.f12171a[a6 + 2] == 1) {
                            c0414a3.g(178);
                        }
                        i13 = 178;
                        int i20 = i6 - a6;
                        this.f9945f.b(i20, this.g - i20, this.f9948j);
                        Q2 q22 = this.f9945f;
                        long j6 = this.f9949k;
                        q22.e = i13;
                        q22.f9817d = false;
                        if (i13 != 182) {
                            if (i13 == 179) {
                                z5 = true;
                                i13 = 179;
                            } else {
                                z5 = false;
                            }
                        } else {
                            z5 = true;
                        }
                        q22.f9815b = z5;
                        if (i13 == 182) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        q22.f9816c = z6;
                        q22.f9818f = 0;
                        q22.f9819h = j6;
                        i10 = i12;
                        i11 = i6;
                    }
                }
                i9 = 1;
                int i202 = i6 - a6;
                this.f9945f.b(i202, this.g - i202, this.f9948j);
                Q2 q222 = this.f9945f;
                long j62 = this.f9949k;
                q222.e = i13;
                q222.f9817d = false;
                if (i13 != 182) {
                }
                q222.f9815b = z5;
                if (i13 == 182) {
                }
                q222.f9816c = z6;
                q222.f9818f = 0;
                q222.f9819h = j62;
                i10 = i12;
                i11 = i6;
            } else {
                i6 = i11;
            }
            this.f9945f.a(bArr, i10, a6);
            if (c0414a3 != null) {
            }
            i9 = 1;
            int i2022 = i6 - a6;
            this.f9945f.b(i2022, this.g - i2022, this.f9948j);
            Q2 q2222 = this.f9945f;
            long j622 = this.f9949k;
            q2222.e = i13;
            q2222.f9817d = false;
            if (i13 != 182) {
            }
            q2222.f9815b = z5;
            if (i13 == 182) {
            }
            q2222.f9816c = z6;
            q2222.f9818f = 0;
            q2222.f9819h = j622;
            i10 = i12;
            i11 = i6;
        }
        if (!this.f9948j) {
            p22.a(bArr, i10, i11);
        }
        this.f9945f.a(bArr, i10, i11);
        if (c0414a3 != null) {
            c0414a3.e(bArr, i10, i11);
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void d(boolean z5) {
        K.w(this.f9945f);
        if (z5) {
            this.f9945f.b(0, this.g, this.f9948j);
            Q2 q22 = this.f9945f;
            q22.f9815b = false;
            q22.f9816c = false;
            q22.f9817d = false;
            q22.e = -1;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void e(H h6, C0850k3 c0850k3) {
        c0850k3.b();
        c0850k3.c();
        this.f9946h = (String) c0850k3.e;
        c0850k3.c();
        InterfaceC0455b0 r5 = h6.r(c0850k3.f12752c, 2);
        this.f9947i = r5;
        this.f9945f = new Q2(r5);
        this.f9941a.b(h6, c0850k3);
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        this.f9949k = j6;
    }
}
