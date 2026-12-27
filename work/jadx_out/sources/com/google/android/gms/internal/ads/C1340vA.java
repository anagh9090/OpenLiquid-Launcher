package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.vA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1340vA extends AbstractC1370vx {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f14965c;

    /* renamed from: d, reason: collision with root package name */
    public int f14966d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f14967f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public int f14968h;

    /* renamed from: i, reason: collision with root package name */
    public int f14969i = Integer.MAX_VALUE;

    public /* synthetic */ C1340vA(byte[] bArr, int i6, int i7) {
        this.f14965c = bArr;
        this.f14966d = i7 + i6;
        this.f14967f = i6;
        this.g = i6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final String A() {
        int F4 = F();
        if (F4 > 0) {
            int i6 = this.f14966d;
            int i7 = this.f14967f;
            if (F4 <= i6 - i7) {
                BB.f7295a.getClass();
                String g = Gy.g(this.f14965c, i7, F4);
                this.f14967f += F4;
                return g;
            }
        }
        if (F4 == 0) {
            return "";
        }
        if (F4 <= 0) {
            throw TA.c();
        }
        throw TA.e();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final void B() {
        if (this.f14968h == 0) {
        } else {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final void C(int i6) {
        this.f14969i = i6;
        D();
    }

    public final void D() {
        int i6 = this.f14966d + this.e;
        this.f14966d = i6;
        int i7 = i6 - this.g;
        int i8 = this.f14969i;
        if (i7 <= i8) {
            this.e = 0;
            return;
        }
        int i9 = i7 - i8;
        this.e = i9;
        this.f14966d = i6 - i9;
    }

    public final int E() {
        int i6 = this.f14967f;
        if (this.f14966d - i6 >= 4) {
            this.f14967f = i6 + 4;
            byte[] bArr = this.f14965c;
            int i7 = bArr[i6] & 255;
            int i8 = bArr[i6 + 1] & 255;
            int i9 = bArr[i6 + 2] & 255;
            return ((bArr[i6 + 3] & 255) << 24) | (i8 << 8) | i7 | (i9 << 16);
        }
        throw TA.e();
    }

    public final int F() {
        int i6;
        int i7 = this.f14967f;
        int i8 = this.f14966d;
        if (i8 != i7) {
            int i9 = i7 + 1;
            byte[] bArr = this.f14965c;
            byte b2 = bArr[i7];
            if (b2 >= 0) {
                this.f14967f = i9;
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
                this.f14967f = i10;
                return i6;
            }
        }
        return (int) I();
    }

    public final long G() {
        int i6 = this.f14967f;
        if (this.f14966d - i6 >= 8) {
            this.f14967f = i6 + 8;
            byte[] bArr = this.f14965c;
            long j6 = bArr[i6];
            long j7 = bArr[i6 + 2];
            long j8 = bArr[i6 + 3];
            return ((bArr[i6 + 6] & 255) << 48) | (j6 & 255) | ((bArr[i6 + 1] & 255) << 8) | ((j7 & 255) << 16) | ((j8 & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 7] & 255) << 56);
        }
        throw TA.e();
    }

    public final long H() {
        long j6;
        long j7;
        long j8;
        long j9;
        int i6 = this.f14967f;
        int i7 = this.f14966d;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f14965c;
            byte b2 = bArr[i6];
            if (b2 >= 0) {
                this.f14967f = i8;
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
                this.f14967f = i9;
                return j7;
            }
        }
        return I();
    }

    public final long I() {
        long j6 = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            int i7 = this.f14967f;
            if (i7 != this.f14966d) {
                this.f14967f = i7 + 1;
                j6 |= (r3 & Byte.MAX_VALUE) << i6;
                if ((this.f14965c[i7] & 128) == 0) {
                    return j6;
                }
            } else {
                throw TA.e();
            }
        }
        throw new IOException("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final boolean a() {
        return this.f14967f == this.f14966d;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final boolean b() {
        if (H() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final double f() {
        return Double.longBitsToDouble(G());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final float h() {
        return Float.intBitsToFloat(E());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int j() {
        return this.f14967f - this.g;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int l(int i6) {
        if (i6 >= 0) {
            int i7 = (this.f14967f - this.g) + i6;
            if (i7 >= 0) {
                int i8 = this.f14969i;
                if (i7 <= i8) {
                    this.f14969i = i7;
                    D();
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
        return F();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int n() {
        return E();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int o() {
        return F();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int p() {
        return E();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int q() {
        return AbstractC1370vx.c(F());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int r() {
        if (a()) {
            this.f14968h = 0;
            return 0;
        }
        int F4 = F();
        this.f14968h = F4;
        if ((F4 >>> 3) != 0) {
            return F4;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int s() {
        return F();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long t() {
        return G();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long u() {
        return H();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long v() {
        return G();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long w() {
        return AbstractC1370vx.d(H());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long x() {
        return H();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final C1208sA y() {
        int F4 = F();
        byte[] bArr = this.f14965c;
        if (F4 > 0) {
            int i6 = this.f14966d;
            int i7 = this.f14967f;
            if (F4 <= i6 - i7) {
                C1208sA s4 = AbstractC1296uA.s(bArr, i7, F4);
                this.f14967f += F4;
                return s4;
            }
        }
        if (F4 != 0) {
            if (F4 > 0) {
                int i8 = this.f14966d;
                int i9 = this.f14967f;
                if (F4 <= i8 - i9) {
                    int i10 = F4 + i9;
                    this.f14967f = i10;
                    return new C1208sA(Arrays.copyOfRange(bArr, i9, i10));
                }
            }
            if (F4 <= 0) {
                throw TA.c();
            }
            throw TA.e();
        }
        return AbstractC1296uA.f14710l;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final String z() {
        int F4 = F();
        if (F4 > 0) {
            int i6 = this.f14966d;
            int i7 = this.f14967f;
            if (F4 <= i6 - i7) {
                String str = new String(this.f14965c, i7, F4, RA.f9955a);
                this.f14967f += F4;
                return str;
            }
        }
        if (F4 == 0) {
            return "";
        }
        if (F4 < 0) {
            throw TA.c();
        }
        throw TA.e();
    }
}
