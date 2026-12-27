package w;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k extends l {
    @Override // w.e
    public final void b(u.c cVar, boolean z5) {
        super.b(cVar, z5);
        if (this.f24530u0 > 0) {
            e eVar = this.f24529t0[0];
            e eVar2 = eVar.f24452U;
            if (eVar2 != null && (eVar2 instanceof f)) {
            }
            ArrayList arrayList = eVar.f24449R;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((c) arrayList.get(i6)).j();
            }
            eVar.f0 = 0.5f;
            eVar.f24466e0 = 0.5f;
            eVar.e(2, this, 2);
            eVar.e(4, this, 4);
            eVar.e(3, this, 3);
            eVar.e(5, this, 5);
        }
    }
}
