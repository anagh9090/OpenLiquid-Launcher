package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class Ng implements Vh, E5 {

    /* renamed from: k, reason: collision with root package name */
    public final C1539zq f9463k;

    /* renamed from: l, reason: collision with root package name */
    public final Nh f9464l;

    /* renamed from: m, reason: collision with root package name */
    public final Zh f9465m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f9466n = new AtomicBoolean();

    /* renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f9467o = new AtomicBoolean();

    public Ng(C1539zq c1539zq, Nh nh, Zh zh) {
        this.f9463k = c1539zq;
        this.f9464l = nh;
        this.f9465m = zh;
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final void C0(D5 d52) {
        if (this.f9463k.e == 1 && d52.f7601j && this.f9466n.compareAndSet(false, true)) {
            this.f9464l.f();
        }
        if (d52.f7601j && this.f9467o.compareAndSet(false, true)) {
            Zh zh = this.f9465m;
            synchronized (zh) {
                zh.g1(new Rh(7));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final synchronized void a0() {
        if (this.f9463k.e != 1) {
            if (this.f9466n.compareAndSet(false, true)) {
                this.f9464l.f();
            }
        }
    }
}
