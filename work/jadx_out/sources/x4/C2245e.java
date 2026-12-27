package x4;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: x4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2245e implements Map.Entry {

    /* renamed from: k, reason: collision with root package name */
    public final f f25055k;

    /* renamed from: l, reason: collision with root package name */
    public final int f25056l;

    /* renamed from: m, reason: collision with root package name */
    public final int f25057m;

    public C2245e(f fVar, int i6) {
        I4.d.e(fVar, "map");
        this.f25055k = fVar;
        this.f25056l = i6;
        this.f25057m = fVar.f25066r;
    }

    public final void a() {
        if (this.f25055k.f25066r == this.f25057m) {
        } else {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (I4.d.a(entry.getKey(), getKey()) && I4.d.a(entry.getValue(), getValue())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.f25055k.f25059k[this.f25056l];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.f25055k.f25060l;
        I4.d.b(objArr);
        return objArr[this.f25056l];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int i6;
        Object key = getKey();
        int i7 = 0;
        if (key != null) {
            i6 = key.hashCode();
        } else {
            i6 = 0;
        }
        Object value = getValue();
        if (value != null) {
            i7 = value.hashCode();
        }
        return i6 ^ i7;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        f fVar = this.f25055k;
        fVar.c();
        Object[] objArr = fVar.f25060l;
        if (objArr == null) {
            int length = fVar.f25059k.length;
            if (length >= 0) {
                objArr = new Object[length];
                fVar.f25060l = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        int i6 = this.f25056l;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
