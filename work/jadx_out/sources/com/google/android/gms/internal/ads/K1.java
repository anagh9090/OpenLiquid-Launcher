package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes.dex */
public final class K1 implements P1 {

    /* renamed from: k, reason: collision with root package name */
    public final O1 f8974k;

    /* renamed from: l, reason: collision with root package name */
    public final long f8975l;

    /* renamed from: m, reason: collision with root package name */
    public final long f8976m;

    /* renamed from: n, reason: collision with root package name */
    public final R1 f8977n;

    /* renamed from: o, reason: collision with root package name */
    public int f8978o;

    /* renamed from: p, reason: collision with root package name */
    public long f8979p;

    /* renamed from: q, reason: collision with root package name */
    public long f8980q;

    /* renamed from: r, reason: collision with root package name */
    public long f8981r;

    /* renamed from: s, reason: collision with root package name */
    public long f8982s;

    /* renamed from: t, reason: collision with root package name */
    public long f8983t;

    /* renamed from: u, reason: collision with root package name */
    public long f8984u;

    /* renamed from: v, reason: collision with root package name */
    public long f8985v;

    public K1(R1 r12, long j6, long j7, long j8, long j9, boolean z5) {
        boolean z6;
        if (j6 >= 0 && j7 > j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.M(z6);
        this.f8977n = r12;
        this.f8975l = j6;
        this.f8976m = j7;
        if (j8 != j7 - j6 && !z5) {
            this.f8978o = 0;
        } else {
            this.f8979p = j9;
            this.f8978o = 4;
        }
        this.f8974k = new O1();
    }

    @Override // com.google.android.gms.internal.ads.P1
    public final /* bridge */ /* synthetic */ V a() {
        if (this.f8979p != 0) {
            return new J1(this);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.P1
    public final void d(long j6) {
        this.f8981r = Math.max(0L, Math.min(j6, this.f8979p - 1));
        this.f8978o = 2;
        this.f8982s = this.f8975l;
        this.f8983t = this.f8976m;
        this.f8984u = 0L;
        this.f8985v = this.f8979p;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    @Override // com.google.android.gms.internal.ads.P1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(B b2) {
        O1 o12;
        long j6;
        long j7;
        long j8;
        long j9;
        O1 o13;
        long max;
        long j10;
        O1 o14;
        int i6 = this.f8978o;
        long j11 = this.f8976m;
        O1 o15 = this.f8974k;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        return -1L;
                    }
                    j10 = -1;
                    o14 = o15;
                    j7 = 2;
                } else {
                    j7 = 2;
                    long j12 = this.f8982s;
                    long j13 = this.f8983t;
                    if (j12 != j13) {
                        long j14 = b2.f7257n;
                        if (!o15.b(b2, j13)) {
                            max = this.f8982s;
                            if (max != j14) {
                                j8 = -1;
                            } else {
                                throw new IOException("No ogg page can be found.");
                            }
                        } else {
                            o15.a(b2, false);
                            b2.f7259p = 0;
                            long j15 = this.f8981r;
                            long j16 = o15.f9533b;
                            long j17 = j15 - j16;
                            int i7 = o15.f9535d + o15.e;
                            if (j17 < 0 || j17 >= 72000) {
                                if (j17 < 0) {
                                    this.f8983t = j14;
                                    this.f8985v = j16;
                                    j8 = -1;
                                } else {
                                    j8 = -1;
                                    this.f8982s = b2.f7257n + i7;
                                    this.f8984u = j16;
                                }
                                long j18 = this.f8983t;
                                long j19 = this.f8982s;
                                long j20 = j18 - j19;
                                if (j20 < 100000) {
                                    this.f8983t = j19;
                                    max = j19;
                                } else {
                                    long j21 = i7;
                                    if (j17 <= 0) {
                                        j9 = 2;
                                    } else {
                                        j9 = 1;
                                    }
                                    o13 = o15;
                                    long j22 = b2.f7257n;
                                    Long.signum(j21);
                                    max = Math.max(j19, Math.min(((j17 * j20) / (this.f8985v - this.f8984u)) + (j22 - (j21 * j9)), j18 + j8));
                                    if (max != j8) {
                                        return max;
                                    }
                                    this.f8978o = 3;
                                    j10 = j8;
                                    o14 = o13;
                                }
                            }
                        }
                        o13 = o15;
                        if (max != j8) {
                        }
                    }
                    max = -1;
                    j8 = -1;
                    o13 = o15;
                    if (max != j8) {
                    }
                }
                while (true) {
                    o14.b(b2, j10);
                    o14.a(b2, false);
                    if (o14.f9533b > this.f8981r) {
                        b2.f7259p = 0;
                        this.f8978o = 4;
                        return -(this.f8984u + j7);
                    }
                    b2.h(o14.f9535d + o14.e);
                    this.f8982s = b2.f7257n;
                    this.f8984u = o14.f9533b;
                    j10 = -1;
                }
            } else {
                o12 = o15;
                j6 = 0;
            }
        } else {
            o12 = o15;
            j6 = 0;
            long j23 = b2.f7257n;
            this.f8980q = j23;
            this.f8978o = 1;
            long j24 = (-65307) + j11;
            if (j24 > j23) {
                return j24;
            }
        }
        o12.f9532a = 0;
        o12.f9533b = j6;
        o12.f9534c = 0;
        o12.f9535d = 0;
        o12.e = 0;
        if (o12.b(b2, -1L)) {
            o12.a(b2, false);
            b2.h(o12.f9535d + o12.e);
            long j25 = o12.f9533b;
            while ((o12.f9532a & 4) != 4 && o12.b(b2, -1L) && b2.f7257n < j11 && o12.a(b2, true)) {
                try {
                    b2.h(o12.f9535d + o12.e);
                    j25 = o12.f9533b;
                } catch (EOFException unused) {
                }
            }
            this.f8979p = j25;
            this.f8978o = 4;
            return this.f8980q;
        }
        throw new EOFException();
    }
}
