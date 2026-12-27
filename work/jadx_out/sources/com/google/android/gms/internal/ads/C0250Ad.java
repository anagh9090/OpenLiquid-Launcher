package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Ad, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0250Ad extends AbstractExecutorService implements Wv, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7175k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final Executor f7176l;

    public C0250Ad(Executor executor) {
        this.f7176l = executor;
    }

    public final W2.a a(Runnable runnable) {
        return (W2.a) super.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j6, TimeUnit timeUnit) {
        switch (this.f7175k) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return ((ExecutorService) this.f7176l).awaitTermination(j6, timeUnit);
        }
    }

    public final W2.a c(Callable callable) {
        return (W2.a) super.submit(callable);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        Kp.u(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f7175k) {
            case 0:
                this.f7176l.execute(runnable);
                return;
            default:
                ((ExecutorService) this.f7176l).execute(runnable);
                return;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        switch (this.f7175k) {
            case 0:
                return false;
            default:
                return ((ExecutorService) this.f7176l).isShutdown();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        switch (this.f7175k) {
            case 0:
                return false;
            default:
                return ((ExecutorService) this.f7176l).isTerminated();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new RunnableFutureC0668fw(Executors.callable(runnable, obj));
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        switch (this.f7175k) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ((ExecutorService) this.f7176l).shutdown();
                return;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        switch (this.f7175k) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return ((ExecutorService) this.f7176l).shutdownNow();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ Future submit(Runnable runnable) {
        return (W2.a) super.submit(runnable);
    }

    public String toString() {
        switch (this.f7175k) {
            case 1:
                return super.toString() + "[" + String.valueOf((ExecutorService) this.f7176l) + "]";
            default:
                return super.toString();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return new RunnableFutureC0668fw(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return (W2.a) super.submit(runnable, obj);
    }

    public C0250Ad(ExecutorService executorService) {
        executorService.getClass();
        this.f7176l = executorService;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ Future submit(Callable callable) {
        return (W2.a) super.submit(callable);
    }
}
