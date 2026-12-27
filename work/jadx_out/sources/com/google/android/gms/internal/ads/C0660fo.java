package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.fo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0660fo {

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f12169d = {'\r', '\n'};
    public static final char[] e = {'\n'};

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC1323uu f12170f = AbstractC1323uu.o(5, AbstractC1498yt.f15668a, AbstractC1498yt.f15670c, AbstractC1498yt.f15672f, AbstractC1498yt.f15671d, AbstractC1498yt.e);

    /* renamed from: a, reason: collision with root package name */
    public byte[] f12171a;

    /* renamed from: b, reason: collision with root package name */
    public int f12172b;

    /* renamed from: c, reason: collision with root package name */
    public int f12173c;

    public C0660fo(int i6, byte[] bArr) {
        this.f12171a = bArr;
        this.f12173c = i6;
    }

    public final long A() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        long j6 = bArr[i6];
        int i8 = i6 + 2;
        this.f12172b = i8;
        long j7 = bArr[i7];
        this.f12172b = i6 + 3;
        long j8 = bArr[i8];
        this.f12172b = i6 + 4;
        return ((bArr[r2] & 255) << 24) | (j6 & 255) | ((j7 & 255) << 8) | ((j8 & 255) << 16);
    }

    public final long B() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        long j6 = bArr[i6];
        int i8 = i6 + 2;
        this.f12172b = i8;
        long j7 = bArr[i7];
        int i9 = i6 + 3;
        this.f12172b = i9;
        long j8 = bArr[i8];
        int i10 = i6 + 4;
        this.f12172b = i10;
        long j9 = bArr[i9];
        int i11 = i6 + 5;
        this.f12172b = i11;
        long j10 = bArr[i10];
        int i12 = i6 + 6;
        this.f12172b = i12;
        long j11 = bArr[i11];
        this.f12172b = i6 + 7;
        long j12 = bArr[i12];
        this.f12172b = i6 + 8;
        return (bArr[r3] & 255) | ((j6 & 255) << 56) | ((j7 & 255) << 48) | ((j8 & 255) << 40) | ((j9 & 255) << 32) | ((j10 & 255) << 24) | ((j11 & 255) << 16) | ((j12 & 255) << 8);
    }

    public final long C() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        long j6 = bArr[i6];
        int i8 = i6 + 2;
        this.f12172b = i8;
        long j7 = bArr[i7];
        this.f12172b = i6 + 3;
        long j8 = bArr[i8];
        this.f12172b = i6 + 4;
        return (bArr[r2] & 255) | ((j6 & 255) << 24) | ((j7 & 255) << 16) | ((j8 & 255) << 8);
    }

    public final long D() {
        long B5 = B();
        if (B5 >= 0) {
            return B5;
        }
        throw new IllegalStateException(Up.m("Top bit not zero: ", B5));
    }

    public final long E() {
        int i6;
        int i7;
        long j6 = this.f12171a[this.f12172b];
        int i8 = 7;
        while (true) {
            i6 = 0;
            if (i8 < 0) {
                break;
            }
            if (((1 << i8) & j6) != 0) {
                i8--;
            } else if (i8 < 6) {
                j6 &= r7 - 1;
                i6 = 7 - i8;
            } else if (i8 == 7) {
                i6 = 1;
            }
        }
        if (i6 != 0) {
            for (i7 = 1; i7 < i6; i7++) {
                if ((this.f12171a[this.f12172b + i7] & 192) == 128) {
                    j6 = (j6 << 6) | (r2 & 63);
                } else {
                    throw new NumberFormatException(Up.m("Invalid UTF-8 sequence continuation byte: ", j6));
                }
            }
            this.f12172b += i6;
            return j6;
        }
        throw new NumberFormatException(Up.m("Invalid UTF-8 sequence first byte: ", j6));
    }

    public final String F() {
        int i6 = this.f12173c;
        int i7 = this.f12172b;
        if (i6 - i7 != 0) {
            while (i7 < this.f12173c && this.f12171a[i7] != 0) {
                i7++;
            }
            byte[] bArr = this.f12171a;
            int i8 = this.f12172b;
            int i9 = AbstractC1230sp.f14158a;
            String str = new String(bArr, i8, i7 - i8, AbstractC1498yt.f15670c);
            this.f12172b = i7;
            if (i7 < this.f12173c) {
                this.f12172b = i7 + 1;
            }
            return str;
        }
        return null;
    }

    public final String G(Charset charset) {
        int i6;
        K.S("Unsupported charset: ".concat(String.valueOf(charset)), f12170f.contains(charset));
        if (this.f12173c - this.f12172b == 0) {
            return null;
        }
        Charset charset2 = AbstractC1498yt.f15668a;
        if (!charset.equals(charset2)) {
            b();
        }
        if (charset.equals(AbstractC1498yt.f15670c) || charset.equals(charset2)) {
            i6 = 1;
        } else {
            i6 = 2;
            if (!charset.equals(AbstractC1498yt.f15672f) && !charset.equals(AbstractC1498yt.e) && !charset.equals(AbstractC1498yt.f15671d)) {
                throw new IllegalArgumentException("Unsupported charset: ".concat(String.valueOf(charset)));
            }
        }
        int i7 = this.f12172b;
        while (true) {
            int i8 = this.f12173c;
            if (i7 < i8 - (i6 - 1)) {
                if (charset.equals(AbstractC1498yt.f15670c) || charset.equals(AbstractC1498yt.f15668a)) {
                    byte b2 = this.f12171a[i7];
                    int i9 = AbstractC1230sp.f14158a;
                    if (b2 != 10) {
                        if (b2 == 13) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (charset.equals(AbstractC1498yt.f15672f) || charset.equals(AbstractC1498yt.f15671d)) {
                    byte[] bArr = this.f12171a;
                    if (bArr[i7] == 0) {
                        byte b6 = bArr[i7 + 1];
                        int i10 = AbstractC1230sp.f14158a;
                        if (b6 != 10) {
                            if (b6 == 13) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (charset.equals(AbstractC1498yt.e)) {
                    byte[] bArr2 = this.f12171a;
                    if (bArr2[i7 + 1] == 0) {
                        byte b7 = bArr2[i7];
                        int i11 = AbstractC1230sp.f14158a;
                        if (b7 == 10 || b7 == 13) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i7 += i6;
            } else {
                i7 = i8;
                break;
            }
        }
        String a6 = a(i7 - this.f12172b, charset);
        if (this.f12172b != this.f12173c && l(charset, f12169d) == '\r') {
            l(charset, e);
        }
        return a6;
    }

    public final String H(int i6) {
        int i7;
        if (i6 == 0) {
            return "";
        }
        int i8 = this.f12172b;
        int i9 = (i8 + i6) - 1;
        if (i9 < this.f12173c && this.f12171a[i9] == 0) {
            i7 = i6 - 1;
        } else {
            i7 = i6;
        }
        byte[] bArr = this.f12171a;
        int i10 = AbstractC1230sp.f14158a;
        String str = new String(bArr, i8, i7, AbstractC1498yt.f15670c);
        this.f12172b += i6;
        return str;
    }

    public final String a(int i6, Charset charset) {
        byte[] bArr = this.f12171a;
        int i7 = this.f12172b;
        String str = new String(bArr, i7, i6, charset);
        this.f12172b = i7 + i6;
        return str;
    }

    public final Charset b() {
        int i6 = this.f12173c;
        int i7 = this.f12172b;
        int i8 = i6 - i7;
        if (i8 >= 3) {
            byte[] bArr = this.f12171a;
            if (bArr[i7] == -17 && bArr[i7 + 1] == -69 && bArr[i7 + 2] == -65) {
                this.f12172b = i7 + 3;
                return AbstractC1498yt.f15670c;
            }
        }
        if (i8 >= 2) {
            byte[] bArr2 = this.f12171a;
            byte b2 = bArr2[i7];
            if (b2 == -2) {
                if (bArr2[i7 + 1] == -1) {
                    this.f12172b = i7 + 2;
                    return AbstractC1498yt.f15671d;
                }
                return null;
            }
            if (b2 == -1 && bArr2[i7 + 1] == -2) {
                this.f12172b = i7 + 2;
                return AbstractC1498yt.e;
            }
            return null;
        }
        return null;
    }

    public final short c() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        int i8 = bArr[i6] & 255;
        this.f12172b = i6 + 2;
        return (short) ((bArr[i7] & 255) | (i8 << 8));
    }

    public final void d(int i6) {
        byte[] bArr = this.f12171a;
        if (i6 > bArr.length) {
            this.f12171a = Arrays.copyOf(bArr, i6);
        }
    }

    public final void e(byte[] bArr, int i6, int i7) {
        System.arraycopy(this.f12171a, this.f12172b, bArr, i6, i7);
        this.f12172b += i7;
    }

    public final void f(int i6) {
        byte[] bArr = this.f12171a;
        if (bArr.length < i6) {
            bArr = new byte[i6];
        }
        g(i6, bArr);
    }

    public final void g(int i6, byte[] bArr) {
        this.f12171a = bArr;
        this.f12173c = i6;
        this.f12172b = 0;
    }

    public final void h(int i6) {
        boolean z5 = false;
        if (i6 >= 0 && i6 <= this.f12171a.length) {
            z5 = true;
        }
        K.M(z5);
        this.f12173c = i6;
    }

    public final void i(int i6) {
        boolean z5 = false;
        if (i6 >= 0 && i6 <= this.f12173c) {
            z5 = true;
        }
        K.M(z5);
        this.f12172b = i6;
    }

    public final void j(int i6) {
        i(this.f12172b + i6);
    }

    public final byte[] k() {
        return this.f12171a;
    }

    public final char l(Charset charset, char[] cArr) {
        int m5 = m(charset);
        if (m5 != 0) {
            int i6 = m5 >> 16;
            for (char c6 : cArr) {
                char c7 = (char) i6;
                if (c6 == c7) {
                    this.f12172b += (char) m5;
                    return c7;
                }
            }
        }
        return (char) 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m(Charset charset) {
        boolean z5;
        byte b2;
        int i6;
        long j6;
        char c6;
        byte b6;
        int i7;
        boolean z6 = false;
        if (charset.equals(AbstractC1498yt.f15670c) || charset.equals(AbstractC1498yt.f15668a)) {
            int i8 = this.f12173c;
            int i9 = this.f12172b;
            if (i8 - i9 > 0) {
                long j7 = this.f12171a[i9] & 255;
                char c7 = (char) j7;
                if (c7 == j7) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Ct.S(z5, "Out of range: %s", j7);
                b2 = (byte) c7;
                i6 = 1;
                j6 = b2;
                c6 = (char) j6;
                if (c6 == j6) {
                    z6 = true;
                }
                Ct.S(z6, "Out of range: %s", j6);
                return (c6 << 16) + i6;
            }
        }
        i6 = 2;
        if (charset.equals(AbstractC1498yt.f15672f) || charset.equals(AbstractC1498yt.f15671d)) {
            int i10 = this.f12173c;
            int i11 = this.f12172b;
            if (i10 - i11 >= 2) {
                byte[] bArr = this.f12171a;
                byte b7 = bArr[i11];
                b6 = bArr[i11 + 1];
                i7 = b7 << 8;
                b2 = (byte) ((char) ((b6 & 255) | i7));
                j6 = b2;
                c6 = (char) j6;
                if (c6 == j6) {
                }
                Ct.S(z6, "Out of range: %s", j6);
                return (c6 << 16) + i6;
            }
        }
        if (charset.equals(AbstractC1498yt.e)) {
            int i12 = this.f12173c;
            int i13 = this.f12172b;
            if (i12 - i13 >= 2) {
                byte[] bArr2 = this.f12171a;
                byte b8 = bArr2[i13 + 1];
                b6 = bArr2[i13];
                i7 = b8 << 8;
                b2 = (byte) ((char) ((b6 & 255) | i7));
                j6 = b2;
                c6 = (char) j6;
                if (c6 == j6) {
                }
                Ct.S(z6, "Out of range: %s", j6);
                return (c6 << 16) + i6;
            }
        }
        return 0;
    }

    public final int n() {
        return this.f12173c - this.f12172b;
    }

    public final int o() {
        return this.f12172b;
    }

    public final int p() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        int i8 = bArr[i6] & 255;
        int i9 = i6 + 2;
        this.f12172b = i9;
        int i10 = bArr[i7] & 255;
        int i11 = i6 + 3;
        this.f12172b = i11;
        int i12 = bArr[i9] & 255;
        this.f12172b = i6 + 4;
        return (bArr[i11] & 255) | (i8 << 24) | (i10 << 16) | (i12 << 8);
    }

    public final int q() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        int i8 = bArr[i6] & 255;
        int i9 = i6 + 2;
        this.f12172b = i9;
        int i10 = bArr[i7] & 255;
        int i11 = i6 + 3;
        this.f12172b = i11;
        int i12 = bArr[i9] & 255;
        this.f12172b = i6 + 4;
        return ((bArr[i11] & 255) << 24) | (i10 << 8) | i8 | (i12 << 16);
    }

    public final int r() {
        int q5 = q();
        if (q5 >= 0) {
            return q5;
        }
        throw new IllegalStateException(Up.j(q5, "Top bit not zero: "));
    }

    public final int s() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        int i8 = bArr[i6] & 255;
        this.f12172b = i6 + 2;
        return ((bArr[i7] & 255) << 8) | i8;
    }

    public final int t() {
        return (u() << 21) | (u() << 14) | (u() << 7) | u();
    }

    public final int u() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        this.f12172b = i6 + 1;
        return bArr[i6] & 255;
    }

    public final int v() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        int i8 = bArr[i6] & 255;
        this.f12172b = i6 + 2;
        int i9 = bArr[i7] & 255;
        this.f12172b = i6 + 4;
        return i9 | (i8 << 8);
    }

    public final int w() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        int i8 = bArr[i6] & 255;
        int i9 = i6 + 2;
        this.f12172b = i9;
        int i10 = bArr[i7] & 255;
        this.f12172b = i6 + 3;
        return (bArr[i9] & 255) | (i8 << 16) | (i10 << 8);
    }

    public final int x() {
        int p5 = p();
        if (p5 >= 0) {
            return p5;
        }
        throw new IllegalStateException(Up.j(p5, "Top bit not zero: "));
    }

    public final int y() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        int i8 = bArr[i6] & 255;
        this.f12172b = i6 + 2;
        return (bArr[i7] & 255) | (i8 << 8);
    }

    public final long z() {
        byte[] bArr = this.f12171a;
        int i6 = this.f12172b;
        int i7 = i6 + 1;
        this.f12172b = i7;
        long j6 = bArr[i6];
        int i8 = i6 + 2;
        this.f12172b = i8;
        long j7 = bArr[i7];
        int i9 = i6 + 3;
        this.f12172b = i9;
        long j8 = bArr[i8];
        int i10 = i6 + 4;
        this.f12172b = i10;
        long j9 = bArr[i9];
        int i11 = i6 + 5;
        this.f12172b = i11;
        long j10 = bArr[i10];
        int i12 = i6 + 6;
        this.f12172b = i12;
        long j11 = bArr[i11];
        this.f12172b = i6 + 7;
        long j12 = bArr[i12];
        this.f12172b = i6 + 8;
        return ((bArr[r3] & 255) << 56) | (255 & j6) | ((j7 & 255) << 8) | ((j8 & 255) << 16) | ((j9 & 255) << 24) | ((j10 & 255) << 32) | ((j11 & 255) << 40) | ((j12 & 255) << 48);
    }

    public C0660fo() {
        this.f12171a = AbstractC1230sp.f14162f;
    }

    public C0660fo(int i6) {
        this.f12171a = new byte[i6];
        this.f12173c = i6;
    }

    public C0660fo(byte[] bArr) {
        this.f12171a = bArr;
        this.f12173c = bArr.length;
    }
}
