package f4;

import h4.InterfaceC1795b;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class e {
    static {
        Boolean.getBoolean("rx2.scheduler.use-nanotime");
        TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue());
    }

    public abstract d a();

    public InterfaceC1795b b(Runnable runnable) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        return c(runnable);
    }

    public InterfaceC1795b c(Runnable runnable) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        d a6 = a();
        c cVar = new c(runnable, a6);
        a6.a(cVar);
        return cVar;
    }
}
