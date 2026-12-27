package L;

import android.os.Process;

/* loaded from: classes.dex */
public final class j extends Thread {

    /* renamed from: k, reason: collision with root package name */
    public final int f2039k;

    public j(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f2039k = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f2039k);
        super.run();
    }
}
