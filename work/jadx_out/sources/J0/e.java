package J0;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f1760a = new HashSet();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            return this.f1760a.equals(((e) obj).f1760a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1760a.hashCode();
    }
}
