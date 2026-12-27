package R0;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class j implements Executor {

    /* renamed from: l, reason: collision with root package name */
    public final ExecutorService f2875l;

    /* renamed from: n, reason: collision with root package name */
    public volatile Runnable f2877n;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayDeque f2874k = new ArrayDeque();

    /* renamed from: m, reason: collision with root package name */
    public final Object f2876m = new Object();

    public j(ExecutorService executorService) {
        this.f2875l = executorService;
    }

    public final boolean a() {
        boolean z5;
        synchronized (this.f2876m) {
            z5 = !this.f2874k.isEmpty();
        }
        return z5;
    }

    public final void b() {
        synchronized (this.f2876m) {
            try {
                Runnable runnable = (Runnable) this.f2874k.poll();
                this.f2877n = runnable;
                if (runnable != null) {
                    this.f2875l.execute(this.f2877n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f2876m) {
            try {
                this.f2874k.add(new A1.d(13, this, runnable));
                if (this.f2877n == null) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
