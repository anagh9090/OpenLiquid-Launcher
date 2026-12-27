package com.google.android.gms.internal.ads;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.pu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1104pu extends Wu implements ListIterator {

    /* renamed from: l, reason: collision with root package name */
    public final int f13716l;

    /* renamed from: m, reason: collision with root package name */
    public int f13717m;

    /* renamed from: n, reason: collision with root package name */
    public final AbstractC1191ru f13718n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1104pu(AbstractC1191ru abstractC1191ru, int i6) {
        super(0);
        int size = abstractC1191ru.size();
        Ct.z(i6, size);
        this.f13716l = size;
        this.f13717m = i6;
        this.f13718n = abstractC1191ru;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Object b(int i6) {
        return this.f13718n.get(i6);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.f13717m < this.f13716l) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f13717m > 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.Wu, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            int i6 = this.f13717m;
            this.f13717m = i6 + 1;
            return b(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f13717m;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f13717m - 1;
            this.f13717m = i6;
            return b(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f13717m - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
