package R0;

import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f2907a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f2908b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f2909c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f2910d;

    static {
        J0.n.e("WorkTimer");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [R0.r, java.lang.Object, java.util.concurrent.ThreadFactory] */
    public u() {
        ?? obj = new Object();
        obj.f2904k = 0;
        this.f2908b = new HashMap();
        this.f2909c = new HashMap();
        this.f2910d = new Object();
        this.f2907a = Executors.newSingleThreadScheduledExecutor(obj);
    }

    public final void a(String str, androidx.work.impl.background.systemalarm.e eVar) {
        synchronized (this.f2910d) {
            J0.n.c().a(new Throwable[0]);
            b(str);
            t tVar = new t(this, str);
            this.f2908b.put(str, tVar);
            this.f2909c.put(str, eVar);
            this.f2907a.schedule(tVar, 600000L, TimeUnit.MILLISECONDS);
        }
    }

    public final void b(String str) {
        synchronized (this.f2910d) {
            try {
                if (((t) this.f2908b.remove(str)) != null) {
                    J0.n.c().a(new Throwable[0]);
                    this.f2909c.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
