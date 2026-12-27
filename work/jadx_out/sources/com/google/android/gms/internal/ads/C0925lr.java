package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.lr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0925lr implements W2.a {

    /* renamed from: k, reason: collision with root package name */
    public final Object f13029k;

    /* renamed from: l, reason: collision with root package name */
    public final String f13030l;

    /* renamed from: m, reason: collision with root package name */
    public final W2.a f13031m;

    public C0925lr(Object obj, String str, W2.a aVar) {
        this.f13029k = obj;
        this.f13030l = str;
        this.f13031m = aVar;
    }

    @Override // W2.a
    public final void a(Runnable runnable, Executor executor) {
        this.f13031m.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        return this.f13031m.cancel(z5);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f13031m.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f13031m.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f13031m.isDone();
    }

    public final String toString() {
        return this.f13030l + "@" + System.identityHashCode(this);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        return this.f13031m.get(j6, timeUnit);
    }
}
