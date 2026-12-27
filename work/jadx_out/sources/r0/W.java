package r0;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class W extends AbstractC2051F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f23628a;

    public W(RecyclerView recyclerView) {
        this.f23628a = recyclerView;
    }

    @Override // r0.AbstractC2051F
    public final void a() {
        RecyclerView recyclerView = this.f23628a;
        recyclerView.n(null);
        recyclerView.f6458r0.f23643f = true;
        recyclerView.g0(true);
        if (!recyclerView.f6451o.k()) {
            recyclerView.requestLayout();
        }
    }

    @Override // r0.AbstractC2051F
    public final void b(int i6, int i7, Object obj) {
        RecyclerView recyclerView = this.f23628a;
        recyclerView.n(null);
        com.google.android.material.datepicker.c cVar = recyclerView.f6451o;
        if (i7 < 1) {
            cVar.getClass();
            return;
        }
        ArrayList arrayList = (ArrayList) cVar.f16173c;
        arrayList.add(cVar.m(obj, 4, i6, i7));
        cVar.f16171a |= 4;
        if (arrayList.size() == 1) {
            f();
        }
    }

    @Override // r0.AbstractC2051F
    public final void c(int i6, int i7) {
        RecyclerView recyclerView = this.f23628a;
        recyclerView.n(null);
        com.google.android.material.datepicker.c cVar = recyclerView.f6451o;
        if (i7 < 1) {
            cVar.getClass();
            return;
        }
        ArrayList arrayList = (ArrayList) cVar.f16173c;
        arrayList.add(cVar.m(null, 1, i6, i7));
        cVar.f16171a |= 1;
        if (arrayList.size() == 1) {
            f();
        }
    }

    @Override // r0.AbstractC2051F
    public final void d(int i6, int i7) {
        RecyclerView recyclerView = this.f23628a;
        recyclerView.n(null);
        com.google.android.material.datepicker.c cVar = recyclerView.f6451o;
        cVar.getClass();
        if (i6 != i7) {
            ArrayList arrayList = (ArrayList) cVar.f16173c;
            arrayList.add(cVar.m(null, 8, i6, i7));
            cVar.f16171a |= 8;
            if (arrayList.size() == 1) {
                f();
            }
        }
    }

    @Override // r0.AbstractC2051F
    public final void e(int i6) {
        RecyclerView recyclerView = this.f23628a;
        recyclerView.n(null);
        com.google.android.material.datepicker.c cVar = recyclerView.f6451o;
        ArrayList arrayList = (ArrayList) cVar.f16173c;
        arrayList.add(cVar.m(null, 2, i6, 1));
        cVar.f16171a |= 2;
        if (arrayList.size() == 1) {
            f();
        }
    }

    public final void f() {
        boolean z5 = RecyclerView.f6396P0;
        RecyclerView recyclerView = this.f23628a;
        if (z5 && recyclerView.f6407D && recyclerView.f6405C) {
            WeakHashMap weakHashMap = O.S.f2213a;
            recyclerView.postOnAnimation(recyclerView.f6459s);
        } else {
            recyclerView.f6421K = true;
            recyclerView.requestLayout();
        }
    }
}
