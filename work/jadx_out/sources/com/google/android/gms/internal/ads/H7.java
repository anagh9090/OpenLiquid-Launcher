package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class H7 implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8541a;

    /* renamed from: b, reason: collision with root package name */
    public final C0739hf f8542b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f8543c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f8544d;

    public /* synthetic */ H7(C0739hf c0739hf, C1430xC c1430xC, C1430xC c1430xC2, int i6) {
        this.f8541a = i6;
        this.f8542b = c0739hf;
        this.f8543c = c1430xC;
        this.f8544d = c1430xC2;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f8541a) {
            case 0:
                this.f8542b.a();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f8543c.e();
                return new F7(scheduledExecutorService);
            default:
                Context a6 = this.f8542b.a();
                C1394wd c1394wd = (C1394wd) this.f8543c.e();
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) this.f8544d.e();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new Lo(a6, c1394wd, scheduledExecutorService2, c0250Ad);
        }
    }
}
