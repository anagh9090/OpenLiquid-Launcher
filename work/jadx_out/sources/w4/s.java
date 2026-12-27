package w4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class s extends c2.a {
    public static int o0(int i6) {
        if (i6 < 0) {
            return i6;
        }
        if (i6 < 3) {
            return i6 + 1;
        }
        if (i6 < 1073741824) {
            return (int) ((i6 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map p0(ArrayList arrayList) {
        q qVar = q.f24946k;
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(o0(arrayList.size()));
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    v4.b bVar = (v4.b) obj;
                    linkedHashMap.put(bVar.f24392k, bVar.f24393l);
                }
                return linkedHashMap;
            }
            v4.b bVar2 = (v4.b) arrayList.get(0);
            I4.d.e(bVar2, "pair");
            Map singletonMap = Collections.singletonMap(bVar2.f24392k, bVar2.f24393l);
            I4.d.d(singletonMap, "singletonMap(...)");
            return singletonMap;
        }
        return qVar;
    }
}
