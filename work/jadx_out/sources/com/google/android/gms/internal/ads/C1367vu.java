package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.vu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1367vu extends Wu {

    /* renamed from: l, reason: collision with root package name */
    public Object f15071l;

    /* renamed from: m, reason: collision with root package name */
    public int f15072m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f15073n;

    /* renamed from: o, reason: collision with root package name */
    public final Iterator f15074o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f15075p;

    public C1367vu() {
        super(0);
        this.f15072m = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        Qu qu;
        int i6 = this.f15072m;
        if (i6 != 4) {
            int i7 = i6 - 1;
            if (i6 != 0) {
                if (i7 == 0) {
                    return true;
                }
                if (i7 != 2) {
                    this.f15072m = 4;
                    switch (this.f15073n) {
                        case 0:
                            do {
                                Iterator it = this.f15074o;
                                if (it.hasNext()) {
                                    next = it.next();
                                } else {
                                    this.f15072m = 3;
                                    next = null;
                                    break;
                                }
                            } while (!((Et) this.f15075p).k(next));
                        default:
                            do {
                                Iterator it2 = this.f15074o;
                                if (it2.hasNext()) {
                                    qu = (Qu) this.f15075p;
                                    next = it2.next();
                                } else {
                                    this.f15072m = 3;
                                    next = null;
                                    break;
                                }
                            } while (!qu.f9916l.contains(next));
                    }
                    this.f15071l = next;
                    if (this.f15072m != 3) {
                        this.f15072m = 1;
                        return true;
                    }
                }
                return false;
            }
            throw null;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.gms.internal.ads.Wu, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f15072m = 2;
            Object obj = this.f15071l;
            this.f15071l = null;
            return obj;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1367vu(Qu qu) {
        this();
        this.f15073n = 1;
        this.f15075p = qu;
        this.f15074o = qu.f9915k.iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1367vu(Iterator it, Et et) {
        this();
        this.f15073n = 0;
        this.f15074o = it;
        this.f15075p = et;
    }
}
