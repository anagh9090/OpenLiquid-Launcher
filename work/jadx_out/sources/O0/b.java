package O0;

import J0.n;
import Q0.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f2296a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public Object f2297b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.work.impl.constraints.trackers.d f2298c;

    /* renamed from: d, reason: collision with root package name */
    public N0.c f2299d;

    public b(androidx.work.impl.constraints.trackers.d dVar) {
        this.f2298c = dVar;
    }

    public abstract boolean a(i iVar);

    public abstract boolean b(Object obj);

    public final void c(Collection collection) {
        this.f2296a.clear();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            if (a(iVar)) {
                this.f2296a.add(iVar.f2676a);
            }
        }
        if (this.f2296a.isEmpty()) {
            this.f2298c.b(this);
        } else {
            androidx.work.impl.constraints.trackers.d dVar = this.f2298c;
            synchronized (dVar.f6650c) {
                try {
                    if (dVar.f6651d.add(this)) {
                        if (dVar.f6651d.size() == 1) {
                            dVar.e = dVar.a();
                            n c6 = n.c();
                            int i6 = androidx.work.impl.constraints.trackers.d.f6647f;
                            String.format("%s: initial state = %s", dVar.getClass().getSimpleName(), dVar.e);
                            c6.a(new Throwable[0]);
                            dVar.d();
                        }
                        Object obj = dVar.e;
                        this.f2297b = obj;
                        d(this.f2299d, obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d(this.f2299d, this.f2297b);
    }

    public final void d(N0.c cVar, Object obj) {
        if (!this.f2296a.isEmpty() && cVar != null) {
            if (obj != null && !b(obj)) {
                ArrayList arrayList = this.f2296a;
                synchronized (cVar.f2176c) {
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            String str = (String) obj2;
                            if (cVar.a(str)) {
                                n c6 = n.c();
                                int i7 = N0.c.f2173d;
                                c6.a(new Throwable[0]);
                                arrayList2.add(str);
                            }
                        }
                        N0.b bVar = cVar.f2174a;
                        if (bVar != null) {
                            bVar.e(arrayList2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            cVar.b(this.f2296a);
        }
    }
}
