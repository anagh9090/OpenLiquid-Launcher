package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public abstract class Vv extends AtomicReference implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public static final A4 f10743k = new A4(8);

    /* renamed from: l, reason: collision with root package name */
    public static final A4 f10744l = new A4(8);

    public abstract Object a();

    public abstract String b();

    public final void c(Thread thread) {
        Runnable runnable = (Runnable) get();
        Uv uv = null;
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            boolean z6 = runnable instanceof Uv;
            A4 a42 = f10744l;
            if (!z6) {
                if (runnable != a42) {
                    break;
                }
            } else {
                uv = (Uv) runnable;
            }
            i6++;
            if (i6 > 1000) {
                if (runnable == a42 || compareAndSet(runnable, a42)) {
                    if (Thread.interrupted() || z5) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    LockSupport.park(uv);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z5) {
            thread.interrupt();
        }
    }

    public abstract void d(Throwable th);

    public abstract void e(Object obj);

    public abstract boolean f();

    public final void g() {
        A4 a42 = f10744l;
        A4 a43 = f10743k;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            Uv uv = new Uv(this);
            uv.setExclusiveOwnerThread(Thread.currentThread());
            if (compareAndSet(runnable, uv)) {
                try {
                    Thread thread = (Thread) runnable;
                    thread.interrupt();
                    if (((Runnable) getAndSet(a43)) == a42) {
                        LockSupport.unpark(thread);
                    }
                } catch (Throwable th) {
                    if (((Runnable) getAndSet(a43)) == a42) {
                        LockSupport.unpark((Thread) runnable);
                    }
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet(null, currentThread)) {
            boolean f6 = f();
            A4 a42 = f10743k;
            if (!f6) {
                try {
                    obj = a();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, a42)) {
                            c(currentThread);
                        }
                        d(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(currentThread, a42)) {
                            c(currentThread);
                        }
                        e(null);
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(currentThread, a42)) {
                c(currentThread);
            }
            if (!f6) {
                e(obj);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f10743k) {
            str = "running=[DONE]";
        } else if (runnable instanceof Uv) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = AbstractC1854a.o("running=[RUNNING ON ", ((Thread) runnable).getName(), "]");
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return Up.o(str, ", ", b());
    }
}
