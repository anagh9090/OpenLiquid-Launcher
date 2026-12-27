package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.of, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1045of implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13397a;

    /* renamed from: b, reason: collision with root package name */
    public final C0739hf f13398b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f13399c;

    public /* synthetic */ C1045of(C0739hf c0739hf, C1430xC c1430xC, int i6) {
        this.f13397a = i6;
        this.f13398b = c0739hf;
        this.f13399c = c1430xC;
    }

    public C0031n a() {
        Context a6 = this.f13398b.a();
        RunnableC1540zr runnableC1540zr = (RunnableC1540zr) this.f13399c.e();
        A1.r rVar = A1.r.f67A;
        C1040oa r5 = rVar.f81p.r(a6, E1.a.b(), runnableC1540zr);
        C0515ca c0515ca = AbstractC0996na.f13248b;
        r5.getClass();
        return new C0031n(a6, rVar.f81p.r(a6, E1.a.b(), runnableC1540zr).a("google.afma.sdkConstants.getSdkConstants", c0515ca, c0515ca), E1.a.b());
    }

    public C1271tm b() {
        Context a6 = this.f13398b.a();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f13399c.e();
        C1271tm c1271tm = new C1271tm(0);
        c1271tm.f14337o = a6;
        c1271tm.f14338p = A1.r.f67A.f83r.e();
        c1271tm.f14339q = scheduledExecutorService;
        return c1271tm;
    }

    public C1271tm c() {
        Context a6 = this.f13398b.a();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f13399c.e();
        C1271tm c1271tm = new C1271tm(1);
        c1271tm.f14337o = a6;
        c1271tm.f14338p = A1.r.f67A.f83r.e();
        c1271tm.f14339q = scheduledExecutorService;
        return c1271tm;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f13397a) {
            case 0:
                return a();
            case 1:
                return new C0958mg(this.f13398b.a(), (C5) this.f13399c.e());
            case 2:
                L4 l42 = (L4) this.f13399c.e();
                Context a6 = this.f13398b.a();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                W2.a c6 = c0250Ad.c(new CallableC0808j5(5, l42, a6));
                Ct.C(c6);
                return c6;
            case 3:
                return new C0876km(this.f13398b.a(), (C0562dd) this.f13399c.e());
            case 4:
                return b();
            case 5:
                return c();
            case 6:
                return new No(3, this.f13398b.a(), (Intent) this.f13399c.e());
            case 7:
                C0562dd c0562dd = (C0562dd) this.f13399c.e();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new To(c0562dd, c0250Ad2, this.f13398b.a(), 1);
            case 8:
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f13399c.e();
                this.f13398b.a();
                return new Io(6, scheduledExecutorService);
            default:
                return new C1276tr(this.f13398b.a(), (RunnableC1496yr) this.f13399c.e());
        }
    }

    public /* synthetic */ C1045of(C1430xC c1430xC, C0739hf c0739hf, int i6) {
        this.f13397a = i6;
        this.f13399c = c1430xC;
        this.f13398b = c0739hf;
    }
}
