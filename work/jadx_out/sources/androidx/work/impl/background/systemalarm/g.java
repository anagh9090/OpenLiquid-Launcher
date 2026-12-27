package androidx.work.impl.background.systemalarm;

import J0.n;
import K0.m;
import R0.l;
import R0.u;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class g implements K0.a {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f6631u = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Context f6632k;

    /* renamed from: l, reason: collision with root package name */
    public final g2.e f6633l;

    /* renamed from: m, reason: collision with root package name */
    public final u f6634m;

    /* renamed from: n, reason: collision with root package name */
    public final K0.b f6635n;

    /* renamed from: o, reason: collision with root package name */
    public final m f6636o;

    /* renamed from: p, reason: collision with root package name */
    public final b f6637p;

    /* renamed from: q, reason: collision with root package name */
    public final Handler f6638q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f6639r;

    /* renamed from: s, reason: collision with root package name */
    public Intent f6640s;

    /* renamed from: t, reason: collision with root package name */
    public SystemAlarmService f6641t;

    static {
        n.e("SystemAlarmDispatcher");
    }

    public g(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.f6632k = applicationContext;
        this.f6637p = new b(applicationContext);
        this.f6634m = new u();
        m Z5 = m.Z(systemAlarmService);
        this.f6636o = Z5;
        K0.b bVar = Z5.f1849p;
        this.f6635n = bVar;
        this.f6633l = Z5.f1847n;
        bVar.b(this);
        this.f6639r = new ArrayList();
        this.f6640s = null;
        this.f6638q = new Handler(Looper.getMainLooper());
    }

    @Override // K0.a
    public final void a(String str, boolean z5) {
        int i6 = b.f6608n;
        Intent intent = new Intent(this.f6632k, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z5);
        f(new D.b(this, intent, 0, 4));
    }

    public final void b(int i6, Intent intent) {
        n c6 = n.c();
        String.format("Adding command %s (%s)", intent, Integer.valueOf(i6));
        c6.a(new Throwable[0]);
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            n.c().f(new Throwable[0]);
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && d()) {
            return;
        }
        intent.putExtra("KEY_START_ID", i6);
        synchronized (this.f6639r) {
            try {
                boolean isEmpty = this.f6639r.isEmpty();
                this.f6639r.add(intent);
                if (isEmpty) {
                    g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        if (this.f6638q.getLooper().getThread() == Thread.currentThread()) {
        } else {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final boolean d() {
        c();
        synchronized (this.f6639r) {
            try {
                ArrayList arrayList = this.f6639r;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        n.c().a(new Throwable[0]);
        this.f6635n.f(this);
        ScheduledExecutorService scheduledExecutorService = this.f6634m.f2907a;
        if (!scheduledExecutorService.isShutdown()) {
            scheduledExecutorService.shutdownNow();
        }
        this.f6641t = null;
    }

    public final void f(Runnable runnable) {
        this.f6638q.post(runnable);
    }

    public final void g() {
        c();
        PowerManager.WakeLock a6 = l.a(this.f6632k, "ProcessCommand");
        try {
            a6.acquire();
            this.f6636o.f1847n.o(new f(this, 0));
        } finally {
            a6.release();
        }
    }
}
