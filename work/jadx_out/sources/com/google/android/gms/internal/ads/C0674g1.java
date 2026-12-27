package com.google.android.gms.internal.ads;

import android.util.Pair;

/* renamed from: com.google.android.gms.internal.ads.g1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0674g1 implements InterfaceC0804j1 {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f12220a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f12221b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12222c;

    public C0674g1(long j6, long[] jArr, long[] jArr2) {
        this.f12220a = jArr;
        this.f12221b = jArr2;
        this.f12222c = j6 == -9223372036854775807L ? AbstractC1230sp.u(jArr2[jArr2.length - 1]) : j6;
    }

    public static Pair c(long j6, long[] jArr, long[] jArr2) {
        double d6;
        int l2 = AbstractC1230sp.l(jArr, j6, true);
        long j7 = jArr[l2];
        long j8 = jArr2[l2];
        int i6 = l2 + 1;
        if (i6 == jArr.length) {
            return Pair.create(Long.valueOf(j7), Long.valueOf(j8));
        }
        long j9 = jArr[i6];
        long j10 = jArr2[i6];
        if (j9 == j7) {
            d6 = 0.0d;
        } else {
            d6 = (j6 - j7) / (j9 - j7);
        }
        return Pair.create(Long.valueOf(j6), Long.valueOf(((long) (d6 * (j10 - j8))) + j8));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final long a(long j6) {
        return AbstractC1230sp.u(((Long) c(j6, this.f12220a, this.f12221b).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        return this.f12222c;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        Pair c6 = c(AbstractC1230sp.x(Math.max(0L, Math.min(j6, this.f12222c))), this.f12221b, this.f12220a);
        W w5 = new W(AbstractC1230sp.u(((Long) c6.first).longValue()), ((Long) c6.second).longValue());
        return new U(w5, w5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final int f() {
        return -2147483647;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final long j() {
        return -1L;
    }
}
