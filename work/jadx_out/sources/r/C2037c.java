package r;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: r.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2037c implements Iterator, Map.Entry {

    /* renamed from: k, reason: collision with root package name */
    public int f23552k;

    /* renamed from: l, reason: collision with root package name */
    public int f23553l = -1;

    /* renamed from: m, reason: collision with root package name */
    public boolean f23554m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C2039e f23555n;

    public C2037c(C2039e c2039e) {
        this.f23555n = c2039e;
        this.f23552k = c2039e.f23575m - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this.f23554m) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                int i6 = this.f23553l;
                C2039e c2039e = this.f23555n;
                if (I4.d.a(key, c2039e.f(i6)) && I4.d.a(entry.getValue(), c2039e.j(this.f23553l))) {
                    return true;
                }
                return false;
            }
            return false;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f23554m) {
            return this.f23555n.f(this.f23553l);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f23554m) {
            return this.f23555n.j(this.f23553l);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f23553l < this.f23552k) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        if (this.f23554m) {
            int i6 = this.f23553l;
            C2039e c2039e = this.f23555n;
            Object f6 = c2039e.f(i6);
            Object j6 = c2039e.j(this.f23553l);
            int i7 = 0;
            if (f6 == null) {
                hashCode = 0;
            } else {
                hashCode = f6.hashCode();
            }
            if (j6 != null) {
                i7 = j6.hashCode();
            }
            return hashCode ^ i7;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f23553l++;
            this.f23554m = true;
            return this;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f23554m) {
            this.f23555n.h(this.f23553l);
            this.f23553l--;
            this.f23552k--;
            this.f23554m = false;
            return;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f23554m) {
            return this.f23555n.i(this.f23553l, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
