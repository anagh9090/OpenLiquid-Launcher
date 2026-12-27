package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.ads.th, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1266th implements Eh, Hi, InterfaceC1136qi, Mh, E5 {

    /* renamed from: k, reason: collision with root package name */
    public final Nh f14315k;

    /* renamed from: l, reason: collision with root package name */
    public final C1539zq f14316l;

    /* renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f14317m;

    /* renamed from: n, reason: collision with root package name */
    public final Wv f14318n;

    /* renamed from: p, reason: collision with root package name */
    public ScheduledFuture f14320p;

    /* renamed from: r, reason: collision with root package name */
    public final String f14322r;

    /* renamed from: o, reason: collision with root package name */
    public final C0494bw f14319o = new Object();

    /* renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f14321q = new AtomicBoolean();

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.bw, java.lang.Object] */
    public C1266th(Nh nh, C1539zq c1539zq, ScheduledExecutorService scheduledExecutorService, Wv wv, String str) {
        this.f14315k = nh;
        this.f14316l = c1539zq;
        this.f14317m = scheduledExecutorService;
        this.f14318n = wv;
        this.f14322r = str;
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final void C0(D5 d52) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ya)).booleanValue() && this.f14322r.equals("com.google.ads.mediation.admob.AdMobAdapter") && d52.f7601j && this.f14321q.compareAndSet(false, true) && this.f14316l.e != 3) {
            com.google.android.gms.ads.internal.util.E.k("Full screen 1px impression occurred");
            this.f14315k.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void a() {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1136qi
    public final void d() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1136qi
    public final synchronized void i() {
        try {
            if (this.f14319o.isDone()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.f14320p;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.f14319o.f(Boolean.TRUE);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.Hi
    public final void k() {
        C1539zq c1539zq = this.f14316l;
        if (c1539zq.e != 3) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.m1)).booleanValue() && c1539zq.f15941Y == 2) {
                int i6 = c1539zq.f15972q;
                if (i6 == 0) {
                    this.f14315k.f();
                    return;
                }
                C0922lo c0922lo = new C0922lo(21, this);
                C0494bw c0494bw = this.f14319o;
                c0494bw.a(new Rv(0, c0494bw, c0922lo), this.f14318n);
                this.f14320p = this.f14317m.schedule(new G4(23, this), i6, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Hi
    public final void l() {
    }

    @Override // com.google.android.gms.internal.ads.Mh
    public final synchronized void p(B1.A0 a02) {
        try {
            if (this.f14319o.isDone()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.f14320p;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.f14319o.g(new Exception());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void r() {
        C1539zq c1539zq = this.f14316l;
        if (c1539zq.e != 3) {
            int i6 = c1539zq.f15941Y;
            if (i6 == 0 || i6 == 1) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ya)).booleanValue() && this.f14322r.equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                    return;
                }
                this.f14315k.f();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void b() {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void f() {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void j(BinderC1130qc binderC1130qc, String str, String str2) {
    }
}
