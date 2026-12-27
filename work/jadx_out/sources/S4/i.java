package S4;

import J0.n;
import P4.AbstractC0111t;

/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f3158m;

    public i(Runnable runnable, long j6, n nVar) {
        super(j6, nVar);
        this.f3158m = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f3158m.run();
        } finally {
            this.f3157l.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f3158m;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0111t.c(runnable));
        sb.append(", ");
        sb.append(this.f3156k);
        sb.append(", ");
        sb.append(this.f3157l);
        sb.append(']');
        return sb.toString();
    }
}
