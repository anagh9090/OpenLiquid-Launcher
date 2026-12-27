package r;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: r.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2035a implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public int f23546k;

    /* renamed from: l, reason: collision with root package name */
    public int f23547l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f23548m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f23549n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f23550o;

    public C2035a(int i6) {
        this.f23546k = i6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f23547l < this.f23546k) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object f6;
        if (hasNext()) {
            int i6 = this.f23547l;
            switch (this.f23549n) {
                case 0:
                    f6 = ((C2039e) this.f23550o).f(i6);
                    break;
                case 1:
                    f6 = ((C2039e) this.f23550o).j(i6);
                    break;
                default:
                    f6 = ((C2040f) this.f23550o).f23561l[i6];
                    break;
            }
            this.f23547l++;
            this.f23548m = true;
            return f6;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f23548m) {
            int i6 = this.f23547l - 1;
            this.f23547l = i6;
            switch (this.f23549n) {
                case 0:
                    ((C2039e) this.f23550o).h(i6);
                    break;
                case 1:
                    ((C2039e) this.f23550o).h(i6);
                    break;
                default:
                    ((C2040f) this.f23550o).c(i6);
                    break;
            }
            this.f23546k--;
            this.f23548m = false;
            return;
        }
        throw new IllegalStateException("Call next() before removing an element.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2035a(C2040f c2040f) {
        this(c2040f.f23562m);
        this.f23549n = 2;
        this.f23550o = c2040f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2035a(C2039e c2039e, int i6) {
        this(c2039e.f23575m);
        this.f23549n = i6;
        switch (i6) {
            case 1:
                this.f23550o = c2039e;
                this(c2039e.f23575m);
                return;
            default:
                this.f23550o = c2039e;
                return;
        }
    }
}
