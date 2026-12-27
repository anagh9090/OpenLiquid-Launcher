package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes.dex */
public class Qt implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9911k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final Iterator f9912l;

    /* renamed from: m, reason: collision with root package name */
    public Object f9913m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f9914n;

    public Qt(St st, Iterator it) {
        this.f9912l = it;
        this.f9914n = st;
    }

    public void a() {
        Zt zt = (Zt) this.f9914n;
        zt.d();
        if (zt.f11265l == ((Collection) this.f9913m)) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f9911k) {
            case 0:
                return this.f9912l.hasNext();
            case 1:
                return this.f9912l.hasNext();
            default:
                a();
                return this.f9912l.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f9911k) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f9912l.next();
                this.f9913m = (Collection) entry.getValue();
                return ((Rt) this.f9914n).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f9912l.next();
                this.f9913m = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f9912l.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z5;
        boolean z6;
        switch (this.f9911k) {
            case 0:
                if (((Collection) this.f9913m) != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Ct.W("no calls to next() since the last call to remove()", z5);
                this.f9912l.remove();
                ((Rt) this.f9914n).f10029n.f7935o -= ((Collection) this.f9913m).size();
                ((Collection) this.f9913m).clear();
                this.f9913m = null;
                return;
            case 1:
                if (((Map.Entry) this.f9913m) != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Ct.W("no calls to next() since the last call to remove()", z6);
                Collection collection = (Collection) ((Map.Entry) this.f9913m).getValue();
                this.f9912l.remove();
                ((St) this.f9914n).f10253l.f7935o -= collection.size();
                collection.clear();
                this.f9913m = null;
                return;
            default:
                this.f9912l.remove();
                Zt zt = (Zt) this.f9914n;
                Eu eu = zt.f11268o;
                eu.f7935o--;
                zt.e();
                return;
        }
    }

    public Qt(Zt zt, ListIterator listIterator) {
        this.f9914n = zt;
        this.f9913m = zt.f11265l;
        this.f9912l = listIterator;
    }

    public Qt(Rt rt) {
        this.f9914n = rt;
        this.f9912l = rt.f10028m.entrySet().iterator();
    }

    public Qt(Zt zt) {
        Iterator it;
        this.f9914n = zt;
        Collection collection = zt.f11265l;
        this.f9913m = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.f9912l = it;
    }
}
