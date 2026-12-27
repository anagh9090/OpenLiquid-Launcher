package w;

import com.google.android.gms.internal.ads.Up;
import java.util.HashMap;
import u.C2144b;

/* renamed from: w.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2173a extends i {

    /* renamed from: v0, reason: collision with root package name */
    public int f24401v0 = 0;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f24402w0 = true;

    /* renamed from: x0, reason: collision with root package name */
    public int f24403x0 = 0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f24404y0 = false;

    @Override // w.e
    public final boolean A() {
        return this.f24404y0;
    }

    @Override // w.e
    public final boolean B() {
        return this.f24404y0;
    }

    public final boolean R() {
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        boolean z5 = true;
        while (true) {
            i6 = this.f24530u0;
            if (i9 >= i6) {
                break;
            }
            e eVar = this.f24529t0[i9];
            if ((this.f24402w0 || eVar.c()) && ((((i7 = this.f24401v0) == 0 || i7 == 1) && !eVar.A()) || (((i8 = this.f24401v0) == 2 || i8 == 3) && !eVar.B()))) {
                z5 = false;
            }
            i9++;
        }
        if (!z5 || i6 <= 0) {
            return false;
        }
        int i10 = 0;
        boolean z6 = false;
        for (int i11 = 0; i11 < this.f24530u0; i11++) {
            e eVar2 = this.f24529t0[i11];
            if (this.f24402w0 || eVar2.c()) {
                if (!z6) {
                    int i12 = this.f24401v0;
                    if (i12 == 0) {
                        i10 = eVar2.i(2).d();
                    } else if (i12 == 1) {
                        i10 = eVar2.i(4).d();
                    } else if (i12 == 2) {
                        i10 = eVar2.i(3).d();
                    } else if (i12 == 3) {
                        i10 = eVar2.i(5).d();
                    }
                    z6 = true;
                }
                int i13 = this.f24401v0;
                if (i13 == 0) {
                    i10 = Math.min(i10, eVar2.i(2).d());
                } else if (i13 == 1) {
                    i10 = Math.max(i10, eVar2.i(4).d());
                } else if (i13 == 2) {
                    i10 = Math.min(i10, eVar2.i(3).d());
                } else if (i13 == 3) {
                    i10 = Math.max(i10, eVar2.i(5).d());
                }
            }
        }
        int i14 = i10 + this.f24403x0;
        int i15 = this.f24401v0;
        if (i15 != 0 && i15 != 1) {
            I(i14, i14);
        } else {
            H(i14, i14);
        }
        this.f24404y0 = true;
        return true;
    }

    public final int S() {
        int i6 = this.f24401v0;
        if (i6 != 0 && i6 != 1) {
            if (i6 == 2 || i6 == 3) {
                return 1;
            }
            return -1;
        }
        return 0;
    }

    @Override // w.e
    public final void b(u.c cVar, boolean z5) {
        boolean z6;
        boolean z7;
        boolean z8;
        int i6;
        int i7;
        int i8;
        c[] cVarArr = this.f24448Q;
        c cVar2 = this.f24440I;
        cVarArr[0] = cVar2;
        c cVar3 = this.f24441J;
        int i9 = 2;
        cVarArr[2] = cVar3;
        c cVar4 = this.f24442K;
        cVarArr[1] = cVar4;
        c cVar5 = this.f24443L;
        cVarArr[3] = cVar5;
        for (c cVar6 : cVarArr) {
            cVar6.f24426i = cVar.k(cVar6);
        }
        int i10 = this.f24401v0;
        if (i10 >= 0 && i10 < 4) {
            c cVar7 = cVarArr[i10];
            if (!this.f24404y0) {
                R();
            }
            if (this.f24404y0) {
                this.f24404y0 = false;
                int i11 = this.f24401v0;
                if (i11 != 0 && i11 != 1) {
                    if (i11 == 2 || i11 == 3) {
                        cVar.d(cVar3.f24426i, this.f24459a0);
                        cVar.d(cVar5.f24426i, this.f24459a0);
                        return;
                    }
                    return;
                }
                cVar.d(cVar2.f24426i, this.f24457Z);
                cVar.d(cVar4.f24426i, this.f24457Z);
                return;
            }
            for (int i12 = 0; i12 < this.f24530u0; i12++) {
                e eVar = this.f24529t0[i12];
                if (this.f24402w0 || eVar.c()) {
                    int i13 = this.f24401v0;
                    d dVar = d.f24429m;
                    if (((i13 == 0 || i13 == 1) && eVar.f24451T[0] == dVar && eVar.f24440I.f24424f != null && eVar.f24442K.f24424f != null) || ((i13 == 2 || i13 == 3) && eVar.f24451T[1] == dVar && eVar.f24441J.f24424f != null && eVar.f24443L.f24424f != null)) {
                        z6 = true;
                        break;
                    }
                }
            }
            z6 = false;
            if (!cVar2.g() && !cVar4.g()) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!cVar3.g() && !cVar5.g()) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!z6 && (((i8 = this.f24401v0) == 0 && z7) || ((i8 == 2 && z8) || ((i8 == 1 && z7) || (i8 == 3 && z8))))) {
                i6 = 5;
            } else {
                i6 = 4;
            }
            int i14 = 0;
            while (i14 < this.f24530u0) {
                e eVar2 = this.f24529t0[i14];
                if (this.f24402w0 || eVar2.c()) {
                    u.g k5 = cVar.k(eVar2.f24448Q[this.f24401v0]);
                    int i15 = this.f24401v0;
                    c cVar8 = eVar2.f24448Q[i15];
                    cVar8.f24426i = k5;
                    c cVar9 = cVar8.f24424f;
                    if (cVar9 != null && cVar9.f24423d == this) {
                        i7 = cVar8.g;
                    } else {
                        i7 = 0;
                    }
                    if (i15 != 0 && i15 != i9) {
                        u.g gVar = cVar7.f24426i;
                        int i16 = this.f24403x0 + i7;
                        C2144b l2 = cVar.l();
                        u.g m5 = cVar.m();
                        m5.f24230n = 0;
                        l2.b(gVar, k5, m5, i16);
                        cVar.c(l2);
                    } else {
                        u.g gVar2 = cVar7.f24426i;
                        int i17 = this.f24403x0 - i7;
                        C2144b l5 = cVar.l();
                        u.g m6 = cVar.m();
                        m6.f24230n = 0;
                        l5.c(gVar2, k5, m6, i17);
                        cVar.c(l5);
                    }
                    cVar.e(cVar7.f24426i, k5, this.f24403x0 + i7, i6);
                }
                i14++;
                i9 = 2;
            }
            int i18 = this.f24401v0;
            if (i18 == 0) {
                cVar.e(cVar4.f24426i, cVar2.f24426i, 0, 8);
                cVar.e(cVar2.f24426i, this.f24452U.f24442K.f24426i, 0, 4);
                cVar.e(cVar2.f24426i, this.f24452U.f24440I.f24426i, 0, 0);
                return;
            }
            if (i18 == 1) {
                cVar.e(cVar2.f24426i, cVar4.f24426i, 0, 8);
                cVar.e(cVar2.f24426i, this.f24452U.f24440I.f24426i, 0, 4);
                cVar.e(cVar2.f24426i, this.f24452U.f24442K.f24426i, 0, 0);
            } else if (i18 == 2) {
                cVar.e(cVar5.f24426i, cVar3.f24426i, 0, 8);
                cVar.e(cVar3.f24426i, this.f24452U.f24443L.f24426i, 0, 4);
                cVar.e(cVar3.f24426i, this.f24452U.f24441J.f24426i, 0, 0);
            } else if (i18 == 3) {
                cVar.e(cVar3.f24426i, cVar5.f24426i, 0, 8);
                cVar.e(cVar3.f24426i, this.f24452U.f24441J.f24426i, 0, 4);
                cVar.e(cVar3.f24426i, this.f24452U.f24443L.f24426i, 0, 0);
            }
        }
    }

    @Override // w.e
    public final boolean c() {
        return true;
    }

    @Override // w.i, w.e
    public final void f(e eVar, HashMap hashMap) {
        super.f(eVar, hashMap);
        C2173a c2173a = (C2173a) eVar;
        this.f24401v0 = c2173a.f24401v0;
        this.f24402w0 = c2173a.f24402w0;
        this.f24403x0 = c2173a.f24403x0;
    }

    @Override // w.e
    public final String toString() {
        String q5 = Up.q(new StringBuilder("[Barrier] "), this.f24474j0, " {");
        for (int i6 = 0; i6 < this.f24530u0; i6++) {
            e eVar = this.f24529t0[i6];
            if (i6 > 0) {
                q5 = Up.n(q5, ", ");
            }
            q5 = q5 + eVar.f24474j0;
        }
        return Up.n(q5, "}");
    }
}
