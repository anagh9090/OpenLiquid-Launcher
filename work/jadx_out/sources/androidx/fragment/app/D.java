package androidx.fragment.app;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class D extends androidx.lifecycle.K {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6042f;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f6040c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f6041d = new HashMap();
    public final HashMap e = new HashMap();
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6043h = false;

    public D(boolean z5) {
        this.f6042f = z5;
    }

    @Override // androidx.lifecycle.K
    public final void a() {
        if (B.A(3)) {
            toString();
        }
        this.g = true;
    }

    public final void b(o oVar) {
        if (this.f6043h) {
            B.A(2);
        } else if (this.f6040c.remove(oVar.f6202p) != null && B.A(2)) {
            oVar.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && D.class == obj.getClass()) {
            D d6 = (D) obj;
            if (this.f6040c.equals(d6.f6040c) && this.f6041d.equals(d6.f6041d) && this.e.equals(d6.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.f6041d.hashCode() + (this.f6040c.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f6040c.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f6041d.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.e.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
