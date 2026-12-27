package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public abstract class Av extends Mv implements Runnable {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f7248t = 0;

    /* renamed from: r, reason: collision with root package name */
    public W2.a f7249r;

    /* renamed from: s, reason: collision with root package name */
    public Object f7250s;

    public Av(W2.a aVar, Object obj) {
        aVar.getClass();
        this.f7249r = aVar;
        this.f7250s = obj;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final String d() {
        String str;
        W2.a aVar = this.f7249r;
        Object obj = this.f7250s;
        String d6 = super.d();
        if (aVar != null) {
            str = AbstractC1854a.o("inputFuture=[", aVar.toString(), "], ");
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + obj.toString() + "]";
        }
        if (d6 != null) {
            return str.concat(d6);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final void e() {
        k(this.f7249r);
        this.f7249r = null;
        this.f7250s = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        W2.a aVar = this.f7249r;
        Object obj = this.f7250s;
        boolean z6 = this.f15080k instanceof C0885kv;
        boolean z7 = true;
        if (aVar == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z8 = z6 | z5;
        if (obj != null) {
            z7 = false;
        }
        if (z8 | z7) {
            return;
        }
        this.f7249r = null;
        if (aVar.isCancelled()) {
            l(aVar);
            return;
        }
        try {
            try {
                Object s4 = s(obj, At.b0(aVar));
                this.f7250s = null;
                t(s4);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    g(th);
                } finally {
                    this.f7250s = null;
                }
            }
        } catch (Error e) {
            g(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e4) {
            g(e4.getCause());
        } catch (Exception e6) {
            g(e6);
        }
    }

    public abstract Object s(Object obj, Object obj2);

    public abstract void t(Object obj);
}
