package w4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: w4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2211h extends n {
    public static List r0(Iterable iterable) {
        ArrayList arrayList;
        Object next;
        I4.d.e(iterable, "<this>");
        boolean z5 = iterable instanceof Collection;
        p pVar = p.f24945k;
        if (z5) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return new ArrayList(collection);
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                List singletonList = Collections.singletonList(next);
                I4.d.d(singletonList, "singletonList(...)");
                return singletonList;
            }
        } else {
            if (z5) {
                arrayList = new ArrayList((Collection) iterable);
            } else {
                arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            int size2 = arrayList.size();
            if (size2 != 0) {
                if (size2 != 1) {
                    return arrayList;
                }
                List singletonList2 = Collections.singletonList(arrayList.get(0));
                I4.d.d(singletonList2, "singletonList(...)");
                return singletonList2;
            }
        }
        return pVar;
    }
}
