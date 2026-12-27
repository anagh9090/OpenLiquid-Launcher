package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class T2 implements M2 {

    /* renamed from: a, reason: collision with root package name */
    public final C0720h3 f10267a;
    public long e;
    public String g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC0455b0 f10272h;

    /* renamed from: i, reason: collision with root package name */
    public S2 f10273i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10274j;

    /* renamed from: l, reason: collision with root package name */
    public boolean f10276l;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f10271f = new boolean[3];

    /* renamed from: b, reason: collision with root package name */
    public final C0414a3 f10268b = new C0414a3(7);

    /* renamed from: c, reason: collision with root package name */
    public final C0414a3 f10269c = new C0414a3(8);

    /* renamed from: d, reason: collision with root package name */
    public final C0414a3 f10270d = new C0414a3(6);

    /* renamed from: k, reason: collision with root package name */
    public long f10275k = -9223372036854775807L;

    /* renamed from: m, reason: collision with root package name */
    public final C0660fo f10277m = new C0660fo();

    public T2(C0720h3 c0720h3) {
        this.f10267a = c0720h3;
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void a() {
        this.e = 0L;
        this.f10276l = false;
        this.f10275k = -9223372036854775807L;
        AbstractC0821jb.y(this.f10271f);
        this.f10268b.f();
        this.f10269c.f();
        this.f10270d.f();
        S2 s22 = this.f10273i;
        if (s22 != null) {
            s22.g = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x023d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01db  */
    @Override // com.google.android.gms.internal.ads.M2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C0660fo c0660fo) {
        C0414a3 c0414a3;
        C0414a3 c0414a32;
        C0414a3 c0414a33;
        int i6;
        byte[] bArr;
        int i7;
        int i8;
        int i9;
        byte[] bArr2;
        int i10;
        long j6;
        S2 s22;
        int i11;
        int i12;
        boolean z5;
        boolean z6;
        K.w(this.f10272h);
        int i13 = AbstractC1230sp.f14158a;
        int i14 = c0660fo.f12172b;
        int i15 = c0660fo.f12173c;
        byte[] bArr3 = c0660fo.f12171a;
        this.e += c0660fo.n();
        this.f10272h.f(c0660fo.n(), c0660fo);
        while (true) {
            int a6 = AbstractC0821jb.a(bArr3, i14, i15, this.f10271f);
            c0414a3 = this.f10270d;
            c0414a32 = this.f10269c;
            c0414a33 = this.f10268b;
            if (a6 == i15) {
                break;
            }
            int i16 = a6 + 3;
            int i17 = bArr3[i16] & 31;
            int i18 = a6 - i14;
            if (i18 > 0) {
                if (!this.f10274j) {
                    c0414a33.e(bArr3, i14, a6);
                    c0414a32.e(bArr3, i14, a6);
                }
                c0414a3.e(bArr3, i14, a6);
            }
            int i19 = i15 - a6;
            long j7 = this.e - i19;
            if (i18 < 0) {
                i7 = -i18;
            } else {
                i7 = 0;
            }
            long j8 = this.f10275k;
            if (!this.f10274j) {
                c0414a33.h(i7);
                c0414a32.h(i7);
                if (!this.f10274j) {
                    if (c0414a33.e && c0414a32.e) {
                        ArrayList arrayList = new ArrayList();
                        i8 = i19;
                        arrayList.add(Arrays.copyOf((byte[]) c0414a33.f11296f, c0414a33.f11294c));
                        arrayList.add(Arrays.copyOf((byte[]) c0414a32.f11296f, c0414a32.f11294c));
                        i10 = i16;
                        Oq u4 = AbstractC0821jb.u((byte[]) c0414a33.f11296f, 4, c0414a33.f11294c);
                        i9 = i15;
                        bArr2 = bArr3;
                        C0542d0 c0542d0 = new C0542d0((byte[]) c0414a32.f11296f, 4, c0414a32.f11294c);
                        int m5 = c0542d0.m();
                        c0542d0.m();
                        c0542d0.g();
                        c0542d0.l();
                        Si si = new Si(m5);
                        String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(u4.f9649a), Integer.valueOf(u4.f9650b), Integer.valueOf(u4.f9651c));
                        InterfaceC0455b0 interfaceC0455b0 = this.f10272h;
                        j6 = j7;
                        S s4 = new S();
                        s4.f10043a = this.g;
                        s4.b("video/avc");
                        s4.f10049i = format;
                        s4.f10057q = u4.e;
                        s4.f10058r = u4.f9653f;
                        s4.f10064x = new PD(null, u4.f9656j, u4.f9657k, u4.f9658l, u4.f9654h + 8, u4.f9655i + 8);
                        s4.f10061u = u4.g;
                        s4.f10054n = arrayList;
                        interfaceC0455b0.c(new A0(s4));
                        this.f10274j = true;
                        this.f10273i.f10075b.append(u4.f9652d, u4);
                        this.f10273i.f10076c.append(m5, si);
                        c0414a33.f();
                        c0414a32.f();
                    }
                } else {
                    i8 = i19;
                    i9 = i15;
                    bArr2 = bArr3;
                    i10 = i16;
                    j6 = j7;
                    if (c0414a33.e) {
                        Oq u5 = AbstractC0821jb.u((byte[]) c0414a33.f11296f, 4, c0414a33.f11294c);
                        this.f10273i.f10075b.append(u5.f9652d, u5);
                        c0414a33.f();
                    } else if (c0414a32.e) {
                        C0542d0 c0542d02 = new C0542d0((byte[]) c0414a32.f11296f, 4, c0414a32.f11294c);
                        int m6 = c0542d02.m();
                        c0542d02.m();
                        c0542d02.g();
                        c0542d02.l();
                        this.f10273i.f10076c.append(m6, new Si(m6));
                        c0414a32.f();
                    }
                }
                if (c0414a3.h(i7)) {
                    int f6 = AbstractC0821jb.f(c0414a3.f11294c, (byte[]) c0414a3.f11296f);
                    byte[] bArr4 = (byte[]) c0414a3.f11296f;
                    C0660fo c0660fo2 = this.f10277m;
                    c0660fo2.g(f6, bArr4);
                    c0660fo2.i(4);
                    AbstractC0821jb.c(j8, c0660fo2, this.f10267a.f12333c);
                }
                s22 = this.f10273i;
                boolean z7 = this.f10274j;
                if (s22.f10077d == 9) {
                    i11 = 1;
                } else {
                    if (z7 && s22.g) {
                        long j9 = s22.e;
                        int i20 = i8 + ((int) (j6 - j9));
                        long j10 = s22.f10080i;
                        if (j10 != -9223372036854775807L) {
                            s22.f10074a.e(j10, s22.f10081j ? 1 : 0, (int) (j9 - s22.f10079h), i20, null);
                        }
                    }
                    s22.f10079h = s22.e;
                    s22.f10080i = s22.f10078f;
                    s22.f10081j = false;
                    i11 = 1;
                    s22.g = true;
                }
                boolean z8 = s22.f10082k;
                boolean z9 = s22.f10081j;
                i12 = s22.f10077d;
                if (i12 != 5 || (z8 && i12 == i11)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z5 | z9;
                s22.f10081j = z6;
                if (!z6) {
                    this.f10276l = false;
                }
                long j11 = this.f10275k;
                if (this.f10274j) {
                    c0414a33.g(i17);
                    c0414a32.g(i17);
                }
                c0414a3.g(i17);
                S2 s23 = this.f10273i;
                boolean z10 = this.f10276l;
                s23.f10077d = i17;
                s23.f10078f = j11;
                s23.e = j6;
                s23.f10082k = z10;
                i14 = i10;
                i15 = i9;
                bArr3 = bArr2;
            }
            i8 = i19;
            i9 = i15;
            bArr2 = bArr3;
            i10 = i16;
            j6 = j7;
            if (c0414a3.h(i7)) {
            }
            s22 = this.f10273i;
            boolean z72 = this.f10274j;
            if (s22.f10077d == 9) {
            }
            boolean z82 = s22.f10082k;
            boolean z92 = s22.f10081j;
            i12 = s22.f10077d;
            if (i12 != 5) {
            }
            z5 = true;
            z6 = z5 | z92;
            s22.f10081j = z6;
            if (!z6) {
            }
            long j112 = this.f10275k;
            if (this.f10274j) {
            }
            c0414a3.g(i17);
            S2 s232 = this.f10273i;
            boolean z102 = this.f10276l;
            s232.f10077d = i17;
            s232.f10078f = j112;
            s232.e = j6;
            s232.f10082k = z102;
            i14 = i10;
            i15 = i9;
            bArr3 = bArr2;
        }
        int i21 = i15;
        byte[] bArr5 = bArr3;
        if (!this.f10274j) {
            i6 = i21;
            bArr = bArr5;
            c0414a33.e(bArr, i14, i6);
            c0414a32.e(bArr, i14, i6);
        } else {
            i6 = i21;
            bArr = bArr5;
        }
        c0414a3.e(bArr, i14, i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.M2
    public final void d(boolean z5) {
        K.w(this.f10272h);
        int i6 = AbstractC1230sp.f14158a;
        if (z5) {
            S2 s22 = this.f10273i;
            long j6 = this.e;
            boolean z6 = s22.f10082k;
            boolean z7 = s22.f10081j;
            int i7 = s22.f10077d;
            char c6 = 1;
            if (i7 != 5 && (!z6 || i7 != 1)) {
                c6 = 0;
            }
            boolean z8 = (z7 ? 1 : 0) | c6;
            s22.f10081j = z8;
            s22.e = j6;
            long j7 = s22.f10080i;
            if (j7 != -9223372036854775807L) {
                s22.f10074a.e(j7, z8 ? 1 : 0, (int) (j6 - s22.f10079h), 0, null);
            }
            s22.g = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void e(H h6, C0850k3 c0850k3) {
        c0850k3.b();
        c0850k3.c();
        this.g = (String) c0850k3.e;
        c0850k3.c();
        InterfaceC0455b0 r5 = h6.r(c0850k3.f12752c, 2);
        this.f10272h = r5;
        this.f10273i = new S2(r5);
        this.f10267a.b(h6, c0850k3);
    }

    @Override // com.google.android.gms.internal.ads.M2
    public final void f(int i6, long j6) {
        boolean z5;
        this.f10275k = j6;
        int i7 = i6 & 2;
        boolean z6 = this.f10276l;
        if (i7 != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f10276l = z5 | z6;
    }
}
