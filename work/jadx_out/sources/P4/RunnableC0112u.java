package P4;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* renamed from: P4.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0112u extends D implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: s, reason: collision with root package name */
    public static final RunnableC0112u f2653s;

    /* renamed from: t, reason: collision with root package name */
    public static final long f2654t;

    /* JADX WARN: Type inference failed for: r0v0, types: [P4.u, P4.E, P4.D] */
    static {
        Long l2;
        ?? d6 = new D();
        f2653s = d6;
        d6.B(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        f2654t = timeUnit.toNanos(l2.longValue());
    }

    @Override // P4.E
    public final Thread A() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
            return thread;
        }
        return thread2;
    }

    @Override // P4.D
    public final void D(Runnable runnable) {
        if (debugStatus != 4) {
            super.D(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void H() {
        boolean z5;
        int i6 = debugStatus;
        if (i6 != 2 && i6 != 3) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5) {
            return;
        }
        debugStatus = 3;
        D.f2589p.set(this, null);
        D.f2590q.set(this, null);
        notifyAll();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        boolean z6;
        boolean F4;
        b0.f2620a.set(this);
        try {
            synchronized (this) {
                int i6 = debugStatus;
                if (i6 != 2 && i6 != 3) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    if (!F4) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j6 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long G4 = G();
                    if (G4 == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j6 == Long.MAX_VALUE) {
                            j6 = f2654t + nanoTime;
                        }
                        long j7 = j6 - nanoTime;
                        if (j7 <= 0) {
                            _thread = null;
                            H();
                            if (!F()) {
                                A();
                                return;
                            }
                            return;
                        }
                        if (G4 > j7) {
                            G4 = j7;
                        }
                    } else {
                        j6 = Long.MAX_VALUE;
                    }
                    if (G4 > 0) {
                        int i7 = debugStatus;
                        if (i7 != 2 && i7 != 3) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (z6) {
                            _thread = null;
                            H();
                            if (!F()) {
                                A();
                                return;
                            }
                            return;
                        }
                        LockSupport.parkNanos(this, G4);
                    }
                }
            }
        } finally {
            _thread = null;
            H();
            if (!F()) {
                A();
            }
        }
    }

    @Override // P4.D, P4.E
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
