package x;

import java.util.ArrayList;
import java.util.HashSet;
import w3.a0;

/* renamed from: x.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2219e {

    /* renamed from: a, reason: collision with root package name */
    public w.f f24958a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f24959b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f24960c;

    /* renamed from: d, reason: collision with root package name */
    public w.f f24961d;
    public ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.constraintlayout.widget.e f24962f;
    public C2216b g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f24963h;

    /* JADX WARN: Type inference failed for: r13v2, types: [x.l, java.lang.Object] */
    public final void a(C2220f c2220f, int i6, ArrayList arrayList, l lVar) {
        o oVar = c2220f.f24967d;
        if (oVar.f24988c == null) {
            w.f fVar = this.f24958a;
            if (oVar != fVar.f24464d) {
                l lVar2 = lVar;
                if (oVar != fVar.e) {
                    if (lVar == null) {
                        ?? obj = new Object();
                        obj.f24977a = null;
                        obj.f24978b = new ArrayList();
                        obj.f24977a = oVar;
                        arrayList.add(obj);
                        lVar2 = obj;
                    }
                    oVar.f24988c = lVar2;
                    lVar2.f24978b.add(oVar);
                    C2220f c2220f2 = oVar.f24991h;
                    ArrayList arrayList2 = c2220f2.f24972k;
                    int size = arrayList2.size();
                    int i7 = 0;
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj2 = arrayList2.get(i8);
                        i8++;
                        InterfaceC2218d interfaceC2218d = (InterfaceC2218d) obj2;
                        if (interfaceC2218d instanceof C2220f) {
                            a((C2220f) interfaceC2218d, i6, arrayList, lVar2);
                        }
                    }
                    C2220f c2220f3 = oVar.f24992i;
                    ArrayList arrayList3 = c2220f3.f24972k;
                    int size2 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj3 = arrayList3.get(i9);
                        i9++;
                        InterfaceC2218d interfaceC2218d2 = (InterfaceC2218d) obj3;
                        if (interfaceC2218d2 instanceof C2220f) {
                            a((C2220f) interfaceC2218d2, i6, arrayList, lVar2);
                        }
                    }
                    if (i6 == 1 && (oVar instanceof m)) {
                        ArrayList arrayList4 = ((m) oVar).f24979k.f24972k;
                        int size3 = arrayList4.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj4 = arrayList4.get(i10);
                            i10++;
                            InterfaceC2218d interfaceC2218d3 = (InterfaceC2218d) obj4;
                            if (interfaceC2218d3 instanceof C2220f) {
                                a((C2220f) interfaceC2218d3, i6, arrayList, lVar2);
                            }
                        }
                    }
                    ArrayList arrayList5 = c2220f2.f24973l;
                    int size4 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj5 = arrayList5.get(i11);
                        i11++;
                        a((C2220f) obj5, i6, arrayList, lVar2);
                    }
                    ArrayList arrayList6 = c2220f3.f24973l;
                    int size5 = arrayList6.size();
                    int i12 = 0;
                    while (i12 < size5) {
                        Object obj6 = arrayList6.get(i12);
                        i12++;
                        a((C2220f) obj6, i6, arrayList, lVar2);
                    }
                    if (i6 == 1 && (oVar instanceof m)) {
                        ArrayList arrayList7 = ((m) oVar).f24979k.f24973l;
                        int size6 = arrayList7.size();
                        while (i7 < size6) {
                            Object obj7 = arrayList7.get(i7);
                            i7++;
                            a((C2220f) obj7, i6, arrayList, lVar2);
                        }
                    }
                }
            }
        }
    }

    public final void b(w.f fVar) {
        int i6;
        w.d dVar;
        w.d dVar2;
        w.c[] cVarArr;
        w.d dVar3;
        w.d dVar4;
        w.d dVar5;
        ArrayList arrayList = fVar.f24515t0;
        int size = arrayList.size();
        char c6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            w.e eVar = (w.e) obj;
            w.d[] dVarArr = eVar.f24451T;
            w.d dVar6 = dVarArr[c6];
            w.d dVar7 = dVarArr[1];
            if (eVar.f24470h0 == 8) {
                eVar.f24458a = true;
            } else {
                float f6 = eVar.f24496w;
                w.d dVar8 = w.d.f24429m;
                if (f6 < 1.0f && dVar6 == dVar8) {
                    eVar.f24489r = 2;
                }
                float f7 = eVar.f24499z;
                if (f7 < 1.0f && dVar7 == dVar8) {
                    eVar.f24491s = 2;
                }
                float f8 = eVar.f24455X;
                w.d dVar9 = w.d.f24428l;
                w.d dVar10 = w.d.f24427k;
                if (f8 > 0.0f) {
                    if (dVar6 == dVar8 && (dVar7 == dVar9 || dVar7 == dVar10)) {
                        eVar.f24489r = 3;
                    } else if (dVar7 == dVar8 && (dVar6 == dVar9 || dVar6 == dVar10)) {
                        eVar.f24491s = 3;
                    } else if (dVar6 == dVar8 && dVar7 == dVar8) {
                        if (eVar.f24489r == 0) {
                            eVar.f24489r = 3;
                        }
                        if (eVar.f24491s == 0) {
                            eVar.f24491s = 3;
                        }
                    }
                }
                w.c cVar = eVar.f24442K;
                w.c cVar2 = eVar.f24440I;
                if (dVar6 == dVar8 && eVar.f24489r == 1 && (cVar2.f24424f == null || cVar.f24424f == null)) {
                    dVar6 = dVar9;
                }
                w.c cVar3 = eVar.f24443L;
                w.c cVar4 = eVar.f24441J;
                ArrayList arrayList2 = arrayList;
                if (dVar7 == dVar8) {
                    i6 = size;
                    if (eVar.f24491s == 1 && (cVar4.f24424f == null || cVar3.f24424f == null)) {
                        dVar7 = dVar9;
                    }
                } else {
                    i6 = size;
                }
                k kVar = eVar.f24464d;
                kVar.f24989d = dVar6;
                int i8 = eVar.f24489r;
                kVar.f24986a = i8;
                m mVar = eVar.e;
                mVar.f24989d = dVar7;
                int i9 = eVar.f24491s;
                mVar.f24986a = i9;
                w.d dVar11 = w.d.f24430n;
                if ((dVar6 == dVar11 || dVar6 == dVar10 || dVar6 == dVar9) && (dVar7 == dVar11 || dVar7 == dVar10 || dVar7 == dVar9)) {
                    w.d dVar12 = dVar6;
                    int q5 = eVar.q();
                    if (dVar12 == dVar11) {
                        q5 = (fVar.q() - cVar2.g) - cVar.g;
                        dVar12 = dVar10;
                    }
                    int i10 = q5;
                    int k5 = eVar.k();
                    if (dVar7 == dVar11) {
                        k5 = (fVar.k() - cVar4.g) - cVar3.g;
                        dVar = dVar10;
                    } else {
                        dVar = dVar7;
                    }
                    f(eVar, dVar12, i10, dVar, k5);
                    eVar.f24464d.e.d(eVar.q());
                    eVar.e.e.d(eVar.k());
                    eVar.f24458a = true;
                } else {
                    w.c[] cVarArr2 = eVar.f24448Q;
                    if (dVar6 != dVar8 || (dVar7 != dVar9 && dVar7 != dVar10)) {
                        dVar2 = dVar7;
                        cVarArr = cVarArr2;
                        dVar3 = dVar10;
                    } else if (i8 == 3) {
                        if (dVar7 == dVar9) {
                            f(eVar, dVar9, 0, dVar9, 0);
                        }
                        int k6 = eVar.k();
                        f(eVar, dVar10, (int) ((k6 * eVar.f24455X) + 0.5f), dVar10, k6);
                        eVar.f24464d.e.d(eVar.q());
                        eVar.e.e.d(eVar.k());
                        eVar.f24458a = true;
                    } else {
                        dVar3 = dVar10;
                        if (i8 == 1) {
                            f(eVar, dVar9, 0, dVar7, 0);
                            eVar.f24464d.e.f24974m = eVar.q();
                        } else {
                            dVar2 = dVar7;
                            cVarArr = cVarArr2;
                            if (i8 == 2) {
                                w.d dVar13 = fVar.f24451T[0];
                                if (dVar13 == dVar3 || dVar13 == dVar11) {
                                    f(eVar, dVar3, (int) ((f6 * fVar.q()) + 0.5f), dVar2, eVar.k());
                                    eVar.f24464d.e.d(eVar.q());
                                    eVar.e.e.d(eVar.k());
                                    eVar.f24458a = true;
                                }
                            } else if (cVarArr[0].f24424f == null || cVarArr[1].f24424f == null) {
                                f(eVar, dVar9, 0, dVar2, 0);
                                eVar.f24464d.e.d(eVar.q());
                                eVar.e.e.d(eVar.k());
                                eVar.f24458a = true;
                            }
                        }
                    }
                    if (dVar2 != dVar8 || (dVar6 != dVar9 && dVar6 != dVar3)) {
                        dVar4 = dVar6;
                    } else if (i9 == 3) {
                        if (dVar6 == dVar9) {
                            f(eVar, dVar9, 0, dVar9, 0);
                        }
                        int q6 = eVar.q();
                        float f9 = eVar.f24455X;
                        if (eVar.f24456Y == -1) {
                            f9 = 1.0f / f9;
                        }
                        f(eVar, dVar3, q6, dVar3, (int) ((q6 * f9) + 0.5f));
                        eVar.f24464d.e.d(eVar.q());
                        eVar.e.e.d(eVar.k());
                        eVar.f24458a = true;
                    } else if (i9 == 1) {
                        f(eVar, dVar6, 0, dVar9, 0);
                        eVar.e.e.f24974m = eVar.k();
                    } else {
                        w.d dVar14 = dVar6;
                        if (i9 == 2) {
                            w.d dVar15 = fVar.f24451T[1];
                            if (dVar15 != dVar3 && dVar15 != dVar11) {
                                dVar5 = dVar2;
                                dVar4 = dVar14;
                                if (dVar4 == dVar8 && dVar5 == dVar8) {
                                    if (i8 == 1 && i9 != 1) {
                                        if (i9 == 2 && i8 == 2) {
                                            w.d[] dVarArr2 = fVar.f24451T;
                                            if (dVarArr2[0] == dVar3 && dVarArr2[1] == dVar3) {
                                                f(eVar, dVar3, (int) ((f6 * fVar.q()) + 0.5f), dVar3, (int) ((f7 * fVar.k()) + 0.5f));
                                                eVar.f24464d.e.d(eVar.q());
                                                eVar.e.e.d(eVar.k());
                                                eVar.f24458a = true;
                                            }
                                        }
                                    } else {
                                        f(eVar, dVar9, 0, dVar9, 0);
                                        eVar.f24464d.e.f24974m = eVar.q();
                                        eVar.e.e.f24974m = eVar.k();
                                    }
                                }
                            } else {
                                f(eVar, dVar14, eVar.q(), dVar3, (int) ((f7 * fVar.k()) + 0.5f));
                                eVar.f24464d.e.d(eVar.q());
                                eVar.e.e.d(eVar.k());
                                eVar.f24458a = true;
                            }
                        } else {
                            dVar4 = dVar14;
                            if (cVarArr[2].f24424f == null || cVarArr[3].f24424f == null) {
                                f(eVar, dVar9, 0, dVar2, 0);
                                eVar.f24464d.e.d(eVar.q());
                                eVar.e.e.d(eVar.k());
                                eVar.f24458a = true;
                            }
                        }
                    }
                    dVar5 = dVar2;
                    if (dVar4 == dVar8) {
                        if (i8 == 1) {
                        }
                        f(eVar, dVar9, 0, dVar9, 0);
                        eVar.f24464d.e.f24974m = eVar.q();
                        eVar.e.e.f24974m = eVar.k();
                    }
                }
                arrayList = arrayList2;
                size = i6;
                i7 = i7;
                c6 = 0;
            }
        }
    }

    public final void c() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        w.f fVar = this.f24961d;
        fVar.f24464d.f();
        fVar.e.f();
        arrayList.add(fVar.f24464d);
        arrayList.add(fVar.e);
        ArrayList arrayList2 = fVar.f24515t0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            w.e eVar = (w.e) obj;
            if (eVar instanceof w.h) {
                o oVar = new o(eVar);
                eVar.f24464d.f();
                eVar.e.f();
                oVar.f24990f = ((w.h) eVar).f24527x0;
                arrayList.add(oVar);
            } else {
                if (eVar.x()) {
                    if (eVar.f24460b == null) {
                        eVar.f24460b = new C2217c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f24460b);
                } else {
                    arrayList.add(eVar.f24464d);
                }
                if (eVar.y()) {
                    if (eVar.f24462c == null) {
                        eVar.f24462c = new C2217c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f24462c);
                } else {
                    arrayList.add(eVar.e);
                }
                if (eVar instanceof w.i) {
                    arrayList.add(new o(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayList.get(i7);
            i7++;
            ((o) obj2).f();
        }
        int size3 = arrayList.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList.get(i8);
            i8++;
            o oVar2 = (o) obj3;
            if (oVar2.f24987b != fVar) {
                oVar2.d();
            }
        }
        ArrayList arrayList3 = this.f24963h;
        arrayList3.clear();
        w.f fVar2 = this.f24958a;
        e(fVar2.f24464d, 0, arrayList3);
        e(fVar2.e, 1, arrayList3);
        this.f24959b = false;
    }

    public final int d(w.f fVar, int i6) {
        o oVar;
        o oVar2;
        ArrayList arrayList;
        int i7;
        int i8;
        long j6;
        float f6;
        long j7;
        w.f fVar2 = fVar;
        ArrayList arrayList2 = this.f24963h;
        int size = arrayList2.size();
        int i9 = 0;
        long j8 = 0;
        while (i9 < size) {
            o oVar3 = ((l) arrayList2.get(i9)).f24977a;
            if (!(oVar3 instanceof C2217c) ? !(i6 != 0 ? (oVar3 instanceof m) : (oVar3 instanceof k)) : ((C2217c) oVar3).f24990f != i6) {
                arrayList = arrayList2;
                i7 = size;
                i8 = i9;
                j6 = 0;
            } else {
                if (i6 == 0) {
                    oVar = fVar2.f24464d;
                } else {
                    oVar = fVar2.e;
                }
                C2220f c2220f = oVar.f24991h;
                if (i6 == 0) {
                    oVar2 = fVar2.f24464d;
                } else {
                    oVar2 = fVar2.e;
                }
                C2220f c2220f2 = oVar2.f24992i;
                boolean contains = oVar3.f24991h.f24973l.contains(c2220f);
                C2220f c2220f3 = oVar3.f24992i;
                boolean contains2 = c2220f3.f24973l.contains(c2220f2);
                long j9 = oVar3.j();
                C2220f c2220f4 = oVar3.f24991h;
                if (contains && contains2) {
                    long b2 = l.b(c2220f4, 0L);
                    ArrayList arrayList3 = arrayList2;
                    i7 = size;
                    long a6 = l.a(c2220f3, 0L);
                    long j10 = b2 - j9;
                    int i10 = c2220f3.f24968f;
                    arrayList = arrayList3;
                    i8 = i9;
                    if (j10 >= (-i10)) {
                        j10 += i10;
                    }
                    long j11 = (-a6) - j9;
                    long j12 = c2220f4.f24968f;
                    long j13 = j11 - j12;
                    if (j13 >= j12) {
                        j13 -= j12;
                    }
                    w.e eVar = oVar3.f24987b;
                    if (i6 == 0) {
                        f6 = eVar.f24466e0;
                    } else if (i6 == 1) {
                        f6 = eVar.f0;
                    } else {
                        eVar.getClass();
                        f6 = -1.0f;
                    }
                    if (f6 > 0.0f) {
                        j7 = (((float) j10) / (1.0f - f6)) + (((float) j13) / f6);
                    } else {
                        j7 = 0;
                    }
                    float f7 = (float) j7;
                    j6 = (c2220f4.f24968f + ((((f7 * f6) + 0.5f) + j9) + a0.a(1.0f, f6, f7, 0.5f))) - c2220f3.f24968f;
                } else {
                    arrayList = arrayList2;
                    i7 = size;
                    i8 = i9;
                    if (contains) {
                        j6 = Math.max(l.b(c2220f4, c2220f4.f24968f), c2220f4.f24968f + j9);
                    } else if (contains2) {
                        j6 = Math.max(-l.a(c2220f3, c2220f3.f24968f), (-c2220f3.f24968f) + j9);
                    } else {
                        j6 = (oVar3.j() + c2220f4.f24968f) - c2220f3.f24968f;
                    }
                }
            }
            j8 = Math.max(j8, j6);
            i9 = i8 + 1;
            fVar2 = fVar;
            size = i7;
            arrayList2 = arrayList;
        }
        return (int) j8;
    }

    public final void e(o oVar, int i6, ArrayList arrayList) {
        C2220f c2220f;
        ArrayList arrayList2 = oVar.f24991h.f24972k;
        int size = arrayList2.size();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            c2220f = oVar.f24992i;
            if (i8 >= size) {
                break;
            }
            Object obj = arrayList2.get(i8);
            i8++;
            InterfaceC2218d interfaceC2218d = (InterfaceC2218d) obj;
            if (interfaceC2218d instanceof C2220f) {
                a((C2220f) interfaceC2218d, i6, arrayList, null);
            } else if (interfaceC2218d instanceof o) {
                a(((o) interfaceC2218d).f24991h, i6, arrayList, null);
            }
        }
        ArrayList arrayList3 = c2220f.f24972k;
        int size2 = arrayList3.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList3.get(i9);
            i9++;
            InterfaceC2218d interfaceC2218d2 = (InterfaceC2218d) obj2;
            if (interfaceC2218d2 instanceof C2220f) {
                a((C2220f) interfaceC2218d2, i6, arrayList, null);
            } else if (interfaceC2218d2 instanceof o) {
                a(((o) interfaceC2218d2).f24992i, i6, arrayList, null);
            }
        }
        if (i6 == 1) {
            ArrayList arrayList4 = ((m) oVar).f24979k.f24972k;
            int size3 = arrayList4.size();
            while (i7 < size3) {
                Object obj3 = arrayList4.get(i7);
                i7++;
                InterfaceC2218d interfaceC2218d3 = (InterfaceC2218d) obj3;
                if (interfaceC2218d3 instanceof C2220f) {
                    a((C2220f) interfaceC2218d3, i6, arrayList, null);
                }
            }
        }
    }

    public final void f(w.e eVar, w.d dVar, int i6, w.d dVar2, int i7) {
        boolean z5;
        C2216b c2216b = this.g;
        c2216b.f24948a = dVar;
        c2216b.f24949b = dVar2;
        c2216b.f24950c = i6;
        c2216b.f24951d = i7;
        this.f24962f.b(eVar, c2216b);
        eVar.M(c2216b.e);
        eVar.J(c2216b.f24952f);
        eVar.f24436E = c2216b.f24953h;
        int i8 = c2216b.g;
        eVar.f24461b0 = i8;
        if (i8 > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        eVar.f24436E = z5;
    }

    public final void g() {
        boolean z5;
        boolean z6;
        C2215a c2215a;
        C2219e c2219e = this;
        ArrayList arrayList = c2219e.f24958a.f24515t0;
        int size = arrayList.size();
        char c6 = 0;
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            w.e eVar = (w.e) arrayList.get(i6);
            if (!eVar.f24458a) {
                w.d[] dVarArr = eVar.f24451T;
                w.d dVar = dVarArr[c6];
                w.d dVar2 = dVarArr[1];
                int i8 = eVar.f24489r;
                int i9 = eVar.f24491s;
                w.d dVar3 = w.d.f24428l;
                w.d dVar4 = w.d.f24429m;
                if (dVar != dVar3 && (dVar != dVar4 || i8 != 1)) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (dVar2 != dVar3 && (dVar2 != dVar4 || i9 != 1)) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                g gVar = eVar.f24464d.e;
                boolean z7 = gVar.f24971j;
                g gVar2 = eVar.e.e;
                boolean z8 = gVar2.f24971j;
                boolean z9 = z5;
                w.d dVar5 = w.d.f24427k;
                if (z7 && z8) {
                    c2219e.f(eVar, dVar5, gVar.g, dVar5, gVar2.g);
                    eVar.f24458a = true;
                } else if (z7 && z6) {
                    f(eVar, dVar5, gVar.g, dVar3, gVar2.g);
                    if (dVar2 == dVar4) {
                        eVar.e.e.f24974m = eVar.k();
                    } else {
                        eVar.e.e.d(eVar.k());
                        eVar.f24458a = true;
                    }
                } else if (z8 && z9) {
                    f(eVar, dVar3, gVar.g, dVar5, gVar2.g);
                    if (dVar == dVar4) {
                        eVar.f24464d.e.f24974m = eVar.q();
                    } else {
                        eVar.f24464d.e.d(eVar.q());
                        eVar.f24458a = true;
                    }
                }
                if (eVar.f24458a && (c2215a = eVar.e.f24980l) != null) {
                    c2215a.d(eVar.f24461b0);
                }
                c6 = 0;
                c2219e = this;
            }
            i6 = i7;
        }
    }
}
