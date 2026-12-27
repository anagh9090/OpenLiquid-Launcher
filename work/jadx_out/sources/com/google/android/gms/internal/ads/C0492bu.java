package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.bu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0492bu extends AbstractCollection {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11528k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f11529l;

    public /* synthetic */ C0492bu(int i6, Serializable serializable) {
        this.f11528k = i6;
        this.f11529l = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f11528k) {
            case 0:
                ((Eu) this.f11529l).c();
                return;
            case 1:
                ((C0710gu) this.f11529l).clear();
                return;
            default:
                ((Rt) this.f11529l).clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f11528k) {
            case 0:
                Iterator it = ((Rt) ((Eu) this.f11529l).a()).values().iterator();
                while (it.hasNext()) {
                    if (((Collection) it.next()).contains(obj)) {
                        return true;
                    }
                }
                return false;
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((Rt) this.f11529l).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f11528k) {
            case 2:
                return ((Rt) this.f11529l).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f11528k) {
            case 0:
                return new Ot((Eu) this.f11529l);
            case 1:
                C0710gu c0710gu = (C0710gu) this.f11529l;
                Map d6 = c0710gu.d();
                if (d6 != null) {
                    return d6.values().iterator();
                }
                return new C0578du(c0710gu, 2);
            default:
                return new Vu(((Rt) this.f11529l).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f11528k) {
            case 2:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    Rt rt = (Rt) this.f11529l;
                    for (Map.Entry entry : rt.entrySet()) {
                        if (Ct.u(obj, entry.getValue())) {
                            rt.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f11528k) {
            case 2:
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Rt rt = (Rt) this.f11529l;
                    for (Map.Entry entry : rt.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return rt.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f11528k) {
            case 2:
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Rt rt = (Rt) this.f11529l;
                    for (Map.Entry entry : rt.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return rt.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f11528k) {
            case 0:
                return ((Eu) this.f11529l).f7935o;
            case 1:
                return ((C0710gu) this.f11529l).size();
            default:
                return ((Rt) this.f11529l).f10028m.size();
        }
    }

    public C0492bu(Rt rt) {
        this.f11528k = 2;
        this.f11529l = rt;
    }
}
