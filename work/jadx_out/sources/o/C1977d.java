package o;

import java.util.Iterator;

/* renamed from: o.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1977d extends AbstractC1978e implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public C1976c f23240k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f23241l = true;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1979f f23242m;

    public C1977d(C1979f c1979f) {
        this.f23242m = c1979f;
    }

    @Override // o.AbstractC1978e
    public final void a(C1976c c1976c) {
        boolean z5;
        C1976c c1976c2 = this.f23240k;
        if (c1976c == c1976c2) {
            C1976c c1976c3 = c1976c2.f23239n;
            this.f23240k = c1976c3;
            if (c1976c3 == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f23241l = z5;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f23241l) {
            if (this.f23242m.f23243k == null) {
                return false;
            }
            return true;
        }
        C1976c c1976c = this.f23240k;
        if (c1976c == null || c1976c.f23238m == null) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1976c c1976c;
        if (this.f23241l) {
            this.f23241l = false;
            this.f23240k = this.f23242m.f23243k;
        } else {
            C1976c c1976c2 = this.f23240k;
            if (c1976c2 != null) {
                c1976c = c1976c2.f23238m;
            } else {
                c1976c = null;
            }
            this.f23240k = c1976c;
        }
        return this.f23240k;
    }
}
