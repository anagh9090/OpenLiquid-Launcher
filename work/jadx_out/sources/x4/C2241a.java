package x4;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import w4.AbstractC2207d;

/* renamed from: x4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2241a implements ListIterator {

    /* renamed from: l, reason: collision with root package name */
    public int f25041l;

    /* renamed from: n, reason: collision with root package name */
    public int f25043n;

    /* renamed from: o, reason: collision with root package name */
    public final AbstractC2207d f25044o;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f25040k = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f25042m = -1;

    public C2241a(C2243c c2243c, int i6) {
        int i7;
        this.f25044o = c2243c;
        this.f25041l = i6;
        i7 = ((AbstractList) c2243c).modCount;
        this.f25043n = i7;
    }

    public final void a() {
        int i6;
        int i7;
        switch (this.f25040k) {
            case 0:
                i6 = ((AbstractList) ((C2242b) this.f25044o).f25049o).modCount;
                if (i6 == this.f25043n) {
                    return;
                } else {
                    throw new ConcurrentModificationException();
                }
            default:
                i7 = ((AbstractList) ((C2243c) this.f25044o)).modCount;
                if (i7 == this.f25043n) {
                    return;
                } else {
                    throw new ConcurrentModificationException();
                }
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i6;
        int i7;
        switch (this.f25040k) {
            case 0:
                a();
                int i8 = this.f25041l;
                this.f25041l = i8 + 1;
                C2242b c2242b = (C2242b) this.f25044o;
                c2242b.add(i8, obj);
                this.f25042m = -1;
                i6 = ((AbstractList) c2242b).modCount;
                this.f25043n = i6;
                return;
            default:
                a();
                int i9 = this.f25041l;
                this.f25041l = i9 + 1;
                C2243c c2243c = (C2243c) this.f25044o;
                c2243c.add(i9, obj);
                this.f25042m = -1;
                i7 = ((AbstractList) c2243c).modCount;
                this.f25043n = i7;
                return;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f25040k) {
            case 0:
                if (this.f25041l < ((C2242b) this.f25044o).f25047m) {
                    return true;
                }
                return false;
            default:
                if (this.f25041l < ((C2243c) this.f25044o).f25052l) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f25040k) {
            case 0:
                if (this.f25041l > 0) {
                    return true;
                }
                return false;
            default:
                if (this.f25041l > 0) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f25040k) {
            case 0:
                a();
                int i6 = this.f25041l;
                C2242b c2242b = (C2242b) this.f25044o;
                if (i6 < c2242b.f25047m) {
                    this.f25041l = i6 + 1;
                    this.f25042m = i6;
                    return c2242b.f25045k[c2242b.f25046l + i6];
                }
                throw new NoSuchElementException();
            default:
                a();
                int i7 = this.f25041l;
                C2243c c2243c = (C2243c) this.f25044o;
                if (i7 < c2243c.f25052l) {
                    this.f25041l = i7 + 1;
                    this.f25042m = i7;
                    return c2243c.f25051k[i7];
                }
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f25040k) {
            case 0:
                return this.f25041l;
            default:
                return this.f25041l;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f25040k) {
            case 0:
                a();
                int i6 = this.f25041l;
                if (i6 > 0) {
                    int i7 = i6 - 1;
                    this.f25041l = i7;
                    this.f25042m = i7;
                    C2242b c2242b = (C2242b) this.f25044o;
                    return c2242b.f25045k[c2242b.f25046l + i7];
                }
                throw new NoSuchElementException();
            default:
                a();
                int i8 = this.f25041l;
                if (i8 > 0) {
                    int i9 = i8 - 1;
                    this.f25041l = i9;
                    this.f25042m = i9;
                    return ((C2243c) this.f25044o).f25051k[i9];
                }
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f25040k) {
            case 0:
                return this.f25041l - 1;
            default:
                return this.f25041l - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i6;
        int i7;
        switch (this.f25040k) {
            case 0:
                a();
                int i8 = this.f25042m;
                if (i8 != -1) {
                    C2242b c2242b = (C2242b) this.f25044o;
                    c2242b.d(i8);
                    this.f25041l = this.f25042m;
                    this.f25042m = -1;
                    i6 = ((AbstractList) c2242b).modCount;
                    this.f25043n = i6;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            default:
                a();
                int i9 = this.f25042m;
                if (i9 != -1) {
                    C2243c c2243c = (C2243c) this.f25044o;
                    c2243c.d(i9);
                    this.f25041l = this.f25042m;
                    this.f25042m = -1;
                    i7 = ((AbstractList) c2243c).modCount;
                    this.f25043n = i7;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f25040k) {
            case 0:
                a();
                int i6 = this.f25042m;
                if (i6 != -1) {
                    ((C2242b) this.f25044o).set(i6, obj);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            default:
                a();
                int i7 = this.f25042m;
                if (i7 != -1) {
                    ((C2243c) this.f25044o).set(i7, obj);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
    }

    public C2241a(C2242b c2242b, int i6) {
        int i7;
        this.f25044o = c2242b;
        this.f25041l = i6;
        i7 = ((AbstractList) c2242b).modCount;
        this.f25043n = i7;
    }
}
