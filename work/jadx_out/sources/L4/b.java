package L4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public final int f2071k;

    /* renamed from: l, reason: collision with root package name */
    public final int f2072l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2073m;

    /* renamed from: n, reason: collision with root package name */
    public int f2074n;

    public b(int i6, int i7, int i8) {
        this.f2071k = i8;
        this.f2072l = i7;
        boolean z5 = false;
        if (i8 <= 0 ? i6 >= i7 : i6 <= i7) {
            z5 = true;
        }
        this.f2073m = z5;
        this.f2074n = z5 ? i6 : i7;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2073m;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i6 = this.f2074n;
        if (i6 == this.f2072l) {
            if (this.f2073m) {
                this.f2073m = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.f2074n = this.f2071k + i6;
        }
        return Integer.valueOf(i6);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
