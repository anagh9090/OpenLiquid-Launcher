package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.aw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ScheduledExecutorServiceC0450aw extends C0250Ad implements ScheduledExecutorService {

    /* renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f11371m;

    public ScheduledExecutorServiceC0450aw(ScheduledExecutorService scheduledExecutorService) {
        super((ExecutorService) scheduledExecutorService);
        this.f11371m = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.C0250Ad, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        Kp.v(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j6, TimeUnit timeUnit) {
        RunnableFutureC0668fw runnableFutureC0668fw = new RunnableFutureC0668fw(Executors.callable(runnable, null));
        return new Yv(runnableFutureC0668fw, this.f11371m.schedule(runnableFutureC0668fw, j6, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j6, long j7, TimeUnit timeUnit) {
        Zv zv = new Zv(runnable);
        return new Yv(zv, this.f11371m.scheduleAtFixedRate(zv, j6, j7, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j6, long j7, TimeUnit timeUnit) {
        Zv zv = new Zv(runnable);
        return new Yv(zv, this.f11371m.scheduleWithFixedDelay(zv, j6, j7, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j6, TimeUnit timeUnit) {
        RunnableFutureC0668fw runnableFutureC0668fw = new RunnableFutureC0668fw(callable);
        return new Yv(runnableFutureC0668fw, this.f11371m.schedule(runnableFutureC0668fw, j6, timeUnit));
    }
}
