package r0;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: r0.T, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2064T {

    /* renamed from: a, reason: collision with root package name */
    public SparseArray f23619a;

    /* renamed from: b, reason: collision with root package name */
    public int f23620b;

    /* renamed from: c, reason: collision with root package name */
    public Set f23621c;

    public final void a() {
        int i6 = 0;
        while (true) {
            SparseArray sparseArray = this.f23619a;
            if (i6 < sparseArray.size()) {
                C2063S c2063s = (C2063S) sparseArray.valueAt(i6);
                ArrayList arrayList = c2063s.f23615a;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    e2.e.c(((e0) obj).f23681k);
                }
                c2063s.f23615a.clear();
                i6++;
            } else {
                return;
            }
        }
    }

    public final C2063S b(int i6) {
        SparseArray sparseArray = this.f23619a;
        C2063S c2063s = (C2063S) sparseArray.get(i6);
        if (c2063s == null) {
            C2063S c2063s2 = new C2063S();
            sparseArray.put(i6, c2063s2);
            return c2063s2;
        }
        return c2063s;
    }

    public final void c(int i6, int i7) {
        C2063S b2 = b(i6);
        b2.f23616b = i7;
        ArrayList arrayList = b2.f23615a;
        while (arrayList.size() > i7) {
            arrayList.remove(arrayList.size() - 1);
        }
    }
}
