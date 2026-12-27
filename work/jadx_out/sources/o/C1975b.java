package o;

import java.util.Iterator;

/* renamed from: o.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1975b extends AbstractC1978e implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public C1976c f23233k;

    /* renamed from: l, reason: collision with root package name */
    public C1976c f23234l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f23235m;

    public C1975b(C1976c c1976c, C1976c c1976c2, int i6) {
        this.f23235m = i6;
        this.f23233k = c1976c2;
        this.f23234l = c1976c;
    }

    @Override // o.AbstractC1978e
    public final void a(C1976c c1976c) {
        C1976c c1976c2;
        C1976c c1976c3 = null;
        if (this.f23233k == c1976c && c1976c == this.f23234l) {
            this.f23234l = null;
            this.f23233k = null;
        }
        C1976c c1976c4 = this.f23233k;
        if (c1976c4 == c1976c) {
            switch (this.f23235m) {
                case 0:
                    c1976c2 = c1976c4.f23239n;
                    break;
                default:
                    c1976c2 = c1976c4.f23238m;
                    break;
            }
            this.f23233k = c1976c2;
        }
        C1976c c1976c5 = this.f23234l;
        if (c1976c5 == c1976c) {
            C1976c c1976c6 = this.f23233k;
            if (c1976c5 != c1976c6 && c1976c6 != null) {
                c1976c3 = b(c1976c5);
            }
            this.f23234l = c1976c3;
        }
    }

    public final C1976c b(C1976c c1976c) {
        switch (this.f23235m) {
            case 0:
                return c1976c.f23238m;
            default:
                return c1976c.f23239n;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f23234l != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1976c c1976c;
        C1976c c1976c2 = this.f23234l;
        C1976c c1976c3 = this.f23233k;
        if (c1976c2 != c1976c3 && c1976c3 != null) {
            c1976c = b(c1976c2);
        } else {
            c1976c = null;
        }
        this.f23234l = c1976c;
        return c1976c2;
    }
}
