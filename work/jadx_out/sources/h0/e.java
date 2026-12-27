package h0;

import android.util.SparseBooleanArray;
import java.util.ArrayList;
import r.C2039e;
import r.C2044j;

/* loaded from: classes.dex */
public final class e {
    public static final C1782c e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f21608a;

    /* renamed from: d, reason: collision with root package name */
    public final d f21611d;

    /* renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f21610c = new SparseBooleanArray();

    /* renamed from: b, reason: collision with root package name */
    public final C2039e f21609b = new C2044j(0);

    /* JADX WARN: Type inference failed for: r7v2, types: [r.e, r.j] */
    public e(ArrayList arrayList, ArrayList arrayList2) {
        this.f21608a = arrayList;
        int size = arrayList.size();
        int i6 = Integer.MIN_VALUE;
        d dVar = null;
        for (int i7 = 0; i7 < size; i7++) {
            d dVar2 = (d) arrayList.get(i7);
            int i8 = dVar2.e;
            if (i8 > i6) {
                dVar = dVar2;
                i6 = i8;
            }
        }
        this.f21611d = dVar;
    }

    public final int a(f fVar, int i6) {
        d dVar = (d) this.f21609b.get(fVar);
        if (dVar != null) {
            return dVar.f21604d;
        }
        return i6;
    }
}
