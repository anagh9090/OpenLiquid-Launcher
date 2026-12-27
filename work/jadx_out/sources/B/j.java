package B;

import O.I;
import O.S;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.f3;
import h0.C1780a;
import java.util.Comparator;
import java.util.WeakHashMap;
import r0.C2075j;

/* loaded from: classes.dex */
public final class j implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f193k;

    public /* synthetic */ j(int i6) {
        this.f193k = i6;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z5;
        boolean z6;
        switch (this.f193k) {
            case 0:
                WeakHashMap weakHashMap = S.f2213a;
                float h6 = I.h((View) obj);
                float h7 = I.h((View) obj2);
                if (h6 > h7) {
                    return -1;
                }
                if (h6 < h7) {
                    return 1;
                }
                return 0;
            case 1:
                return ((E0.c) obj).f1035b - ((E0.c) obj2).f1035b;
            case 2:
                E0.d dVar = (E0.d) ((View) obj).getLayoutParams();
                E0.d dVar2 = (E0.d) ((View) obj2).getLayoutParams();
                boolean z7 = dVar.f1038a;
                if (z7 != dVar2.f1038a) {
                    if (!z7) {
                        return -1;
                    }
                    return 1;
                }
                return dVar.e - dVar2.e;
            case 3:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 4:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 5:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 6:
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
                AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) obj2;
                int i6 = abstractC1584i1.f18367u;
                int i7 = abstractC1584i12.f18367u;
                if (i6 != i7 || (i6 = abstractC1584i1.f18362p) != (i7 = abstractC1584i12.f18362p)) {
                    return i6 - i7;
                }
                return abstractC1584i1.f18361o - abstractC1584i12.f18361o;
            case 7:
                long j6 = ((AbstractC1584i1) obj).f18359m;
                long j7 = ((AbstractC1584i1) obj2).f18359m;
                Rect rect = f3.f18250a;
                if (j6 < j7) {
                    return -1;
                }
                if (j6 == j7) {
                    return 0;
                }
                return 1;
            case 8:
                return ((C1780a) obj2).b() - ((C1780a) obj).b();
            case 9:
                C2075j c2075j = (C2075j) obj;
                C2075j c2075j2 = (C2075j) obj2;
                RecyclerView recyclerView = c2075j.f23762d;
                if (recyclerView == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (c2075j2.f23762d == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z5 != z6) {
                    if (recyclerView != null) {
                        return -1;
                    }
                } else {
                    boolean z8 = c2075j.f23759a;
                    if (z8 != c2075j2.f23759a) {
                        if (z8) {
                            return -1;
                        }
                    } else {
                        int i8 = c2075j2.f23760b - c2075j.f23760b;
                        if (i8 == 0) {
                            int i9 = c2075j.f23761c - c2075j2.f23761c;
                            if (i9 == 0) {
                                return 0;
                            }
                            return i9;
                        }
                        return i8;
                    }
                }
                return 1;
            case 10:
                return ((u.g) obj).f24228l - ((u.g) obj2).f24228l;
            default:
                return Integer.compare(((v.g) obj).f24316a, ((v.g) obj2).f24316a);
        }
    }
}
