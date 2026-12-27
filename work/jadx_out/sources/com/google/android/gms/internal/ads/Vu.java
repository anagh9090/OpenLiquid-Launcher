package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class Vu implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public final Iterator f10742k;

    public Vu(Iterator it) {
        it.getClass();
        this.f10742k = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10742k.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f10742k.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f10742k.remove();
    }
}
