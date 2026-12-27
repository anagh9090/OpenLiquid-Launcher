package N4;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f2189a;

    public a(f fVar) {
        this.f2189a = new AtomicReference(fVar);
    }

    @Override // N4.b
    public final Iterator iterator() {
        b bVar = (b) this.f2189a.getAndSet(null);
        if (bVar != null) {
            return bVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
