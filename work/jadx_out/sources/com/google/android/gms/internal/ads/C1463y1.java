package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.y1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1463y1 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0455b0 f15487a;

    /* renamed from: d, reason: collision with root package name */
    public H1 f15490d;
    public C1331v1 e;

    /* renamed from: f, reason: collision with root package name */
    public int f15491f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f15492h;

    /* renamed from: i, reason: collision with root package name */
    public int f15493i;

    /* renamed from: l, reason: collision with root package name */
    public boolean f15496l;

    /* renamed from: b, reason: collision with root package name */
    public final G1 f15488b = new G1();

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f15489c = new C0660fo();

    /* renamed from: j, reason: collision with root package name */
    public final C0660fo f15494j = new C0660fo(1);

    /* renamed from: k, reason: collision with root package name */
    public final C0660fo f15495k = new C0660fo();

    public C1463y1(InterfaceC0455b0 interfaceC0455b0, H1 h1, C1331v1 c1331v1) {
        this.f15487a = interfaceC0455b0;
        this.f15490d = h1;
        this.e = c1331v1;
        this.f15490d = h1;
        this.e = c1331v1;
        interfaceC0455b0.c(h1.f8504a.f7863f);
        c();
    }

    public final int a(int i6, int i7) {
        C0660fo c0660fo;
        boolean z5;
        boolean z6;
        int i8;
        F1 b2 = b();
        if (b2 == null) {
            return 0;
        }
        G1 g12 = this.f15488b;
        int i9 = b2.f7951d;
        if (i9 != 0) {
            c0660fo = g12.f8255n;
        } else {
            int i10 = AbstractC1230sp.f14158a;
            byte[] bArr = b2.e;
            i9 = bArr.length;
            C0660fo c0660fo2 = this.f15495k;
            c0660fo2.g(i9, bArr);
            c0660fo = c0660fo2;
        }
        int i11 = this.f15491f;
        if (g12.f8252k && g12.f8253l[i11]) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 || i7 != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (true != z6) {
            i8 = 0;
        } else {
            i8 = 128;
        }
        C0660fo c0660fo3 = this.f15494j;
        c0660fo3.f12171a[0] = (byte) (i8 | i9);
        c0660fo3.i(0);
        InterfaceC0455b0 interfaceC0455b0 = this.f15487a;
        interfaceC0455b0.a(c0660fo3, 1, 1);
        interfaceC0455b0.a(c0660fo, i9, 1);
        if (!z6) {
            return i9 + 1;
        }
        C0660fo c0660fo4 = this.f15489c;
        if (!z5) {
            c0660fo4.f(8);
            byte[] bArr2 = c0660fo4.f12171a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) i7;
            bArr2[4] = (byte) ((i6 >> 24) & 255);
            bArr2[5] = (byte) ((i6 >> 16) & 255);
            bArr2[6] = (byte) ((i6 >> 8) & 255);
            bArr2[7] = (byte) (i6 & 255);
            interfaceC0455b0.a(c0660fo4, 8, 1);
            return i9 + 9;
        }
        int i12 = i9 + 1;
        C0660fo c0660fo5 = g12.f8255n;
        int y5 = c0660fo5.y();
        c0660fo5.j(-2);
        int i13 = (y5 * 6) + 2;
        if (i7 != 0) {
            c0660fo4.f(i13);
            byte[] bArr3 = c0660fo4.f12171a;
            c0660fo5.e(bArr3, 0, i13);
            int i14 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i7;
            bArr3[2] = (byte) ((i14 >> 8) & 255);
            bArr3[3] = (byte) (i14 & 255);
        } else {
            c0660fo4 = c0660fo5;
        }
        interfaceC0455b0.a(c0660fo4, i13, 1);
        return i12 + i13;
    }

    public final F1 b() {
        if (this.f15496l) {
            G1 g12 = this.f15488b;
            C1331v1 c1331v1 = g12.f8244a;
            int i6 = AbstractC1230sp.f14158a;
            int i7 = c1331v1.f14926a;
            F1 f12 = g12.f8254m;
            if (f12 == null) {
                f12 = this.f15490d.f8504a.f7867k[i7];
            }
            if (f12 != null && f12.f7948a) {
                return f12;
            }
            return null;
        }
        return null;
    }

    public final void c() {
        G1 g12 = this.f15488b;
        g12.f8247d = 0;
        g12.f8257p = 0L;
        g12.f8258q = false;
        g12.f8252k = false;
        g12.f8256o = false;
        g12.f8254m = null;
        this.f15491f = 0;
        this.f15492h = 0;
        this.g = 0;
        this.f15493i = 0;
        this.f15496l = false;
    }

    public final boolean d() {
        this.f15491f++;
        if (!this.f15496l) {
            return false;
        }
        int i6 = this.g + 1;
        this.g = i6;
        int[] iArr = this.f15488b.g;
        int i7 = this.f15492h;
        if (i6 != iArr[i7]) {
            return true;
        }
        this.f15492h = i7 + 1;
        this.g = 0;
        return false;
    }
}
