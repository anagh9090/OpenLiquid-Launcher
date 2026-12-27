package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class Yt extends Qt implements ListIterator {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Zt f11086o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Yt(Zt zt) {
        super(zt);
        this.f11086o = zt;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        Zt zt = this.f11086o;
        boolean isEmpty = zt.isEmpty();
        a();
        ((ListIterator) this.f9912l).add(obj);
        zt.f11269p.f7935o++;
        if (isEmpty) {
            zt.c();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.f9912l).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.f9912l).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.f9912l).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.f9912l).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.f9912l).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Yt(Zt zt, int i6) {
        super(zt, ((List) zt.f11265l).listIterator(i6));
        this.f11086o = zt;
    }
}
