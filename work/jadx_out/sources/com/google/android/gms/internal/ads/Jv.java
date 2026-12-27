package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class Jv extends Vv {

    /* renamed from: m, reason: collision with root package name */
    public final Executor f8960m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Kv f8961n;

    /* renamed from: o, reason: collision with root package name */
    public final Callable f8962o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Kv f8963p;

    public Jv(Kv kv, Callable callable, Executor executor) {
        this.f8963p = kv;
        this.f8961n = kv;
        executor.getClass();
        this.f8960m = executor;
        this.f8962o = callable;
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final Object a() {
        return this.f8962o.call();
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final String b() {
        return this.f8962o.toString();
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final void d(Throwable th) {
        Kv kv = this.f8961n;
        kv.f9115z = null;
        if (th instanceof ExecutionException) {
            kv.g(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            kv.cancel(false);
        } else {
            kv.g(th);
        }
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final void e(Object obj) {
        this.f8961n.f9115z = null;
        this.f8963p.f(obj);
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final boolean f() {
        return this.f8961n.isDone();
    }
}
