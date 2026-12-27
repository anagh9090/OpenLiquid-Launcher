package S4;

import P4.AbstractC0108p;
import P4.F;
import R4.r;
import com.google.android.gms.internal.ads.Up;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class c extends F implements Executor {

    /* renamed from: m, reason: collision with root package name */
    public static final c f3151m = new AbstractC0108p();

    /* renamed from: n, reason: collision with root package name */
    public static final AbstractC0108p f3152n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [S4.c, P4.p] */
    /* JADX WARN: Type inference failed for: r2v3, types: [R4.g] */
    static {
        k kVar = k.f3165m;
        int i6 = r.f3002a;
        if (64 >= i6) {
            i6 = 64;
        }
        int e = R4.a.e("kotlinx.coroutines.io.parallelism", i6, 12);
        kVar.getClass();
        if (e >= 1) {
            if (e < j.f3162d) {
                if (e >= 1) {
                    kVar = new R4.g(kVar, e);
                } else {
                    throw new IllegalArgumentException(Up.j(e, "Expected positive parallelism level, but got ").toString());
                }
            }
            f3152n = kVar;
            return;
        }
        throw new IllegalArgumentException(Up.j(e, "Expected positive parallelism level, but got ").toString());
    }

    @Override // P4.AbstractC0108p
    public final void c(y4.h hVar, Runnable runnable) {
        f3152n.c(hVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(y4.i.f25139k, runnable);
    }

    @Override // P4.AbstractC0108p
    public final String toString() {
        return "Dispatchers.IO";
    }
}
