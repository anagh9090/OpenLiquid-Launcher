package q4;

import h4.C1794a;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final long f23502k;

    /* renamed from: l, reason: collision with root package name */
    public final ConcurrentLinkedQueue f23503l;

    /* renamed from: m, reason: collision with root package name */
    public final C1794a f23504m;

    /* renamed from: n, reason: collision with root package name */
    public final ScheduledExecutorService f23505n;

    /* renamed from: o, reason: collision with root package name */
    public final ScheduledFuture f23506o;

    /* renamed from: p, reason: collision with root package name */
    public final k f23507p;

    public e(long j6, TimeUnit timeUnit, k kVar) {
        long j7;
        e eVar;
        ScheduledExecutorService scheduledExecutorService;
        ScheduledFuture<?> scheduledFuture;
        if (timeUnit != null) {
            j7 = timeUnit.toNanos(j6);
        } else {
            j7 = 0;
        }
        long j8 = j7;
        this.f23502k = j8;
        this.f23503l = new ConcurrentLinkedQueue();
        this.f23504m = new C1794a(0);
        this.f23507p = kVar;
        if (timeUnit != null) {
            scheduledExecutorService = Executors.newScheduledThreadPool(1, h.f23514c);
            eVar = this;
            scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(eVar, j8, j8, TimeUnit.NANOSECONDS);
        } else {
            eVar = this;
            scheduledExecutorService = null;
            scheduledFuture = null;
        }
        eVar.f23505n = scheduledExecutorService;
        eVar.f23506o = scheduledFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f23503l;
        if (!concurrentLinkedQueue.isEmpty()) {
            long nanoTime = System.nanoTime();
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                g gVar = (g) it.next();
                if (gVar.f23512m <= nanoTime) {
                    if (concurrentLinkedQueue.remove(gVar)) {
                        this.f23504m.j(gVar);
                    }
                } else {
                    return;
                }
            }
        }
    }
}
