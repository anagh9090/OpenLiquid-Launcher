package I4;

import H4.k;
import H4.l;
import H4.m;
import H4.n;
import H4.o;
import H4.p;
import H4.q;
import H4.r;
import H4.s;
import H4.t;
import H4.u;
import H4.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import w4.AbstractC2213j;
import x0.C2222b;

/* loaded from: classes.dex */
public final class b implements M4.b, a {

    /* renamed from: a, reason: collision with root package name */
    public final Class f1737a;

    static {
        int i6 = 0;
        List asList = Arrays.asList(H4.a.class, l.class, p.class, q.class, C2222b.class, r.class, s.class, t.class, u.class, v.class, H4.b.class, H4.c.class, H4.d.class, H4.e.class, H4.f.class, H4.g.class, H4.h.class, H4.i.class, H4.j.class, k.class, m.class, n.class, o.class);
        d.d(asList, "asList(...)");
        List list = asList;
        ArrayList arrayList = new ArrayList(AbstractC2213j.q0(list));
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 >= 0) {
                arrayList.add(new v4.b((Class) obj, Integer.valueOf(i6)));
                i6 = i7;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        w4.s.p0(arrayList);
    }

    public b(Class cls) {
        this.f1737a = cls;
    }

    @Override // I4.a
    public final Class a() {
        return this.f1737a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof b) && c2.a.r(this).equals(c2.a.r((M4.b) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return c2.a.r(this).hashCode();
    }

    public final String toString() {
        return this.f1737a.toString() + " (Kotlin reflection is not available)";
    }
}
