package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class Hv extends Bv {

    /* renamed from: z, reason: collision with root package name */
    public List f8668z;

    public Hv(AbstractC1191ru abstractC1191ru, boolean z5) {
        super(abstractC1191ru, z5, true);
        List arrayList;
        if (abstractC1191ru.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            int size = abstractC1191ru.size();
            Ct.l(size, "initialArraySize");
            arrayList = new ArrayList(size);
        }
        for (int i6 = 0; i6 < abstractC1191ru.size(); i6++) {
            arrayList.add(null);
        }
        this.f8668z = arrayList;
        v();
    }

    @Override // com.google.android.gms.internal.ads.Bv
    public final void t(int i6, Object obj) {
        List list = this.f8668z;
        if (list != null) {
            list.set(i6, new Iv(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.Bv
    public final void u() {
        Object obj;
        List<Iv> list = this.f8668z;
        if (list != null) {
            int size = list.size();
            Ct.l(size, "initialArraySize");
            ArrayList arrayList = new ArrayList(size);
            for (Iv iv : list) {
                if (iv != null) {
                    obj = iv.f8798a;
                } else {
                    obj = null;
                }
                arrayList.add(obj);
            }
            f(Collections.unmodifiableList(arrayList));
        }
    }

    @Override // com.google.android.gms.internal.ads.Bv
    public final void w(int i6) {
        this.f7420v = null;
        this.f8668z = null;
    }
}
