package com.google.android.gms.internal.ads;

import java.util.Collections;

/* loaded from: classes.dex */
public final class V2 implements M2 {

    /* renamed from: a, reason: collision with root package name */
    public final C0720h3 f10498a;

    /* renamed from: b, reason: collision with root package name */
    public String f10499b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC0455b0 f10500c;

    /* renamed from: d, reason: collision with root package name */
    public U2 f10501d;
    public boolean e;

    /* renamed from: l, reason: collision with root package name */
    public long f10507l;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f10502f = new boolean[3];
    public final C0414a3 g = new C0414a3(32);

    /* renamed from: h, reason: collision with root package name */
    public final C0414a3 f10503h = new C0414a3(33);

    /* renamed from: i, reason: collision with root package name */
    public final C0414a3 f10504i = new C0414a3(34);

    /* renamed from: j, reason: collision with root package name */
    public final C0414a3 f10505j = new C0414a3(39);

    /* renamed from: k, reason: collision with root package name */
    public final C0414a3 f10506k = new C0414a3(40);

    /* renamed from: m, reason: collision with root package name */
    public long f10508m = -9223372036854775807L;

    /* renamed from: n, reason: collision with root package name */
    public final C0660fo f10509n = new C0660fo();

    public V2(C0720h3 c0720h3) {
        this.f10498a = c0720h3;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        this.f10507l = 0L;
        this.f10508m = -9223372036854775807L;
        AbstractC0821jb.y(this.f10502f);
        this.g.f();
        this.f10503h.f();
        this.f10504i.f();
        this.f10505j.f();
        this.f10506k.f();
        U2 u22 = this.f10501d;
        if (u22 != null) {
            u22.f10369f = false;
            u22.g = false;
            u22.f10370h = false;
            u22.f10371i = false;
            u22.f10372j = false;
        }
    }

    public final void b(byte[] bArr, int i6, int i7) {
        boolean z5;
        U2 u22 = this.f10501d;
        if (u22.f10369f) {
            int i8 = u22.f10368d;
            int i9 = (i6 + 2) - i8;
            if (i9 < i7) {
                if ((bArr[i9] & 128) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                u22.g = z5;
                u22.f10369f = false;
            } else {
                u22.f10368d = (i7 - i6) + i8;
            }
        }
        if (!this.e) {
            this.g.e(bArr, i6, i7);
            this.f10503h.e(bArr, i6, i7);
            this.f10504i.e(bArr, i6, i7);
        }
        this.f10505j.e(bArr, i6, i7);
        this.f10506k.e(bArr, i6, i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0211 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.M2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C0660fo c0660fo) {
        int i6;
        int i7;
        int i8;
        byte[] bArr;
        int i9;
        int i10;
        boolean h6;
        C0414a3 c0414a3;
        int i11;
        boolean z5;
        boolean z6;
        C0660fo c0660fo2 = c0660fo;
        K.w(this.f10500c);
        int i12 = AbstractC1230sp.f14158a;
        while (c0660fo2.n() > 0) {
            int i13 = c0660fo2.f12172b;
            int i14 = c0660fo2.f12173c;
            byte[] bArr2 = c0660fo2.f12171a;
            this.f10507l += c0660fo2.n();
            this.f10500c.f(c0660fo2.n(), c0660fo2);
            while (i13 < i14) {
                int a6 = AbstractC0821jb.a(bArr2, i13, i14, this.f10502f);
                if (a6 != i14) {
                    int i15 = a6 + 3;
                    int i16 = bArr2[i15] & 126;
                    int i17 = a6 - i13;
                    if (i17 > 0) {
                        b(bArr2, i13, a6);
                    }
                    int i18 = i14 - a6;
                    long j6 = this.f10507l - i18;
                    if (i17 < 0) {
                        i6 = -i17;
                    } else {
                        i6 = 0;
                    }
                    long j7 = this.f10508m;
                    U2 u22 = this.f10501d;
                    boolean z7 = this.e;
                    if (u22.f10372j && u22.g) {
                        u22.f10375m = u22.f10367c;
                        u22.f10372j = false;
                    } else if (u22.f10370h || u22.g) {
                        if (z7 && u22.f10371i) {
                            u22.a(((int) (j6 - u22.f10366b)) + i18);
                        }
                        u22.f10373k = u22.f10366b;
                        u22.f10374l = u22.e;
                        u22.f10375m = u22.f10367c;
                        u22.f10371i = true;
                    }
                    boolean z8 = this.e;
                    C0414a3 c0414a32 = this.f10504i;
                    C0414a3 c0414a33 = this.f10503h;
                    C0414a3 c0414a34 = this.g;
                    if (!z8) {
                        c0414a34.h(i6);
                        c0414a33.h(i6);
                        c0414a32.h(i6);
                        if (c0414a34.e && c0414a33.e && c0414a32.e) {
                            InterfaceC0455b0 interfaceC0455b0 = this.f10500c;
                            String str = this.f10499b;
                            i9 = i15;
                            int i19 = c0414a34.f11294c;
                            i10 = i16;
                            byte[] bArr3 = new byte[c0414a33.f11294c + i19 + c0414a32.f11294c];
                            i8 = i14;
                            bArr = bArr2;
                            System.arraycopy((byte[]) c0414a34.f11296f, 0, bArr3, 0, i19);
                            i7 = i18;
                            System.arraycopy((byte[]) c0414a33.f11296f, 0, bArr3, c0414a34.f11294c, c0414a33.f11294c);
                            System.arraycopy((byte[]) c0414a32.f11296f, 0, bArr3, c0414a34.f11294c + c0414a33.f11294c, c0414a32.f11294c);
                            C1319uq o5 = AbstractC0821jb.o((byte[]) c0414a33.f11296f, 5, c0414a33.f11294c);
                            String h7 = AbstractC0821jb.h(o5.f14893a, o5.f14894b, o5.f14895c, o5.f14896d, o5.g, o5.f14898h);
                            S s4 = new S();
                            s4.f10043a = str;
                            s4.b("video/hevc");
                            s4.f10049i = h7;
                            s4.f10057q = o5.f14899i;
                            s4.f10058r = o5.f14900j;
                            s4.f10064x = new PD(null, o5.f14902l, o5.f14903m, o5.f14904n, o5.e + 8, o5.f14897f + 8);
                            s4.f10061u = o5.f14901k;
                            s4.f10054n = Collections.singletonList(bArr3);
                            interfaceC0455b0.c(new A0(s4));
                            this.e = true;
                            C0414a3 c0414a35 = this.f10505j;
                            h6 = c0414a35.h(i6);
                            InterfaceC0455b0[] interfaceC0455b0Arr = this.f10498a.f12333c;
                            C0660fo c0660fo3 = this.f10509n;
                            if (h6) {
                                c0660fo3.g(AbstractC0821jb.f(c0414a35.f11294c, (byte[]) c0414a35.f11296f), (byte[]) c0414a35.f11296f);
                                c0660fo3.j(5);
                                AbstractC0821jb.c(j7, c0660fo3, interfaceC0455b0Arr);
                            }
                            c0414a3 = this.f10506k;
                            if (c0414a3.h(i6)) {
                                c0660fo3.g(AbstractC0821jb.f(c0414a3.f11294c, (byte[]) c0414a3.f11296f), (byte[]) c0414a3.f11296f);
                                c0660fo3.j(5);
                                AbstractC0821jb.c(j7, c0660fo3, interfaceC0455b0Arr);
                            }
                            i11 = i10 >> 1;
                            long j8 = this.f10508m;
                            U2 u23 = this.f10501d;
                            boolean z9 = this.e;
                            u23.g = false;
                            u23.f10370h = false;
                            u23.e = j8;
                            u23.f10368d = 0;
                            u23.f10366b = j6;
                            if (i11 >= 32 || i11 == 40) {
                                z5 = true;
                            } else {
                                if (u23.f10371i && !u23.f10372j) {
                                    if (z9) {
                                        u23.a(i7);
                                    }
                                    u23.f10371i = false;
                                }
                                if (i11 > 35 && i11 != 39) {
                                    z5 = true;
                                } else {
                                    z5 = true;
                                    u23.f10370h = !u23.f10372j;
                                    u23.f10372j = true;
                                }
                            }
                            if (i11 < 16 && i11 <= 21) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            u23.f10367c = z6;
                            if (!z6 && i11 > 9) {
                                z5 = false;
                            }
                            u23.f10369f = z5;
                            if (this.e) {
                                c0414a34.g(i11);
                                c0414a33.g(i11);
                                c0414a32.g(i11);
                            }
                            c0414a35.g(i11);
                            c0414a3.g(i11);
                            i13 = i9;
                            i14 = i8;
                            bArr2 = bArr;
                        }
                    }
                    i7 = i18;
                    i8 = i14;
                    bArr = bArr2;
                    i9 = i15;
                    i10 = i16;
                    C0414a3 c0414a352 = this.f10505j;
                    h6 = c0414a352.h(i6);
                    InterfaceC0455b0[] interfaceC0455b0Arr2 = this.f10498a.f12333c;
                    C0660fo c0660fo32 = this.f10509n;
                    if (h6) {
                    }
                    c0414a3 = this.f10506k;
                    if (c0414a3.h(i6)) {
                    }
                    i11 = i10 >> 1;
                    long j82 = this.f10508m;
                    U2 u232 = this.f10501d;
                    boolean z92 = this.e;
                    u232.g = false;
                    u232.f10370h = false;
                    u232.e = j82;
                    u232.f10368d = 0;
                    u232.f10366b = j6;
                    if (i11 >= 32) {
                    }
                    z5 = true;
                    if (i11 < 16) {
                    }
                    z6 = false;
                    u232.f10367c = z6;
                    if (!z6) {
                        z5 = false;
                    }
                    u232.f10369f = z5;
                    if (this.e) {
                    }
                    c0414a352.g(i11);
                    c0414a3.g(i11);
                    i13 = i9;
                    i14 = i8;
                    bArr2 = bArr;
                } else {
                    b(bArr2, i13, i14);
                    return;
                }
            }
            c0660fo2 = c0660fo;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void d(boolean z5) {
        K.w(this.f10500c);
        int i6 = AbstractC1230sp.f14158a;
        if (z5) {
            U2 u22 = this.f10501d;
            long j6 = this.f10507l;
            u22.f10375m = u22.f10367c;
            u22.a((int) (j6 - u22.f10366b));
            u22.f10373k = u22.f10366b;
            u22.f10366b = j6;
            u22.a(0);
            u22.f10371i = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void e(H h6, C0850k3 c0850k3) {
        c0850k3.b();
        c0850k3.c();
        this.f10499b = (String) c0850k3.e;
        c0850k3.c();
        InterfaceC0455b0 r5 = h6.r(c0850k3.f12752c, 2);
        this.f10500c = r5;
        this.f10501d = new U2(r5);
        this.f10498a.b(h6, c0850k3);
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        this.f10508m = j6;
    }
}
