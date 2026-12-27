package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.up, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1318up implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final Gp f14890a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14891b;

    /* renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f14892c;

    public C1318up(Gp gp, long j6, ScheduledExecutorService scheduledExecutorService) {
        this.f14890a = gp;
        this.f14891b = j6;
        this.f14892c = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        return this.f14890a.b();
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        W2.a e = this.f14890a.e();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14541X1)).booleanValue()) {
            timeUnit = TimeUnit.MICROSECONDS;
        }
        long j6 = this.f14891b;
        if (j6 > 0) {
            e = At.a0(e, j6, timeUnit, this.f14892c);
        }
        return At.L(e, Throwable.class, new D9(15, this), AbstractC0257Bd.f7313f);
    }
}
