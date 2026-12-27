package q4;

import h4.C1794a;
import h4.InterfaceC1795b;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class j extends f4.d {

    /* renamed from: k, reason: collision with root package name */
    public final ScheduledExecutorService f23521k;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f23522l;

    public j(k kVar) {
        boolean z5 = n.f23535a;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, kVar);
        if (n.f23535a && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            n.f23538d.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        this.f23521k = newScheduledThreadPool;
    }

    @Override // f4.d
    public final InterfaceC1795b a(f4.c cVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.f23522l) {
            return k4.b.f22097k;
        }
        return c(cVar, null);
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        if (!this.f23522l) {
            this.f23522l = true;
            this.f23521k.shutdownNow();
        }
    }

    public final m c(Runnable runnable, C1794a c1794a) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        m mVar = new m(runnable, c1794a);
        if (c1794a == null || c1794a.a(mVar)) {
            try {
                mVar.a(this.f23521k.submit((Callable) mVar));
                return mVar;
            } catch (RejectedExecutionException e) {
                if (c1794a != null) {
                    c1794a.j(mVar);
                }
                android.support.v4.media.session.i.w(e);
            }
        }
        return mVar;
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        return this.f23522l;
    }
}
