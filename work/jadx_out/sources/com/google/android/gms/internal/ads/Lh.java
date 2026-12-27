package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Lh extends AbstractC1429xB implements Ih {

    /* renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f9214m;

    /* renamed from: n, reason: collision with root package name */
    public ScheduledFuture f9215n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f9216o;

    public Lh(Kh kh, Set set, Wv wv, ScheduledExecutorService scheduledExecutorService) {
        super(set);
        this.f9216o = false;
        this.f9214m = scheduledExecutorService;
        f1(kh, wv);
    }

    @Override // com.google.android.gms.internal.ads.Ih
    public final void b() {
        g1(new C0515ca(27));
    }

    public final void c() {
        this.f9215n = this.f9214m.schedule(new G4(24, this), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.L9)).intValue(), TimeUnit.MILLISECONDS);
    }

    @Override // com.google.android.gms.internal.ads.Ih
    public final void p(B1.A0 a02) {
        g1(new C0922lo(22, a02));
    }

    @Override // com.google.android.gms.internal.ads.Ih
    public final void q0(C0743hj c0743hj) {
        if (this.f9216o) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f9215n;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        g1(new O4(24, c0743hj));
    }
}
