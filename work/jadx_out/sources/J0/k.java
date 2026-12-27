package J0;

/* loaded from: classes.dex */
public final class k extends m {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return k.class.getName().hashCode();
    }

    public final String toString() {
        return "Retry";
    }
}
