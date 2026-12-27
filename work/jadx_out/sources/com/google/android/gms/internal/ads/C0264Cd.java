package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Cd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0264Cd implements W2.a {

    /* renamed from: k, reason: collision with root package name */
    public final C0494bw f7474k = new Object();

    @Override // W2.a
    public final void a(Runnable runnable, Executor executor) {
        this.f7474k.a(runnable, executor);
    }

    public final boolean b(Object obj) {
        boolean f6 = this.f7474k.f(obj);
        if (!f6) {
            A1.r.f67A.g.h("SettableFuture", new IllegalStateException("Provided SettableFuture with multiple values."));
        }
        return f6;
    }

    public final boolean c(Throwable th) {
        boolean g = this.f7474k.g(th);
        if (!g) {
            A1.r.f67A.g.h("SettableFuture", new IllegalStateException("Provided SettableFuture with multiple values."));
        }
        return g;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z5) {
        return this.f7474k.cancel(z5);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f7474k.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7474k.f15080k instanceof C0885kv;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7474k.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        return this.f7474k.get(j6, timeUnit);
    }
}
