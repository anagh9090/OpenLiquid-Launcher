package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.tC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1254tC extends AbstractList {

    /* renamed from: m, reason: collision with root package name */
    public static final Ct f14236m = Ct.w(C1254tC.class);

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f14237k;

    /* renamed from: l, reason: collision with root package name */
    public final AbstractC1166rC f14238l;

    public C1254tC(ArrayList arrayList, AbstractC1166rC abstractC1166rC) {
        this.f14237k = arrayList;
        this.f14238l = abstractC1166rC;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        ArrayList arrayList = this.f14237k;
        if (arrayList.size() > i6) {
            return arrayList.get(i6);
        }
        AbstractC1166rC abstractC1166rC = this.f14238l;
        if (abstractC1166rC.hasNext()) {
            arrayList.add(abstractC1166rC.next());
            return get(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new O.V(this, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        Ct ct = f14236m;
        ct.o("potentially expensive size() call");
        ct.o("blowup running");
        while (true) {
            AbstractC1166rC abstractC1166rC = this.f14238l;
            boolean hasNext = abstractC1166rC.hasNext();
            ArrayList arrayList = this.f14237k;
            if (hasNext) {
                arrayList.add(abstractC1166rC.next());
            } else {
                return arrayList.size();
            }
        }
    }
}
