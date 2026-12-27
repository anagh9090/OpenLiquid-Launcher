package com.google.android.gms.internal.ads;

import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Zv extends AbstractC1192rv implements Runnable {

    /* renamed from: r, reason: collision with root package name */
    public final Runnable f11271r;

    public Zv(Runnable runnable) {
        runnable.getClass();
        this.f11271r = runnable;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final String d() {
        return AbstractC1854a.o("task=[", this.f11271r.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f11271r.run();
        } catch (Throwable th) {
            g(th);
            throw th;
        }
    }
}
