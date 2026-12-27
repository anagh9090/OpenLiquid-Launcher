package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.xA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1428xA extends AbstractC1370vx {

    /* renamed from: c, reason: collision with root package name */
    public final InputStream f15275c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f15276d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f15277f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f15278h;

    /* renamed from: i, reason: collision with root package name */
    public int f15279i;

    /* renamed from: j, reason: collision with root package name */
    public int f15280j = Integer.MAX_VALUE;

    public /* synthetic */ C1428xA(InputStream inputStream) {
        Charset charset = RA.f9955a;
        this.f15275c = inputStream;
        this.f15276d = new byte[4096];
        this.e = 0;
        this.g = 0;
        this.f15279i = 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final String A() {
        int L5 = L();
        int i6 = this.g;
        int i7 = this.e;
        int i8 = i7 - i6;
        byte[] bArr = this.f15276d;
        if (L5 <= i8 && L5 > 0) {
            this.g = i6 + L5;
        } else {
            if (L5 == 0) {
                return "";
            }
            if (L5 >= 0) {
                i6 = 0;
                if (L5 <= i7) {
                    G(L5);
                    this.g = L5;
                } else {
                    bArr = I(L5);
                }
            } else {
                throw TA.c();
            }
        }
        BB.f7295a.getClass();
        return Gy.g(bArr, i6, L5);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final void B() {
        if (this.f15278h == 0) {
        } else {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final void C(int i6) {
        this.f15280j = i6;
        F();
    }

    public final void D(int i6) {
        InputStream inputStream = this.f15275c;
        int i7 = this.e;
        int i8 = this.g;
        int i9 = i7 - i8;
        if (i6 <= i9 && i6 >= 0) {
            this.g = i8 + i6;
            return;
        }
        if (i6 >= 0) {
            int i10 = this.f15279i;
            int i11 = i10 + i8;
            int i12 = this.f15280j;
            if (i11 + i6 <= i12) {
                this.f15279i = i11;
                this.e = 0;
                this.g = 0;
                while (i9 < i6) {
                    long j6 = i6 - i9;
                    try {
                        try {
                            long skip = inputStream.skip(j6);
                            if (skip >= 0 && skip <= j6) {
                                if (skip == 0) {
                                    break;
                                } else {
                                    i9 += (int) skip;
                                }
                            } else {
                                throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            }
                        } catch (TA e) {
                            e.f10291k = true;
                            throw e;
                        }
                    } catch (Throwable th) {
                        this.f15279i += i9;
                        F();
                        throw th;
                    }
                }
                this.f15279i += i9;
                F();
                if (i9 < i6) {
                    int i13 = this.e;
                    int i14 = i13 - this.g;
                    this.g = i13;
                    G(1);
                    while (true) {
                        int i15 = i6 - i14;
                        int i16 = this.e;
                        if (i15 > i16) {
                            i14 += i16;
                            this.g = i16;
                            G(1);
                        } else {
                            this.g = i15;
                            return;
                        }
                    }
                }
            } else {
                D((i12 - i10) - i8);
                throw TA.e();
            }
        } else {
            throw TA.c();
        }
    }

    public final ArrayList E(int i6) {
        ArrayList arrayList = new ArrayList();
        while (i6 > 0) {
            int min = Math.min(i6, 4096);
            byte[] bArr = new byte[min];
            int i7 = 0;
            while (i7 < min) {
                int read = this.f15275c.read(bArr, i7, min - i7);
                if (read != -1) {
                    this.f15279i += read;
                    i7 += read;
                } else {
                    throw TA.e();
                }
            }
            i6 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final void F() {
        int i6 = this.e + this.f15277f;
        this.e = i6;
        int i7 = this.f15279i + i6;
        int i8 = this.f15280j;
        if (i7 > i8) {
            int i9 = i7 - i8;
            this.f15277f = i9;
            this.e = i6 - i9;
            return;
        }
        this.f15277f = 0;
    }

    public final void G(int i6) {
        if (!H(i6)) {
            if (i6 > (Integer.MAX_VALUE - this.f15279i) - this.g) {
                throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            throw TA.e();
        }
    }

    public final boolean H(int i6) {
        InputStream inputStream = this.f15275c;
        int i7 = this.g;
        int i8 = i7 + i6;
        int i9 = this.e;
        if (i8 > i9) {
            int i10 = this.f15279i;
            if (i6 > (Integer.MAX_VALUE - i10) - i7 || i10 + i7 + i6 > this.f15280j) {
                return false;
            }
            byte[] bArr = this.f15276d;
            if (i7 > 0) {
                if (i9 > i7) {
                    System.arraycopy(bArr, i7, bArr, 0, i9 - i7);
                }
                i10 = this.f15279i + i7;
                this.f15279i = i10;
                i9 = this.e - i7;
                this.e = i9;
                this.g = 0;
            }
            try {
                int read = inputStream.read(bArr, i9, Math.min(4096 - i9, (Integer.MAX_VALUE - i10) - i9));
                if (read != 0 && read >= -1 && read <= 4096) {
                    if (read <= 0) {
                        return false;
                    }
                    this.e += read;
                    F();
                    if (this.e >= i6) {
                        return true;
                    }
                    return H(i6);
                }
                throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            } catch (TA e) {
                e.f10291k = true;
                throw e;
            }
        }
        throw new IllegalStateException(AbstractC1854a.n(i6, "refillBuffer() called when ", " bytes were already available in buffer"));
    }

    public final byte[] I(int i6) {
        byte[] J2 = J(i6);
        if (J2 != null) {
            return J2;
        }
        int i7 = this.g;
        int i8 = this.e;
        int i9 = i8 - i7;
        this.f15279i += i8;
        this.g = 0;
        this.e = 0;
        ArrayList E5 = E(i6 - i9);
        byte[] bArr = new byte[i6];
        System.arraycopy(this.f15276d, i7, bArr, 0, i9);
        int size = E5.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = E5.get(i10);
            i10++;
            byte[] bArr2 = (byte[]) obj;
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i9, length);
            i9 += length;
        }
        return bArr;
    }

    public final byte[] J(int i6) {
        if (i6 == 0) {
            return RA.f9956b;
        }
        int i7 = this.f15279i;
        int i8 = this.g;
        int i9 = i7 + i8 + i6;
        if ((-2147483647) + i9 <= 0) {
            int i10 = this.f15280j;
            if (i9 <= i10) {
                int i11 = this.e - i8;
                int i12 = i6 - i11;
                InputStream inputStream = this.f15275c;
                if (i12 >= 4096) {
                    try {
                        if (i12 > inputStream.available()) {
                            return null;
                        }
                    } catch (TA e) {
                        e.f10291k = true;
                        throw e;
                    }
                }
                byte[] bArr = new byte[i6];
                System.arraycopy(this.f15276d, this.g, bArr, 0, i11);
                this.f15279i += this.e;
                this.g = 0;
                this.e = 0;
                while (i11 < i6) {
                    try {
                        int read = inputStream.read(bArr, i11, i6 - i11);
                        if (read != -1) {
                            this.f15279i += read;
                            i11 += read;
                        } else {
                            throw TA.e();
                        }
                    } catch (TA e4) {
                        e4.f10291k = true;
                        throw e4;
                    }
                }
                return bArr;
            }
            D((i10 - i7) - i8);
            throw TA.e();
        }
        throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final int K() {
        int i6 = this.g;
        if (this.e - i6 < 4) {
            G(4);
            i6 = this.g;
        }
        this.g = i6 + 4;
        byte[] bArr = this.f15276d;
        int i7 = bArr[i6] & 255;
        int i8 = bArr[i6 + 1] & 255;
        int i9 = bArr[i6 + 2] & 255;
        return ((bArr[i6 + 3] & 255) << 24) | (i8 << 8) | i7 | (i9 << 16);
    }

    public final int L() {
        int i6;
        int i7 = this.g;
        int i8 = this.e;
        if (i8 != i7) {
            int i9 = i7 + 1;
            byte[] bArr = this.f15276d;
            byte b2 = bArr[i7];
            if (b2 >= 0) {
                this.g = i9;
                return b2;
            }
            if (i8 - i9 >= 9) {
                int i10 = i7 + 2;
                int i11 = (bArr[i9] << 7) ^ b2;
                if (i11 < 0) {
                    i6 = i11 ^ (-128);
                } else {
                    int i12 = i7 + 3;
                    int i13 = (bArr[i10] << 14) ^ i11;
                    if (i13 >= 0) {
                        i6 = i13 ^ 16256;
                    } else {
                        int i14 = i7 + 4;
                        int i15 = i13 ^ (bArr[i12] << 21);
                        if (i15 < 0) {
                            i6 = (-2080896) ^ i15;
                        } else {
                            i12 = i7 + 5;
                            byte b6 = bArr[i14];
                            int i16 = (i15 ^ (b6 << 28)) ^ 266354560;
                            if (b6 < 0) {
                                i14 = i7 + 6;
                                if (bArr[i12] < 0) {
                                    i12 = i7 + 7;
                                    if (bArr[i14] < 0) {
                                        i14 = i7 + 8;
                                        if (bArr[i12] < 0) {
                                            i12 = i7 + 9;
                                            if (bArr[i14] < 0) {
                                                int i17 = i7 + 10;
                                                if (bArr[i12] >= 0) {
                                                    i10 = i17;
                                                    i6 = i16;
                                                }
                                            }
                                        }
                                    }
                                }
                                i6 = i16;
                            }
                            i6 = i16;
                        }
                        i10 = i14;
                    }
                    i10 = i12;
                }
                this.g = i10;
                return i6;
            }
        }
        return (int) O();
    }

    public final long M() {
        int i6 = this.g;
        if (this.e - i6 < 8) {
            G(8);
            i6 = this.g;
        }
        this.g = i6 + 8;
        byte[] bArr = this.f15276d;
        long j6 = bArr[i6];
        long j7 = bArr[i6 + 2];
        long j8 = bArr[i6 + 3];
        return ((bArr[i6 + 6] & 255) << 48) | (j6 & 255) | ((bArr[i6 + 1] & 255) << 8) | ((j7 & 255) << 16) | ((j8 & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 7] & 255) << 56);
    }

    public final long N() {
        long j6;
        long j7;
        long j8;
        long j9;
        int i6 = this.g;
        int i7 = this.e;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f15276d;
            byte b2 = bArr[i6];
            if (b2 >= 0) {
                this.g = i8;
                return b2;
            }
            if (i7 - i8 >= 9) {
                int i9 = i6 + 2;
                int i10 = (bArr[i8] << 7) ^ b2;
                if (i10 < 0) {
                    j7 = i10 ^ (-128);
                } else {
                    int i11 = i6 + 3;
                    int i12 = (bArr[i9] << 14) ^ i10;
                    if (i12 >= 0) {
                        j7 = i12 ^ 16256;
                    } else {
                        int i13 = i6 + 4;
                        int i14 = i12 ^ (bArr[i11] << 21);
                        if (i14 < 0) {
                            long j10 = (-2080896) ^ i14;
                            i9 = i13;
                            j7 = j10;
                        } else {
                            i11 = i6 + 5;
                            long j11 = i14 ^ (bArr[i13] << 28);
                            if (j11 >= 0) {
                                j9 = 266354560;
                            } else {
                                int i15 = i6 + 6;
                                long j12 = j11 ^ (bArr[i11] << 35);
                                if (j12 < 0) {
                                    j8 = -34093383808L;
                                } else {
                                    i11 = i6 + 7;
                                    j11 = j12 ^ (bArr[i15] << 42);
                                    if (j11 >= 0) {
                                        j9 = 4363953127296L;
                                    } else {
                                        i15 = i6 + 8;
                                        j12 = j11 ^ (bArr[i11] << 49);
                                        if (j12 < 0) {
                                            j8 = -558586000294016L;
                                        } else {
                                            i11 = i6 + 9;
                                            j6 = (j12 ^ (bArr[i15] << 56)) ^ 71499008037633920L;
                                            if (j6 < 0) {
                                                int i16 = i6 + 10;
                                                if (bArr[i11] >= 0) {
                                                    j7 = j6;
                                                    i9 = i16;
                                                }
                                            }
                                            j7 = j6;
                                        }
                                    }
                                }
                                j7 = j12 ^ j8;
                                i9 = i15;
                            }
                            j6 = j11 ^ j9;
                            j7 = j6;
                        }
                    }
                    i9 = i11;
                }
                this.g = i9;
                return j7;
            }
        }
        return O();
    }

    public final long O() {
        long j6 = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            if (this.g == this.e) {
                G(1);
            }
            int i7 = this.g;
            this.g = i7 + 1;
            j6 |= (r3 & Byte.MAX_VALUE) << i6;
            if ((this.f15276d[i7] & 128) == 0) {
                return j6;
            }
        }
        throw new IOException("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final boolean a() {
        if (this.g == this.e && !H(1)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final boolean b() {
        if (N() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final double f() {
        return Double.longBitsToDouble(M());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final float h() {
        return Float.intBitsToFloat(K());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int j() {
        return this.f15279i + this.g;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int l(int i6) {
        if (i6 >= 0) {
            int i7 = this.f15279i + this.g + i6;
            if (i7 >= 0) {
                int i8 = this.f15280j;
                if (i7 <= i8) {
                    this.f15280j = i7;
                    F();
                    return i8;
                }
                throw TA.e();
            }
            throw TA.d();
        }
        throw TA.c();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int m() {
        return L();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int n() {
        return K();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int o() {
        return L();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int p() {
        return K();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int q() {
        return AbstractC1370vx.c(L());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int r() {
        if (a()) {
            this.f15278h = 0;
            return 0;
        }
        int L5 = L();
        this.f15278h = L5;
        if ((L5 >>> 3) != 0) {
            return L5;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int s() {
        return L();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long t() {
        return M();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long u() {
        return N();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long v() {
        return M();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long w() {
        return AbstractC1370vx.d(N());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long x() {
        return N();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final C1208sA y() {
        int L5 = L();
        int i6 = this.e;
        int i7 = this.g;
        int i8 = i6 - i7;
        byte[] bArr = this.f15276d;
        if (L5 <= i8 && L5 > 0) {
            C1208sA s4 = AbstractC1296uA.s(bArr, i7, L5);
            this.g += L5;
            return s4;
        }
        if (L5 == 0) {
            return AbstractC1296uA.f14710l;
        }
        if (L5 >= 0) {
            byte[] J2 = J(L5);
            if (J2 != null) {
                return AbstractC1296uA.s(J2, 0, J2.length);
            }
            int i9 = this.g;
            int i10 = this.e;
            int i11 = i10 - i9;
            this.f15279i += i10;
            this.g = 0;
            this.e = 0;
            ArrayList E5 = E(L5 - i11);
            byte[] bArr2 = new byte[L5];
            System.arraycopy(bArr, i9, bArr2, 0, i11);
            int size = E5.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = E5.get(i12);
                i12++;
                byte[] bArr3 = (byte[]) obj;
                int length = bArr3.length;
                System.arraycopy(bArr3, 0, bArr2, i11, length);
                i11 += length;
            }
            return new C1208sA(bArr2);
        }
        throw TA.c();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final String z() {
        int L5 = L();
        byte[] bArr = this.f15276d;
        if (L5 > 0) {
            int i6 = this.e;
            int i7 = this.g;
            if (L5 <= i6 - i7) {
                String str = new String(bArr, i7, L5, RA.f9955a);
                this.g += L5;
                return str;
            }
        }
        if (L5 == 0) {
            return "";
        }
        if (L5 >= 0) {
            if (L5 <= this.e) {
                G(L5);
                String str2 = new String(bArr, this.g, L5, RA.f9955a);
                this.g += L5;
                return str2;
            }
            return new String(I(L5), RA.f9955a);
        }
        throw TA.c();
    }
}
