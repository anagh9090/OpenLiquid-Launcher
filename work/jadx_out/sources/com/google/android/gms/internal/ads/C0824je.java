package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.je, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0824je implements Iterable {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f12676k = new ArrayList();

    public final boolean c(InterfaceC0306Ie interfaceC0306Ie) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f12676k;
        int size = arrayList2.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            C0782ie c0782ie = (C0782ie) obj;
            if (c0782ie.f12506l == interfaceC0306Ie) {
                arrayList.add(c0782ie);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        int size2 = arrayList.size();
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            ((C0782ie) obj2).f12507m.j();
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f12676k.iterator();
    }
}
