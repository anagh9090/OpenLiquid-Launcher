package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* loaded from: classes.dex */
public class Rt extends AbstractMap {

    /* renamed from: k, reason: collision with root package name */
    public transient Pt f10026k;

    /* renamed from: l, reason: collision with root package name */
    public transient C0492bu f10027l;

    /* renamed from: m, reason: collision with root package name */
    public final transient Map f10028m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Eu f10029n;

    public Rt(Eu eu, Map map) {
        this.f10029n = eu;
        this.f10028m = map;
    }

    public final C1016nu a(Map.Entry entry) {
        Zt zt;
        Object key = entry.getKey();
        Collection collection = (Collection) entry.getValue();
        Eu eu = this.f10029n;
        List list = (List) collection;
        if (list instanceof RandomAccess) {
            zt = new Zt(eu, key, list, null);
        } else {
            zt = new Zt(eu, key, list, null);
        }
        return new C1016nu(key, zt);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Eu eu = this.f10029n;
        if (this.f10028m == eu.f7934n) {
            eu.c();
            return;
        }
        Qt qt = new Qt(this);
        while (qt.hasNext()) {
            qt.next();
            qt.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f10028m;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Pt pt = this.f10026k;
        if (pt == null) {
            Pt pt2 = new Pt(this);
            this.f10026k = pt2;
            return pt2;
        }
        return pt;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this != obj && !this.f10028m.equals(obj)) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f10028m;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        Eu eu = this.f10029n;
        List list = (List) collection;
        if (list instanceof RandomAccess) {
            return new Zt(eu, obj, list, null);
        }
        return new Zt(eu, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f10028m.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        St st;
        Eu eu = this.f10029n;
        St st2 = eu.f11669k;
        if (st2 == null) {
            Map map = eu.f7934n;
            if (map instanceof NavigableMap) {
                st = new Ut(eu, (NavigableMap) map);
            } else if (map instanceof SortedMap) {
                st = new Xt(eu, (SortedMap) map);
            } else {
                st = new St(eu, map);
            }
            eu.f11669k = st;
            return st;
        }
        return st2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f10028m.remove(obj);
        if (collection == null) {
            return null;
        }
        Eu eu = this.f10029n;
        Collection b2 = eu.b();
        ((ArrayList) b2).addAll(collection);
        eu.f7935o -= collection.size();
        collection.clear();
        return b2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f10028m.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f10028m.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0492bu c0492bu = this.f10027l;
        if (c0492bu == null) {
            C0492bu c0492bu2 = new C0492bu(this);
            this.f10027l = c0492bu2;
            return c0492bu2;
        }
        return c0492bu;
    }
}
