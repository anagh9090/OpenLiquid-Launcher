package o;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: o.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1979f implements Iterable {

    /* renamed from: k, reason: collision with root package name */
    public C1976c f23243k;

    /* renamed from: l, reason: collision with root package name */
    public C1976c f23244l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakHashMap f23245m = new WeakHashMap();

    /* renamed from: n, reason: collision with root package name */
    public int f23246n = 0;

    public C1976c c(Object obj) {
        C1976c c1976c = this.f23243k;
        while (c1976c != null && !c1976c.f23236k.equals(obj)) {
            c1976c = c1976c.f23238m;
        }
        return c1976c;
    }

    public Object d(Object obj) {
        C1976c c6 = c(obj);
        if (c6 == null) {
            return null;
        }
        this.f23246n--;
        WeakHashMap weakHashMap = this.f23245m;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC1978e) it.next()).a(c6);
            }
        }
        C1976c c1976c = c6.f23239n;
        if (c1976c != null) {
            c1976c.f23238m = c6.f23238m;
        } else {
            this.f23243k = c6.f23238m;
        }
        C1976c c1976c2 = c6.f23238m;
        if (c1976c2 != null) {
            c1976c2.f23239n = c1976c;
        } else {
            this.f23244l = c1976c;
        }
        c6.f23238m = null;
        c6.f23239n = null;
        return c6.f23237l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((o.C1975b) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1979f)) {
            return false;
        }
        C1979f c1979f = (C1979f) obj;
        if (this.f23246n != c1979f.f23246n) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c1979f.iterator();
        while (true) {
            C1975b c1975b = (C1975b) it;
            if (!c1975b.hasNext()) {
                break;
            }
            C1975b c1975b2 = (C1975b) it2;
            if (!c1975b2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c1975b.next();
            Object next = c1975b2.next();
            if ((entry != null || next == null) && (entry == null || entry.equals(next))) {
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i6 = 0;
        while (true) {
            C1975b c1975b = (C1975b) it;
            if (c1975b.hasNext()) {
                i6 += ((Map.Entry) c1975b.next()).hashCode();
            } else {
                return i6;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C1975b c1975b = new C1975b(this.f23243k, this.f23244l, 0);
        this.f23245m.put(c1975b, Boolean.FALSE);
        return c1975b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C1975b c1975b = (C1975b) it;
            if (c1975b.hasNext()) {
                sb.append(((Map.Entry) c1975b.next()).toString());
                if (c1975b.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
