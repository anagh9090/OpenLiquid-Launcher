package x4;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import w4.AbstractC2208e;

/* loaded from: classes.dex */
public final class g extends AbstractC2208e {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f25072k;

    /* renamed from: l, reason: collision with root package name */
    public final f f25073l;

    public /* synthetic */ g(f fVar, int i6) {
        this.f25072k = i6;
        this.f25073l = fVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f25072k) {
            case 0:
                I4.d.e((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f25072k) {
            case 0:
                I4.d.e(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                I4.d.e(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // w4.AbstractC2208e
    public final int c() {
        switch (this.f25072k) {
            case 0:
                return this.f25073l.f25067s;
            default:
                return this.f25073l.f25067s;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f25072k) {
            case 0:
                this.f25073l.clear();
                return;
            default:
                this.f25073l.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f25072k) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                I4.d.e(entry, "element");
                return this.f25073l.f(entry);
            default:
                return this.f25073l.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f25072k) {
            case 0:
                I4.d.e(collection, "elements");
                return this.f25073l.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f25072k) {
            case 0:
                return this.f25073l.isEmpty();
            default:
                return this.f25073l.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f25072k) {
            case 0:
                f fVar = this.f25073l;
                fVar.getClass();
                return new C2244d(fVar, 0);
            default:
                f fVar2 = this.f25073l;
                fVar2.getClass();
                return new C2244d(fVar2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f25072k) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                I4.d.e(entry, "element");
                f fVar = this.f25073l;
                fVar.getClass();
                fVar.c();
                int h6 = fVar.h(entry.getKey());
                if (h6 < 0) {
                    return false;
                }
                Object[] objArr = fVar.f25060l;
                I4.d.b(objArr);
                if (!I4.d.a(objArr[h6], entry.getValue())) {
                    return false;
                }
                fVar.l(h6);
                return true;
            default:
                f fVar2 = this.f25073l;
                fVar2.c();
                int h7 = fVar2.h(obj);
                if (h7 < 0) {
                    return false;
                }
                fVar2.l(h7);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f25072k) {
            case 0:
                I4.d.e(collection, "elements");
                this.f25073l.c();
                return super.removeAll(collection);
            default:
                I4.d.e(collection, "elements");
                this.f25073l.c();
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f25072k) {
            case 0:
                I4.d.e(collection, "elements");
                this.f25073l.c();
                return super.retainAll(collection);
            default:
                I4.d.e(collection, "elements");
                this.f25073l.c();
                return super.retainAll(collection);
        }
    }
}
