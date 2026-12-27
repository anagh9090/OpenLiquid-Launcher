package f5;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Object f21416a;

    /* renamed from: b, reason: collision with root package name */
    public final l f21417b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f21418c = true;

    public n(Object obj, l lVar) {
        this.f21416a = obj;
        this.f21417b = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f21416a == nVar.f21416a && this.f21417b.equals(nVar.f21417b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f21417b.f21413f.hashCode() + this.f21416a.hashCode();
    }
}
