package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.jv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC0841jv extends Mv implements Runnable {

    /* renamed from: r, reason: collision with root package name */
    public W2.a f12719r;

    /* renamed from: s, reason: collision with root package name */
    public Class f12720s;

    /* renamed from: t, reason: collision with root package name */
    public Object f12721t;

    public AbstractRunnableC0841jv(W2.a aVar, Class cls, Object obj) {
        aVar.getClass();
        this.f12719r = aVar;
        this.f12720s = cls;
        this.f12721t = obj;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final String d() {
        String str;
        W2.a aVar = this.f12719r;
        Class cls = this.f12720s;
        Object obj = this.f12721t;
        String d6 = super.d();
        if (aVar != null) {
            str = AbstractC1854a.o("inputFuture=[", aVar.toString(), "], ");
        } else {
            str = "";
        }
        if (cls != null && obj != null) {
            return str + "exceptionType=[" + cls.toString() + "], fallback=[" + obj.toString() + "]";
        }
        if (d6 != null) {
            return str.concat(d6);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1368vv
    public final void e() {
        k(this.f12719r);
        this.f12719r = null;
        this.f12720s = null;
        this.f12721t = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z5;
        boolean z6;
        Object obj;
        W2.a aVar = this.f12719r;
        Class cls = this.f12720s;
        Object obj2 = this.f12721t;
        boolean z7 = false;
        if (aVar == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (cls == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z8 = z5 | z6;
        if (obj2 == null) {
            z7 = true;
        }
        if (!(z7 | z8) && !(this.f15080k instanceof C0885kv)) {
            this.f12719r = null;
            try {
                if (aVar instanceof AbstractC0712gw) {
                    th = ((AbstractC0712gw) aVar).b();
                } else {
                    th = null;
                }
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = new NullPointerException("Future type " + String.valueOf(aVar.getClass()) + " threw " + String.valueOf(e.getClass()) + " without a cause");
                }
                th = cause;
            } catch (Throwable th) {
                th = th;
            }
            if (th == null) {
                obj = At.b0(aVar);
                if (th != null) {
                    f(obj);
                    return;
                }
                if (cls.isInstance(th)) {
                    try {
                        Object s4 = s(obj2, th);
                        this.f12720s = null;
                        this.f12721t = null;
                        t(s4);
                        return;
                    } catch (Throwable th2) {
                        try {
                            if (th2 instanceof InterruptedException) {
                                Thread.currentThread().interrupt();
                            }
                            g(th2);
                            return;
                        } finally {
                            this.f12720s = null;
                            this.f12721t = null;
                        }
                    }
                }
                l(aVar);
                return;
            }
            obj = null;
            if (th != null) {
            }
        }
    }

    public abstract Object s(Object obj, Throwable th);

    public abstract void t(Object obj);
}
