package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Pv extends Ov {

    /* renamed from: r, reason: collision with root package name */
    public final W2.a f9797r;

    public Pv(W2.a aVar) {
        aVar.getClass();
        this.f9797r = aVar;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv, W2.a
    public final void a(Runnable runnable, Executor executor) {
        this.f9797r.a(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv, java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        return this.f9797r.cancel(z5);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv, java.util.concurrent.Future
    public final Object get() {
        return this.f9797r.get();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f9797r.isCancelled();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f9797r.isDone();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final String toString() {
        return this.f9797r.toString();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv, java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        return this.f9797r.get(j6, timeUnit);
    }
}
