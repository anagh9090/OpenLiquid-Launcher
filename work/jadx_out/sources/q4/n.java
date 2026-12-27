package q4;

import D3.u;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f23535a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f23536b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference f23537c = new AtomicReference();

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f23538d = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[LOOP:0: B:12:0x0039->B:20:0x006b, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        boolean z5;
        String property;
        int parseInt;
        ScheduledExecutorService newScheduledThreadPool;
        String property2;
        try {
            property2 = System.getProperty("rx2.purge-enabled");
        } catch (Throwable unused) {
        }
        if (property2 != null) {
            z5 = "true".equals(property2);
            f23535a = z5;
            if (z5) {
            }
            parseInt = 1;
            f23536b = parseInt;
            if (!f23535a) {
            }
        } else {
            z5 = true;
            f23535a = z5;
            if (z5) {
                try {
                    property = System.getProperty("rx2.purge-period-seconds");
                } catch (Throwable unused2) {
                }
                if (property != null) {
                    parseInt = Integer.parseInt(property);
                    f23536b = parseInt;
                    if (!f23535a) {
                        return;
                    }
                    while (true) {
                        AtomicReference atomicReference = f23537c;
                        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) atomicReference.get();
                        if (scheduledExecutorService == null) {
                            newScheduledThreadPool = Executors.newScheduledThreadPool(1, new k("RxSchedulerPurge"));
                            while (!atomicReference.compareAndSet(scheduledExecutorService, newScheduledThreadPool)) {
                                if (atomicReference.get() != scheduledExecutorService) {
                                    break;
                                }
                            }
                            u uVar = new u(3);
                            long j6 = f23536b;
                            newScheduledThreadPool.scheduleAtFixedRate(uVar, j6, j6, TimeUnit.SECONDS);
                            return;
                        }
                        return;
                        newScheduledThreadPool.shutdownNow();
                    }
                }
            }
            parseInt = 1;
            f23536b = parseInt;
            if (!f23535a) {
            }
        }
    }
}
