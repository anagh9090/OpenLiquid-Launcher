package N4;

import java.util.Iterator;
import java.util.NoSuchElementException;
import y4.InterfaceC2257c;
import y4.h;
import y4.i;

/* loaded from: classes.dex */
public final class c implements Iterator, InterfaceC2257c {

    /* renamed from: k, reason: collision with root package name */
    public int f2190k;

    /* renamed from: l, reason: collision with root package name */
    public Object f2191l;

    /* renamed from: m, reason: collision with root package name */
    public Iterator f2192m;

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC2257c f2193n;

    public final RuntimeException a() {
        int i6 = this.f2190k;
        if (i6 != 4) {
            if (i6 != 5) {
                return new IllegalStateException("Unexpected state of the iterator: " + this.f2190k);
            }
            return new IllegalStateException("Iterator has failed.");
        }
        return new NoSuchElementException();
    }

    @Override // y4.InterfaceC2257c
    public final void d(Object obj) {
        com.bumptech.glide.e.V(obj);
        this.f2190k = 4;
    }

    @Override // y4.InterfaceC2257c
    public final h getContext() {
        return i.f25139k;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i6 = this.f2190k;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2 || i6 == 3) {
                        return true;
                    }
                    if (i6 == 4) {
                        return false;
                    }
                    throw a();
                }
                Iterator it = this.f2192m;
                I4.d.b(it);
                if (it.hasNext()) {
                    this.f2190k = 2;
                    return true;
                }
                this.f2192m = null;
            }
            this.f2190k = 5;
            InterfaceC2257c interfaceC2257c = this.f2193n;
            I4.d.b(interfaceC2257c);
            this.f2193n = null;
            interfaceC2257c.d(v4.f.f24398b);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i6 = this.f2190k;
        if (i6 != 0 && i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    this.f2190k = 0;
                    Object obj = this.f2191l;
                    this.f2191l = null;
                    return obj;
                }
                throw a();
            }
            this.f2190k = 1;
            Iterator it = this.f2192m;
            I4.d.b(it);
            return it.next();
        }
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
