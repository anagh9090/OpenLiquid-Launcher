package q4;

import h4.C1794a;
import h4.InterfaceC1795b;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class o extends f4.d {

    /* renamed from: k, reason: collision with root package name */
    public final ScheduledExecutorService f23539k;

    /* renamed from: l, reason: collision with root package name */
    public final C1794a f23540l = new C1794a(0);

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f23541m;

    public o(ScheduledExecutorService scheduledExecutorService) {
        this.f23539k = scheduledExecutorService;
    }

    @Override // f4.d
    public final InterfaceC1795b a(f4.c cVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        boolean z5 = this.f23541m;
        k4.b bVar = k4.b.f22097k;
        if (z5) {
            return bVar;
        }
        m mVar = new m(cVar, this.f23540l);
        this.f23540l.a(mVar);
        try {
            mVar.a(this.f23539k.submit((Callable) mVar));
            return mVar;
        } catch (RejectedExecutionException e) {
            b();
            android.support.v4.media.session.i.w(e);
            return bVar;
        }
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        if (!this.f23541m) {
            this.f23541m = true;
            this.f23540l.b();
        }
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        return this.f23541m;
    }
}
