package Z2;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import r.C2037c;
import r.C2039e;

/* loaded from: classes.dex */
public final class k extends AbstractSet {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4357k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Map f4358l;

    public /* synthetic */ k(int i6, Map map) {
        this.f4357k = i6;
        this.f4358l = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f4357k) {
            case 0:
                ((m) this.f4358l).clear();
                return;
            case 1:
                ((m) this.f4358l).clear();
                return;
            default:
                super.clear();
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean contains(Object obj) {
        l a6;
        switch (this.f4357k) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                m mVar = (m) this.f4358l;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                l lVar = null;
                if (key != null) {
                    try {
                        a6 = mVar.a(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (a6 != null && Objects.equals(a6.f4366r, entry.getValue())) {
                        lVar = a6;
                    }
                    if (lVar != null) {
                        return false;
                    }
                    return true;
                }
                a6 = null;
                if (a6 != null) {
                    lVar = a6;
                }
                if (lVar != null) {
                }
            case 1:
                return ((m) this.f4358l).containsKey(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f4357k) {
            case 0:
                return new j((m) this.f4358l, 0);
            case 1:
                return new j((m) this.f4358l, 1);
            default:
                return new C2037c((C2039e) this.f4358l);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean remove(Object obj) {
        l a6;
        switch (this.f4357k) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                m mVar = (m) this.f4358l;
                Object key = entry.getKey();
                l lVar = null;
                if (key != null) {
                    try {
                        a6 = mVar.a(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (a6 != null && Objects.equals(a6.f4366r, entry.getValue())) {
                        lVar = a6;
                    }
                    if (lVar != null) {
                        return false;
                    }
                    mVar.c(lVar, true);
                    return true;
                }
                a6 = null;
                if (a6 != null) {
                    lVar = a6;
                }
                if (lVar != null) {
                }
            case 1:
                m mVar2 = (m) this.f4358l;
                l lVar2 = null;
                if (obj != null) {
                    try {
                        lVar2 = mVar2.a(obj, false);
                    } catch (ClassCastException unused2) {
                    }
                }
                if (lVar2 != null) {
                    mVar2.c(lVar2, true);
                }
                if (lVar2 == null) {
                    return false;
                }
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f4357k) {
            case 0:
                return ((m) this.f4358l).f4372n;
            case 1:
                return ((m) this.f4358l).f4372n;
            default:
                return ((C2039e) this.f4358l).f23575m;
        }
    }
}
