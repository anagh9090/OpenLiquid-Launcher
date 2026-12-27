package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1154r0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1329v f13915a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1505z f13916b;

    /* renamed from: c, reason: collision with root package name */
    public C1373w f13917c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13918d;

    public C1154r0(InterfaceC1417x interfaceC1417x, InterfaceC1505z interfaceC1505z, long j6, long j7, long j8, long j9, long j10, int i6) {
        this.f13916b = interfaceC1505z;
        this.f13918d = i6;
        this.f13915a = new C1329v(interfaceC1417x, j6, j7, j8, j9, j10);
    }

    public static final int c(B b2, long j6, J j7) {
        if (j6 == b2.f7257n) {
            return 0;
        }
        j7.f8804k = j6;
        return 1;
    }

    public static /* bridge */ /* synthetic */ int d(int i6, byte[] bArr) {
        return (bArr[i6 + 3] & 255) | ((bArr[i6] & 255) << 24) | ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6 + 2] & 255) << 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bb, code lost:
    
        return c(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(B b2, J j6) {
        while (true) {
            C1373w c1373w = this.f13917c;
            K.w(c1373w);
            long j7 = c1373w.f15089f;
            long j8 = c1373w.g - j7;
            long j9 = c1373w.f15090h;
            long j10 = this.f13918d;
            InterfaceC1505z interfaceC1505z = this.f13916b;
            if (j8 <= j10) {
                this.f13917c = null;
                interfaceC1505z.e();
                return c(b2, j7, j6);
            }
            long j11 = j9 - b2.f7257n;
            if (j11 < 0 || j11 > 262144) {
                break;
            }
            b2.h((int) j11);
            b2.f7259p = 0;
            C1461y d6 = interfaceC1505z.d(b2, c1373w.f15086b);
            int i6 = d6.f15476a;
            if (i6 != -3) {
                long j12 = d6.f15477b;
                long j13 = d6.f15478c;
                if (i6 != -2) {
                    if (i6 != -1) {
                        long j14 = j13 - b2.f7257n;
                        if (j14 >= 0 && j14 <= 262144) {
                            b2.h((int) j14);
                        }
                        this.f13917c = null;
                        interfaceC1505z.e();
                        return c(b2, j13, j6);
                    }
                    c1373w.e = j12;
                    c1373w.g = j13;
                    c1373w.f15090h = C1373w.a(c1373w.f15086b, c1373w.f15088d, j12, c1373w.f15089f, j13, c1373w.f15087c);
                } else {
                    c1373w.f15088d = j12;
                    c1373w.f15089f = j13;
                    c1373w.f15090h = C1373w.a(c1373w.f15086b, j12, c1373w.e, j13, c1373w.g, c1373w.f15087c);
                }
            } else {
                this.f13917c = null;
                interfaceC1505z.e();
                return c(b2, j9, j6);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.w, java.lang.Object] */
    public final void b(long j6) {
        C1373w c1373w = this.f13917c;
        if (c1373w != null && c1373w.f15085a == j6) {
            return;
        }
        C1329v c1329v = this.f13915a;
        long f6 = c1329v.f14918a.f(j6);
        long j7 = c1329v.e;
        long j8 = c1329v.f14922f;
        long j9 = c1329v.f14920c;
        long j10 = c1329v.f14921d;
        ?? obj = new Object();
        obj.f15085a = j6;
        obj.f15086b = f6;
        obj.f15088d = 0L;
        obj.e = j9;
        obj.f15089f = j10;
        obj.g = j7;
        obj.f15087c = j8;
        obj.f15090h = C1373w.a(f6, 0L, j9, j10, j7, j8);
        this.f13917c = obj;
    }
}
