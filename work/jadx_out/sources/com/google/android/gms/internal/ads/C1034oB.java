package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.oB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1034oB implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayDeque f13356k;

    /* renamed from: l, reason: collision with root package name */
    public C1208sA f13357l;

    public C1034oB(AbstractC1296uA abstractC1296uA) {
        if (abstractC1296uA instanceof C1078pB) {
            C1078pB c1078pB = (C1078pB) abstractC1296uA;
            ArrayDeque arrayDeque = new ArrayDeque(c1078pB.f13525q);
            this.f13356k = arrayDeque;
            arrayDeque.push(c1078pB);
            AbstractC1296uA abstractC1296uA2 = c1078pB.f13522n;
            while (abstractC1296uA2 instanceof C1078pB) {
                C1078pB c1078pB2 = (C1078pB) abstractC1296uA2;
                this.f13356k.push(c1078pB2);
                abstractC1296uA2 = c1078pB2.f13522n;
            }
            this.f13357l = (C1208sA) abstractC1296uA2;
            return;
        }
        this.f13356k = null;
        this.f13357l = (C1208sA) abstractC1296uA;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C1208sA next() {
        C1208sA c1208sA;
        C1208sA c1208sA2 = this.f13357l;
        if (c1208sA2 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.f13356k;
            c1208sA = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            AbstractC1296uA abstractC1296uA = ((C1078pB) arrayDeque.pop()).f13523o;
            while (abstractC1296uA instanceof C1078pB) {
                C1078pB c1078pB = (C1078pB) abstractC1296uA;
                arrayDeque.push(c1078pB);
                abstractC1296uA = c1078pB.f13522n;
            }
            c1208sA = (C1208sA) abstractC1296uA;
        } while (c1208sA.h() == 0);
        this.f13357l = c1208sA;
        return c1208sA2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f13357l != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
