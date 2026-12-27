package J0;

/* loaded from: classes.dex */
public final class j extends m {

    /* renamed from: a, reason: collision with root package name */
    public final g f1768a = g.f1762b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            return this.f1768a.equals(((j) obj).f1768a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1768a.hashCode() + (j.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f1768a + '}';
    }
}
