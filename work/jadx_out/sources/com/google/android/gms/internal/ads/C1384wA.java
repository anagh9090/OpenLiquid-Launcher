package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.wA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1384wA extends AbstractC1370vx {

    /* renamed from: c, reason: collision with root package name */
    public final Iterator f15116c;

    /* renamed from: d, reason: collision with root package name */
    public ByteBuffer f15117d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f15118f;

    /* renamed from: h, reason: collision with root package name */
    public int f15119h;

    /* renamed from: j, reason: collision with root package name */
    public long f15121j;

    /* renamed from: k, reason: collision with root package name */
    public long f15122k;

    /* renamed from: l, reason: collision with root package name */
    public long f15123l;
    public int g = Integer.MAX_VALUE;

    /* renamed from: i, reason: collision with root package name */
    public int f15120i = 0;

    public /* synthetic */ C1384wA(int i6, ArrayList arrayList) {
        this.e = i6;
        this.f15116c = arrayList.iterator();
        if (i6 == 0) {
            this.f15117d = RA.f9957c;
            this.f15121j = 0L;
            this.f15122k = 0L;
            this.f15123l = 0L;
            return;
        }
        G();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final String A() {
        String h6;
        int J2 = J();
        if (J2 > 0) {
            long j6 = this.f15123l;
            long j7 = this.f15121j;
            long j8 = J2;
            if (j8 <= j6 - j7) {
                long j9 = j7 - this.f15122k;
                ByteBuffer byteBuffer = this.f15117d;
                int i6 = (int) j9;
                Gy gy = BB.f7295a;
                if (byteBuffer.hasArray()) {
                    int arrayOffset = byteBuffer.arrayOffset();
                    BB.f7295a.getClass();
                    h6 = Gy.g(byteBuffer.array(), arrayOffset + i6, J2);
                } else if (byteBuffer.isDirect()) {
                    h6 = Gy.h(byteBuffer, i6, J2);
                } else {
                    h6 = Gy.h(byteBuffer, i6, J2);
                }
                this.f15121j += j8;
                return h6;
            }
        }
        if (J2 >= 0 && J2 <= E()) {
            byte[] bArr = new byte[J2];
            F(J2, bArr);
            BB.f7295a.getClass();
            return Gy.g(bArr, 0, J2);
        }
        if (J2 == 0) {
            return "";
        }
        if (J2 <= 0) {
            throw TA.c();
        }
        throw TA.e();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final void B() {
        if (this.f15119h == 0) {
        } else {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final void C(int i6) {
        this.g = i6;
        int i7 = this.e + this.f15118f;
        this.e = i7;
        if (i7 > i6) {
            int i8 = i7 - i6;
            this.f15118f = i8;
            this.e = i7 - i8;
            return;
        }
        this.f15118f = 0;
    }

    public final long D() {
        long j6 = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            j6 |= (r3 & Byte.MAX_VALUE) << i6;
            if ((H() & 128) == 0) {
                return j6;
            }
        }
        throw new IOException("CodedInputStream encountered a malformed varint.");
    }

    public final int E() {
        return (int) (((this.e - this.f15120i) - this.f15121j) + this.f15122k);
    }

    public final void F(int i6, byte[] bArr) {
        if (i6 <= E()) {
            int i7 = i6;
            while (i7 > 0) {
                if (this.f15123l - this.f15121j == 0) {
                    if (this.f15116c.hasNext()) {
                        G();
                    } else {
                        throw TA.e();
                    }
                }
                int min = Math.min(i7, (int) (this.f15123l - this.f15121j));
                long j6 = min;
                byte[] bArr2 = bArr;
                AbstractC1473yB.f15519c.X0(this.f15121j, bArr2, i6 - i7, j6);
                i7 -= min;
                this.f15121j += j6;
                bArr = bArr2;
            }
            return;
        }
        if (i6 <= 0) {
        } else {
            throw TA.e();
        }
    }

    public final void G() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f15116c.next();
        this.f15117d = byteBuffer;
        this.f15120i += (int) (this.f15121j - this.f15122k);
        long position = byteBuffer.position();
        this.f15121j = position;
        this.f15122k = position;
        this.f15123l = this.f15117d.limit();
        long f6 = AbstractC1473yB.f(this.f15117d);
        this.f15121j += f6;
        this.f15122k += f6;
        this.f15123l += f6;
    }

    public final byte H() {
        if (this.f15123l - this.f15121j == 0) {
            if (this.f15116c.hasNext()) {
                G();
            } else {
                throw TA.e();
            }
        }
        long j6 = this.f15121j;
        this.f15121j = 1 + j6;
        return AbstractC1473yB.f15519c.R0(j6);
    }

    public final int I() {
        long j6 = this.f15123l;
        long j7 = this.f15121j;
        if (j6 - j7 >= 4) {
            this.f15121j = 4 + j7;
            AbstractC1429xB abstractC1429xB = AbstractC1473yB.f15519c;
            int R02 = abstractC1429xB.R0(j7) & 255;
            int R03 = (abstractC1429xB.R0(1 + j7) & 255) << 8;
            return ((abstractC1429xB.R0(j7 + 3) & 255) << 24) | R02 | R03 | ((abstractC1429xB.R0(2 + j7) & 255) << 16);
        }
        int H5 = H() & 255;
        int H6 = (H() & 255) << 8;
        return H5 | H6 | ((H() & 255) << 16) | ((H() & 255) << 24);
    }

    public final int J() {
        int i6;
        long j6 = this.f15121j;
        if (this.f15123l != j6) {
            long j7 = j6 + 1;
            AbstractC1429xB abstractC1429xB = AbstractC1473yB.f15519c;
            byte R02 = abstractC1429xB.R0(j6);
            if (R02 >= 0) {
                this.f15121j++;
                return R02;
            }
            if (this.f15123l - this.f15121j >= 10) {
                long j8 = 2 + j6;
                int R03 = (abstractC1429xB.R0(j7) << 7) ^ R02;
                if (R03 < 0) {
                    i6 = R03 ^ (-128);
                } else {
                    long j9 = 3 + j6;
                    int R04 = (abstractC1429xB.R0(j8) << 14) ^ R03;
                    if (R04 >= 0) {
                        i6 = R04 ^ 16256;
                    } else {
                        long j10 = 4 + j6;
                        int R05 = R04 ^ (abstractC1429xB.R0(j9) << 21);
                        if (R05 < 0) {
                            i6 = (-2080896) ^ R05;
                        } else {
                            j9 = 5 + j6;
                            byte R06 = abstractC1429xB.R0(j10);
                            int i7 = (R05 ^ (R06 << 28)) ^ 266354560;
                            if (R06 < 0) {
                                j10 = 6 + j6;
                                if (abstractC1429xB.R0(j9) < 0) {
                                    j9 = 7 + j6;
                                    if (abstractC1429xB.R0(j10) < 0) {
                                        j10 = 8 + j6;
                                        if (abstractC1429xB.R0(j9) < 0) {
                                            j9 = 9 + j6;
                                            if (abstractC1429xB.R0(j10) < 0) {
                                                long j11 = j6 + 10;
                                                if (abstractC1429xB.R0(j9) >= 0) {
                                                    i6 = i7;
                                                    j8 = j11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i6 = i7;
                            }
                            i6 = i7;
                        }
                        j8 = j10;
                    }
                    j8 = j9;
                }
                this.f15121j = j8;
                return i6;
            }
        }
        return (int) D();
    }

    public final long K() {
        long j6 = this.f15123l;
        long j7 = this.f15121j;
        if (j6 - j7 >= 8) {
            this.f15121j = 8 + j7;
            AbstractC1429xB abstractC1429xB = AbstractC1473yB.f15519c;
            long R02 = abstractC1429xB.R0(j7) & 255;
            long R03 = (abstractC1429xB.R0(j7 + 1) & 255) << 8;
            long R04 = (abstractC1429xB.R0(j7 + 2) & 255) << 16;
            long R05 = (abstractC1429xB.R0(3 + j7) & 255) << 24;
            long R06 = (abstractC1429xB.R0(j7 + 4) & 255) << 32;
            return ((abstractC1429xB.R0(j7 + 6) & 255) << 48) | R02 | R03 | R04 | R05 | R06 | ((abstractC1429xB.R0(j7 + 5) & 255) << 40) | ((abstractC1429xB.R0(j7 + 7) & 255) << 56);
        }
        return (H() & 255) | ((H() & 255) << 8) | ((H() & 255) << 16) | ((H() & 255) << 24) | ((H() & 255) << 32) | ((H() & 255) << 40) | ((H() & 255) << 48) | ((H() & 255) << 56);
    }

    public final long L() {
        long j6;
        long j7;
        long j8;
        long j9 = this.f15121j;
        if (this.f15123l != j9) {
            long j10 = j9 + 1;
            AbstractC1429xB abstractC1429xB = AbstractC1473yB.f15519c;
            byte R02 = abstractC1429xB.R0(j9);
            if (R02 >= 0) {
                this.f15121j++;
                return R02;
            }
            if (this.f15123l - this.f15121j >= 10) {
                long j11 = 2 + j9;
                int R03 = (abstractC1429xB.R0(j10) << 7) ^ R02;
                if (R03 < 0) {
                    j6 = R03 ^ (-128);
                } else {
                    long j12 = 3 + j9;
                    int R04 = (abstractC1429xB.R0(j11) << 14) ^ R03;
                    if (R04 >= 0) {
                        j6 = R04 ^ 16256;
                    } else {
                        long j13 = 4 + j9;
                        int R05 = R04 ^ (abstractC1429xB.R0(j12) << 21);
                        if (R05 < 0) {
                            j6 = (-2080896) ^ R05;
                            j11 = j13;
                        } else {
                            j12 = 5 + j9;
                            long R06 = (abstractC1429xB.R0(j13) << 28) ^ R05;
                            if (R06 >= 0) {
                                j8 = 266354560;
                            } else {
                                long j14 = 6 + j9;
                                long R07 = R06 ^ (abstractC1429xB.R0(j12) << 35);
                                if (R07 < 0) {
                                    j7 = -34093383808L;
                                } else {
                                    j12 = 7 + j9;
                                    R06 = R07 ^ (abstractC1429xB.R0(j14) << 42);
                                    if (R06 >= 0) {
                                        j8 = 4363953127296L;
                                    } else {
                                        j14 = 8 + j9;
                                        R07 = R06 ^ (abstractC1429xB.R0(j12) << 49);
                                        if (R07 < 0) {
                                            j7 = -558586000294016L;
                                        } else {
                                            j12 = 9 + j9;
                                            long R08 = (R07 ^ (abstractC1429xB.R0(j14) << 56)) ^ 71499008037633920L;
                                            if (R08 < 0) {
                                                long j15 = j9 + 10;
                                                if (abstractC1429xB.R0(j12) >= 0) {
                                                    j11 = j15;
                                                    j6 = R08;
                                                }
                                            } else {
                                                j6 = R08;
                                            }
                                        }
                                    }
                                }
                                j6 = j7 ^ R07;
                                j11 = j14;
                            }
                            j6 = j8 ^ R06;
                        }
                    }
                    j11 = j12;
                }
                this.f15121j = j11;
                return j6;
            }
        }
        return D();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final boolean a() {
        return (((long) this.f15120i) + this.f15121j) - this.f15122k == ((long) this.e);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final boolean b() {
        if (L() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final double f() {
        return Double.longBitsToDouble(K());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final float h() {
        return Float.intBitsToFloat(I());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int j() {
        return (int) ((this.f15120i + this.f15121j) - this.f15122k);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int l(int i6) {
        if (i6 >= 0) {
            int j6 = j() + i6;
            int i7 = this.g;
            if (j6 <= i7) {
                this.g = j6;
                int i8 = this.e + this.f15118f;
                this.e = i8;
                if (i8 > j6) {
                    int i9 = i8 - j6;
                    this.f15118f = i9;
                    this.e = i8 - i9;
                    return i7;
                }
                this.f15118f = 0;
                return i7;
            }
            throw TA.e();
        }
        throw TA.c();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int m() {
        return J();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int n() {
        return I();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int o() {
        return J();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int p() {
        return I();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int q() {
        return AbstractC1370vx.c(J());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int r() {
        if (a()) {
            this.f15119h = 0;
            return 0;
        }
        int J2 = J();
        this.f15119h = J2;
        if ((J2 >>> 3) != 0) {
            return J2;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final int s() {
        return J();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long t() {
        return K();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long u() {
        return L();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long v() {
        return K();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long w() {
        return AbstractC1370vx.d(L());
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final long x() {
        return L();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final C1208sA y() {
        int J2 = J();
        if (J2 > 0) {
            long j6 = this.f15123l;
            long j7 = this.f15121j;
            long j8 = J2;
            if (j8 <= j6 - j7) {
                byte[] bArr = new byte[J2];
                AbstractC1473yB.f15519c.X0(j7, bArr, 0L, j8);
                this.f15121j += j8;
                return new C1208sA(bArr);
            }
        }
        if (J2 > 0 && J2 <= E()) {
            byte[] bArr2 = new byte[J2];
            F(J2, bArr2);
            return new C1208sA(bArr2);
        }
        if (J2 == 0) {
            return AbstractC1296uA.f14710l;
        }
        if (J2 < 0) {
            throw TA.c();
        }
        throw TA.e();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1370vx
    public final String z() {
        int J2 = J();
        if (J2 > 0) {
            long j6 = this.f15123l;
            long j7 = this.f15121j;
            long j8 = J2;
            if (j8 <= j6 - j7) {
                byte[] bArr = new byte[J2];
                AbstractC1473yB.f15519c.X0(j7, bArr, 0L, j8);
                String str = new String(bArr, RA.f9955a);
                this.f15121j += j8;
                return str;
            }
        }
        if (J2 > 0 && J2 <= E()) {
            byte[] bArr2 = new byte[J2];
            F(J2, bArr2);
            return new String(bArr2, RA.f9955a);
        }
        if (J2 == 0) {
            return "";
        }
        if (J2 < 0) {
            throw TA.c();
        }
        throw TA.e();
    }
}
