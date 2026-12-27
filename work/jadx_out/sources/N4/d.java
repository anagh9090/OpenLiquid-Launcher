package N4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import w4.p;

/* loaded from: classes.dex */
public abstract class d extends e {
    public static List a0(b bVar) {
        Iterator it = bVar.iterator();
        if (!it.hasNext()) {
            return p.f24945k;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            List singletonList = Collections.singletonList(next);
            I4.d.d(singletonList, "singletonList(...)");
            return singletonList;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
