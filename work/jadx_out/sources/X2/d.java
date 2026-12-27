package X2;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class d extends e implements Iterable {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f4050k = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof d) || !((d) obj).f4050k.equals(this.f4050k)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int hashCode() {
        return this.f4050k.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f4050k.iterator();
    }
}
