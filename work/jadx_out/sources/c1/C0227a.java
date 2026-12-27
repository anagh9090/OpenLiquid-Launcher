package c1;

import android.os.Process;

/* renamed from: c1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0227a extends Thread {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6707k = 0;

    public /* synthetic */ C0227a(Runnable runnable) {
        super(runnable);
    }

    private final void a() {
        Process.setThreadPriority(19);
        synchronized (this) {
            while (true) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0024, code lost:
    
        r1.m();
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        switch (this.f6707k) {
            case 0:
                Process.setThreadPriority(9);
                super.run();
                return;
            case 1:
                break;
            case 2:
                a();
                return;
            default:
                super.run();
                return;
        }
        while (true) {
            try {
            } catch (InterruptedException unused) {
                continue;
            }
            synchronized (d5.c.class) {
                try {
                    d5.c h6 = d5.c.h();
                    if (h6 != null) {
                        if (h6 == d5.c.f21213j) {
                            d5.c.f21213j = null;
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public /* synthetic */ C0227a(Runnable runnable, String str) {
        super(runnable, str);
    }

    public /* synthetic */ C0227a(String str) {
        super(str);
    }

    public /* synthetic */ C0227a(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
