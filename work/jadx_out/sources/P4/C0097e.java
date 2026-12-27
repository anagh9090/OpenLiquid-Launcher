package P4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: P4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0097e extends C0102j {

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2629c = AtomicIntegerFieldUpdater.newUpdater(C0097e.class, "_resumed");
    private volatile int _resumed;

    public C0097e(C0096d c0096d, Throwable th, boolean z5) {
        super(th, z5);
        this._resumed = 0;
    }
}
