package com.google.android.gms.internal.ads;

import java.math.BigInteger;

/* loaded from: classes.dex */
public final class J1 implements V {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K1 f8811a;

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        K1 k12 = this.f8811a;
        R1 r12 = k12.f8977n;
        return (k12.f8979p * 1000000) / r12.f9935i;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        K1 k12 = this.f8811a;
        BigInteger valueOf = BigInteger.valueOf((k12.f8977n.f9935i * j6) / 1000000);
        long j7 = k12.f8976m;
        W w5 = new W(j6, Math.max(k12.f8975l, Math.min((valueOf.multiply(BigInteger.valueOf(j7 - r4)).divide(BigInteger.valueOf(k12.f8979p)).longValue() + r4) - 30000, j7 - 1)));
        return new U(w5, w5);
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        return true;
    }
}
