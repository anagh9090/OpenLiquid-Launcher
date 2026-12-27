package d5;

import c1.C0227a;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class c extends x {

    /* renamed from: h, reason: collision with root package name */
    public static final long f21211h;

    /* renamed from: i, reason: collision with root package name */
    public static final long f21212i;

    /* renamed from: j, reason: collision with root package name */
    public static c f21213j;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public c f21214f;
    public long g;

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f21211h = millis;
        f21212i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public static c h() {
        c cVar = f21213j.f21214f;
        if (cVar == null) {
            long nanoTime = System.nanoTime();
            c.class.wait(f21211h);
            if (f21213j.f21214f != null || System.nanoTime() - nanoTime < f21212i) {
                return null;
            }
            return f21213j;
        }
        long nanoTime2 = cVar.g - System.nanoTime();
        if (nanoTime2 > 0) {
            long j6 = nanoTime2 / 1000000;
            c.class.wait(j6, (int) (nanoTime2 - (1000000 * j6)));
            return null;
        }
        f21213j.f21214f = cVar.f21214f;
        cVar.f21214f = null;
        return cVar;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [d5.c, java.lang.Object] */
    public final void i() {
        c cVar;
        if (!this.e) {
            long j6 = this.f21259c;
            boolean z5 = this.f21257a;
            if (j6 == 0 && !z5) {
                return;
            }
            this.e = true;
            synchronized (c.class) {
                try {
                    if (f21213j == null) {
                        f21213j = new Object();
                        C0227a c0227a = new C0227a("Okio Watchdog");
                        c0227a.setDaemon(true);
                        c0227a.start();
                    }
                    long nanoTime = System.nanoTime();
                    if (j6 != 0 && z5) {
                        this.g = Math.min(j6, c() - nanoTime) + nanoTime;
                    } else if (j6 != 0) {
                        this.g = j6 + nanoTime;
                    } else if (z5) {
                        this.g = c();
                    } else {
                        throw new AssertionError();
                    }
                    long j7 = this.g - nanoTime;
                    c cVar2 = f21213j;
                    while (true) {
                        cVar = cVar2.f21214f;
                        if (cVar == null || j7 < cVar.g - nanoTime) {
                            break;
                        } else {
                            cVar2 = cVar;
                        }
                    }
                    this.f21214f = cVar;
                    cVar2.f21214f = this;
                    if (cVar2 == f21213j) {
                        c.class.notify();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    public final void j(boolean z5) {
        if (k() && z5) {
            throw l(null);
        }
    }

    public final boolean k() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        synchronized (c.class) {
            c cVar = f21213j;
            while (cVar != null) {
                c cVar2 = cVar.f21214f;
                if (cVar2 == this) {
                    cVar.f21214f = this.f21214f;
                    this.f21214f = null;
                    return false;
                }
                cVar = cVar2;
            }
            return true;
        }
    }

    public IOException l(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void m() {
    }
}
