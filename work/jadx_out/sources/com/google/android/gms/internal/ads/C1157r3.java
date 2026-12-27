package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.r3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1157r3 implements V {

    /* renamed from: a, reason: collision with root package name */
    public final C1243t1 f13919a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13920b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13921c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13922d;
    public final long e;

    public C1157r3(C1243t1 c1243t1, int i6, long j6, long j7) {
        this.f13919a = c1243t1;
        this.f13920b = i6;
        this.f13921c = j6;
        long j8 = (j7 - j6) / c1243t1.f14189m;
        this.f13922d = j8;
        this.e = c(j8);
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        return this.e;
    }

    public final long c(long j6) {
        return AbstractC1230sp.w(j6 * this.f13920b, 1000000L, this.f13919a.f14188l, RoundingMode.FLOOR);
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        long j7 = this.f13920b;
        C1243t1 c1243t1 = this.f13919a;
        long j8 = (c1243t1.f14188l * j6) / (j7 * 1000000);
        long j9 = this.f13922d;
        long max = Math.max(0L, Math.min(j8, j9 - 1));
        long c6 = c(max);
        long j10 = this.f13921c;
        W w5 = new W(c6, (c1243t1.f14189m * max) + j10);
        if (c6 < j6 && max != j9 - 1) {
            long j11 = max + 1;
            return new U(w5, new W(c(j11), (j11 * c1243t1.f14189m) + j10));
        }
        return new U(w5, w5);
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        return true;
    }
}
