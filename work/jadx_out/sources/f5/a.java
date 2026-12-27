package f5;

import java.util.logging.Level;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final g2.g f21369k = new g2.g(20);

    /* renamed from: l, reason: collision with root package name */
    public final d f21370l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f21371m;

    public a(d dVar) {
        this.f21370l = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                try {
                    i R5 = this.f21369k.R();
                    if (R5 == null) {
                        synchronized (this) {
                            R5 = this.f21369k.Q();
                            if (R5 == null) {
                                this.f21371m = false;
                                this.f21371m = false;
                                return;
                            }
                        }
                    }
                    this.f21370l.c(R5);
                } catch (InterruptedException e) {
                    this.f21370l.f21393p.t(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e);
                    this.f21371m = false;
                    return;
                }
            } catch (Throwable th) {
                this.f21371m = false;
                throw th;
            }
        }
    }
}
