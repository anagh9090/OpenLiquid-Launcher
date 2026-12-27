package P4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: P4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0102j {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2636b = AtomicIntegerFieldUpdater.newUpdater(C0102j.class, "_handled");
    private volatile int _handled;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f2637a;

    public C0102j(Throwable th, boolean z5) {
        this.f2637a = th;
        this._handled = z5 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f2637a + ']';
    }
}
