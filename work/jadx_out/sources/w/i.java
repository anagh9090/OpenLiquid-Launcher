package w;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import x.n;

/* loaded from: classes.dex */
public class i extends e {

    /* renamed from: t0, reason: collision with root package name */
    public e[] f24529t0 = new e[4];

    /* renamed from: u0, reason: collision with root package name */
    public int f24530u0 = 0;

    public final void P(e eVar) {
        if (eVar != this && eVar != null) {
            int i6 = this.f24530u0 + 1;
            e[] eVarArr = this.f24529t0;
            if (i6 > eVarArr.length) {
                this.f24529t0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
            }
            e[] eVarArr2 = this.f24529t0;
            int i7 = this.f24530u0;
            eVarArr2[i7] = eVar;
            this.f24530u0 = i7 + 1;
        }
    }

    public final void Q(int i6, ArrayList arrayList, n nVar) {
        for (int i7 = 0; i7 < this.f24530u0; i7++) {
            e eVar = this.f24529t0[i7];
            ArrayList arrayList2 = nVar.f24982a;
            if (!arrayList2.contains(eVar)) {
                arrayList2.add(eVar);
            }
        }
        for (int i8 = 0; i8 < this.f24530u0; i8++) {
            x.h.b(this.f24529t0[i8], i6, arrayList, nVar);
        }
    }

    @Override // w.e
    public void f(e eVar, HashMap hashMap) {
        super.f(eVar, hashMap);
        i iVar = (i) eVar;
        this.f24530u0 = 0;
        int i6 = iVar.f24530u0;
        for (int i7 = 0; i7 < i6; i7++) {
            P((e) hashMap.get(iVar.f24529t0[i7]));
        }
    }
}
