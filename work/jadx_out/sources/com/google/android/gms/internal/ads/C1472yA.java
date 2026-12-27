package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.yA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1472yA extends AA {

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f15514o;

    /* renamed from: p, reason: collision with root package name */
    public final int f15515p;

    /* renamed from: q, reason: collision with root package name */
    public int f15516q;

    public C1472yA(int i6, byte[] bArr) {
        super(17);
        int length = bArr.length;
        if (((length - i6) | i6) >= 0) {
            this.f15514o = bArr;
            this.f15516q = 0;
            this.f15515p = i6;
            return;
        }
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i6)));
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void c0(byte b2) {
        try {
            byte[] bArr = this.f15514o;
            int i6 = this.f15516q;
            this.f15516q = i6 + 1;
            bArr[i6] = b2;
        } catch (IndexOutOfBoundsException e) {
            throw new X0.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15516q), Integer.valueOf(this.f15515p), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void d0(int i6, boolean z5) {
        p0(i6 << 3);
        c0(z5 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void e0(int i6, AbstractC1296uA abstractC1296uA) {
        p0((i6 << 3) | 2);
        p0(abstractC1296uA.h());
        abstractC1296uA.o(this);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void f0(int i6, int i7) {
        p0((i6 << 3) | 5);
        g0(i7);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void g0(int i6) {
        try {
            byte[] bArr = this.f15514o;
            int i7 = this.f15516q;
            int i8 = i7 + 1;
            this.f15516q = i8;
            bArr[i7] = (byte) (i6 & 255);
            int i9 = i7 + 2;
            this.f15516q = i9;
            bArr[i8] = (byte) ((i6 >> 8) & 255);
            int i10 = i7 + 3;
            this.f15516q = i10;
            bArr[i9] = (byte) ((i6 >> 16) & 255);
            this.f15516q = i7 + 4;
            bArr[i10] = (byte) ((i6 >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new X0.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15516q), Integer.valueOf(this.f15515p), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void h0(int i6, long j6) {
        p0((i6 << 3) | 1);
        i0(j6);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void i0(long j6) {
        try {
            byte[] bArr = this.f15514o;
            int i6 = this.f15516q;
            int i7 = i6 + 1;
            this.f15516q = i7;
            bArr[i6] = (byte) (((int) j6) & 255);
            int i8 = i6 + 2;
            this.f15516q = i8;
            bArr[i7] = (byte) (((int) (j6 >> 8)) & 255);
            int i9 = i6 + 3;
            this.f15516q = i9;
            bArr[i8] = (byte) (((int) (j6 >> 16)) & 255);
            int i10 = i6 + 4;
            this.f15516q = i10;
            bArr[i9] = (byte) (((int) (j6 >> 24)) & 255);
            int i11 = i6 + 5;
            this.f15516q = i11;
            bArr[i10] = (byte) (((int) (j6 >> 32)) & 255);
            int i12 = i6 + 6;
            this.f15516q = i12;
            bArr[i11] = (byte) (((int) (j6 >> 40)) & 255);
            int i13 = i6 + 7;
            this.f15516q = i13;
            bArr[i12] = (byte) (((int) (j6 >> 48)) & 255);
            this.f15516q = i6 + 8;
            bArr[i13] = (byte) (((int) (j6 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new X0.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15516q), Integer.valueOf(this.f15515p), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void j0(int i6, int i7) {
        p0(i6 << 3);
        k0(i7);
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
        int i7 = this.f15516q;
        try {
            int Z5 = AA.Z(str.length() * 3);
            int Z6 = AA.Z(str.length());
            byte[] bArr = this.f15514o;
            int i8 = this.f15515p;
            if (Z6 == Z5) {
                int i9 = i7 + Z6;
                this.f15516q = i9;
                int b2 = BB.b(str, bArr, i9, i8 - i9);
                this.f15516q = i7;
                p0((b2 - i7) - Z6);
                this.f15516q = b2;
                return;
            }
            p0(BB.c(str));
            int i10 = this.f15516q;
            this.f15516q = BB.b(str, bArr, i10, i8 - i10);
        } catch (AB e) {
            this.f15516q = i7;
            b0(str, e);
        } catch (IndexOutOfBoundsException e4) {
            throw new X0.c(e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void n0(int i6, int i7) {
        p0((i6 << 3) | i7);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void o0(int i6, int i7) {
        p0(i6 << 3);
        p0(i7);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void p0(int i6) {
        while (true) {
            int i7 = i6 & (-128);
            byte[] bArr = this.f15514o;
            if (i7 == 0) {
                int i8 = this.f15516q;
                this.f15516q = i8 + 1;
                bArr[i8] = (byte) i6;
                return;
            } else {
                try {
                    int i9 = this.f15516q;
                    this.f15516q = i9 + 1;
                    bArr[i9] = (byte) ((i6 | 128) & 255);
                    i6 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new X0.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15516q), Integer.valueOf(this.f15515p), 1), e);
                }
            }
            throw new X0.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15516q), Integer.valueOf(this.f15515p), 1), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void q0(int i6, long j6) {
        p0(i6 << 3);
        r0(j6);
    }

    @Override // com.google.android.gms.internal.ads.AA
    public final void r0(long j6) {
        byte[] bArr = this.f15514o;
        boolean z5 = AA.f7167n;
        int i6 = this.f15515p;
        if (!z5 || i6 - this.f15516q < 10) {
            while ((j6 & (-128)) != 0) {
                try {
                    int i7 = this.f15516q;
                    this.f15516q = i7 + 1;
                    bArr[i7] = (byte) ((((int) j6) | 128) & 255);
                    j6 >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new X0.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15516q), Integer.valueOf(i6), 1), e);
                }
            }
            int i8 = this.f15516q;
            this.f15516q = i8 + 1;
            bArr[i8] = (byte) j6;
            return;
        }
        while (true) {
            int i9 = (int) j6;
            if ((j6 & (-128)) == 0) {
                int i10 = this.f15516q;
                this.f15516q = 1 + i10;
                AbstractC1473yB.k(bArr, i10, (byte) i9);
                return;
            } else {
                int i11 = this.f15516q;
                this.f15516q = i11 + 1;
                AbstractC1473yB.k(bArr, i11, (byte) ((i9 | 128) & 255));
                j6 >>>= 7;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final void s(byte[] bArr, int i6, int i7) {
        try {
            System.arraycopy(bArr, i6, this.f15514o, this.f15516q, i7);
            this.f15516q += i7;
        } catch (IndexOutOfBoundsException e) {
            throw new X0.c(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f15516q), Integer.valueOf(this.f15515p), Integer.valueOf(i7)), e);
        }
    }
}
