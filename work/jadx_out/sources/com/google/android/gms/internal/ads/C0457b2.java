package com.google.android.gms.internal.ads;

import java.io.EOFException;

/* renamed from: com.google.android.gms.internal.ads.b2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0457b2 implements InterfaceC0455b0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0455b0 f11408a;

    /* renamed from: b, reason: collision with root package name */
    public final W1 f11409b;
    public Y1 g;

    /* renamed from: h, reason: collision with root package name */
    public A0 f11413h;

    /* renamed from: d, reason: collision with root package name */
    public int f11411d = 0;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f11412f = AbstractC1230sp.f14162f;

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f11410c = new C0660fo();

    public C0457b2(InterfaceC0455b0 interfaceC0455b0, W1 w1) {
        this.f11408a = interfaceC0455b0;
        this.f11409b = w1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void a(C0660fo c0660fo, int i6, int i7) {
        if (this.g == null) {
            this.f11408a.a(c0660fo, i6, i7);
            return;
        }
        g(i6);
        c0660fo.e(this.f11412f, this.e, i6);
        this.e += i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final int b(InterfaceC0469bE interfaceC0469bE, int i6, boolean z5) {
        if (this.g == null) {
            return this.f11408a.b(interfaceC0469bE, i6, z5);
        }
        g(i6);
        int e = interfaceC0469bE.e(this.f11412f, this.e, i6);
        if (e == -1) {
            if (z5) {
                return -1;
            }
            throw new EOFException();
        }
        this.e += e;
        return e;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void c(A0 a02) {
        boolean z5;
        Y1 y12;
        String str = a02.f7130m;
        str.getClass();
        if (AbstractC0734ha.b(str) == 3) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        boolean equals = a02.equals(this.f11413h);
        W1 w1 = this.f11409b;
        if (!equals) {
            this.f11413h = a02;
            if (w1.c(a02)) {
                y12 = w1.e(a02);
            } else {
                y12 = null;
            }
            this.g = y12;
        }
        Y1 y13 = this.g;
        InterfaceC0455b0 interfaceC0455b0 = this.f11408a;
        if (y13 == null) {
            interfaceC0455b0.c(a02);
            return;
        }
        S s4 = new S(a02);
        s4.b("application/x-media3-cues");
        s4.f10049i = a02.f7130m;
        s4.f10056p = Long.MAX_VALUE;
        s4.f10041E = w1.h(a02);
        interfaceC0455b0.c(new A0(s4));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final int d(InterfaceC0469bE interfaceC0469bE, int i6, boolean z5) {
        return b(interfaceC0469bE, i6, z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void e(long j6, int i6, int i7, int i8, C0411a0 c0411a0) {
        boolean z5;
        if (this.g == null) {
            this.f11408a.e(j6, i6, i7, i8, c0411a0);
            return;
        }
        if (c0411a0 == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.S("DRM on subtitles is not supported", z5);
        int i9 = (this.e - i8) - i7;
        this.g.c(i9, i7, new C0413a2(this, j6, i6), this.f11412f);
        int i10 = i9 + i7;
        this.f11411d = i10;
        if (i10 == this.e) {
            this.f11411d = 0;
            this.e = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void f(int i6, C0660fo c0660fo) {
        a(c0660fo, i6, 0);
    }

    public final void g(int i6) {
        byte[] bArr;
        int length = this.f11412f.length;
        int i7 = this.e;
        if (length - i7 >= i6) {
            return;
        }
        int i8 = i7 - this.f11411d;
        int max = Math.max(i8 + i8, i6 + i8);
        byte[] bArr2 = this.f11412f;
        if (max <= bArr2.length) {
            bArr = bArr2;
        } else {
            bArr = new byte[max];
        }
        System.arraycopy(bArr2, this.f11411d, bArr, 0, i8);
        this.f11411d = 0;
        this.e = i8;
        this.f11412f = bArr;
    }
}
