package w4;

import O.V;
import com.google.android.gms.internal.ads.Up;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: w4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2204a extends V implements ListIterator {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ AbstractC2206c f24936n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2204a(AbstractC2206c abstractC2206c, int i6) {
        super(3, abstractC2206c);
        this.f24936n = abstractC2206c;
        int c6 = abstractC2206c.c();
        if (i6 >= 0 && i6 <= c6) {
            this.f2221l = i6;
            return;
        }
        throw new IndexOutOfBoundsException(Up.i(i6, c6, "index: ", ", size: "));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f2221l > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2221l;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f2221l - 1;
            this.f2221l = i6;
            return this.f24936n.get(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2221l - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
