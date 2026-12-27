package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.zA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1516zA extends AA {

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f15755o;

    /* renamed from: p, reason: collision with root package name */
    public final int f15756p;

    /* renamed from: q, reason: collision with root package name */
    public int f15757q;

    /* renamed from: r, reason: collision with root package name */
    public final C1252tA f15758r;

    public C1516zA(C1252tA c1252tA, int i6) {
        super(17);
        if (i6 >= 0) {
            int max = Math.max(i6, 20);
            this.f15755o = new byte[max];
            this.f15756p = max;
            this.f15758r = c1252tA;
            return;
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void c0(byte b2) {
        if (this.f15757q == this.f15756p) {
            s0();
        }
        int i6 = this.f15757q;
        this.f15757q = i6 + 1;
        this.f15755o[i6] = b2;
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void d0(int i6, boolean z5) {
        t0(11);
        w0(i6 << 3);
        int i7 = this.f15757q;
        this.f15757q = i7 + 1;
        this.f15755o[i7] = z5 ? (byte) 1 : (byte) 0;
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void e0(int i6, AbstractC1296uA abstractC1296uA) {
        p0((i6 << 3) | 2);
        p0(abstractC1296uA.h());
        abstractC1296uA.o(this);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void f0(int i6, int i7) {
        t0(14);
        w0((i6 << 3) | 5);
        u0(i7);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void g0(int i6) {
        t0(4);
        u0(i6);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void h0(int i6, long j6) {
        t0(18);
        w0((i6 << 3) | 1);
        v0(j6);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void i0(long j6) {
        t0(8);
        v0(j6);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void j0(int i6, int i7) {
        t0(20);
        w0(i6 << 3);
        if (i7 >= 0) {
            w0(i7);
        } else {
            x0(i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void k0(int i6) {
        if (i6 >= 0) {
            p0(i6);
        } else {
            r0(i6);
        }
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void l0(int i6, AbstractC0901lA abstractC0901lA, InterfaceC1122qB interfaceC1122qB) {
        p0((i6 << 3) | 2);
        p0(abstractC0901lA.a(interfaceC1122qB));
        interfaceC1122qB.h(abstractC0901lA, this.f7168l);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void m0(int i6, String str) {
        p0((i6 << 3) | 2);
        try {
            int length = str.length() * 3;
            int Z5 = AA.Z(length);
            int i7 = Z5 + length;
            int i8 = this.f15756p;
            if (i7 > i8) {
                byte[] bArr = new byte[length];
                int b2 = BB.b(str, bArr, 0, length);
                p0(b2);
                y0(bArr, 0, b2);
                return;
            }
            if (i7 > i8 - this.f15757q) {
                s0();
            }
            int Z6 = AA.Z(str.length());
            int i9 = this.f15757q;
            byte[] bArr2 = this.f15755o;
            try {
                if (Z6 == Z5) {
                    int i10 = i9 + Z6;
                    this.f15757q = i10;
                    int b6 = BB.b(str, bArr2, i10, i8 - i10);
                    this.f15757q = i9;
                    w0((b6 - i9) - Z6);
                    this.f15757q = b6;
                } else {
                    int c6 = BB.c(str);
                    w0(c6);
                    this.f15757q = BB.b(str, bArr2, this.f15757q, c6);
                }
            } catch (AB e) {
                this.f15757q = i9;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e4) {
                throw new X0.c(e4);
            }
        } catch (AB e6) {
            b0(str, e6);
        }
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void n0(int i6, int i7) {
        p0((i6 << 3) | i7);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void o0(int i6, int i7) {
        t0(20);
        w0(i6 << 3);
        w0(i7);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void p0(int i6) {
        t0(5);
        w0(i6);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void q0(int i6, long j6) {
        t0(20);
        w0(i6 << 3);
        x0(j6);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void r0(long j6) {
        t0(10);
        x0(j6);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final void s(byte[] bArr, int i6, int i7) {
        y0(bArr, i6, i7);
    }

    public final void s0() {
        this.f15758r.write(this.f15755o, 0, this.f15757q);
        this.f15757q = 0;
    }

    public final void t0(int i6) {
        if (this.f15756p - this.f15757q < i6) {
            s0();
        }
    }

    public final void u0(int i6) {
        int i7 = this.f15757q;
        int i8 = i7 + 1;
        this.f15757q = i8;
        byte[] bArr = this.f15755o;
        bArr[i7] = (byte) (i6 & 255);
        int i9 = i7 + 2;
        this.f15757q = i9;
        bArr[i8] = (byte) ((i6 >> 8) & 255);
        int i10 = i7 + 3;
        this.f15757q = i10;
        bArr[i9] = (byte) ((i6 >> 16) & 255);
        this.f15757q = i7 + 4;
        bArr[i10] = (byte) ((i6 >> 24) & 255);
    }

    public final void v0(long j6) {
        int i6 = this.f15757q;
        int i7 = i6 + 1;
        this.f15757q = i7;
        byte[] bArr = this.f15755o;
        bArr[i6] = (byte) (j6 & 255);
        int i8 = i6 + 2;
        this.f15757q = i8;
        bArr[i7] = (byte) ((j6 >> 8) & 255);
        int i9 = i6 + 3;
        this.f15757q = i9;
        bArr[i8] = (byte) ((j6 >> 16) & 255);
        int i10 = i6 + 4;
        this.f15757q = i10;
        bArr[i9] = (byte) (255 & (j6 >> 24));
        int i11 = i6 + 5;
        this.f15757q = i11;
        bArr[i10] = (byte) (((int) (j6 >> 32)) & 255);
        int i12 = i6 + 6;
        this.f15757q = i12;
        bArr[i11] = (byte) (((int) (j6 >> 40)) & 255);
        int i13 = i6 + 7;
        this.f15757q = i13;
        bArr[i12] = (byte) (((int) (j6 >> 48)) & 255);
        this.f15757q = i6 + 8;
        bArr[i13] = (byte) (((int) (j6 >> 56)) & 255);
    }

    public final void w0(int i6) {
        boolean z5 = AA.f7167n;
        byte[] bArr = this.f15755o;
        if (z5) {
            while ((i6 & (-128)) != 0) {
                int i7 = this.f15757q;
                this.f15757q = i7 + 1;
                AbstractC1473yB.k(bArr, i7, (byte) ((i6 | 128) & 255));
                i6 >>>= 7;
            }
            int i8 = this.f15757q;
            this.f15757q = i8 + 1;
            AbstractC1473yB.k(bArr, i8, (byte) i6);
            return;
        }
        while ((i6 & (-128)) != 0) {
            int i9 = this.f15757q;
            this.f15757q = i9 + 1;
            bArr[i9] = (byte) ((i6 | 128) & 255);
            i6 >>>= 7;
        }
        int i10 = this.f15757q;
        this.f15757q = i10 + 1;
        bArr[i10] = (byte) i6;
    }

    public final void x0(long j6) {
        boolean z5 = AA.f7167n;
        byte[] bArr = this.f15755o;
        if (z5) {
            while (true) {
                int i6 = (int) j6;
                if ((j6 & (-128)) == 0) {
                    int i7 = this.f15757q;
                    this.f15757q = i7 + 1;
                    AbstractC1473yB.k(bArr, i7, (byte) i6);
                    return;
                } else {
                    int i8 = this.f15757q;
                    this.f15757q = i8 + 1;
                    AbstractC1473yB.k(bArr, i8, (byte) ((i6 | 128) & 255));
                    j6 >>>= 7;
                }
            }
        } else {
            while (true) {
                int i9 = (int) j6;
                if ((j6 & (-128)) == 0) {
                    int i10 = this.f15757q;
                    this.f15757q = i10 + 1;
                    bArr[i10] = (byte) i9;
                    return;
                } else {
                    int i11 = this.f15757q;
                    this.f15757q = i11 + 1;
                    bArr[i11] = (byte) ((i9 | 128) & 255);
                    j6 >>>= 7;
                }
            }
        }
    }

    public final void y0(byte[] bArr, int i6, int i7) {
        int i8 = this.f15757q;
        int i9 = this.f15756p;
        int i10 = i9 - i8;
        byte[] bArr2 = this.f15755o;
        if (i10 >= i7) {
            System.arraycopy(bArr, i6, bArr2, i8, i7);
            this.f15757q += i7;
            return;
        }
        System.arraycopy(bArr, i6, bArr2, i8, i10);
        int i11 = i6 + i10;
        this.f15757q = i9;
        s0();
        int i12 = i7 - i10;
        if (i12 <= i9) {
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            this.f15757q = i12;
        } else {
            this.f15758r.write(bArr, i11, i12);
        }
    }
}
