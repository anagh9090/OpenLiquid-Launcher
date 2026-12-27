package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class MF {

    /* renamed from: a, reason: collision with root package name */
    public final C0660fo f9326a = new C0660fo(32);

    /* renamed from: b, reason: collision with root package name */
    public C1112q1 f9327b;

    /* renamed from: c, reason: collision with root package name */
    public C1112q1 f9328c;

    /* renamed from: d, reason: collision with root package name */
    public C1112q1 f9329d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public final Im f9330f;

    public MF(Im im) {
        this.f9330f = im;
        C1112q1 c1112q1 = new C1112q1(0L);
        this.f9327b = c1112q1;
        this.f9328c = c1112q1;
        this.f9329d = c1112q1;
    }

    public static C1112q1 c(C1112q1 c1112q1, long j6, ByteBuffer byteBuffer, int i6) {
        while (j6 >= c1112q1.f13742l) {
            c1112q1 = (C1112q1) c1112q1.f13744n;
        }
        while (i6 > 0) {
            int min = Math.min(i6, (int) (c1112q1.f13742l - j6));
            C1083pG c1083pG = (C1083pG) c1112q1.f13743m;
            byte[] bArr = c1083pG.f13543a;
            long j7 = j6 - c1112q1.f13741k;
            c1083pG.getClass();
            byteBuffer.put(bArr, (int) j7, min);
            i6 -= min;
            j6 += min;
            if (j6 == c1112q1.f13742l) {
                c1112q1 = (C1112q1) c1112q1.f13744n;
            }
        }
        return c1112q1;
    }

    public static C1112q1 d(C1112q1 c1112q1, long j6, byte[] bArr, int i6) {
        while (j6 >= c1112q1.f13742l) {
            c1112q1 = (C1112q1) c1112q1.f13744n;
        }
        int i7 = i6;
        while (i7 > 0) {
            int min = Math.min(i7, (int) (c1112q1.f13742l - j6));
            C1083pG c1083pG = (C1083pG) c1112q1.f13743m;
            byte[] bArr2 = c1083pG.f13543a;
            long j7 = j6 - c1112q1.f13741k;
            c1083pG.getClass();
            System.arraycopy(bArr2, (int) j7, bArr, i6 - i7, min);
            i7 -= min;
            j6 += min;
            if (j6 == c1112q1.f13742l) {
                c1112q1 = (C1112q1) c1112q1.f13744n;
            }
        }
        return c1112q1;
    }

    public static C1112q1 e(C1112q1 c1112q1, YB yb, C0413a2 c0413a2, C0660fo c0660fo) {
        boolean z5;
        int i6;
        if (yb.g(1073741824)) {
            long j6 = c0413a2.f11290m;
            c0660fo.f(1);
            C1112q1 d6 = d(c1112q1, j6, c0660fo.f12171a, 1);
            long j7 = j6 + 1;
            byte b2 = c0660fo.f12171a[0];
            int i7 = b2 & 128;
            int i8 = b2 & Byte.MAX_VALUE;
            C0990nB c0990nB = yb.f11031d;
            byte[] bArr = c0990nB.f13234a;
            if (bArr == null) {
                c0990nB.f13234a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            if (i7 != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            c1112q1 = d(d6, j7, c0990nB.f13234a, i8);
            long j8 = j7 + i8;
            if (z5) {
                c0660fo.f(2);
                c1112q1 = d(c1112q1, j8, c0660fo.f12171a, 2);
                j8 += 2;
                i6 = c0660fo.y();
            } else {
                i6 = 1;
            }
            int[] iArr = c0990nB.f13237d;
            if (iArr == null || iArr.length < i6) {
                iArr = new int[i6];
            }
            int[] iArr2 = c0990nB.e;
            if (iArr2 == null || iArr2.length < i6) {
                iArr2 = new int[i6];
            }
            if (z5) {
                int i9 = i6 * 6;
                c0660fo.f(i9);
                c1112q1 = d(c1112q1, j8, c0660fo.f12171a, i9);
                j8 += i9;
                c0660fo.i(0);
                for (int i10 = 0; i10 < i6; i10++) {
                    iArr[i10] = c0660fo.y();
                    iArr2[i10] = c0660fo.x();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = c0413a2.f11289l - ((int) (j8 - c0413a2.f11290m));
            }
            C0411a0 c0411a0 = (C0411a0) c0413a2.f11291n;
            int i11 = AbstractC1230sp.f14158a;
            byte[] bArr2 = c0411a0.f11283b;
            byte[] bArr3 = c0990nB.f13234a;
            c0990nB.f13238f = i6;
            c0990nB.f13237d = iArr;
            c0990nB.e = iArr2;
            c0990nB.f13235b = bArr2;
            c0990nB.f13234a = bArr3;
            int i12 = c0411a0.f11282a;
            c0990nB.f13236c = i12;
            int i13 = c0411a0.f11284c;
            c0990nB.g = i13;
            int i14 = c0411a0.f11285d;
            c0990nB.f13239h = i14;
            MediaCodec.CryptoInfo cryptoInfo = c0990nB.f13240i;
            cryptoInfo.numSubSamples = i6;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i12;
            if (AbstractC1230sp.f14158a >= 24) {
                C0620es c0620es = c0990nB.f13241j;
                c0620es.getClass();
                ((MediaCodec.CryptoInfo.Pattern) c0620es.f12062l).set(i13, i14);
                ((MediaCodec.CryptoInfo) c0620es.f12061k).setPattern((MediaCodec.CryptoInfo.Pattern) c0620es.f12062l);
            }
            long j9 = c0413a2.f11290m;
            int i15 = (int) (j8 - j9);
            c0413a2.f11290m = j9 + i15;
            c0413a2.f11289l -= i15;
        }
        if (yb.g(268435456)) {
            c0660fo.f(4);
            C1112q1 d7 = d(c1112q1, c0413a2.f11290m, c0660fo.f12171a, 4);
            int x2 = c0660fo.x();
            c0413a2.f11290m += 4;
            c0413a2.f11289l -= 4;
            yb.k(x2);
            C1112q1 c6 = c(d7, c0413a2.f11290m, yb.e, x2);
            c0413a2.f11290m += x2;
            int i16 = c0413a2.f11289l - x2;
            c0413a2.f11289l = i16;
            ByteBuffer byteBuffer = yb.f11033h;
            if (byteBuffer != null && byteBuffer.capacity() >= i16) {
                yb.f11033h.clear();
            } else {
                yb.f11033h = ByteBuffer.allocate(i16);
            }
            return c(c6, c0413a2.f11290m, yb.f11033h, c0413a2.f11289l);
        }
        yb.k(c0413a2.f11289l);
        return c(c1112q1, c0413a2.f11290m, yb.e, c0413a2.f11289l);
    }

    public final void a(long j6) {
        C1112q1 c1112q1;
        if (j6 != -1) {
            while (true) {
                c1112q1 = this.f9327b;
                if (j6 < c1112q1.f13742l) {
                    break;
                }
                Im im = this.f9330f;
                C1083pG c1083pG = (C1083pG) c1112q1.f13743m;
                synchronized (im) {
                    C1083pG[] c1083pGArr = (C1083pG[]) im.f8765d;
                    int i6 = im.f8764c;
                    im.f8764c = i6 + 1;
                    c1083pGArr[i6] = c1083pG;
                    im.f8763b--;
                    im.notifyAll();
                }
                C1112q1 c1112q12 = this.f9327b;
                c1112q12.f13743m = null;
                C1112q1 c1112q13 = (C1112q1) c1112q12.f13744n;
                c1112q12.f13744n = null;
                this.f9327b = c1112q13;
            }
            if (this.f9328c.f13741k < c1112q1.f13741k) {
                this.f9328c = c1112q1;
            }
        }
    }

    public final int b(int i6) {
        C1083pG c1083pG;
        C1112q1 c1112q1 = this.f9329d;
        if (((C1083pG) c1112q1.f13743m) == null) {
            Im im = this.f9330f;
            synchronized (im) {
                try {
                    int i7 = im.f8763b + 1;
                    im.f8763b = i7;
                    int i8 = im.f8764c;
                    if (i8 > 0) {
                        C1083pG[] c1083pGArr = (C1083pG[]) im.f8765d;
                        int i9 = i8 - 1;
                        im.f8764c = i9;
                        c1083pG = c1083pGArr[i9];
                        if (c1083pG != null) {
                            c1083pGArr[i9] = null;
                        } else {
                            throw null;
                        }
                    } else {
                        c1083pG = new C1083pG(new byte[65536]);
                        C1083pG[] c1083pGArr2 = (C1083pG[]) im.f8765d;
                        int length = c1083pGArr2.length;
                        if (i7 > length) {
                            im.f8765d = (C1083pG[]) Arrays.copyOf(c1083pGArr2, length + length);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C1112q1 c1112q12 = new C1112q1(this.f9329d.f13742l);
            c1112q1.f13743m = c1083pG;
            c1112q1.f13744n = c1112q12;
        }
        return Math.min(i6, (int) (this.f9329d.f13742l - this.e));
    }
}
