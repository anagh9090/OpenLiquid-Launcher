package E1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f1055k = new AtomicInteger(1);

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f1056l;

    public b(String str) {
        this.f1056l = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "AdWorker(" + this.f1056l + ") #" + this.f1055k.getAndIncrement());
    }
}
