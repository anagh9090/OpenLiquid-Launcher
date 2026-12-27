package r;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: r.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2039e extends C2044j implements Map {

    /* renamed from: n, reason: collision with root package name */
    public Z2.k f23557n;

    /* renamed from: o, reason: collision with root package name */
    public C2036b f23558o;

    /* renamed from: p, reason: collision with root package name */
    public C2038d f23559p;

    @Override // java.util.Map
    public final Set entrySet() {
        Z2.k kVar = this.f23557n;
        if (kVar == null) {
            Z2.k kVar2 = new Z2.k(2, this);
            this.f23557n = kVar2;
            return kVar2;
        }
        return kVar;
    }

    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C2036b c2036b = this.f23558o;
        if (c2036b == null) {
            C2036b c2036b2 = new C2036b(this);
            this.f23558o = c2036b2;
            return c2036b2;
        }
        return c2036b;
    }

    public final boolean l(Collection collection) {
        int i6 = this.f23575m;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        if (i6 != this.f23575m) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f23575m);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C2038d c2038d = this.f23559p;
        if (c2038d == null) {
            C2038d c2038d2 = new C2038d(this);
            this.f23559p = c2038d2;
            return c2038d2;
        }
        return c2038d;
    }
}
