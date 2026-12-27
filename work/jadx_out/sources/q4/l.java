package q4;

import D3.u;
import h4.InterfaceC1795b;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import l4.AbstractC1894a;

/* loaded from: classes.dex */
public final class l extends AtomicReference implements Callable, InterfaceC1795b {

    /* renamed from: m, reason: collision with root package name */
    public static final FutureTask f23526m;

    /* renamed from: n, reason: collision with root package name */
    public static final FutureTask f23527n;

    /* renamed from: k, reason: collision with root package name */
    public final Runnable f23528k;

    /* renamed from: l, reason: collision with root package name */
    public Thread f23529l;

    static {
        u uVar = AbstractC1894a.f22334a;
        f23526m = new FutureTask(uVar, null);
        f23527n = new FutureTask(uVar, null);
    }

    public l(Runnable runnable) {
        this.f23528k = runnable;
    }

    public final void a(Future future) {
        Future future2;
        boolean z5;
        do {
            future2 = (Future) get();
            if (future2 != f23526m) {
                if (future2 == f23527n) {
                    if (this.f23529l != Thread.currentThread()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    future.cancel(z5);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        FutureTask futureTask;
        boolean z5;
        Future future = (Future) get();
        if (future != f23526m && future != (futureTask = f23527n) && compareAndSet(future, futureTask) && future != null) {
            if (this.f23529l != Thread.currentThread()) {
                z5 = true;
            } else {
                z5 = false;
            }
            future.cancel(z5);
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        FutureTask futureTask = f23526m;
        this.f23529l = Thread.currentThread();
        try {
            this.f23528k.run();
            return null;
        } finally {
            lazySet(futureTask);
            this.f23529l = null;
        }
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        Future future = (Future) get();
        if (future != f23526m && future != f23527n) {
            return false;
        }
        return true;
    }
}
