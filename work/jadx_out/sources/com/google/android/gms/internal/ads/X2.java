package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class X2 implements M2 {

    /* renamed from: a, reason: collision with root package name */
    public final C0660fo f10888a;

    /* renamed from: b, reason: collision with root package name */
    public final C0629f0 f10889b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10890c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10891d;
    public InterfaceC0455b0 e;

    /* renamed from: f, reason: collision with root package name */
    public String f10892f;
    public int g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f10893h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10894i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10895j;

    /* renamed from: k, reason: collision with root package name */
    public long f10896k;

    /* renamed from: l, reason: collision with root package name */
    public int f10897l;

    /* renamed from: m, reason: collision with root package name */
    public long f10898m;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, com.google.android.gms.internal.ads.f0] */
    public X2(String str, int i6) {
        C0660fo c0660fo = new C0660fo(4);
        this.f10888a = c0660fo;
        c0660fo.f12171a[0] = -1;
        this.f10889b = new Object();
        this.f10898m = -9223372036854775807L;
        this.f10890c = str;
        this.f10891d = i6;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        this.g = 0;
        this.f10893h = 0;
        this.f10895j = false;
        this.f10898m = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void c(C0660fo c0660fo) {
        boolean z5;
        boolean z6;
        K.w(this.e);
        while (c0660fo.n() > 0) {
            int i6 = this.g;
            boolean z7 = true;
            C0660fo c0660fo2 = this.f10888a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int min = Math.min(c0660fo.n(), this.f10897l - this.f10893h);
                    this.e.f(min, c0660fo);
                    int i7 = this.f10893h + min;
                    this.f10893h = i7;
                    if (i7 >= this.f10897l) {
                        if (this.f10898m == -9223372036854775807L) {
                            z7 = false;
                        }
                        K.W(z7);
                        this.e.e(this.f10898m, 1, this.f10897l, 0, null);
                        this.f10898m += this.f10896k;
                        this.f10893h = 0;
                        this.g = 0;
                    }
                } else {
                    int min2 = Math.min(c0660fo.n(), 4 - this.f10893h);
                    c0660fo.e(c0660fo2.f12171a, this.f10893h, min2);
                    int i8 = this.f10893h + min2;
                    this.f10893h = i8;
                    if (i8 >= 4) {
                        c0660fo2.i(0);
                        int p5 = c0660fo2.p();
                        C0629f0 c0629f0 = this.f10889b;
                        if (!c0629f0.l(p5)) {
                            this.f10893h = 0;
                            this.g = 1;
                        } else {
                            this.f10897l = c0629f0.f12087c;
                            if (!this.f10894i) {
                                this.f10896k = (c0629f0.g * 1000000) / c0629f0.f12088d;
                                S s4 = new S();
                                s4.f10043a = this.f10892f;
                                s4.b((String) c0629f0.f12085a);
                                s4.f10053m = 4096;
                                s4.f10065y = c0629f0.e;
                                s4.f10066z = c0629f0.f12088d;
                                s4.f10046d = this.f10890c;
                                s4.f10047f = this.f10891d;
                                this.e.c(new A0(s4));
                                this.f10894i = true;
                            }
                            c0660fo2.i(0);
                            this.e.f(4, c0660fo2);
                            this.g = 2;
                        }
                    }
                }
            } else {
                byte[] bArr = c0660fo.f12171a;
                int i9 = c0660fo.f12172b;
                int i10 = c0660fo.f12173c;
                while (true) {
                    if (i9 < i10) {
                        int i11 = i9 + 1;
                        byte b2 = bArr[i9];
                        if ((b2 & 255) == 255) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (this.f10895j && (b2 & 224) == 224) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        this.f10895j = z5;
                        if (z6) {
                            c0660fo.i(i11);
                            this.f10895j = false;
                            c0660fo2.f12171a[1] = bArr[i9];
                            this.f10893h = 2;
                            this.g = 1;
                            break;
                        }
                        i9 = i11;
                    } else {
                        c0660fo.i(i10);
                        break;
                    }
                }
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
        this.f10892f = (String) c0850k3.e;
        c0850k3.c();
        this.e = h6.r(c0850k3.f12752c, 1);
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        this.f10898m = j6;
    }
}
