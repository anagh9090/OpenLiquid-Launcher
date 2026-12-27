package k2;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class n implements ThreadFactory {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22037k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f22038l;

    public n(int i6) {
        this.f22037k = i6;
        switch (i6) {
            case 1:
                this.f22038l = new AtomicInteger(0);
                return;
            default:
                this.f22038l = Executors.defaultThreadFactory();
                return;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f22037k) {
            case 0:
                Thread newThread = ((ThreadFactory) this.f22038l).newThread(runnable);
                newThread.setName("ScionFrontendApi");
                return newThread;
            default:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) this.f22038l).getAndIncrement());
                return thread;
        }
    }
}
