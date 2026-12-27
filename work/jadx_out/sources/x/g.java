package x;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class g extends C2220f {

    /* renamed from: m, reason: collision with root package name */
    public int f24974m;

    public g(o oVar) {
        super(oVar);
        if (oVar instanceof k) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // x.C2220f
    public final void d(int i6) {
        if (!this.f24971j) {
            this.f24971j = true;
            this.g = i6;
            ArrayList arrayList = this.f24972k;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                InterfaceC2218d interfaceC2218d = (InterfaceC2218d) obj;
                interfaceC2218d.a(interfaceC2218d);
            }
        }
    }
}
