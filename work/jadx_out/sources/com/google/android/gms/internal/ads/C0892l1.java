package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.l1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0892l1 implements InterfaceC0804j1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f12875a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12876b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12877c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12878d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12879f;
    public final long[] g;

    public C0892l1(long j6, int i6, long j7, int i7, long j8, long[] jArr) {
        this.f12875a = j6;
        this.f12876b = i6;
        this.f12877c = j7;
        this.f12878d = i7;
        this.e = j8;
        this.g = jArr;
        this.f12879f = j8 != -1 ? j6 + j8 : -1L;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final long a(long j6) {
        long j7;
        double d6;
        if (g()) {
            long j8 = j6 - this.f12875a;
            if (j8 > this.f12876b) {
                long[] jArr = this.g;
                K.w(jArr);
                double d7 = (j8 * 256.0d) / this.e;
                int l2 = AbstractC1230sp.l(jArr, (long) d7, true);
                long j9 = this.f12877c;
                long j10 = (l2 * j9) / 100;
                long j11 = jArr[l2];
                int i6 = l2 + 1;
                long j12 = (j9 * i6) / 100;
                if (l2 == 99) {
                    j7 = 256;
                } else {
                    j7 = jArr[i6];
                }
                if (j11 == j7) {
                    d6 = 0.0d;
                } else {
                    d6 = (d7 - j11) / (j7 - j11);
                }
                return Math.round(d6 * (j12 - j10)) + j10;
            }
            return 0L;
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        return this.f12877c;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        double d6;
        double d7;
        boolean g = g();
        int i6 = this.f12876b;
        long j7 = this.f12875a;
        if (!g) {
            W w5 = new W(0L, j7 + i6);
            return new U(w5, w5);
        }
        long j8 = this.f12877c;
        long max = Math.max(0L, Math.min(j6, j8));
        double d8 = (max * 100.0d) / j8;
        double d9 = 0.0d;
        if (d8 <= 0.0d) {
            d6 = 256.0d;
        } else if (d8 >= 100.0d) {
            d6 = 256.0d;
            d9 = 256.0d;
        } else {
            int i7 = (int) d8;
            long[] jArr = this.g;
            K.w(jArr);
            double d10 = jArr[i7];
            if (i7 == 99) {
                d6 = 256.0d;
                d7 = 256.0d;
            } else {
                d6 = 256.0d;
                d7 = jArr[i7 + 1];
            }
            d9 = ((d7 - d10) * (d8 - i7)) + d10;
        }
        long j9 = this.e;
        W w6 = new W(max, Math.max(i6, Math.min(Math.round((d9 / d6) * j9), j9 - 1)) + j7);
        return new U(w6, w6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final int f() {
        return this.f12878d;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        return this.g != null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final long j() {
        return this.f12879f;
    }
}
