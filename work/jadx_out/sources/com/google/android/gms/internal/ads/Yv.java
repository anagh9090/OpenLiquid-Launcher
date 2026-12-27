package com.google.android.gms.internal.ads;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Yv extends Ct implements ScheduledFuture, W2.a, Future {

    /* renamed from: l, reason: collision with root package name */
    public final AbstractC1368vv f11098l;

    /* renamed from: m, reason: collision with root package name */
    public final ScheduledFuture f11099m;

    public Yv(AbstractC1368vv abstractC1368vv, ScheduledFuture scheduledFuture) {
        super(3);
        this.f11098l = abstractC1368vv;
        this.f11099m = scheduledFuture;
    }

    @Override // W2.a
    public final void a(Runnable runnable, Executor executor) {
        this.f11098l.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        boolean cancel = this.f11098l.cancel(z5);
        if (cancel) {
            this.f11099m.cancel(z5);
        }
        return cancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f11099m.compareTo(delayed);
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final /* synthetic */ Object g() {
        return this.f11098l;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f11098l.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f11099m.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f11098l.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f11098l.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        return this.f11098l.get(j6, timeUnit);
    }
}
