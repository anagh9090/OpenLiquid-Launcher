package B0;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.google.android.gms.internal.ads.C0431ad;
import java.util.ArrayList;

/* renamed from: B0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0000a extends o {

    /* renamed from: G, reason: collision with root package name */
    public ArrayList f212G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f213H;

    /* renamed from: I, reason: collision with root package name */
    public int f214I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f215J;

    /* renamed from: K, reason: collision with root package name */
    public int f216K;

    @Override // B0.o
    public final void A(View view) {
        super.A(view);
        int size = this.f212G.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((o) this.f212G.get(i6)).A(view);
        }
    }

    @Override // B0.o
    public final void B() {
        if (this.f212G.isEmpty()) {
            I();
            q();
            return;
        }
        h hVar = new h();
        hVar.f234l = this;
        ArrayList arrayList = this.f212G;
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((o) obj).a(hVar);
        }
        this.f214I = this.f212G.size();
        if (!this.f213H) {
            for (int i8 = 1; i8 < this.f212G.size(); i8++) {
                ((o) this.f212G.get(i8 - 1)).a(new h(1, (o) this.f212G.get(i8)));
            }
            o oVar = (o) this.f212G.get(0);
            if (oVar != null) {
                oVar.B();
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.f212G;
        int size2 = arrayList2.size();
        while (i6 < size2) {
            Object obj2 = arrayList2.get(i6);
            i6++;
            ((o) obj2).B();
        }
    }

    @Override // B0.o
    public final void C(long j6) {
        ArrayList arrayList;
        this.f257m = j6;
        if (j6 >= 0 && (arrayList = this.f212G) != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((o) this.f212G.get(i6)).C(j6);
            }
        }
    }

    @Override // B0.o
    public final void D(c2.a aVar) {
        this.f216K |= 8;
        int size = this.f212G.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((o) this.f212G.get(i6)).D(aVar);
        }
    }

    @Override // B0.o
    public final void E(LinearInterpolator linearInterpolator) {
        this.f216K |= 1;
        ArrayList arrayList = this.f212G;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((o) this.f212G.get(i6)).E(linearInterpolator);
            }
        }
        this.f258n = linearInterpolator;
    }

    @Override // B0.o
    public final void F(P2.e eVar) {
        super.F(eVar);
        this.f216K |= 4;
        if (this.f212G != null) {
            for (int i6 = 0; i6 < this.f212G.size(); i6++) {
                ((o) this.f212G.get(i6)).F(eVar);
            }
        }
    }

    @Override // B0.o
    public final void G() {
        this.f216K |= 2;
        int size = this.f212G.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((o) this.f212G.get(i6)).G();
        }
    }

    @Override // B0.o
    public final void H(long j6) {
        this.f256l = j6;
    }

    @Override // B0.o
    public final String J(String str) {
        String J2 = super.J(str);
        for (int i6 = 0; i6 < this.f212G.size(); i6++) {
            StringBuilder sb = new StringBuilder();
            sb.append(J2);
            sb.append("\n");
            sb.append(((o) this.f212G.get(i6)).J(str + "  "));
            J2 = sb.toString();
        }
        return J2;
    }

    public final void K(o oVar) {
        this.f212G.add(oVar);
        oVar.f263s = this;
        long j6 = this.f257m;
        if (j6 >= 0) {
            oVar.C(j6);
        }
        if ((this.f216K & 1) != 0) {
            oVar.E(this.f258n);
        }
        if ((this.f216K & 2) != 0) {
            oVar.G();
        }
        if ((this.f216K & 4) != 0) {
            oVar.F(this.f254C);
        }
        if ((this.f216K & 8) != 0) {
            oVar.D(null);
        }
    }

    @Override // B0.o
    public final void cancel() {
        super.cancel();
        int size = this.f212G.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((o) this.f212G.get(i6)).cancel();
        }
    }

    @Override // B0.o
    public final void d(v vVar) {
        if (w(vVar.f282b)) {
            ArrayList arrayList = this.f212G;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                o oVar = (o) obj;
                if (oVar.w(vVar.f282b)) {
                    oVar.d(vVar);
                    vVar.f283c.add(oVar);
                }
            }
        }
    }

    @Override // B0.o
    public final void f(v vVar) {
        int size = this.f212G.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((o) this.f212G.get(i6)).f(vVar);
        }
    }

    @Override // B0.o
    public final void h(v vVar) {
        if (w(vVar.f282b)) {
            ArrayList arrayList = this.f212G;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                o oVar = (o) obj;
                if (oVar.w(vVar.f282b)) {
                    oVar.h(vVar);
                    vVar.f283c.add(oVar);
                }
            }
        }
    }

    @Override // B0.o
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final o clone() {
        C0000a c0000a = (C0000a) super.clone();
        c0000a.f212G = new ArrayList();
        int size = this.f212G.size();
        for (int i6 = 0; i6 < size; i6++) {
            o clone = ((o) this.f212G.get(i6)).clone();
            c0000a.f212G.add(clone);
            clone.f263s = c0000a;
        }
        return c0000a;
    }

    @Override // B0.o
    public final void o(ViewGroup viewGroup, C0431ad c0431ad, C0431ad c0431ad2, ArrayList arrayList, ArrayList arrayList2) {
        long j6 = this.f256l;
        int size = this.f212G.size();
        for (int i6 = 0; i6 < size; i6++) {
            o oVar = (o) this.f212G.get(i6);
            if (j6 > 0 && (this.f213H || i6 == 0)) {
                long j7 = oVar.f256l;
                if (j7 > 0) {
                    oVar.H(j7 + j6);
                } else {
                    oVar.H(j6);
                }
            }
            oVar.o(viewGroup, c0431ad, c0431ad2, arrayList, arrayList2);
        }
    }

    @Override // B0.o
    public final void y(ViewGroup viewGroup) {
        super.y(viewGroup);
        int size = this.f212G.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((o) this.f212G.get(i6)).y(viewGroup);
        }
    }
}
