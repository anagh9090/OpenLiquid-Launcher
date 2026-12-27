package com.google.android.gms.internal.ads;

import java.util.Collections;

/* loaded from: classes.dex */
public final class W2 implements M2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f10755a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10756b;

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f10757c;

    /* renamed from: d, reason: collision with root package name */
    public final C0542d0 f10758d;
    public InterfaceC0455b0 e;

    /* renamed from: f, reason: collision with root package name */
    public String f10759f;
    public A0 g;

    /* renamed from: h, reason: collision with root package name */
    public int f10760h;

    /* renamed from: i, reason: collision with root package name */
    public int f10761i;

    /* renamed from: j, reason: collision with root package name */
    public int f10762j;

    /* renamed from: k, reason: collision with root package name */
    public int f10763k;

    /* renamed from: l, reason: collision with root package name */
    public long f10764l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10765m;

    /* renamed from: n, reason: collision with root package name */
    public int f10766n;

    /* renamed from: o, reason: collision with root package name */
    public int f10767o;

    /* renamed from: p, reason: collision with root package name */
    public int f10768p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f10769q;

    /* renamed from: r, reason: collision with root package name */
    public long f10770r;

    /* renamed from: s, reason: collision with root package name */
    public int f10771s;

    /* renamed from: t, reason: collision with root package name */
    public long f10772t;

    /* renamed from: u, reason: collision with root package name */
    public int f10773u;

    /* renamed from: v, reason: collision with root package name */
    public String f10774v;

    public W2(String str, int i6) {
        this.f10755a = str;
        this.f10756b = i6;
        C0660fo c0660fo = new C0660fo(1024);
        this.f10757c = c0660fo;
        byte[] bArr = c0660fo.f12171a;
        this.f10758d = new C0542d0(bArr.length, bArr);
        this.f10764l = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        this.f10760h = 0;
        this.f10764l = -9223372036854775807L;
        this.f10765m = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x019a, code lost:
    
        if (r23.f10765m == false) goto L68;
     */
    @Override // com.google.android.gms.internal.ads.M2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C0660fo c0660fo) {
        int f6;
        int i6;
        int i7;
        boolean v5;
        int i8;
        K.w(this.e);
        while (c0660fo.n() > 0) {
            int i9 = this.f10760h;
            boolean z5 = true;
            if (i9 != 0) {
                if (i9 != 1) {
                    C0542d0 c0542d0 = this.f10758d;
                    C0660fo c0660fo2 = this.f10757c;
                    if (i9 != 2) {
                        int min = Math.min(c0660fo.n(), this.f10762j - this.f10761i);
                        c0660fo.e(c0542d0.f11680b, this.f10761i, min);
                        int i10 = this.f10761i + min;
                        this.f10761i = i10;
                        if (i10 == this.f10762j) {
                            c0542d0.r(0);
                            if (!c0542d0.v()) {
                                this.f10765m = true;
                                int f7 = c0542d0.f(1);
                                if (f7 == 1) {
                                    i7 = c0542d0.f(1);
                                    i6 = 1;
                                } else {
                                    i6 = f7;
                                    i7 = 0;
                                }
                                this.f10766n = i7;
                                if (i7 == 0) {
                                    if (i6 == 1) {
                                        c0542d0.f((c0542d0.f(2) + 1) * 8);
                                        i6 = 1;
                                    }
                                    if (c0542d0.v()) {
                                        this.f10767o = c0542d0.f(6);
                                        int f8 = c0542d0.f(4);
                                        int f9 = c0542d0.f(3);
                                        if (f8 == 0 && f9 == 0) {
                                            if (i6 == 0) {
                                                int i11 = (c0542d0.f11681c * 8) + c0542d0.f11682d;
                                                int a6 = c0542d0.a();
                                                C1241t g = AbstractC0821jb.g(c0542d0, true);
                                                this.f10774v = g.f14180a;
                                                this.f10771s = g.f14181b;
                                                this.f10773u = g.f14182c;
                                                int a7 = a6 - c0542d0.a();
                                                c0542d0.r(i11);
                                                byte[] bArr = new byte[(a7 + 7) / 8];
                                                c0542d0.o(a7, bArr);
                                                S s4 = new S();
                                                s4.f10043a = this.f10759f;
                                                s4.b("audio/mp4a-latm");
                                                s4.f10049i = this.f10774v;
                                                s4.f10065y = this.f10773u;
                                                s4.f10066z = this.f10771s;
                                                s4.f10054n = Collections.singletonList(bArr);
                                                s4.f10046d = this.f10755a;
                                                s4.f10047f = this.f10756b;
                                                A0 a02 = new A0(s4);
                                                if (!a02.equals(this.g)) {
                                                    this.g = a02;
                                                    this.f10772t = 1024000000 / a02.f7112A;
                                                    this.e.c(a02);
                                                }
                                            } else {
                                                int a8 = c0542d0.a();
                                                C1241t g5 = AbstractC0821jb.g(c0542d0, true);
                                                this.f10774v = g5.f14180a;
                                                this.f10771s = g5.f14181b;
                                                this.f10773u = g5.f14182c;
                                                c0542d0.t(c0542d0.f((c0542d0.f(2) + 1) * 8) - (a8 - c0542d0.a()));
                                            }
                                            int f10 = c0542d0.f(3);
                                            this.f10768p = f10;
                                            if (f10 != 0) {
                                                if (f10 != 1) {
                                                    if (f10 != 3 && f10 != 4 && f10 != 5) {
                                                        if (f10 != 6 && f10 != 7) {
                                                            throw new IllegalStateException();
                                                        }
                                                        c0542d0.t(1);
                                                    } else {
                                                        c0542d0.t(6);
                                                    }
                                                } else {
                                                    c0542d0.t(9);
                                                }
                                            } else {
                                                c0542d0.t(8);
                                            }
                                            boolean v6 = c0542d0.v();
                                            this.f10769q = v6;
                                            this.f10770r = 0L;
                                            if (v6) {
                                                if (i6 == 1) {
                                                    this.f10770r = c0542d0.f((c0542d0.f(2) + 1) * 8);
                                                }
                                                do {
                                                    v5 = c0542d0.v();
                                                    this.f10770r = (this.f10770r << 8) + c0542d0.f(8);
                                                } while (v5);
                                            }
                                            if (c0542d0.v()) {
                                                c0542d0.t(8);
                                            }
                                        } else {
                                            throw C1303ua.a(null, null);
                                        }
                                    } else {
                                        throw C1303ua.a(null, null);
                                    }
                                } else {
                                    throw C1303ua.a(null, null);
                                }
                            }
                            if (this.f10766n == 0) {
                                if (this.f10767o == 0) {
                                    if (this.f10768p == 0) {
                                        int i12 = 0;
                                        do {
                                            f6 = c0542d0.f(8);
                                            i12 += f6;
                                        } while (f6 == 255);
                                        int i13 = (c0542d0.f11681c * 8) + c0542d0.f11682d;
                                        if ((i13 & 7) == 0) {
                                            c0660fo2.i(i13 >> 3);
                                        } else {
                                            c0542d0.o(i12 * 8, c0660fo2.f12171a);
                                            c0660fo2.i(0);
                                        }
                                        this.e.f(i12, c0660fo2);
                                        if (this.f10764l == -9223372036854775807L) {
                                            z5 = false;
                                        }
                                        K.W(z5);
                                        this.e.e(this.f10764l, 1, i12, 0, null);
                                        this.f10764l += this.f10772t;
                                        if (this.f10769q) {
                                            c0542d0.t((int) this.f10770r);
                                        }
                                        this.f10760h = 0;
                                    } else {
                                        throw C1303ua.a(null, null);
                                    }
                                } else {
                                    throw C1303ua.a(null, null);
                                }
                            } else {
                                throw C1303ua.a(null, null);
                            }
                        } else {
                            continue;
                        }
                    } else {
                        int u4 = ((this.f10763k & (-225)) << 8) | c0660fo.u();
                        this.f10762j = u4;
                        if (u4 > c0660fo2.f12171a.length) {
                            c0660fo2.f(u4);
                            byte[] bArr2 = c0660fo2.f12171a;
                            int length = bArr2.length;
                            c0542d0.f11680b = bArr2;
                            i8 = 0;
                            c0542d0.f11681c = 0;
                            c0542d0.f11682d = 0;
                            c0542d0.e = length;
                        } else {
                            i8 = 0;
                        }
                        this.f10761i = i8;
                        this.f10760h = 3;
                    }
                } else {
                    int u5 = c0660fo.u();
                    if ((u5 & 224) == 224) {
                        this.f10763k = u5;
                        this.f10760h = 2;
                    } else if (u5 != 86) {
                        this.f10760h = 0;
                    }
                }
            } else if (c0660fo.u() == 86) {
                this.f10760h = 1;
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
        this.e = h6.r(c0850k3.f12752c, 1);
        c0850k3.c();
        this.f10759f = (String) c0850k3.e;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        this.f10764l = j6;
    }
}
