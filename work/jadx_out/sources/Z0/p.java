package Z0;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class p implements Iterable {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f4276k;

    public p(ArrayList arrayList) {
        this.f4276k = arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f4276k.iterator();
    }
}
