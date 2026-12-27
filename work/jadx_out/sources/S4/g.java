package S4;

import P4.F;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* loaded from: classes.dex */
public abstract class g extends F {

    /* renamed from: m, reason: collision with root package name */
    public b f3155m;

    @Override // P4.AbstractC0108p
    public final void c(y4.h hVar, Runnable runnable) {
        b bVar = this.f3155m;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f3140r;
        bVar.c(runnable, j.g);
    }
}
