package n;

import android.os.Looper;

/* renamed from: n.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1966b extends c2.a {

    /* renamed from: p, reason: collision with root package name */
    public static volatile C1966b f23109p;

    /* renamed from: q, reason: collision with root package name */
    public static final ExecutorC1965a f23110q = new ExecutorC1965a(0);

    /* renamed from: o, reason: collision with root package name */
    public final C1967c f23111o = new C1967c();

    public static C1966b o0() {
        if (f23109p != null) {
            return f23109p;
        }
        synchronized (C1966b.class) {
            try {
                if (f23109p == null) {
                    f23109p = new C1966b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f23109p;
    }

    public final void p0(Runnable runnable) {
        C1967c c1967c = this.f23111o;
        if (c1967c.f23114q == null) {
            synchronized (c1967c.f23112o) {
                try {
                    if (c1967c.f23114q == null) {
                        c1967c.f23114q = C1967c.o0(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        c1967c.f23114q.post(runnable);
    }
}
