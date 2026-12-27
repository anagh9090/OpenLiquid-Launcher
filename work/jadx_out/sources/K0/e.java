package K0;

import J0.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class e extends e2.e {

    /* renamed from: i, reason: collision with root package name */
    public final m f1823i;

    /* renamed from: j, reason: collision with root package name */
    public final List f1824j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f1825k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f1826l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f1827m;

    static {
        J0.n.e("WorkContinuationImpl");
    }

    public e(m mVar, List list) {
        this.f1823i = mVar;
        this.f1824j = list;
        this.f1825k = new ArrayList(list.size());
        for (int i6 = 0; i6 < list.size(); i6++) {
            String uuid = ((o) list.get(i6)).f1773a.toString();
            this.f1825k.add(uuid);
            this.f1826l.add(uuid);
        }
    }

    public static boolean Q(e eVar, HashSet hashSet) {
        hashSet.addAll(eVar.f1825k);
        HashSet R5 = R(eVar);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (R5.contains((String) it.next())) {
                return true;
            }
        }
        hashSet.removeAll(eVar.f1825k);
        return false;
    }

    public static HashSet R(e eVar) {
        HashSet hashSet = new HashSet();
        eVar.getClass();
        return hashSet;
    }
}
