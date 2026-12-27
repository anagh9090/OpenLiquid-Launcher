package L4;

/* loaded from: classes.dex */
public final class c extends a {
    static {
        new a(1, 0, 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f2068k == cVar.f2068k) {
                    if (this.f2069l == cVar.f2069l) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f2068k * 31) + this.f2069l;
    }

    public final boolean isEmpty() {
        if (this.f2068k > this.f2069l) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.f2068k + ".." + this.f2069l;
    }
}
