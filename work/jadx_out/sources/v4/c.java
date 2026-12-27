package v4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class c implements Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final Throwable f24394k;

    public c(Throwable th) {
        I4.d.e(th, "exception");
        this.f24394k = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (I4.d.a(this.f24394k, ((c) obj).f24394k)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f24394k.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f24394k + ')';
    }
}
