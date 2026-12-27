package q4;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class h extends f4.e {

    /* renamed from: b, reason: collision with root package name */
    public static final k f23513b;

    /* renamed from: c, reason: collision with root package name */
    public static final k f23514c;

    /* renamed from: f, reason: collision with root package name */
    public static final g f23516f;
    public static final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f23517h;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f23518a;
    public static final TimeUnit e = TimeUnit.SECONDS;

    /* renamed from: d, reason: collision with root package name */
    public static final long f23515d = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    static {
        g gVar = new g(new k("RxCachedThreadSchedulerShutdown"));
        f23516f = gVar;
        gVar.b();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        k kVar = new k(max, "RxCachedThreadScheduler", false);
        f23513b = kVar;
        f23514c = new k(max, "RxCachedWorkerPoolEvictor", false);
        g = Boolean.getBoolean("rx2.io-scheduled-release");
        e eVar = new e(0L, null, kVar);
        f23517h = eVar;
        eVar.f23504m.b();
        ScheduledFuture scheduledFuture = eVar.f23506o;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = eVar.f23505n;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public h() {
        AtomicReference atomicReference;
        k kVar = f23513b;
        e eVar = f23517h;
        this.f23518a = new AtomicReference(eVar);
        e eVar2 = new e(f23515d, e, kVar);
        do {
            atomicReference = this.f23518a;
            if (atomicReference.compareAndSet(eVar, eVar2)) {
                return;
            }
        } while (atomicReference.get() == eVar);
        eVar2.f23504m.b();
        ScheduledFuture scheduledFuture = eVar2.f23506o;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = eVar2.f23505n;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // f4.e
    public final f4.d a() {
        return new f((e) this.f23518a.get());
    }
}
