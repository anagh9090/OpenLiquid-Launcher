package androidx.databinding;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class MergedDataBinderMapper extends a {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f5934a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f5935b = new CopyOnWriteArrayList();

    public MergedDataBinderMapper() {
        new CopyOnWriteArrayList();
    }

    public final void b(a aVar) {
        if (this.f5934a.add(aVar.getClass())) {
            this.f5935b.add(aVar);
            Iterator it = aVar.a().iterator();
            while (it.hasNext()) {
                b((a) it.next());
            }
        }
    }
}
