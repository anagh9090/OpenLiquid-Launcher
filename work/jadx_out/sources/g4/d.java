package g4;

import android.os.Handler;
import android.support.v4.media.session.i;
import h4.InterfaceC1795b;

/* loaded from: classes.dex */
public final class d implements Runnable, InterfaceC1795b {

    /* renamed from: k, reason: collision with root package name */
    public final Handler f21523k;

    /* renamed from: l, reason: collision with root package name */
    public final Runnable f21524l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f21525m;

    public d(Handler handler, Runnable runnable) {
        this.f21523k = handler;
        this.f21524l = runnable;
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        this.f21523k.removeCallbacks(this);
        this.f21525m = true;
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        return this.f21525m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f21524l.run();
        } catch (Throwable th) {
            i.w(th);
        }
    }
}
