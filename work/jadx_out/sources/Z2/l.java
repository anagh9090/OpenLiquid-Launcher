package Z2;

import java.util.Map;

/* loaded from: classes.dex */
public final class l implements Map.Entry {

    /* renamed from: k, reason: collision with root package name */
    public l f4359k;

    /* renamed from: l, reason: collision with root package name */
    public l f4360l;

    /* renamed from: m, reason: collision with root package name */
    public l f4361m;

    /* renamed from: n, reason: collision with root package name */
    public l f4362n;

    /* renamed from: o, reason: collision with root package name */
    public l f4363o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f4364p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f4365q;

    /* renamed from: r, reason: collision with root package name */
    public Object f4366r;

    /* renamed from: s, reason: collision with root package name */
    public int f4367s;

    public l(boolean z5) {
        this.f4364p = null;
        this.f4365q = z5;
        this.f4363o = this;
        this.f4362n = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f4364p;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f4366r;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4364p;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4366r;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        Object obj = this.f4364p;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        Object obj2 = this.f4366r;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return i6 ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f4365q) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f4366r;
        this.f4366r = obj;
        return obj2;
    }

    public final String toString() {
        return this.f4364p + "=" + this.f4366r;
    }

    public l(boolean z5, l lVar, Object obj, l lVar2, l lVar3) {
        this.f4359k = lVar;
        this.f4364p = obj;
        this.f4365q = z5;
        this.f4367s = 1;
        this.f4362n = lVar2;
        this.f4363o = lVar3;
        lVar3.f4362n = this;
        lVar2.f4363o = this;
    }
}
