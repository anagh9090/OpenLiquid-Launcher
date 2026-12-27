package x;

/* loaded from: classes.dex */
public final class m extends o {

    /* renamed from: k, reason: collision with root package name */
    public C2220f f24979k;

    /* renamed from: l, reason: collision with root package name */
    public C2215a f24980l;

    @Override // x.InterfaceC2218d
    public final void a(InterfaceC2218d interfaceC2218d) {
        float f6;
        float f7;
        float f8;
        int i6;
        if (u.f.a(this.f24993j) != 3) {
            g gVar = this.e;
            boolean z5 = gVar.f24966c;
            w.d dVar = w.d.f24429m;
            if (z5 && !gVar.f24971j && this.f24989d == dVar) {
                w.e eVar = this.f24987b;
                int i7 = eVar.f24491s;
                if (i7 != 2) {
                    if (i7 == 3) {
                        g gVar2 = eVar.f24464d.e;
                        if (gVar2.f24971j) {
                            int i8 = eVar.f24456Y;
                            if (i8 != -1) {
                                if (i8 != 0) {
                                    if (i8 != 1) {
                                        i6 = 0;
                                        gVar.d(i6);
                                    } else {
                                        f6 = gVar2.g;
                                        f7 = eVar.f24455X;
                                    }
                                } else {
                                    f8 = gVar2.g * eVar.f24455X;
                                    i6 = (int) (f8 + 0.5f);
                                    gVar.d(i6);
                                }
                            } else {
                                f6 = gVar2.g;
                                f7 = eVar.f24455X;
                            }
                            f8 = f6 / f7;
                            i6 = (int) (f8 + 0.5f);
                            gVar.d(i6);
                        }
                    }
                } else {
                    w.e eVar2 = eVar.f24452U;
                    if (eVar2 != null) {
                        if (eVar2.e.e.f24971j) {
                            gVar.d((int) ((r1.g * eVar.f24499z) + 0.5f));
                        }
                    }
                }
            }
            C2220f c2220f = this.f24991h;
            if (c2220f.f24966c) {
                C2220f c2220f2 = this.f24992i;
                if (c2220f2.f24966c) {
                    if (!c2220f.f24971j || !c2220f2.f24971j || !gVar.f24971j) {
                        if (!gVar.f24971j && this.f24989d == dVar) {
                            w.e eVar3 = this.f24987b;
                            if (eVar3.f24489r == 0 && !eVar3.y()) {
                                C2220f c2220f3 = (C2220f) c2220f.f24973l.get(0);
                                C2220f c2220f4 = (C2220f) c2220f2.f24973l.get(0);
                                int i9 = c2220f3.g + c2220f.f24968f;
                                int i10 = c2220f4.g + c2220f2.f24968f;
                                c2220f.d(i9);
                                c2220f2.d(i10);
                                gVar.d(i10 - i9);
                                return;
                            }
                        }
                        if (!gVar.f24971j && this.f24989d == dVar && this.f24986a == 1 && c2220f.f24973l.size() > 0 && c2220f2.f24973l.size() > 0) {
                            C2220f c2220f5 = (C2220f) c2220f.f24973l.get(0);
                            int i11 = (((C2220f) c2220f2.f24973l.get(0)).g + c2220f2.f24968f) - (c2220f5.g + c2220f.f24968f);
                            int i12 = gVar.f24974m;
                            if (i11 < i12) {
                                gVar.d(i11);
                            } else {
                                gVar.d(i12);
                            }
                        }
                        if (gVar.f24971j && c2220f.f24973l.size() > 0 && c2220f2.f24973l.size() > 0) {
                            C2220f c2220f6 = (C2220f) c2220f.f24973l.get(0);
                            C2220f c2220f7 = (C2220f) c2220f2.f24973l.get(0);
                            int i13 = c2220f6.g;
                            int i14 = c2220f.f24968f + i13;
                            int i15 = c2220f7.g;
                            int i16 = c2220f2.f24968f + i15;
                            float f9 = this.f24987b.f0;
                            if (c2220f6 == c2220f7) {
                                f9 = 0.5f;
                            } else {
                                i13 = i14;
                                i15 = i16;
                            }
                            c2220f.d((int) ((((i15 - i13) - gVar.g) * f9) + i13 + 0.5f));
                            c2220f2.d(c2220f.g + gVar.g);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        w.e eVar4 = this.f24987b;
        l(eVar4.f24441J, eVar4.f24443L, 1);
    }

    /* JADX WARN: Type inference failed for: r0v124, types: [x.g, x.a] */
    @Override // x.o
    public final void d() {
        w.e eVar;
        w.e eVar2;
        w.e eVar3;
        w.e eVar4;
        w.e eVar5 = this.f24987b;
        boolean z5 = eVar5.f24458a;
        g gVar = this.e;
        if (z5) {
            gVar.d(eVar5.k());
        }
        boolean z6 = gVar.f24971j;
        w.d dVar = w.d.f24430n;
        w.d dVar2 = w.d.f24427k;
        w.d dVar3 = w.d.f24429m;
        C2220f c2220f = this.f24992i;
        C2220f c2220f2 = this.f24991h;
        if (!z6) {
            w.e eVar6 = this.f24987b;
            this.f24989d = eVar6.f24451T[1];
            if (eVar6.f24436E) {
                this.f24980l = new g(this);
            }
            w.d dVar4 = this.f24989d;
            if (dVar4 != dVar3) {
                if (dVar4 == dVar && (eVar4 = this.f24987b.f24452U) != null && eVar4.f24451T[1] == dVar2) {
                    int k5 = (eVar4.k() - this.f24987b.f24441J.e()) - this.f24987b.f24443L.e();
                    o.b(c2220f2, eVar4.e.f24991h, this.f24987b.f24441J.e());
                    o.b(c2220f, eVar4.e.f24992i, -this.f24987b.f24443L.e());
                    gVar.d(k5);
                    return;
                }
                if (dVar4 == dVar2) {
                    gVar.d(this.f24987b.k());
                }
            }
        } else if (this.f24989d == dVar && (eVar2 = (eVar = this.f24987b).f24452U) != null && eVar2.f24451T[1] == dVar2) {
            o.b(c2220f2, eVar2.e.f24991h, eVar.f24441J.e());
            o.b(c2220f, eVar2.e.f24992i, -this.f24987b.f24443L.e());
            return;
        }
        boolean z7 = gVar.f24971j;
        C2220f c2220f3 = this.f24979k;
        if (z7) {
            w.e eVar7 = this.f24987b;
            if (eVar7.f24458a) {
                w.c[] cVarArr = eVar7.f24448Q;
                w.c cVar = cVarArr[2];
                w.c cVar2 = cVar.f24424f;
                if (cVar2 != null && cVarArr[3].f24424f != null) {
                    if (eVar7.y()) {
                        c2220f2.f24968f = this.f24987b.f24448Q[2].e();
                        c2220f.f24968f = -this.f24987b.f24448Q[3].e();
                    } else {
                        C2220f h6 = o.h(this.f24987b.f24448Q[2]);
                        if (h6 != null) {
                            o.b(c2220f2, h6, this.f24987b.f24448Q[2].e());
                        }
                        C2220f h7 = o.h(this.f24987b.f24448Q[3]);
                        if (h7 != null) {
                            o.b(c2220f, h7, -this.f24987b.f24448Q[3].e());
                        }
                        c2220f2.f24965b = true;
                        c2220f.f24965b = true;
                    }
                    w.e eVar8 = this.f24987b;
                    if (eVar8.f24436E) {
                        o.b(c2220f3, c2220f2, eVar8.f24461b0);
                        return;
                    }
                    return;
                }
                if (cVar2 != null) {
                    C2220f h8 = o.h(cVar);
                    if (h8 != null) {
                        o.b(c2220f2, h8, this.f24987b.f24448Q[2].e());
                        o.b(c2220f, c2220f2, gVar.g);
                        w.e eVar9 = this.f24987b;
                        if (eVar9.f24436E) {
                            o.b(c2220f3, c2220f2, eVar9.f24461b0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                w.c cVar3 = cVarArr[3];
                if (cVar3.f24424f != null) {
                    C2220f h9 = o.h(cVar3);
                    if (h9 != null) {
                        o.b(c2220f, h9, -this.f24987b.f24448Q[3].e());
                        o.b(c2220f2, c2220f, -gVar.g);
                    }
                    w.e eVar10 = this.f24987b;
                    if (eVar10.f24436E) {
                        o.b(c2220f3, c2220f2, eVar10.f24461b0);
                        return;
                    }
                    return;
                }
                w.c cVar4 = cVarArr[4];
                if (cVar4.f24424f != null) {
                    C2220f h10 = o.h(cVar4);
                    if (h10 != null) {
                        o.b(c2220f3, h10, 0);
                        o.b(c2220f2, c2220f3, -this.f24987b.f24461b0);
                        o.b(c2220f, c2220f2, gVar.g);
                        return;
                    }
                    return;
                }
                if (!(eVar7 instanceof w.i) && eVar7.f24452U != null && eVar7.i(7).f24424f == null) {
                    w.e eVar11 = this.f24987b;
                    o.b(c2220f2, eVar11.f24452U.e.f24991h, eVar11.s());
                    o.b(c2220f, c2220f2, gVar.g);
                    w.e eVar12 = this.f24987b;
                    if (eVar12.f24436E) {
                        o.b(c2220f3, c2220f2, eVar12.f24461b0);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (!z7 && this.f24989d == dVar3) {
            w.e eVar13 = this.f24987b;
            int i6 = eVar13.f24491s;
            if (i6 != 2) {
                if (i6 == 3 && !eVar13.y()) {
                    w.e eVar14 = this.f24987b;
                    if (eVar14.f24489r != 3) {
                        g gVar2 = eVar14.f24464d.e;
                        gVar.f24973l.add(gVar2);
                        gVar2.f24972k.add(gVar);
                        gVar.f24965b = true;
                        gVar.f24972k.add(c2220f2);
                        gVar.f24972k.add(c2220f);
                    }
                }
            } else {
                w.e eVar15 = eVar13.f24452U;
                if (eVar15 != null) {
                    g gVar3 = eVar15.e.e;
                    gVar.f24973l.add(gVar3);
                    gVar3.f24972k.add(gVar);
                    gVar.f24965b = true;
                    gVar.f24972k.add(c2220f2);
                    gVar.f24972k.add(c2220f);
                }
            }
        } else {
            gVar.b(this);
        }
        w.e eVar16 = this.f24987b;
        w.c[] cVarArr2 = eVar16.f24448Q;
        w.c cVar5 = cVarArr2[2];
        w.c cVar6 = cVar5.f24424f;
        if (cVar6 != null && cVarArr2[3].f24424f != null) {
            if (eVar16.y()) {
                c2220f2.f24968f = this.f24987b.f24448Q[2].e();
                c2220f.f24968f = -this.f24987b.f24448Q[3].e();
            } else {
                C2220f h11 = o.h(this.f24987b.f24448Q[2]);
                C2220f h12 = o.h(this.f24987b.f24448Q[3]);
                if (h11 != null) {
                    h11.b(this);
                }
                if (h12 != null) {
                    h12.b(this);
                }
                this.f24993j = 4;
            }
            if (this.f24987b.f24436E) {
                c(c2220f3, c2220f2, 1, this.f24980l);
            }
        } else if (cVar6 != null) {
            C2220f h13 = o.h(cVar5);
            if (h13 != null) {
                o.b(c2220f2, h13, this.f24987b.f24448Q[2].e());
                c(c2220f, c2220f2, 1, gVar);
                if (this.f24987b.f24436E) {
                    c(c2220f3, c2220f2, 1, this.f24980l);
                }
                if (this.f24989d == dVar3) {
                    w.e eVar17 = this.f24987b;
                    if (eVar17.f24455X > 0.0f) {
                        k kVar = eVar17.f24464d;
                        if (kVar.f24989d == dVar3) {
                            kVar.e.f24972k.add(gVar);
                            gVar.f24973l.add(this.f24987b.f24464d.e);
                            gVar.f24964a = this;
                        }
                    }
                }
            }
        } else {
            w.c cVar7 = cVarArr2[3];
            if (cVar7.f24424f != null) {
                C2220f h14 = o.h(cVar7);
                if (h14 != null) {
                    o.b(c2220f, h14, -this.f24987b.f24448Q[3].e());
                    c(c2220f2, c2220f, -1, gVar);
                    if (this.f24987b.f24436E) {
                        c(c2220f3, c2220f2, 1, this.f24980l);
                    }
                }
            } else {
                w.c cVar8 = cVarArr2[4];
                if (cVar8.f24424f != null) {
                    C2220f h15 = o.h(cVar8);
                    if (h15 != null) {
                        o.b(c2220f3, h15, 0);
                        c(c2220f2, c2220f3, -1, this.f24980l);
                        c(c2220f, c2220f2, 1, gVar);
                    }
                } else if (!(eVar16 instanceof w.i) && (eVar3 = eVar16.f24452U) != null) {
                    o.b(c2220f2, eVar3.e.f24991h, eVar16.s());
                    c(c2220f, c2220f2, 1, gVar);
                    if (this.f24987b.f24436E) {
                        c(c2220f3, c2220f2, 1, this.f24980l);
                    }
                    if (this.f24989d == dVar3) {
                        w.e eVar18 = this.f24987b;
                        if (eVar18.f24455X > 0.0f) {
                            k kVar2 = eVar18.f24464d;
                            if (kVar2.f24989d == dVar3) {
                                kVar2.e.f24972k.add(gVar);
                                gVar.f24973l.add(this.f24987b.f24464d.e);
                                gVar.f24964a = this;
                            }
                        }
                    }
                }
            }
        }
        if (gVar.f24973l.size() == 0) {
            gVar.f24966c = true;
        }
    }

    @Override // x.o
    public final void e() {
        C2220f c2220f = this.f24991h;
        if (c2220f.f24971j) {
            this.f24987b.f24459a0 = c2220f.g;
        }
    }

    @Override // x.o
    public final void f() {
        this.f24988c = null;
        this.f24991h.c();
        this.f24992i.c();
        this.f24979k.c();
        this.e.c();
        this.g = false;
    }

    @Override // x.o
    public final boolean k() {
        if (this.f24989d != w.d.f24429m || this.f24987b.f24491s == 0) {
            return true;
        }
        return false;
    }

    public final void m() {
        this.g = false;
        C2220f c2220f = this.f24991h;
        c2220f.c();
        c2220f.f24971j = false;
        C2220f c2220f2 = this.f24992i;
        c2220f2.c();
        c2220f2.f24971j = false;
        C2220f c2220f3 = this.f24979k;
        c2220f3.c();
        c2220f3.f24971j = false;
        this.e.f24971j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f24987b.f24474j0;
    }
}
