package x;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final C2216b f24975a = new Object();

    public static boolean a(w.e eVar) {
        w.f fVar;
        boolean z5;
        boolean z6;
        w.d[] dVarArr = eVar.f24451T;
        w.d dVar = dVarArr[0];
        w.d dVar2 = dVarArr[1];
        w.e eVar2 = eVar.f24452U;
        if (eVar2 != null) {
            fVar = (w.f) eVar2;
        } else {
            fVar = null;
        }
        w.d dVar3 = w.d.f24427k;
        if (fVar != null) {
            w.d dVar4 = fVar.f24451T[0];
        }
        if (fVar != null) {
            w.d dVar5 = fVar.f24451T[1];
        }
        w.d dVar6 = w.d.f24429m;
        w.d dVar7 = w.d.f24428l;
        if (dVar != dVar3 && !eVar.A() && dVar != dVar7 && ((dVar != dVar6 || eVar.f24489r != 0 || eVar.f24455X != 0.0f || !eVar.t(0)) && (dVar != dVar6 || eVar.f24489r != 1 || !eVar.u(0, eVar.q())))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (dVar2 != dVar3 && !eVar.B() && dVar2 != dVar7 && ((dVar2 != dVar6 || eVar.f24491s != 0 || eVar.f24455X != 0.0f || !eVar.t(1)) && (dVar2 != dVar6 || eVar.f24491s != 1 || !eVar.u(1, eVar.k())))) {
            z6 = false;
        } else {
            z6 = true;
        }
        if ((eVar.f24455X <= 0.0f || (!z5 && !z6)) && (!z5 || !z6)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [x.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5, types: [x.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    public static n b(w.e eVar, int i6, ArrayList arrayList, n nVar) {
        int i7;
        int i8;
        if (i6 == 0) {
            i7 = eVar.f24490r0;
        } else {
            i7 = eVar.f24492s0;
        }
        int i9 = 0;
        if (i7 != -1 && (nVar == 0 || i7 != nVar.f24983b)) {
            int i10 = 0;
            while (true) {
                if (i10 >= arrayList.size()) {
                    break;
                }
                n nVar2 = (n) arrayList.get(i10);
                if (nVar2.f24983b == i7) {
                    if (nVar != 0) {
                        nVar.c(i6, nVar2);
                        arrayList.remove((Object) nVar);
                    }
                    nVar = nVar2;
                } else {
                    i10++;
                }
            }
        } else if (i7 != -1) {
            return nVar;
        }
        n nVar3 = nVar;
        if (nVar == 0) {
            if (eVar instanceof w.i) {
                w.i iVar = (w.i) eVar;
                int i11 = 0;
                while (true) {
                    if (i11 < iVar.f24530u0) {
                        w.e eVar2 = iVar.f24529t0[i11];
                        if ((i6 == 0 && (i8 = eVar2.f24490r0) != -1) || (i6 == 1 && (i8 = eVar2.f24492s0) != -1)) {
                            break;
                        }
                        i11++;
                    } else {
                        i8 = -1;
                        break;
                    }
                }
                if (i8 != -1) {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= arrayList.size()) {
                            break;
                        }
                        n nVar4 = (n) arrayList.get(i12);
                        if (nVar4.f24983b == i8) {
                            nVar = nVar4;
                            break;
                        }
                        i12++;
                    }
                }
            }
            if (nVar == 0) {
                nVar = new Object();
                nVar.f24982a = new ArrayList();
                nVar.f24985d = null;
                nVar.e = -1;
                int i13 = n.f24981f;
                n.f24981f = i13 + 1;
                nVar.f24983b = i13;
                nVar.f24984c = i6;
            }
            arrayList.add(nVar);
            nVar3 = nVar;
        }
        ArrayList arrayList2 = nVar3.f24982a;
        if (arrayList2.contains(eVar)) {
            return nVar3;
        }
        arrayList2.add(eVar);
        if (eVar instanceof w.h) {
            w.h hVar = (w.h) eVar;
            w.c cVar = hVar.f24526w0;
            if (hVar.f24527x0 == 0) {
                i9 = 1;
            }
            cVar.c(i9, arrayList, nVar3);
        }
        int i14 = nVar3.f24983b;
        if (i6 == 0) {
            eVar.f24490r0 = i14;
            eVar.f24440I.c(i6, arrayList, nVar3);
            eVar.f24442K.c(i6, arrayList, nVar3);
        } else {
            eVar.f24492s0 = i14;
            eVar.f24441J.c(i6, arrayList, nVar3);
            eVar.f24444M.c(i6, arrayList, nVar3);
            eVar.f24443L.c(i6, arrayList, nVar3);
        }
        eVar.f24447P.c(i6, arrayList, nVar3);
        return nVar3;
    }

    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object, x.b] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object, x.b] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, x.b] */
    public static void c(int i6, androidx.constraintlayout.widget.e eVar, w.e eVar2, boolean z5) {
        boolean z6;
        w.c cVar;
        w.c cVar2;
        char c6;
        boolean z7;
        w.c cVar3;
        w.c cVar4;
        if (eVar2.f24479m) {
            return;
        }
        if (!(eVar2 instanceof w.f) && eVar2.z() && a(eVar2)) {
            w.f.T(eVar2, eVar, new Object());
        }
        w.c i7 = eVar2.i(2);
        w.c i8 = eVar2.i(4);
        int d6 = i7.d();
        int d7 = i8.d();
        HashSet hashSet = i7.f24420a;
        w.d dVar = w.d.f24429m;
        if (hashSet != null && i7.f24422c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                w.c cVar5 = (w.c) it.next();
                w.e eVar3 = cVar5.f24423d;
                int i9 = i6 + 1;
                boolean a6 = a(eVar3);
                if (eVar3.z() && a6) {
                    c6 = 0;
                    w.f.T(eVar3, eVar, new Object());
                } else {
                    c6 = 0;
                }
                w.c cVar6 = eVar3.f24440I;
                w.c cVar7 = eVar3.f24442K;
                if ((cVar5 == cVar6 && (cVar4 = cVar7.f24424f) != null && cVar4.f24422c) || (cVar5 == cVar7 && (cVar3 = cVar6.f24424f) != null && cVar3.f24422c)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                w.d dVar2 = eVar3.f24451T[c6];
                if (dVar2 == dVar && !a6) {
                    if (dVar2 == dVar && eVar3.f24495v >= 0 && eVar3.f24494u >= 0 && (eVar3.f24470h0 == 8 || (eVar3.f24489r == 0 && eVar3.f24455X == 0.0f))) {
                        if (!eVar3.x() && !eVar3.f24437F && z7 && !eVar3.x()) {
                            e(i9, eVar2, eVar, eVar3, z5);
                        }
                    }
                } else if (!eVar3.z()) {
                    if (cVar5 == cVar6 && cVar7.f24424f == null) {
                        int e = cVar6.e() + d6;
                        eVar3.H(e, eVar3.q() + e);
                        c(i9, eVar, eVar3, z5);
                    } else if (cVar5 == cVar7 && cVar6.f24424f == null) {
                        int e4 = d6 - cVar7.e();
                        eVar3.H(e4 - eVar3.q(), e4);
                        c(i9, eVar, eVar3, z5);
                    } else if (z7 && !eVar3.x()) {
                        d(i9, eVar, eVar3, z5);
                    }
                }
            }
        }
        if (eVar2 instanceof w.h) {
            return;
        }
        HashSet hashSet2 = i8.f24420a;
        if (hashSet2 != null && i8.f24422c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                w.c cVar8 = (w.c) it2.next();
                w.e eVar4 = cVar8.f24423d;
                int i10 = i6 + 1;
                boolean a7 = a(eVar4);
                if (eVar4.z() && a7) {
                    w.f.T(eVar4, eVar, new Object());
                }
                w.c cVar9 = eVar4.f24440I;
                w.c cVar10 = eVar4.f24442K;
                if ((cVar8 == cVar9 && (cVar2 = cVar10.f24424f) != null && cVar2.f24422c) || (cVar8 == cVar10 && (cVar = cVar9.f24424f) != null && cVar.f24422c)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                w.d dVar3 = eVar4.f24451T[0];
                if (dVar3 == dVar && !a7) {
                    if (dVar3 == dVar && eVar4.f24495v >= 0 && eVar4.f24494u >= 0) {
                        if (eVar4.f24470h0 == 8 || (eVar4.f24489r == 0 && eVar4.f24455X == 0.0f)) {
                            if (!eVar4.x() && !eVar4.f24437F && z6 && !eVar4.x()) {
                                e(i10, eVar2, eVar, eVar4, z5);
                            }
                        }
                    }
                } else if (!eVar4.z()) {
                    if (cVar8 == cVar9 && cVar10.f24424f == null) {
                        int e6 = cVar9.e() + d7;
                        eVar4.H(e6, eVar4.q() + e6);
                        c(i10, eVar, eVar4, z5);
                    } else if (cVar8 == cVar10 && cVar9.f24424f == null) {
                        int e7 = d7 - cVar10.e();
                        eVar4.H(e7 - eVar4.q(), e7);
                        c(i10, eVar, eVar4, z5);
                    } else if (z6 && !eVar4.x()) {
                        d(i10, eVar, eVar4, z5);
                    }
                }
            }
        }
        eVar2.f24479m = true;
    }

    public static void d(int i6, androidx.constraintlayout.widget.e eVar, w.e eVar2, boolean z5) {
        float f6;
        float f7 = eVar2.f24466e0;
        w.c cVar = eVar2.f24440I;
        int d6 = cVar.f24424f.d();
        w.c cVar2 = eVar2.f24442K;
        int d7 = cVar2.f24424f.d();
        int e = cVar.e() + d6;
        int e4 = d7 - cVar2.e();
        if (d6 == d7) {
            f7 = 0.5f;
        } else {
            d6 = e;
            d7 = e4;
        }
        int q5 = eVar2.q();
        int i7 = (d7 - d6) - q5;
        if (d6 > d7) {
            i7 = (d6 - d7) - q5;
        }
        if (i7 > 0) {
            f6 = (f7 * i7) + 0.5f;
        } else {
            f6 = f7 * i7;
        }
        int i8 = ((int) f6) + d6;
        int i9 = i8 + q5;
        if (d6 > d7) {
            i9 = i8 - q5;
        }
        eVar2.H(i8, i9);
        c(i6 + 1, eVar, eVar2, z5);
    }

    public static void e(int i6, w.e eVar, androidx.constraintlayout.widget.e eVar2, w.e eVar3, boolean z5) {
        int q5;
        float f6 = eVar3.f24466e0;
        w.c cVar = eVar3.f24440I;
        int e = cVar.e() + cVar.f24424f.d();
        w.c cVar2 = eVar3.f24442K;
        int d6 = cVar2.f24424f.d() - cVar2.e();
        if (d6 >= e) {
            int q6 = eVar3.q();
            if (eVar3.f24470h0 != 8) {
                int i7 = eVar3.f24489r;
                if (i7 == 2) {
                    if (eVar instanceof w.f) {
                        q5 = eVar.q();
                    } else {
                        q5 = eVar.f24452U.q();
                    }
                    q6 = (int) (eVar3.f24466e0 * 0.5f * q5);
                } else if (i7 == 0) {
                    q6 = d6 - e;
                }
                q6 = Math.max(eVar3.f24494u, q6);
                int i8 = eVar3.f24495v;
                if (i8 > 0) {
                    q6 = Math.min(i8, q6);
                }
            }
            int i9 = e + ((int) ((f6 * ((d6 - e) - q6)) + 0.5f));
            eVar3.H(i9, q6 + i9);
            c(i6 + 1, eVar2, eVar3, z5);
        }
    }

    public static void f(int i6, androidx.constraintlayout.widget.e eVar, w.e eVar2) {
        float f6;
        float f7 = eVar2.f0;
        w.c cVar = eVar2.f24441J;
        int d6 = cVar.f24424f.d();
        w.c cVar2 = eVar2.f24443L;
        int d7 = cVar2.f24424f.d();
        int e = cVar.e() + d6;
        int e4 = d7 - cVar2.e();
        if (d6 == d7) {
            f7 = 0.5f;
        } else {
            d6 = e;
            d7 = e4;
        }
        int k5 = eVar2.k();
        int i7 = (d7 - d6) - k5;
        if (d6 > d7) {
            i7 = (d6 - d7) - k5;
        }
        if (i7 > 0) {
            f6 = (f7 * i7) + 0.5f;
        } else {
            f6 = f7 * i7;
        }
        int i8 = (int) f6;
        int i9 = d6 + i8;
        int i10 = i9 + k5;
        if (d6 > d7) {
            i9 = d6 - i8;
            i10 = i9 - k5;
        }
        eVar2.I(i9, i10);
        i(i6 + 1, eVar, eVar2);
    }

    public static void g(int i6, w.e eVar, androidx.constraintlayout.widget.e eVar2, w.e eVar3) {
        int k5;
        float f6 = eVar3.f0;
        w.c cVar = eVar3.f24441J;
        int e = cVar.e() + cVar.f24424f.d();
        w.c cVar2 = eVar3.f24443L;
        int d6 = cVar2.f24424f.d() - cVar2.e();
        if (d6 >= e) {
            int k6 = eVar3.k();
            if (eVar3.f24470h0 != 8) {
                int i7 = eVar3.f24491s;
                if (i7 == 2) {
                    if (eVar instanceof w.f) {
                        k5 = eVar.k();
                    } else {
                        k5 = eVar.f24452U.k();
                    }
                    k6 = (int) (f6 * 0.5f * k5);
                } else if (i7 == 0) {
                    k6 = d6 - e;
                }
                k6 = Math.max(eVar3.f24497x, k6);
                int i8 = eVar3.f24498y;
                if (i8 > 0) {
                    k6 = Math.min(i8, k6);
                }
            }
            int i9 = e + ((int) ((f6 * ((d6 - e) - k6)) + 0.5f));
            eVar3.I(i9, k6 + i9);
            i(i6 + 1, eVar2, eVar3);
        }
    }

    public static boolean h(w.d dVar, w.d dVar2, w.d dVar3, w.d dVar4) {
        boolean z5;
        boolean z6;
        w.d dVar5 = w.d.f24427k;
        w.d dVar6 = w.d.f24430n;
        w.d dVar7 = w.d.f24428l;
        if (dVar3 != dVar5 && dVar3 != dVar7 && (dVar3 != dVar6 || dVar == dVar7)) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (dVar4 != dVar5 && dVar4 != dVar7 && (dVar4 != dVar6 || dVar2 == dVar7)) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z5 || z6) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object, x.b] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object, x.b] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object, x.b] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, x.b] */
    public static void i(int i6, androidx.constraintlayout.widget.e eVar, w.e eVar2) {
        boolean z5;
        w.c cVar;
        w.c cVar2;
        boolean z6;
        w.c cVar3;
        w.c cVar4;
        if (eVar2.f24481n) {
            return;
        }
        if (!(eVar2 instanceof w.f) && eVar2.z() && a(eVar2)) {
            w.f.T(eVar2, eVar, new Object());
        }
        w.c i7 = eVar2.i(3);
        w.c i8 = eVar2.i(5);
        int d6 = i7.d();
        int d7 = i8.d();
        HashSet hashSet = i7.f24420a;
        w.d dVar = w.d.f24429m;
        if (hashSet != null && i7.f24422c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                w.c cVar5 = (w.c) it.next();
                w.e eVar3 = cVar5.f24423d;
                int i9 = i6 + 1;
                boolean a6 = a(eVar3);
                if (eVar3.z() && a6) {
                    w.f.T(eVar3, eVar, new Object());
                }
                w.c cVar6 = eVar3.f24441J;
                w.c cVar7 = eVar3.f24443L;
                if ((cVar5 == cVar6 && (cVar4 = cVar7.f24424f) != null && cVar4.f24422c) || (cVar5 == cVar7 && (cVar3 = cVar6.f24424f) != null && cVar3.f24422c)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                w.d dVar2 = eVar3.f24451T[1];
                if (dVar2 == dVar && !a6) {
                    if (dVar2 == dVar && eVar3.f24498y >= 0 && eVar3.f24497x >= 0 && (eVar3.f24470h0 == 8 || (eVar3.f24491s == 0 && eVar3.f24455X == 0.0f))) {
                        if (!eVar3.y() && !eVar3.f24437F && z6 && !eVar3.y()) {
                            g(i9, eVar2, eVar, eVar3);
                        }
                    }
                } else if (!eVar3.z()) {
                    if (cVar5 == cVar6 && cVar7.f24424f == null) {
                        int e = cVar6.e() + d6;
                        eVar3.I(e, eVar3.k() + e);
                        i(i9, eVar, eVar3);
                    } else if (cVar5 == cVar7 && cVar6.f24424f == null) {
                        int e4 = d6 - cVar7.e();
                        eVar3.I(e4 - eVar3.k(), e4);
                        i(i9, eVar, eVar3);
                    } else if (z6 && !eVar3.y()) {
                        f(i9, eVar, eVar3);
                    }
                }
            }
        }
        char c6 = 1;
        if (eVar2 instanceof w.h) {
            return;
        }
        HashSet hashSet2 = i8.f24420a;
        if (hashSet2 != null && i8.f24422c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                w.c cVar8 = (w.c) it2.next();
                w.e eVar4 = cVar8.f24423d;
                int i10 = i6 + 1;
                boolean a7 = a(eVar4);
                if (eVar4.z() && a7) {
                    w.f.T(eVar4, eVar, new Object());
                }
                w.c cVar9 = eVar4.f24441J;
                w.c cVar10 = eVar4.f24443L;
                if ((cVar8 == cVar9 && (cVar2 = cVar10.f24424f) != null && cVar2.f24422c) || (cVar8 == cVar10 && (cVar = cVar9.f24424f) != null && cVar.f24422c)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                w.d dVar3 = eVar4.f24451T[1];
                if (dVar3 == dVar && !a7) {
                    if (dVar3 == dVar && eVar4.f24498y >= 0 && eVar4.f24497x >= 0 && (eVar4.f24470h0 == 8 || (eVar4.f24491s == 0 && eVar4.f24455X == 0.0f))) {
                        if (!eVar4.y() && !eVar4.f24437F && z5 && !eVar4.y()) {
                            g(i10, eVar2, eVar, eVar4);
                        }
                    }
                } else if (!eVar4.z()) {
                    if (cVar8 == cVar9 && cVar10.f24424f == null) {
                        int e6 = cVar9.e() + d7;
                        eVar4.I(e6, eVar4.k() + e6);
                        i(i10, eVar, eVar4);
                    } else if (cVar8 == cVar10 && cVar9.f24424f == null) {
                        int e7 = d7 - cVar10.e();
                        eVar4.I(e7 - eVar4.k(), e7);
                        i(i10, eVar, eVar4);
                    } else if (z5 && !eVar4.y()) {
                        f(i10, eVar, eVar4);
                    }
                }
            }
        }
        w.c i11 = eVar2.i(6);
        if (i11.f24420a != null && i11.f24422c) {
            int d8 = i11.d();
            Iterator it3 = i11.f24420a.iterator();
            while (it3.hasNext()) {
                w.c cVar11 = (w.c) it3.next();
                w.e eVar5 = cVar11.f24423d;
                int i12 = i6 + 1;
                boolean a8 = a(eVar5);
                if (eVar5.z() && a8) {
                    w.f.T(eVar5, eVar, new Object());
                }
                if (eVar5.f24451T[c6] != dVar || a8) {
                    if (eVar5.z()) {
                        continue;
                    } else {
                        w.c cVar12 = eVar5.f24444M;
                        if (cVar11 == cVar12) {
                            int e8 = cVar11.e() + d8;
                            if (eVar5.f24436E) {
                                int i13 = e8 - eVar5.f24461b0;
                                int i14 = eVar5.f24454W + i13;
                                eVar5.f24459a0 = i13;
                                eVar5.f24441J.l(i13);
                                eVar5.f24443L.l(i14);
                                cVar12.l(e8);
                                eVar5.f24477l = true;
                            }
                            i(i12, eVar, eVar5);
                        }
                    }
                }
                c6 = 1;
            }
        }
        eVar2.f24481n = true;
    }
}
