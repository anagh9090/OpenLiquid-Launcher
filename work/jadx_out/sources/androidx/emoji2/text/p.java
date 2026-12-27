package androidx.emoji2.text;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f5990a;

    /* renamed from: b, reason: collision with root package name */
    public k f5991b;

    public p(int i6) {
        this.f5990a = new SparseArray(i6);
    }

    public final void a(k kVar, int i6, int i7) {
        p pVar;
        int a6 = kVar.a(i6);
        SparseArray sparseArray = this.f5990a;
        if (sparseArray == null) {
            pVar = null;
        } else {
            pVar = (p) sparseArray.get(a6);
        }
        if (pVar == null) {
            pVar = new p(1);
            sparseArray.put(kVar.a(i6), pVar);
        }
        if (i7 > i6) {
            pVar.a(kVar, i6 + 1, i7);
        } else {
            pVar.f5991b = kVar;
        }
    }
}
