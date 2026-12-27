package Z0;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final o1.f f4274a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f4275b;

    public o(o1.f fVar, Executor executor) {
        this.f4274a = fVar;
        this.f4275b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f4274a.equals(((o) obj).f4274a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4274a.hashCode();
    }
}
