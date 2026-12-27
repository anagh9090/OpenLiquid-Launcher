package t;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class j implements W2.a {

    /* renamed from: k, reason: collision with root package name */
    public final WeakReference f24098k;

    /* renamed from: l, reason: collision with root package name */
    public final i f24099l = new i(this);

    public j(h hVar) {
        this.f24098k = new WeakReference(hVar);
    }

    @Override // W2.a
    public final void a(Runnable runnable, Executor executor) {
        this.f24099l.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        h hVar = (h) this.f24098k.get();
        boolean cancel = this.f24099l.cancel(z5);
        if (cancel && hVar != null) {
            hVar.f24093a = null;
            hVar.f24094b = null;
            hVar.f24095c.j(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f24099l.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f24099l.f24090k instanceof C2120a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f24099l.isDone();
    }

    public final String toString() {
        return this.f24099l.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        return this.f24099l.get(j6, timeUnit);
    }
}
