package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.ads.ew, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0624ew extends Vv {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f12068m = 0;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ RunnableFutureC0668fw f12069n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f12070o;

    public C0624ew(RunnableFutureC0668fw runnableFutureC0668fw, Fv fv) {
        this.f12069n = runnableFutureC0668fw;
        this.f12070o = fv;
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final Object a() {
        Object obj = this.f12070o;
        switch (this.f12068m) {
            case 0:
                Fv fv = (Fv) obj;
                W2.a mo5b = fv.mo5b();
                if (mo5b != null) {
                    return mo5b;
                }
                throw new NullPointerException(At.v("AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", fv));
            default:
                return ((Callable) obj).call();
        }
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final String b() {
        switch (this.f12068m) {
            case 0:
                return ((Fv) this.f12070o).toString();
            default:
                return ((Callable) this.f12070o).toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final void d(Throwable th) {
        switch (this.f12068m) {
            case 0:
                this.f12069n.g(th);
                return;
            default:
                this.f12069n.g(th);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final void e(Object obj) {
        switch (this.f12068m) {
            case 0:
                this.f12069n.l((W2.a) obj);
                return;
            default:
                this.f12069n.f(obj);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Vv
    public final boolean f() {
        switch (this.f12068m) {
            case 0:
                return this.f12069n.isDone();
            default:
                return this.f12069n.isDone();
        }
    }

    public C0624ew(RunnableFutureC0668fw runnableFutureC0668fw, Callable callable) {
        this.f12069n = runnableFutureC0668fw;
        callable.getClass();
        this.f12070o = callable;
    }
}
