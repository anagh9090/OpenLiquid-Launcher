package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.eu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0622eu extends AbstractSet {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12065k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0710gu f12066l;

    public /* synthetic */ C0622eu(C0710gu c0710gu, int i6) {
        this.f12065k = i6;
        this.f12066l = c0710gu;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f12065k) {
            case 0:
                this.f12066l.clear();
                return;
            default:
                this.f12066l.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f12065k) {
            case 0:
                C0710gu c0710gu = this.f12066l;
                Map d6 = c0710gu.d();
                if (d6 != null) {
                    return d6.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int h6 = c0710gu.h(entry.getKey());
                    if (h6 != -1 && Ct.u(c0710gu.c()[h6], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f12066l.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f12065k) {
            case 0:
                C0710gu c0710gu = this.f12066l;
                Map d6 = c0710gu.d();
                if (d6 != null) {
                    return d6.entrySet().iterator();
                }
                return new C0578du(c0710gu, 1);
            default:
                C0710gu c0710gu2 = this.f12066l;
                Map d7 = c0710gu2.d();
                if (d7 != null) {
                    return d7.keySet().iterator();
                }
                return new C0578du(c0710gu2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f12065k) {
            case 0:
                C0710gu c0710gu = this.f12066l;
                Map d6 = c0710gu.d();
                if (d6 != null) {
                    return d6.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c0710gu.f()) {
                        int g = c0710gu.g();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c0710gu.f12301k;
                        Objects.requireNonNull(obj2);
                        int s4 = At.s(key, value, g, obj2, c0710gu.a(), c0710gu.b(), c0710gu.c());
                        if (s4 != -1) {
                            c0710gu.e(s4, g);
                            c0710gu.f12306p--;
                            c0710gu.f12305o += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C0710gu c0710gu2 = this.f12066l;
                Map d7 = c0710gu2.d();
                if (d7 != null) {
                    return d7.keySet().remove(obj);
                }
                if (c0710gu2.j(obj) == C0710gu.f12300t) {
                    return false;
                }
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f12065k) {
            case 0:
                return this.f12066l.size();
            default:
                return this.f12066l.size();
        }
    }
}
