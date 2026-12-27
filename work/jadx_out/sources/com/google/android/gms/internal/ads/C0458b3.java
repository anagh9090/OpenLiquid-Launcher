package com.google.android.gms.internal.ads;

import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.b3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0458b3 implements InterfaceC0894l3 {

    /* renamed from: a, reason: collision with root package name */
    public final M2 f11414a;

    /* renamed from: b, reason: collision with root package name */
    public final C0542d0 f11415b = new C0542d0(10, new byte[10]);

    /* renamed from: c, reason: collision with root package name */
    public int f11416c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f11417d;
    public C1055op e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11418f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11419h;

    /* renamed from: i, reason: collision with root package name */
    public int f11420i;

    /* renamed from: j, reason: collision with root package name */
    public int f11421j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11422k;

    public C0458b3(M2 m22) {
        this.f11414a = m22;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0894l3
    public final void a(C1055op c1055op, H h6, C0850k3 c0850k3) {
        this.e = c1055op;
        this.f11414a.e(h6, c0850k3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v3 */
    @Override // com.google.android.gms.internal.ads.InterfaceC0894l3
    public final void b(int i6, C0660fo c0660fo) {
        int i7;
        long j6;
        int i8;
        long j7;
        int i9;
        boolean z5;
        K.w(this.e);
        int i10 = i6 & 1;
        M2 m22 = this.f11414a;
        int i11 = -1;
        int i12 = 2;
        ?? r7 = 0;
        if (i10 != 0) {
            int i13 = this.f11416c;
            if (i13 != 0 && i13 != 1) {
                if (i13 != 2) {
                    int i14 = this.f11421j;
                    if (i14 != -1) {
                        AbstractC0821jb.x("Unexpected start indicator: expected " + i14 + " more bytes");
                    }
                    if (c0660fo.f12173c == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    m22.d(z5);
                } else {
                    AbstractC0821jb.x("Unexpected start indicator reading extended header");
                }
            }
            this.f11416c = 1;
            this.f11417d = 0;
        }
        int i15 = i6;
        while (c0660fo.n() > 0) {
            int i16 = this.f11416c;
            if (i16 != 0) {
                C0542d0 c0542d0 = this.f11415b;
                if (i16 != 1) {
                    if (i16 != i12) {
                        int n2 = c0660fo.n();
                        int i17 = this.f11421j;
                        if (i17 == i11) {
                            i9 = 0;
                        } else {
                            i9 = n2 - i17;
                        }
                        if (i9 > 0) {
                            n2 -= i9;
                            c0660fo.h(c0660fo.f12172b + n2);
                        }
                        m22.c(c0660fo);
                        int i18 = this.f11421j;
                        if (i18 != i11) {
                            int i19 = i18 - n2;
                            this.f11421j = i19;
                            if (i19 == 0) {
                                m22.d(r7);
                                this.f11416c = 1;
                                this.f11417d = r7;
                            }
                        }
                    } else {
                        if (c(c0660fo, c0542d0.f11680b, Math.min(10, this.f11420i)) && c(c0660fo, null, this.f11420i)) {
                            c0542d0.r(r7);
                            if (this.f11418f) {
                                c0542d0.t(4);
                                long f6 = c0542d0.f(3);
                                c0542d0.t(1);
                                int f7 = c0542d0.f(15) << 15;
                                c0542d0.t(1);
                                long f8 = c0542d0.f(15);
                                c0542d0.t(1);
                                if (!this.f11419h && this.g) {
                                    c0542d0.t(4);
                                    j7 = f6;
                                    c0542d0.t(1);
                                    int f9 = c0542d0.f(15) << 15;
                                    c0542d0.t(1);
                                    long f10 = c0542d0.f(15);
                                    c0542d0.t(1);
                                    this.e.b(f10 | (c0542d0.f(3) << 30) | f9);
                                    this.f11419h = true;
                                } else {
                                    j7 = f6;
                                }
                                j6 = this.e.b(f8 | (j7 << 30) | f7);
                            } else {
                                j6 = -9223372036854775807L;
                            }
                            if (true != this.f11422k) {
                                i8 = 0;
                            } else {
                                i8 = 4;
                            }
                            i15 |= i8;
                            m22.f(i15, j6);
                            this.f11416c = 3;
                            this.f11417d = 0;
                        }
                    }
                } else if (c(c0660fo, c0542d0.f11680b, 9)) {
                    c0542d0.r(0);
                    int f11 = c0542d0.f(24);
                    if (f11 != 1) {
                        AbstractC1854a.t("Unexpected start code prefix: ", f11);
                        this.f11421j = -1;
                        i7 = 0;
                    } else {
                        c0542d0.t(8);
                        int f12 = c0542d0.f(16);
                        c0542d0.t(5);
                        this.f11422k = c0542d0.v();
                        c0542d0.t(2);
                        this.f11418f = c0542d0.v();
                        this.g = c0542d0.v();
                        c0542d0.t(6);
                        int f13 = c0542d0.f(8);
                        this.f11420i = f13;
                        if (f12 == 0) {
                            this.f11421j = -1;
                        } else {
                            int i20 = (f12 - 3) - f13;
                            this.f11421j = i20;
                            if (i20 < 0) {
                                AbstractC1854a.t("Found negative packet payload size: ", i20);
                                this.f11421j = -1;
                            }
                        }
                        i7 = 2;
                    }
                    this.f11416c = i7;
                    this.f11417d = 0;
                }
            } else {
                c0660fo.j(c0660fo.n());
            }
            i11 = -1;
            i12 = 2;
            r7 = 0;
        }
    }

    public final boolean c(C0660fo c0660fo, byte[] bArr, int i6) {
        int min = Math.min(c0660fo.n(), i6 - this.f11417d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            c0660fo.j(min);
        } else {
            c0660fo.e(bArr, this.f11417d, min);
        }
        int i7 = this.f11417d + min;
        this.f11417d = i7;
        if (i7 == i6) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0894l3
    public final void f() {
        this.f11416c = 0;
        this.f11417d = 0;
        this.f11419h = false;
        this.f11414a.a();
    }
}
