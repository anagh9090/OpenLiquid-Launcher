package J0;

/* loaded from: classes.dex */
public final class l extends m {

    /* renamed from: a, reason: collision with root package name */
    public final g f1769a;

    public l(g gVar) {
        this.f1769a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            return this.f1769a.equals(((l) obj).f1769a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1769a.hashCode() + (l.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.f1769a + '}';
    }
}
