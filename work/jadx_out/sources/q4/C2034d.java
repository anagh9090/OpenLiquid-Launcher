package q4;

import h4.InterfaceC1795b;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: q4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2034d extends f4.e {

    /* renamed from: b, reason: collision with root package name */
    public static final C2032b f23498b;

    /* renamed from: c, reason: collision with root package name */
    public static final k f23499c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f23500d;
    public static final C2033c e;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f23501a;

    /* JADX WARN: Type inference failed for: r0v3, types: [q4.j, q4.c] */
    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int intValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (intValue > 0 && intValue <= availableProcessors) {
            availableProcessors = intValue;
        }
        f23500d = availableProcessors;
        ?? jVar = new j(new k("RxComputationShutdown"));
        e = jVar;
        jVar.b();
        k kVar = new k(Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), "RxComputationThreadPool", true);
        f23499c = kVar;
        C2032b c2032b = new C2032b(0, kVar);
        f23498b = c2032b;
        for (C2033c c2033c : c2032b.f23496b) {
            c2033c.b();
        }
    }

    public C2034d() {
        AtomicReference atomicReference;
        k kVar = f23499c;
        C2032b c2032b = f23498b;
        this.f23501a = new AtomicReference(c2032b);
        C2032b c2032b2 = new C2032b(f23500d, kVar);
        do {
            atomicReference = this.f23501a;
            if (atomicReference.compareAndSet(c2032b, c2032b2)) {
                return;
            }
        } while (atomicReference.get() == c2032b);
        for (C2033c c2033c : c2032b2.f23496b) {
            c2033c.b();
        }
    }

    @Override // f4.e
    public final f4.d a() {
        C2033c c2033c;
        C2032b c2032b = (C2032b) this.f23501a.get();
        int i6 = c2032b.f23495a;
        if (i6 == 0) {
            c2033c = e;
        } else {
            long j6 = c2032b.f23497c;
            c2032b.f23497c = 1 + j6;
            c2033c = c2032b.f23496b[(int) (j6 % i6)];
        }
        return new C2031a(c2033c);
    }

    @Override // f4.e
    public final InterfaceC1795b c(Runnable runnable) {
        C2033c c2033c;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        C2032b c2032b = (C2032b) this.f23501a.get();
        int i6 = c2032b.f23495a;
        if (i6 == 0) {
            c2033c = e;
        } else {
            long j6 = c2032b.f23497c;
            c2032b.f23497c = 1 + j6;
            c2033c = c2032b.f23496b[(int) (j6 % i6)];
        }
        c2033c.getClass();
        l lVar = new l(runnable);
        try {
            lVar.a(c2033c.f23521k.submit(lVar));
            return lVar;
        } catch (RejectedExecutionException e4) {
            android.support.v4.media.session.i.w(e4);
            return k4.b.f22097k;
        }
    }
}
