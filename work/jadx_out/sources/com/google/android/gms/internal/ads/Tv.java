package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class Tv implements W2.a {

    /* renamed from: l, reason: collision with root package name */
    public static final Tv f10353l = new Tv(null);

    /* renamed from: m, reason: collision with root package name */
    public static final Z0.l f10354m = new Z0.l(Tv.class);

    /* renamed from: k, reason: collision with root package name */
    public final Object f10355k;

    public Tv(Object obj) {
        this.f10355k = obj;
    }

    @Override // W2.a
    public final void a(Runnable runnable, Executor executor) {
        Ct.K(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f10354m.b().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f10355k;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + String.valueOf(this.f10355k) + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f10355k;
    }
}
