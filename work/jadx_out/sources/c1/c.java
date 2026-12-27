package c1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class c implements ThreadFactory {

    /* renamed from: k, reason: collision with root package name */
    public final b f6708k;

    /* renamed from: l, reason: collision with root package name */
    public final String f6709l;

    /* renamed from: m, reason: collision with root package name */
    public final d f6710m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6711n;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicInteger f6712o;

    public c(b bVar, String str, boolean z5) {
        d dVar = d.f6713a;
        this.f6712o = new AtomicInteger();
        this.f6708k = bVar;
        this.f6709l = str;
        this.f6710m = dVar;
        this.f6711n = z5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        A1.d dVar = new A1.d(this, runnable, 25, false);
        this.f6708k.getClass();
        C0227a c0227a = new C0227a(dVar);
        c0227a.setName("glide-" + this.f6709l + "-thread-" + this.f6712o.getAndIncrement());
        return c0227a;
    }
}
