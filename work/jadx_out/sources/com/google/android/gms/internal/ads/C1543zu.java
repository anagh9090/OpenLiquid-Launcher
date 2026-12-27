package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.ListIterator;

/* renamed from: com.google.android.gms.internal.ads.zu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1543zu extends Vu implements ListIterator {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f16001l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AbstractList f16002m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1543zu(AbstractList abstractList, ListIterator listIterator, int i6) {
        super(listIterator);
        this.f16001l = i6;
        this.f16002m = abstractList;
    }

    @Override // com.google.android.gms.internal.ads.Vu
    public final Object a(Object obj) {
        switch (this.f16001l) {
            case 0:
                return ((Au) this.f16002m).f7247l.a(obj);
            default:
                return ((Bu) this.f16002m).f7418l.a(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f10742k).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f10742k).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.f10742k).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f10742k).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
