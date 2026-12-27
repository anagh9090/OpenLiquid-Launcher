package x;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k extends o {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f24976k = new int[2];

    public static void m(int[] iArr, int i6, int i7, int i8, int i9, float f6, int i10) {
        int i11 = i7 - i6;
        int i12 = i9 - i8;
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 == 1) {
                    iArr[0] = i11;
                    iArr[1] = (int) ((i11 * f6) + 0.5f);
                    return;
                }
                return;
            }
            iArr[0] = (int) ((i12 * f6) + 0.5f);
            iArr[1] = i12;
            return;
        }
        int i13 = (int) ((i12 * f6) + 0.5f);
        int i14 = (int) ((i11 / f6) + 0.5f);
        if (i13 <= i11) {
            iArr[0] = i13;
            iArr[1] = i12;
        } else if (i14 <= i12) {
            iArr[0] = i11;
            iArr[1] = i14;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0248, code lost:
    
        if (r8 != 1) goto L125;
     */
    @Override // x.InterfaceC2218d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(InterfaceC2218d interfaceC2218d) {
        float f6;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        float f7;
        float f8;
        float f9;
        int i6;
        if (u.f.a(this.f24993j) != 3) {
            g gVar = this.e;
            boolean z9 = gVar.f24971j;
            w.d dVar = w.d.f24429m;
            C2220f c2220f = this.f24991h;
            C2220f c2220f2 = this.f24992i;
            if (!z9 && this.f24989d == dVar) {
                w.e eVar = this.f24987b;
                int i7 = eVar.f24489r;
                if (i7 != 2) {
                    if (i7 == 3) {
                        int i8 = eVar.f24491s;
                        if (i8 != 0 && i8 != 3) {
                            int i9 = eVar.f24456Y;
                            if (i9 != -1) {
                                if (i9 != 0) {
                                    if (i9 != 1) {
                                        i6 = 0;
                                        gVar.d(i6);
                                    } else {
                                        f7 = eVar.e.e.g;
                                        f8 = eVar.f24455X;
                                    }
                                } else {
                                    f9 = eVar.e.e.g / eVar.f24455X;
                                    i6 = (int) (f9 + 0.5f);
                                    gVar.d(i6);
                                }
                            } else {
                                f7 = eVar.e.e.g;
                                f8 = eVar.f24455X;
                            }
                            f9 = f7 * f8;
                            i6 = (int) (f9 + 0.5f);
                            gVar.d(i6);
                        } else {
                            m mVar = eVar.e;
                            C2220f c2220f3 = mVar.f24991h;
                            C2220f c2220f4 = mVar.f24992i;
                            if (eVar.f24440I.f24424f != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (eVar.f24441J.f24424f != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (eVar.f24442K.f24424f != null) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (eVar.f24443L.f24424f != null) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            f6 = 0.5f;
                            int i10 = eVar.f24456Y;
                            if (z5 && z6 && z7 && z8) {
                                float f10 = eVar.f24455X;
                                boolean z10 = c2220f3.f24971j;
                                int[] iArr = f24976k;
                                if (z10 && c2220f4.f24971j) {
                                    if (c2220f.f24966c && c2220f2.f24966c) {
                                        m(iArr, ((C2220f) c2220f.f24973l.get(0)).g + c2220f.f24968f, ((C2220f) c2220f2.f24973l.get(0)).g - c2220f2.f24968f, c2220f3.g + c2220f3.f24968f, c2220f4.g - c2220f4.f24968f, f10, i10);
                                        gVar.d(iArr[0]);
                                        this.f24987b.e.e.d(iArr[1]);
                                        return;
                                    }
                                    return;
                                }
                                boolean z11 = c2220f.f24971j;
                                ArrayList arrayList = c2220f3.f24973l;
                                if (z11 && c2220f2.f24971j) {
                                    if (c2220f3.f24966c && c2220f4.f24966c) {
                                        m(iArr, c2220f.g + c2220f.f24968f, c2220f2.g - c2220f2.f24968f, ((C2220f) arrayList.get(0)).g + c2220f3.f24968f, ((C2220f) c2220f4.f24973l.get(0)).g - c2220f4.f24968f, f10, i10);
                                        gVar.d(iArr[0]);
                                        this.f24987b.e.e.d(iArr[1]);
                                    } else {
                                        return;
                                    }
                                }
                                if (c2220f.f24966c && c2220f2.f24966c && c2220f3.f24966c && c2220f4.f24966c) {
                                    m(iArr, ((C2220f) c2220f.f24973l.get(0)).g + c2220f.f24968f, ((C2220f) c2220f2.f24973l.get(0)).g - c2220f2.f24968f, ((C2220f) arrayList.get(0)).g + c2220f3.f24968f, ((C2220f) c2220f4.f24973l.get(0)).g - c2220f4.f24968f, f10, i10);
                                    gVar.d(iArr[0]);
                                    this.f24987b.e.e.d(iArr[1]);
                                } else {
                                    return;
                                }
                            } else if (z5 && z7) {
                                if (c2220f.f24966c && c2220f2.f24966c) {
                                    float f11 = eVar.f24455X;
                                    int i11 = ((C2220f) c2220f.f24973l.get(0)).g + c2220f.f24968f;
                                    int i12 = ((C2220f) c2220f2.f24973l.get(0)).g - c2220f2.f24968f;
                                    if (i10 != -1 && i10 != 0) {
                                        if (i10 == 1) {
                                            int g = g(i12 - i11, 0);
                                            int i13 = (int) ((g / f11) + 0.5f);
                                            int g5 = g(i13, 1);
                                            if (i13 != g5) {
                                                g = (int) ((g5 * f11) + 0.5f);
                                            }
                                            gVar.d(g);
                                            this.f24987b.e.e.d(g5);
                                        }
                                    } else {
                                        int g6 = g(i12 - i11, 0);
                                        int i14 = (int) ((g6 * f11) + 0.5f);
                                        int g7 = g(i14, 1);
                                        if (i14 != g7) {
                                            g6 = (int) ((g7 / f11) + 0.5f);
                                        }
                                        gVar.d(g6);
                                        this.f24987b.e.e.d(g7);
                                    }
                                } else {
                                    return;
                                }
                            } else if (z6 && z8) {
                                if (c2220f3.f24966c && c2220f4.f24966c) {
                                    float f12 = eVar.f24455X;
                                    int i15 = ((C2220f) c2220f3.f24973l.get(0)).g + c2220f3.f24968f;
                                    int i16 = ((C2220f) c2220f4.f24973l.get(0)).g - c2220f4.f24968f;
                                    if (i10 != -1) {
                                        if (i10 == 0) {
                                            int g8 = g(i16 - i15, 1);
                                            int i17 = (int) ((g8 * f12) + 0.5f);
                                            int g9 = g(i17, 0);
                                            if (i17 != g9) {
                                                g8 = (int) ((g9 / f12) + 0.5f);
                                            }
                                            gVar.d(g9);
                                            this.f24987b.e.e.d(g8);
                                        }
                                    }
                                    int g10 = g(i16 - i15, 1);
                                    int i18 = (int) ((g10 / f12) + 0.5f);
                                    int g11 = g(i18, 0);
                                    if (i18 != g11) {
                                        g10 = (int) ((g11 * f12) + 0.5f);
                                    }
                                    gVar.d(g11);
                                    this.f24987b.e.e.d(g10);
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    f6 = 0.5f;
                    w.e eVar2 = eVar.f24452U;
                    if (eVar2 != null) {
                        if (eVar2.f24464d.e.f24971j) {
                            gVar.d((int) ((r3.g * eVar.f24496w) + 0.5f));
                        }
                    }
                }
                if (!c2220f.f24966c && c2220f2.f24966c) {
                    if (!c2220f.f24971j || !c2220f2.f24971j || !gVar.f24971j) {
                        if (!gVar.f24971j && this.f24989d == dVar) {
                            w.e eVar3 = this.f24987b;
                            if (eVar3.f24489r == 0 && !eVar3.x()) {
                                C2220f c2220f5 = (C2220f) c2220f.f24973l.get(0);
                                C2220f c2220f6 = (C2220f) c2220f2.f24973l.get(0);
                                int i19 = c2220f5.g + c2220f.f24968f;
                                int i20 = c2220f6.g + c2220f2.f24968f;
                                c2220f.d(i19);
                                c2220f2.d(i20);
                                gVar.d(i20 - i19);
                                return;
                            }
                        }
                        if (!gVar.f24971j && this.f24989d == dVar && this.f24986a == 1 && c2220f.f24973l.size() > 0 && c2220f2.f24973l.size() > 0) {
                            C2220f c2220f7 = (C2220f) c2220f.f24973l.get(0);
                            int min = Math.min((((C2220f) c2220f2.f24973l.get(0)).g + c2220f2.f24968f) - (c2220f7.g + c2220f.f24968f), gVar.f24974m);
                            w.e eVar4 = this.f24987b;
                            int i21 = eVar4.f24495v;
                            int max = Math.max(eVar4.f24494u, min);
                            if (i21 > 0) {
                                max = Math.min(i21, max);
                            }
                            gVar.d(max);
                        }
                        if (gVar.f24971j) {
                            C2220f c2220f8 = (C2220f) c2220f.f24973l.get(0);
                            C2220f c2220f9 = (C2220f) c2220f2.f24973l.get(0);
                            int i22 = c2220f8.g;
                            int i23 = c2220f.f24968f + i22;
                            int i24 = c2220f9.g;
                            int i25 = c2220f2.f24968f + i24;
                            float f13 = this.f24987b.f24466e0;
                            if (c2220f8 == c2220f9) {
                                f13 = 0.5f;
                            } else {
                                i22 = i23;
                                i24 = i25;
                            }
                            c2220f.d((int) ((((i24 - i22) - gVar.g) * f13) + i22 + f6));
                            c2220f2.d(c2220f.g + gVar.g);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            f6 = 0.5f;
            if (!c2220f.f24966c) {
                return;
            } else {
                return;
            }
        }
        w.e eVar5 = this.f24987b;
        l(eVar5.f24440I, eVar5.f24442K, 0);
    }

    @Override // x.o
    public final void d() {
        w.e eVar;
        w.e eVar2;
        w.d dVar;
        w.e eVar3;
        w.e eVar4;
        w.d dVar2;
        w.e eVar5 = this.f24987b;
        boolean z5 = eVar5.f24458a;
        g gVar = this.e;
        if (z5) {
            gVar.d(eVar5.q());
        }
        boolean z6 = gVar.f24971j;
        w.d dVar3 = w.d.f24430n;
        w.d dVar4 = w.d.f24429m;
        w.d dVar5 = w.d.f24427k;
        C2220f c2220f = this.f24992i;
        C2220f c2220f2 = this.f24991h;
        if (!z6) {
            w.e eVar6 = this.f24987b;
            w.d dVar6 = eVar6.f24451T[0];
            this.f24989d = dVar6;
            if (dVar6 != dVar4) {
                if (dVar6 == dVar3 && (eVar4 = eVar6.f24452U) != null && ((dVar2 = eVar4.f24451T[0]) == dVar5 || dVar2 == dVar3)) {
                    int q5 = (eVar4.q() - this.f24987b.f24440I.e()) - this.f24987b.f24442K.e();
                    o.b(c2220f2, eVar4.f24464d.f24991h, this.f24987b.f24440I.e());
                    o.b(c2220f, eVar4.f24464d.f24992i, -this.f24987b.f24442K.e());
                    gVar.d(q5);
                    return;
                }
                if (dVar6 == dVar5) {
                    gVar.d(eVar6.q());
                }
            }
        } else if (this.f24989d == dVar3 && (eVar2 = (eVar = this.f24987b).f24452U) != null && ((dVar = eVar2.f24451T[0]) == dVar5 || dVar == dVar3)) {
            o.b(c2220f2, eVar2.f24464d.f24991h, eVar.f24440I.e());
            o.b(c2220f, eVar2.f24464d.f24992i, -this.f24987b.f24442K.e());
            return;
        }
        if (gVar.f24971j) {
            w.e eVar7 = this.f24987b;
            if (eVar7.f24458a) {
                w.c[] cVarArr = eVar7.f24448Q;
                w.c cVar = cVarArr[0];
                w.c cVar2 = cVar.f24424f;
                if (cVar2 != null && cVarArr[1].f24424f != null) {
                    if (eVar7.x()) {
                        c2220f2.f24968f = this.f24987b.f24448Q[0].e();
                        c2220f.f24968f = -this.f24987b.f24448Q[1].e();
                        return;
                    }
                    C2220f h6 = o.h(this.f24987b.f24448Q[0]);
                    if (h6 != null) {
                        o.b(c2220f2, h6, this.f24987b.f24448Q[0].e());
                    }
                    C2220f h7 = o.h(this.f24987b.f24448Q[1]);
                    if (h7 != null) {
                        o.b(c2220f, h7, -this.f24987b.f24448Q[1].e());
                    }
                    c2220f2.f24965b = true;
                    c2220f.f24965b = true;
                    return;
                }
                if (cVar2 != null) {
                    C2220f h8 = o.h(cVar);
                    if (h8 != null) {
                        o.b(c2220f2, h8, this.f24987b.f24448Q[0].e());
                        o.b(c2220f, c2220f2, gVar.g);
                        return;
                    }
                    return;
                }
                w.c cVar3 = cVarArr[1];
                if (cVar3.f24424f != null) {
                    C2220f h9 = o.h(cVar3);
                    if (h9 != null) {
                        o.b(c2220f, h9, -this.f24987b.f24448Q[1].e());
                        o.b(c2220f2, c2220f, -gVar.g);
                        return;
                    }
                    return;
                }
                if (!(eVar7 instanceof w.i) && eVar7.f24452U != null && eVar7.i(7).f24424f == null) {
                    w.e eVar8 = this.f24987b;
                    o.b(c2220f2, eVar8.f24452U.f24464d.f24991h, eVar8.r());
                    o.b(c2220f, c2220f2, gVar.g);
                    return;
                }
                return;
            }
        }
        if (this.f24989d == dVar4) {
            w.e eVar9 = this.f24987b;
            int i6 = eVar9.f24489r;
            if (i6 != 2) {
                if (i6 == 3) {
                    if (eVar9.f24491s == 3) {
                        c2220f2.f24964a = this;
                        c2220f.f24964a = this;
                        m mVar = eVar9.e;
                        mVar.f24991h.f24964a = this;
                        mVar.f24992i.f24964a = this;
                        gVar.f24964a = this;
                        if (eVar9.y()) {
                            gVar.f24973l.add(this.f24987b.e.e);
                            this.f24987b.e.e.f24972k.add(gVar);
                            m mVar2 = this.f24987b.e;
                            mVar2.e.f24964a = this;
                            gVar.f24973l.add(mVar2.f24991h);
                            gVar.f24973l.add(this.f24987b.e.f24992i);
                            this.f24987b.e.f24991h.f24972k.add(gVar);
                            this.f24987b.e.f24992i.f24972k.add(gVar);
                        } else if (this.f24987b.x()) {
                            this.f24987b.e.e.f24973l.add(gVar);
                            gVar.f24972k.add(this.f24987b.e.e);
                        } else {
                            this.f24987b.e.e.f24973l.add(gVar);
                        }
                    } else {
                        g gVar2 = eVar9.e.e;
                        gVar.f24973l.add(gVar2);
                        gVar2.f24972k.add(gVar);
                        this.f24987b.e.f24991h.f24972k.add(gVar);
                        this.f24987b.e.f24992i.f24972k.add(gVar);
                        gVar.f24965b = true;
                        gVar.f24972k.add(c2220f2);
                        gVar.f24972k.add(c2220f);
                        c2220f2.f24973l.add(gVar);
                        c2220f.f24973l.add(gVar);
                    }
                }
            } else {
                w.e eVar10 = eVar9.f24452U;
                if (eVar10 != null) {
                    g gVar3 = eVar10.e.e;
                    gVar.f24973l.add(gVar3);
                    gVar3.f24972k.add(gVar);
                    gVar.f24965b = true;
                    gVar.f24972k.add(c2220f2);
                    gVar.f24972k.add(c2220f);
                }
            }
        }
        w.e eVar11 = this.f24987b;
        w.c[] cVarArr2 = eVar11.f24448Q;
        w.c cVar4 = cVarArr2[0];
        w.c cVar5 = cVar4.f24424f;
        if (cVar5 != null && cVarArr2[1].f24424f != null) {
            if (eVar11.x()) {
                c2220f2.f24968f = this.f24987b.f24448Q[0].e();
                c2220f.f24968f = -this.f24987b.f24448Q[1].e();
                return;
            }
            C2220f h10 = o.h(this.f24987b.f24448Q[0]);
            C2220f h11 = o.h(this.f24987b.f24448Q[1]);
            if (h10 != null) {
                h10.b(this);
            }
            if (h11 != null) {
                h11.b(this);
            }
            this.f24993j = 4;
            return;
        }
        if (cVar5 != null) {
            C2220f h12 = o.h(cVar4);
            if (h12 != null) {
                o.b(c2220f2, h12, this.f24987b.f24448Q[0].e());
                c(c2220f, c2220f2, 1, gVar);
                return;
            }
            return;
        }
        w.c cVar6 = cVarArr2[1];
        if (cVar6.f24424f != null) {
            C2220f h13 = o.h(cVar6);
            if (h13 != null) {
                o.b(c2220f, h13, -this.f24987b.f24448Q[1].e());
                c(c2220f2, c2220f, -1, gVar);
                return;
            }
            return;
        }
        if (!(eVar11 instanceof w.i) && (eVar3 = eVar11.f24452U) != null) {
            o.b(c2220f2, eVar3.f24464d.f24991h, eVar11.r());
            c(c2220f, c2220f2, 1, gVar);
        }
    }

    @Override // x.o
    public final void e() {
        C2220f c2220f = this.f24991h;
        if (c2220f.f24971j) {
            this.f24987b.f24457Z = c2220f.g;
        }
    }

    @Override // x.o
    public final void f() {
        this.f24988c = null;
        this.f24991h.c();
        this.f24992i.c();
        this.e.c();
        this.g = false;
    }

    @Override // x.o
    public final boolean k() {
        if (this.f24989d != w.d.f24429m || this.f24987b.f24489r == 0) {
            return true;
        }
        return false;
    }

    public final void n() {
        this.g = false;
        C2220f c2220f = this.f24991h;
        c2220f.c();
        c2220f.f24971j = false;
        C2220f c2220f2 = this.f24992i;
        c2220f2.c();
        c2220f2.f24971j = false;
        this.e.f24971j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f24987b.f24474j0;
    }
}
