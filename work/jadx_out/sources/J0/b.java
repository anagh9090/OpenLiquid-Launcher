package J0;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f1745a = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new a(false));

    /* renamed from: b, reason: collision with root package name */
    public final ExecutorService f1746b = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new a(true));

    /* renamed from: c, reason: collision with root package name */
    public final t f1747c;

    /* renamed from: d, reason: collision with root package name */
    public final P2.e f1748d;
    public final f5.h e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1749f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1750h;

    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object, J0.t] */
    public b(T1.j jVar) {
        int i6 = u.f1778a;
        this.f1747c = new Object();
        this.f1748d = new P2.e(9);
        this.e = new f5.h(7);
        this.f1749f = 4;
        this.g = Integer.MAX_VALUE;
        this.f1750h = 20;
    }
}
