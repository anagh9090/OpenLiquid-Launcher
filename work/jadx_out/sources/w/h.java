package w;

import java.util.ArrayList;
import java.util.HashMap;
import u.C2144b;

/* loaded from: classes.dex */
public final class h extends e {

    /* renamed from: t0, reason: collision with root package name */
    public float f24523t0 = -1.0f;

    /* renamed from: u0, reason: collision with root package name */
    public int f24524u0 = -1;

    /* renamed from: v0, reason: collision with root package name */
    public int f24525v0 = -1;

    /* renamed from: w0, reason: collision with root package name */
    public c f24526w0 = this.f24441J;

    /* renamed from: x0, reason: collision with root package name */
    public int f24527x0 = 0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f24528y0;

    public h() {
        this.f24449R.clear();
        this.f24449R.add(this.f24526w0);
        int length = this.f24448Q.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f24448Q[i6] = this.f24526w0;
        }
    }

    @Override // w.e
    public final boolean A() {
        return this.f24528y0;
    }

    @Override // w.e
    public final boolean B() {
        return this.f24528y0;
    }

    @Override // w.e
    public final void O(u.c cVar, boolean z5) {
        if (this.f24452U == null) {
            return;
        }
        c cVar2 = this.f24526w0;
        cVar.getClass();
        int n2 = u.c.n(cVar2);
        if (this.f24527x0 == 1) {
            this.f24457Z = n2;
            this.f24459a0 = 0;
            J(this.f24452U.k());
            M(0);
            return;
        }
        this.f24457Z = 0;
        this.f24459a0 = n2;
        M(this.f24452U.q());
        J(0);
    }

    public final void P(int i6) {
        this.f24526w0.l(i6);
        this.f24528y0 = true;
    }

    public final void Q(int i6) {
        if (this.f24527x0 != i6) {
            this.f24527x0 = i6;
            ArrayList arrayList = this.f24449R;
            arrayList.clear();
            if (this.f24527x0 == 1) {
                this.f24526w0 = this.f24440I;
            } else {
                this.f24526w0 = this.f24441J;
            }
            arrayList.add(this.f24526w0);
            c[] cVarArr = this.f24448Q;
            int length = cVarArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                cVarArr[i7] = this.f24526w0;
            }
        }
    }

    @Override // w.e
    public final void b(u.c cVar, boolean z5) {
        boolean z6;
        f fVar = (f) this.f24452U;
        if (fVar != null) {
            Object i6 = fVar.i(2);
            Object i7 = fVar.i(4);
            e eVar = this.f24452U;
            d dVar = d.f24428l;
            boolean z7 = true;
            if (eVar != null && eVar.f24451T[0] == dVar) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.f24527x0 == 0) {
                i6 = fVar.i(3);
                i7 = fVar.i(5);
                e eVar2 = this.f24452U;
                if (eVar2 == null || eVar2.f24451T[1] != dVar) {
                    z7 = false;
                }
                z6 = z7;
            }
            if (this.f24528y0) {
                c cVar2 = this.f24526w0;
                if (cVar2.f24422c) {
                    u.g k5 = cVar.k(cVar2);
                    cVar.d(k5, this.f24526w0.d());
                    if (this.f24524u0 != -1) {
                        if (z6) {
                            cVar.f(cVar.k(i7), k5, 0, 5);
                        }
                    } else if (this.f24525v0 != -1 && z6) {
                        u.g k6 = cVar.k(i7);
                        cVar.f(k5, cVar.k(i6), 0, 5);
                        cVar.f(k6, k5, 0, 5);
                    }
                    this.f24528y0 = false;
                    return;
                }
            }
            if (this.f24524u0 != -1) {
                u.g k7 = cVar.k(this.f24526w0);
                cVar.e(k7, cVar.k(i6), this.f24524u0, 8);
                if (z6) {
                    cVar.f(cVar.k(i7), k7, 0, 5);
                    return;
                }
                return;
            }
            if (this.f24525v0 != -1) {
                u.g k8 = cVar.k(this.f24526w0);
                u.g k9 = cVar.k(i7);
                cVar.e(k8, k9, -this.f24525v0, 8);
                if (z6) {
                    cVar.f(k8, cVar.k(i6), 0, 5);
                    cVar.f(k9, k8, 0, 5);
                    return;
                }
                return;
            }
            if (this.f24523t0 != -1.0f) {
                u.g k10 = cVar.k(this.f24526w0);
                u.g k11 = cVar.k(i7);
                float f6 = this.f24523t0;
                C2144b l2 = cVar.l();
                l2.f24207d.g(k10, -1.0f);
                l2.f24207d.g(k11, f6);
                cVar.c(l2);
            }
        }
    }

    @Override // w.e
    public final boolean c() {
        return true;
    }

    @Override // w.e
    public final void f(e eVar, HashMap hashMap) {
        super.f(eVar, hashMap);
        h hVar = (h) eVar;
        this.f24523t0 = hVar.f24523t0;
        this.f24524u0 = hVar.f24524u0;
        this.f24525v0 = hVar.f24525v0;
        Q(hVar.f24527x0);
    }

    @Override // w.e
    public final c i(int i6) {
        int a6 = u.f.a(i6);
        if (a6 != 1) {
            if (a6 != 2) {
                if (a6 != 3) {
                    if (a6 != 4) {
                        return null;
                    }
                }
            }
            if (this.f24527x0 == 0) {
                return this.f24526w0;
            }
            return null;
        }
        if (this.f24527x0 == 1) {
            return this.f24526w0;
        }
        return null;
    }
}
