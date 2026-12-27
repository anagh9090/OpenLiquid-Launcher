package o;

import java.util.Map;

/* renamed from: o.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1976c implements Map.Entry {

    /* renamed from: k, reason: collision with root package name */
    public final Object f23236k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f23237l;

    /* renamed from: m, reason: collision with root package name */
    public C1976c f23238m;

    /* renamed from: n, reason: collision with root package name */
    public C1976c f23239n;

    public C1976c(Object obj, Object obj2) {
        this.f23236k = obj;
        this.f23237l = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1976c)) {
            return false;
        }
        C1976c c1976c = (C1976c) obj;
        if (this.f23236k.equals(c1976c.f23236k) && this.f23237l.equals(c1976c.f23237l)) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f23236k;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f23237l;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f23236k.hashCode() ^ this.f23237l.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f23236k + "=" + this.f23237l;
    }
}
