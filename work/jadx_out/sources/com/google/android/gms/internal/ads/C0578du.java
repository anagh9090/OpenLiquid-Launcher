package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.du, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0578du implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public int f11914k;

    /* renamed from: l, reason: collision with root package name */
    public int f11915l;

    /* renamed from: m, reason: collision with root package name */
    public int f11916m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0710gu f11917n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11918o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0710gu f11919p;

    public C0578du(C0710gu c0710gu, int i6) {
        int i7;
        this.f11918o = i6;
        this.f11919p = c0710gu;
        this.f11917n = c0710gu;
        this.f11914k = c0710gu.f12305o;
        if (c0710gu.isEmpty()) {
            i7 = -1;
        } else {
            i7 = 0;
        }
        this.f11915l = i7;
        this.f11916m = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f11915l >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        C0710gu c0710gu = this.f11919p;
        C0710gu c0710gu2 = this.f11917n;
        if (c0710gu2.f12305o == this.f11914k) {
            if (hasNext()) {
                int i6 = this.f11915l;
                this.f11916m = i6;
                switch (this.f11918o) {
                    case 0:
                        Object obj2 = C0710gu.f12300t;
                        obj = c0710gu.b()[i6];
                        break;
                    case 1:
                        obj = new C0666fu(c0710gu, i6);
                        break;
                    default:
                        Object obj3 = C0710gu.f12300t;
                        obj = c0710gu.c()[i6];
                        break;
                }
                int i7 = this.f11915l + 1;
                if (i7 >= c0710gu2.f12306p) {
                    i7 = -1;
                }
                this.f11915l = i7;
                return obj;
            }
            throw new NoSuchElementException();
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        boolean z5;
        C0710gu c0710gu = this.f11917n;
        if (c0710gu.f12305o == this.f11914k) {
            if (this.f11916m >= 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            Ct.W("no calls to next() since the last call to remove()", z5);
            this.f11914k += 32;
            c0710gu.remove(c0710gu.b()[this.f11916m]);
            this.f11915l--;
            this.f11916m = -1;
            return;
        }
        throw new ConcurrentModificationException();
    }
}
