package q4;

import h4.InterfaceC1795b;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class p extends f4.e {

    /* renamed from: b, reason: collision with root package name */
    public static final k f23542b;

    /* renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService f23543c;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f23544a;

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f23543c = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
        f23542b = new k(Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), "RxSingleScheduler", true);
    }

    public p() {
        AtomicReference atomicReference = new AtomicReference();
        this.f23544a = atomicReference;
        boolean z5 = n.f23535a;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, f23542b);
        if (n.f23535a && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            n.f23538d.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        atomicReference.lazySet(newScheduledThreadPool);
    }

    @Override // f4.e
    public final f4.d a() {
        return new o((ScheduledExecutorService) this.f23544a.get());
    }

    @Override // f4.e
    public final InterfaceC1795b c(Runnable runnable) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        l lVar = new l(runnable);
        try {
            lVar.a(((ScheduledExecutorService) this.f23544a.get()).submit(lVar));
            return lVar;
        } catch (RejectedExecutionException e) {
            android.support.v4.media.session.i.w(e);
            return k4.b.f22097k;
        }
    }
}
