package w3;

import android.util.LongSparseArray;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Q extends LongSparseArray implements Iterable {
    @Override // android.util.LongSparseArray
    public final LongSparseArray clone() {
        return (Q) super.clone();
    }

    public final Q d() {
        return (Q) super.clone();
    }

    public final boolean e(long j6) {
        if (indexOfKey(j6) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new O.V(this, 2);
    }

    @Override // android.util.LongSparseArray
    public final Object clone() {
        return (Q) super.clone();
    }
}
