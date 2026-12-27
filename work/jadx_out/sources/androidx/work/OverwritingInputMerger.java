package androidx.work;

import J0.f;
import J0.g;
import J0.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class OverwritingInputMerger extends i {
    @Override // J0.i
    public final g a(ArrayList arrayList) {
        f fVar = new f(0);
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            hashMap.putAll(Collections.unmodifiableMap(((g) obj).f1763a));
        }
        fVar.a(hashMap);
        g gVar = new g(fVar.f1761a);
        g.c(gVar);
        return gVar;
    }
}
