package P4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class K extends O {

    /* renamed from: p, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2598p = AtomicIntegerFieldUpdater.newUpdater(K.class, "_invoked");
    private volatile int _invoked;

    /* renamed from: o, reason: collision with root package name */
    public final H4.l f2599o;

    public K(H4.l lVar) {
        this.f2599o = lVar;
    }

    @Override // H4.l
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        l((Throwable) obj);
        return v4.f.f24398b;
    }

    @Override // P4.Q
    public final void l(Throwable th) {
        if (f2598p.compareAndSet(this, 0, 1)) {
            this.f2599o.c(th);
        }
    }
}
