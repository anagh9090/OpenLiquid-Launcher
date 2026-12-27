package w;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import t1.C2123b;
import x.C2216b;
import x.C2217c;
import x.C2219e;
import x.n;
import x.o;

/* loaded from: classes.dex */
public final class f extends e {

    /* renamed from: A0, reason: collision with root package name */
    public int f24500A0;

    /* renamed from: B0, reason: collision with root package name */
    public int f24501B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f24502C0;

    /* renamed from: D0, reason: collision with root package name */
    public int f24503D0;

    /* renamed from: E0, reason: collision with root package name */
    public b[] f24504E0;

    /* renamed from: F0, reason: collision with root package name */
    public b[] f24505F0;

    /* renamed from: G0, reason: collision with root package name */
    public int f24506G0;

    /* renamed from: H0, reason: collision with root package name */
    public boolean f24507H0;

    /* renamed from: I0, reason: collision with root package name */
    public boolean f24508I0;

    /* renamed from: J0, reason: collision with root package name */
    public WeakReference f24509J0;

    /* renamed from: K0, reason: collision with root package name */
    public WeakReference f24510K0;

    /* renamed from: L0, reason: collision with root package name */
    public WeakReference f24511L0;

    /* renamed from: M0, reason: collision with root package name */
    public WeakReference f24512M0;

    /* renamed from: N0, reason: collision with root package name */
    public final HashSet f24513N0;

    /* renamed from: O0, reason: collision with root package name */
    public final C2216b f24514O0;

    /* renamed from: t0, reason: collision with root package name */
    public ArrayList f24515t0 = new ArrayList();

    /* renamed from: u0, reason: collision with root package name */
    public final C2123b f24516u0;

    /* renamed from: v0, reason: collision with root package name */
    public final C2219e f24517v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f24518w0;

    /* renamed from: x0, reason: collision with root package name */
    public androidx.constraintlayout.widget.e f24519x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f24520y0;

    /* renamed from: z0, reason: collision with root package name */
    public final u.c f24521z0;

    /* JADX WARN: Type inference failed for: r0v1, types: [t1.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, x.e] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, x.b] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, x.b] */
    public f() {
        ?? obj = new Object();
        obj.f24102a = new ArrayList();
        obj.f24103b = new Object();
        obj.f24104c = this;
        this.f24516u0 = obj;
        ?? obj2 = new Object();
        obj2.f24959b = true;
        obj2.f24960c = true;
        obj2.e = new ArrayList();
        new ArrayList();
        obj2.f24962f = null;
        obj2.g = new Object();
        obj2.f24963h = new ArrayList();
        obj2.f24958a = this;
        obj2.f24961d = this;
        this.f24517v0 = obj2;
        this.f24519x0 = null;
        this.f24520y0 = false;
        this.f24521z0 = new u.c();
        this.f24502C0 = 0;
        this.f24503D0 = 0;
        this.f24504E0 = new b[4];
        this.f24505F0 = new b[4];
        this.f24506G0 = 257;
        this.f24507H0 = false;
        this.f24508I0 = false;
        this.f24509J0 = null;
        this.f24510K0 = null;
        this.f24511L0 = null;
        this.f24512M0 = null;
        this.f24513N0 = new HashSet();
        this.f24514O0 = new Object();
    }

    public static void T(e eVar, androidx.constraintlayout.widget.e eVar2, C2216b c2216b) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i6;
        int i7;
        if (eVar2 == null) {
            return;
        }
        if (eVar.f24470h0 != 8 && !(eVar instanceof h) && !(eVar instanceof C2173a)) {
            d[] dVarArr = eVar.f24451T;
            c2216b.f24948a = dVarArr[0];
            boolean z9 = true;
            c2216b.f24949b = dVarArr[1];
            c2216b.f24950c = eVar.q();
            c2216b.f24951d = eVar.k();
            c2216b.f24954i = false;
            c2216b.f24955j = 0;
            d dVar = c2216b.f24948a;
            d dVar2 = d.f24429m;
            if (dVar == dVar2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (c2216b.f24949b == dVar2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z5 && eVar.f24455X > 0.0f) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z6 && eVar.f24455X > 0.0f) {
                z8 = true;
            } else {
                z8 = false;
            }
            d dVar3 = d.f24428l;
            d dVar4 = d.f24427k;
            if (z5 && eVar.t(0) && eVar.f24489r == 0 && !z7) {
                c2216b.f24948a = dVar3;
                if (z6 && eVar.f24491s == 0) {
                    c2216b.f24948a = dVar4;
                }
                z5 = false;
            }
            if (z6 && eVar.t(1) && eVar.f24491s == 0 && !z8) {
                c2216b.f24949b = dVar3;
                if (z5 && eVar.f24489r == 0) {
                    c2216b.f24949b = dVar4;
                }
                z6 = false;
            }
            if (eVar.A()) {
                c2216b.f24948a = dVar4;
                z5 = false;
            }
            if (eVar.B()) {
                c2216b.f24949b = dVar4;
                z6 = false;
            }
            int[] iArr = eVar.f24493t;
            if (z7) {
                if (iArr[0] == 4) {
                    c2216b.f24948a = dVar4;
                } else if (!z6) {
                    if (c2216b.f24949b == dVar4) {
                        i7 = c2216b.f24951d;
                    } else {
                        c2216b.f24948a = dVar3;
                        eVar2.b(eVar, c2216b);
                        i7 = c2216b.f24952f;
                    }
                    c2216b.f24948a = dVar4;
                    c2216b.f24950c = (int) (eVar.f24455X * i7);
                }
            }
            if (z8) {
                if (iArr[1] == 4) {
                    c2216b.f24949b = dVar4;
                } else if (!z5) {
                    if (c2216b.f24948a == dVar4) {
                        i6 = c2216b.f24950c;
                    } else {
                        c2216b.f24949b = dVar3;
                        eVar2.b(eVar, c2216b);
                        i6 = c2216b.e;
                    }
                    c2216b.f24949b = dVar4;
                    if (eVar.f24456Y == -1) {
                        c2216b.f24951d = (int) (i6 / eVar.f24455X);
                    } else {
                        c2216b.f24951d = (int) (eVar.f24455X * i6);
                    }
                }
            }
            eVar2.b(eVar, c2216b);
            eVar.M(c2216b.e);
            eVar.J(c2216b.f24952f);
            eVar.f24436E = c2216b.f24953h;
            int i8 = c2216b.g;
            eVar.f24461b0 = i8;
            if (i8 <= 0) {
                z9 = false;
            }
            eVar.f24436E = z9;
            c2216b.f24955j = 0;
            return;
        }
        c2216b.e = 0;
        c2216b.f24952f = 0;
    }

    @Override // w.e
    public final void C() {
        this.f24521z0.t();
        this.f24500A0 = 0;
        this.f24501B0 = 0;
        this.f24515t0.clear();
        super.C();
    }

    @Override // w.e
    public final void E(C2123b c2123b) {
        super.E(c2123b);
        int size = this.f24515t0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((e) this.f24515t0.get(i6)).E(c2123b);
        }
    }

    @Override // w.e
    public final void N(boolean z5, boolean z6) {
        super.N(z5, z6);
        int size = this.f24515t0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((e) this.f24515t0.get(i6)).N(z5, z6);
        }
    }

    public final void P(e eVar, int i6) {
        if (i6 == 0) {
            int i7 = this.f24502C0 + 1;
            b[] bVarArr = this.f24505F0;
            if (i7 >= bVarArr.length) {
                this.f24505F0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f24505F0;
            int i8 = this.f24502C0;
            bVarArr2[i8] = new b(eVar, 0, this.f24520y0);
            this.f24502C0 = i8 + 1;
            return;
        }
        if (i6 == 1) {
            int i9 = this.f24503D0 + 1;
            b[] bVarArr3 = this.f24504E0;
            if (i9 >= bVarArr3.length) {
                this.f24504E0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f24504E0;
            int i10 = this.f24503D0;
            bVarArr4[i10] = new b(eVar, 1, this.f24520y0);
            this.f24503D0 = i10 + 1;
        }
    }

    public final void Q(u.c cVar) {
        f fVar;
        u.c cVar2;
        int i6;
        boolean U5 = U(64);
        b(cVar, U5);
        int size = this.f24515t0.size();
        boolean z5 = false;
        for (int i7 = 0; i7 < size; i7++) {
            e eVar = (e) this.f24515t0.get(i7);
            boolean[] zArr = eVar.f24450S;
            zArr[0] = false;
            zArr[1] = false;
            if (eVar instanceof C2173a) {
                z5 = true;
            }
        }
        if (z5) {
            for (int i8 = 0; i8 < size; i8++) {
                e eVar2 = (e) this.f24515t0.get(i8);
                if (eVar2 instanceof C2173a) {
                    C2173a c2173a = (C2173a) eVar2;
                    for (int i9 = 0; i9 < c2173a.f24530u0; i9++) {
                        e eVar3 = c2173a.f24529t0[i9];
                        if (c2173a.f24402w0 || eVar3.c()) {
                            int i10 = c2173a.f24401v0;
                            if (i10 != 0 && i10 != 1) {
                                if (i10 == 2 || i10 == 3) {
                                    eVar3.f24450S[1] = true;
                                }
                            } else {
                                eVar3.f24450S[0] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f24513N0;
        hashSet.clear();
        for (int i11 = 0; i11 < size; i11++) {
            e eVar4 = (e) this.f24515t0.get(i11);
            eVar4.getClass();
            boolean z6 = eVar4 instanceof l;
            if (z6 || (eVar4 instanceof h)) {
                if (z6) {
                    hashSet.add(eVar4);
                } else {
                    eVar4.b(cVar, U5);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                l lVar = (l) ((e) it.next());
                for (int i12 = 0; i12 < lVar.f24530u0; i12++) {
                    if (hashSet.contains(lVar.f24529t0[i12])) {
                        lVar.b(cVar, U5);
                        hashSet.remove(lVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).b(cVar, U5);
                }
                hashSet.clear();
            }
        }
        boolean z7 = u.c.f24208q;
        d dVar = d.f24428l;
        if (z7) {
            HashSet hashSet2 = new HashSet();
            for (int i13 = 0; i13 < size; i13++) {
                e eVar5 = (e) this.f24515t0.get(i13);
                eVar5.getClass();
                if (!(eVar5 instanceof l) && !(eVar5 instanceof h)) {
                    hashSet2.add(eVar5);
                }
            }
            if (this.f24451T[0] == dVar) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            fVar = this;
            cVar2 = cVar;
            fVar.a(this, cVar2, hashSet2, i6, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                e eVar6 = (e) it3.next();
                j.b(this, cVar2, eVar6);
                eVar6.b(cVar2, U5);
            }
        } else {
            fVar = this;
            cVar2 = cVar;
            for (int i14 = 0; i14 < size; i14++) {
                e eVar7 = (e) fVar.f24515t0.get(i14);
                if (eVar7 instanceof f) {
                    d[] dVarArr = eVar7.f24451T;
                    d dVar2 = dVarArr[0];
                    d dVar3 = dVarArr[1];
                    d dVar4 = d.f24427k;
                    if (dVar2 == dVar) {
                        eVar7.K(dVar4);
                    }
                    if (dVar3 == dVar) {
                        eVar7.L(dVar4);
                    }
                    eVar7.b(cVar2, U5);
                    if (dVar2 == dVar) {
                        eVar7.K(dVar2);
                    }
                    if (dVar3 == dVar) {
                        eVar7.L(dVar3);
                    }
                } else {
                    j.b(this, cVar2, eVar7);
                    if (!(eVar7 instanceof l) && !(eVar7 instanceof h)) {
                        eVar7.b(cVar2, U5);
                    }
                }
            }
        }
        if (fVar.f24502C0 > 0) {
            j.a(this, cVar2, null, 0);
        }
        if (fVar.f24503D0 > 0) {
            j.a(this, cVar2, null, 1);
        }
    }

    public final boolean R(int i6, boolean z5) {
        boolean z6;
        d dVar;
        boolean z7;
        C2219e c2219e = this.f24517v0;
        f fVar = c2219e.f24958a;
        boolean z8 = false;
        d j6 = fVar.j(0);
        d j7 = fVar.j(1);
        int r5 = fVar.r();
        int s4 = fVar.s();
        ArrayList arrayList = c2219e.e;
        d dVar2 = d.f24427k;
        if (z5 && (j6 == (dVar = d.f24428l) || j7 == dVar)) {
            int size = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    o oVar = (o) obj;
                    if (oVar.f24990f == i6 && !oVar.k()) {
                        z7 = false;
                        break;
                    }
                } else {
                    z7 = z5;
                    break;
                }
            }
            if (i6 == 0) {
                if (z7 && j6 == dVar) {
                    fVar.K(dVar2);
                    fVar.M(c2219e.d(fVar, 0));
                    fVar.f24464d.e.d(fVar.q());
                }
            } else if (z7 && j7 == dVar) {
                fVar.L(dVar2);
                fVar.J(c2219e.d(fVar, 1));
                fVar.e.e.d(fVar.k());
            }
        }
        d dVar3 = d.f24430n;
        if (i6 == 0) {
            d dVar4 = fVar.f24451T[0];
            if (dVar4 == dVar2 || dVar4 == dVar3) {
                int q5 = fVar.q() + r5;
                fVar.f24464d.f24992i.d(q5);
                fVar.f24464d.e.d(q5 - r5);
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            d dVar5 = fVar.f24451T[1];
            if (dVar5 == dVar2 || dVar5 == dVar3) {
                int k5 = fVar.k() + s4;
                fVar.e.f24992i.d(k5);
                fVar.e.e.d(k5 - s4);
                z6 = true;
            }
            z6 = false;
        }
        c2219e.g();
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            o oVar2 = (o) obj2;
            if (oVar2.f24990f == i6 && (oVar2.f24987b != fVar || oVar2.g)) {
                oVar2.e();
            }
        }
        int size3 = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 < size3) {
                Object obj3 = arrayList.get(i9);
                i9++;
                o oVar3 = (o) obj3;
                if (oVar3.f24990f == i6 && (z6 || oVar3.f24987b != fVar)) {
                    if (!oVar3.f24991h.f24971j) {
                        break;
                    }
                    if (!oVar3.f24992i.f24971j) {
                        break;
                    }
                    if (!(oVar3 instanceof C2217c) && !oVar3.e.f24971j) {
                        break;
                    }
                }
            } else {
                z8 = true;
                break;
            }
        }
        fVar.K(j6);
        fVar.L(j7);
        return z8;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:226|227|228|229|(6:230|231|(1:233)|234|235|(2:236|237))|(3:355|356|(31:358|359|360|361|362|363|364|365|366|367|240|241|(1:245)|246|(6:250|251|252|253|254|255)|327|(1:352)(9:331|332|333|334|335|336|337|338|339)|340|341|263|(4:265|(3:267|(2:273|274)(1:271)|272)|275|276)(4:322|(1:324)|325|326)|277|(1:321)(2:280|(6:282|(1:284)|285|286|(1:290)|(1:294)))|295|(1:297)|298|(1:300)(1:320)|(4:302|(1:307)|308|(3:313|(2:315|316)(1:318)|317))|319|(0)(0)|317))|239|240|241|(2:243|245)|246|(7:248|250|251|252|253|254|255)|327|(1:329)|352|340|341|263|(0)(0)|277|(0)|321|295|(0)|298|(0)(0)|(0)|319|(0)(0)|317) */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x07cb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x069c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x07fe  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0859 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x08ef  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x08fe  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x093d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x094c  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0632 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x065a  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v43, types: [java.lang.Object, x.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        int i6;
        c cVar;
        int i7;
        u.c cVar2;
        d dVar;
        c cVar3;
        int i8;
        int i9;
        d dVar2;
        d dVar3;
        d dVar4;
        boolean z5;
        boolean z6;
        char c6;
        d[] dVarArr;
        boolean z7;
        int i10;
        int i11;
        boolean z8;
        boolean z9;
        d dVar5;
        boolean z10;
        boolean z11;
        boolean[] zArr;
        int max;
        int max2;
        ?? r11;
        int i12;
        WeakReference weakReference;
        u.g k5;
        u.c cVar4;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        u.c cVar5;
        c cVar6;
        int i13;
        d dVar6;
        d dVar7;
        n nVar;
        n nVar2;
        int i14;
        int i15;
        int i16;
        int i17;
        int b2;
        n nVar3;
        n nVar4;
        int i18;
        c cVar7;
        this.f24457Z = 0;
        this.f24459a0 = 0;
        this.f24507H0 = false;
        this.f24508I0 = false;
        int size = this.f24515t0.size();
        int max3 = Math.max(0, q());
        int max4 = Math.max(0, k());
        d[] dVarArr2 = this.f24451T;
        d dVar8 = dVarArr2[1];
        d dVar9 = dVarArr2[0];
        int i19 = this.f24518w0;
        d dVar10 = d.f24429m;
        c cVar8 = this.f24441J;
        c cVar9 = this.f24440I;
        d dVar11 = d.f24427k;
        if (i19 == 0 && j.c(this.f24506G0, 1)) {
            androidx.constraintlayout.widget.e eVar = this.f24519x0;
            d[] dVarArr3 = this.f24451T;
            d dVar12 = dVarArr3[0];
            d dVar13 = dVarArr3[1];
            D();
            ArrayList arrayList = this.f24515t0;
            int size2 = arrayList.size();
            for (int i20 = 0; i20 < size2; i20++) {
                ((e) arrayList.get(i20)).D();
            }
            boolean z12 = this.f24520y0;
            if (dVar12 == dVar11) {
                i6 = max4;
                H(0, q());
            } else {
                i6 = max4;
                cVar9.l(0);
                this.f24457Z = 0;
            }
            boolean z13 = false;
            int i21 = 0;
            boolean z14 = false;
            while (i21 < size2) {
                boolean z15 = z13;
                e eVar2 = (e) arrayList.get(i21);
                int i22 = i21;
                if (eVar2 instanceof h) {
                    h hVar = (h) eVar2;
                    cVar7 = cVar9;
                    if (hVar.f24527x0 == 1) {
                        int i23 = hVar.f24524u0;
                        if (i23 != -1) {
                            hVar.P(i23);
                        } else if (hVar.f24525v0 != -1 && A()) {
                            hVar.P(q() - hVar.f24525v0);
                        } else if (A()) {
                            hVar.P((int) ((hVar.f24523t0 * q()) + 0.5f));
                        }
                        z15 = true;
                    }
                } else {
                    cVar7 = cVar9;
                    if ((eVar2 instanceof C2173a) && ((C2173a) eVar2).S() == 0) {
                        z13 = z15;
                        z14 = true;
                        i21 = i22 + 1;
                        cVar9 = cVar7;
                    }
                }
                z13 = z15;
                i21 = i22 + 1;
                cVar9 = cVar7;
            }
            cVar = cVar9;
            if (z13) {
                for (int i24 = 0; i24 < size2; i24 = i18 + 1) {
                    e eVar3 = (e) arrayList.get(i24);
                    if (eVar3 instanceof h) {
                        h hVar2 = (h) eVar3;
                        i18 = i24;
                        if (hVar2.f24527x0 == 1) {
                            x.h.c(0, eVar, hVar2, z12);
                        }
                    } else {
                        i18 = i24;
                    }
                }
            }
            x.h.c(0, eVar, this, z12);
            if (z14) {
                for (int i25 = 0; i25 < size2; i25++) {
                    e eVar4 = (e) arrayList.get(i25);
                    if (eVar4 instanceof C2173a) {
                        C2173a c2173a = (C2173a) eVar4;
                        if (c2173a.S() == 0 && c2173a.R()) {
                            x.h.c(1, eVar, c2173a, z12);
                        }
                    }
                }
            }
            if (dVar13 == dVar11) {
                I(0, k());
            } else {
                cVar8.l(0);
                this.f24459a0 = 0;
            }
            int i26 = 0;
            boolean z16 = false;
            boolean z17 = false;
            while (i26 < size2) {
                e eVar5 = (e) arrayList.get(i26);
                int i27 = i26;
                if (eVar5 instanceof h) {
                    h hVar3 = (h) eVar5;
                    if (hVar3.f24527x0 == 0) {
                        int i28 = hVar3.f24524u0;
                        if (i28 != -1) {
                            hVar3.P(i28);
                        } else if (hVar3.f24525v0 != -1 && B()) {
                            hVar3.P(k() - hVar3.f24525v0);
                        } else if (B()) {
                            hVar3.P((int) ((hVar3.f24523t0 * k()) + 0.5f));
                        }
                        z16 = true;
                    }
                } else if ((eVar5 instanceof C2173a) && ((C2173a) eVar5).S() == 1) {
                    z17 = true;
                }
                i26 = i27 + 1;
            }
            if (z16) {
                for (int i29 = 0; i29 < size2; i29++) {
                    e eVar6 = (e) arrayList.get(i29);
                    if (eVar6 instanceof h) {
                        h hVar4 = (h) eVar6;
                        if (hVar4.f24527x0 == 0) {
                            x.h.i(1, eVar, hVar4);
                        }
                    }
                }
            }
            x.h.i(0, eVar, this);
            if (z17) {
                for (int i30 = 0; i30 < size2; i30++) {
                    e eVar7 = (e) arrayList.get(i30);
                    if (eVar7 instanceof C2173a) {
                        C2173a c2173a2 = (C2173a) eVar7;
                        if (c2173a2.S() == 1 && c2173a2.R()) {
                            x.h.i(1, eVar, c2173a2);
                        }
                    }
                }
            }
            for (int i31 = 0; i31 < size2; i31++) {
                e eVar8 = (e) arrayList.get(i31);
                if (eVar8.z() && x.h.a(eVar8)) {
                    T(eVar8, eVar, x.h.f24975a);
                    if (eVar8 instanceof h) {
                        if (((h) eVar8).f24527x0 == 0) {
                            x.h.i(0, eVar, eVar8);
                        } else {
                            x.h.c(0, eVar, eVar8, z12);
                        }
                    } else {
                        x.h.c(0, eVar, eVar8, z12);
                        x.h.i(0, eVar, eVar8);
                    }
                }
            }
            for (int i32 = 0; i32 < size; i32++) {
                e eVar9 = (e) this.f24515t0.get(i32);
                if (eVar9.z() && !(eVar9 instanceof h) && !(eVar9 instanceof C2173a) && !(eVar9 instanceof l) && !eVar9.f24437F) {
                    d j6 = eVar9.j(0);
                    d j7 = eVar9.j(1);
                    if (j6 != dVar10 || eVar9.f24489r == 1 || j7 != dVar10 || eVar9.f24491s == 1) {
                        T(eVar9, this.f24519x0, new Object());
                    }
                }
            }
        } else {
            i6 = max4;
            cVar = cVar9;
        }
        d dVar14 = d.f24428l;
        u.c cVar10 = this.f24521z0;
        if (size <= 2 || ((dVar9 != dVar14 && dVar8 != dVar14) || !j.c(this.f24506G0, 1024))) {
            i7 = size;
            cVar2 = cVar10;
            dVar = dVar8;
            cVar3 = cVar8;
            i8 = i6;
            i9 = max3;
            dVar2 = dVar14;
            dVar3 = dVar9;
            dVar4 = dVar11;
        } else {
            androidx.constraintlayout.widget.e eVar10 = this.f24519x0;
            ArrayList arrayList2 = this.f24515t0;
            int size3 = arrayList2.size();
            int i33 = 0;
            while (i33 < size3) {
                e eVar11 = (e) arrayList2.get(i33);
                d[] dVarArr4 = this.f24451T;
                d dVar15 = dVarArr4[0];
                int i34 = i33;
                d dVar16 = dVarArr4[1];
                cVar3 = cVar8;
                d[] dVarArr5 = eVar11.f24451T;
                i7 = size;
                if (!x.h.h(dVar15, dVar16, dVarArr5[0], dVarArr5[1]) || (eVar11 instanceof g)) {
                    i13 = max3;
                    dVar2 = dVar14;
                    cVar2 = cVar10;
                    dVar7 = dVar9;
                    dVar6 = dVar8;
                    dVar4 = dVar11;
                    break;
                }
                i33 = i34 + 1;
                cVar8 = cVar3;
                size = i7;
            }
            i7 = size;
            cVar3 = cVar8;
            i13 = max3;
            dVar6 = dVar8;
            ArrayList arrayList3 = null;
            int i35 = 0;
            ArrayList arrayList4 = null;
            ArrayList arrayList5 = null;
            ArrayList arrayList6 = null;
            ArrayList arrayList7 = null;
            ArrayList arrayList8 = null;
            while (i35 < size3) {
                int i36 = i35;
                e eVar12 = (e) arrayList2.get(i35);
                d dVar17 = dVar9;
                d[] dVarArr6 = this.f24451T;
                d dVar18 = dVarArr6[0];
                d dVar19 = dVar11;
                d dVar20 = dVarArr6[1];
                u.c cVar11 = cVar10;
                d[] dVarArr7 = eVar12.f24451T;
                d dVar21 = dVar14;
                if (!x.h.h(dVar18, dVar20, dVarArr7[0], dVarArr7[1])) {
                    T(eVar12, eVar10, this.f24514O0);
                }
                boolean z18 = eVar12 instanceof h;
                if (z18) {
                    h hVar5 = (h) eVar12;
                    if (hVar5.f24527x0 == 0) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                        }
                        arrayList7.add(hVar5);
                    }
                    if (hVar5.f24527x0 == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(hVar5);
                    }
                }
                if (eVar12 instanceof i) {
                    if (eVar12 instanceof C2173a) {
                        C2173a c2173a3 = (C2173a) eVar12;
                        if (c2173a3.S() == 0) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(c2173a3);
                        }
                        if (c2173a3.S() == 1) {
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                            }
                            arrayList8.add(c2173a3);
                        }
                    } else {
                        i iVar = (i) eVar12;
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        arrayList6.add(iVar);
                        if (arrayList8 == null) {
                            arrayList8 = new ArrayList();
                        }
                        arrayList8.add(iVar);
                    }
                }
                if (eVar12.f24440I.f24424f == null && eVar12.f24442K.f24424f == null && !z18 && !(eVar12 instanceof C2173a)) {
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                    }
                    arrayList5.add(eVar12);
                }
                if (eVar12.f24441J.f24424f == null && eVar12.f24443L.f24424f == null && eVar12.f24444M.f24424f == null && !z18 && !(eVar12 instanceof C2173a)) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(eVar12);
                }
                i35 = i36 + 1;
                dVar9 = dVar17;
                cVar10 = cVar11;
                dVar11 = dVar19;
                dVar14 = dVar21;
            }
            d dVar22 = dVar14;
            u.c cVar12 = cVar10;
            dVar7 = dVar9;
            d dVar23 = dVar11;
            ArrayList arrayList9 = new ArrayList();
            if (arrayList4 != null) {
                int size4 = arrayList4.size();
                int i37 = 0;
                while (i37 < size4) {
                    Object obj = arrayList4.get(i37);
                    i37++;
                    x.h.b((h) obj, 0, arrayList9, null);
                }
            }
            if (arrayList6 != null) {
                int size5 = arrayList6.size();
                int i38 = 0;
                while (i38 < size5) {
                    Object obj2 = arrayList6.get(i38);
                    i38++;
                    i iVar2 = (i) obj2;
                    n b6 = x.h.b(iVar2, 0, arrayList9, null);
                    iVar2.Q(0, arrayList9, b6);
                    b6.a(arrayList9);
                }
            }
            HashSet hashSet = i(2).f24420a;
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    x.h.b(((c) it.next()).f24423d, 0, arrayList9, null);
                }
            }
            HashSet hashSet2 = i(4).f24420a;
            if (hashSet2 != null) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    x.h.b(((c) it2.next()).f24423d, 0, arrayList9, null);
                }
            }
            HashSet hashSet3 = i(7).f24420a;
            if (hashSet3 != null) {
                Iterator it3 = hashSet3.iterator();
                while (it3.hasNext()) {
                    x.h.b(((c) it3.next()).f24423d, 0, arrayList9, null);
                }
            }
            if (arrayList5 != null) {
                int size6 = arrayList5.size();
                int i39 = 0;
                while (i39 < size6) {
                    Object obj3 = arrayList5.get(i39);
                    i39++;
                    x.h.b((e) obj3, 0, arrayList9, null);
                }
            }
            if (arrayList7 != null) {
                int size7 = arrayList7.size();
                int i40 = 0;
                while (i40 < size7) {
                    Object obj4 = arrayList7.get(i40);
                    i40++;
                    x.h.b((h) obj4, 1, arrayList9, null);
                }
            }
            if (arrayList8 != null) {
                int size8 = arrayList8.size();
                int i41 = 0;
                while (i41 < size8) {
                    Object obj5 = arrayList8.get(i41);
                    i41++;
                    i iVar3 = (i) obj5;
                    n b7 = x.h.b(iVar3, 1, arrayList9, null);
                    iVar3.Q(1, arrayList9, b7);
                    b7.a(arrayList9);
                }
            }
            HashSet hashSet4 = i(3).f24420a;
            if (hashSet4 != null) {
                Iterator it4 = hashSet4.iterator();
                while (it4.hasNext()) {
                    x.h.b(((c) it4.next()).f24423d, 1, arrayList9, null);
                }
            }
            HashSet hashSet5 = i(6).f24420a;
            if (hashSet5 != null) {
                Iterator it5 = hashSet5.iterator();
                while (it5.hasNext()) {
                    x.h.b(((c) it5.next()).f24423d, 1, arrayList9, null);
                }
            }
            HashSet hashSet6 = i(5).f24420a;
            if (hashSet6 != null) {
                Iterator it6 = hashSet6.iterator();
                while (it6.hasNext()) {
                    x.h.b(((c) it6.next()).f24423d, 1, arrayList9, null);
                }
            }
            HashSet hashSet7 = i(7).f24420a;
            if (hashSet7 != null) {
                Iterator it7 = hashSet7.iterator();
                while (it7.hasNext()) {
                    x.h.b(((c) it7.next()).f24423d, 1, arrayList9, null);
                }
            }
            if (arrayList3 != null) {
                int size9 = arrayList3.size();
                int i42 = 0;
                while (i42 < size9) {
                    Object obj6 = arrayList3.get(i42);
                    i42++;
                    x.h.b((e) obj6, 1, arrayList9, null);
                }
            }
            for (int i43 = 0; i43 < size3; i43++) {
                e eVar13 = (e) arrayList2.get(i43);
                d[] dVarArr8 = eVar13.f24451T;
                if (dVarArr8[0] == dVar10 && dVarArr8[1] == dVar10) {
                    int i44 = eVar13.f24490r0;
                    int size10 = arrayList9.size();
                    int i45 = 0;
                    while (true) {
                        if (i45 < size10) {
                            nVar3 = (n) arrayList9.get(i45);
                            if (i44 == nVar3.f24983b) {
                                break;
                            } else {
                                i45++;
                            }
                        } else {
                            nVar3 = null;
                            break;
                        }
                    }
                    int i46 = eVar13.f24492s0;
                    int size11 = arrayList9.size();
                    int i47 = 0;
                    while (true) {
                        if (i47 < size11) {
                            nVar4 = (n) arrayList9.get(i47);
                            if (i46 == nVar4.f24983b) {
                                break;
                            } else {
                                i47++;
                            }
                        } else {
                            nVar4 = null;
                            break;
                        }
                    }
                    if (nVar3 != null && nVar4 != null) {
                        nVar3.c(0, nVar4);
                        nVar4.f24984c = 2;
                        arrayList9.remove(nVar3);
                    }
                }
            }
            if (arrayList9.size() <= 1) {
                cVar2 = cVar12;
                dVar4 = dVar23;
                dVar2 = dVar22;
            } else {
                dVar2 = dVar22;
                if (this.f24451T[0] == dVar2) {
                    int size12 = arrayList9.size();
                    int i48 = 0;
                    int i49 = 0;
                    nVar = null;
                    while (i49 < size12) {
                        Object obj7 = arrayList9.get(i49);
                        i49++;
                        n nVar5 = (n) obj7;
                        if (nVar5.f24984c != 1) {
                            u.c cVar13 = cVar12;
                            int b8 = nVar5.b(cVar13, 0);
                            if (b8 > i48) {
                                nVar = nVar5;
                                i48 = b8;
                            }
                            cVar12 = cVar13;
                        }
                    }
                    cVar2 = cVar12;
                    dVar4 = dVar23;
                    if (nVar != null) {
                        K(dVar4);
                        M(i48);
                        if (this.f24451T[1] == dVar2) {
                            int size13 = arrayList9.size();
                            int i50 = 0;
                            int i51 = 0;
                            nVar2 = null;
                            while (i51 < size13) {
                                Object obj8 = arrayList9.get(i51);
                                i51++;
                                n nVar6 = (n) obj8;
                                if (nVar6.f24984c != 0 && (b2 = nVar6.b(cVar2, 1)) > i50) {
                                    nVar2 = nVar6;
                                    i50 = b2;
                                }
                            }
                            if (nVar2 != null) {
                                L(dVar4);
                                J(i50);
                                if (nVar == null || nVar2 != null) {
                                    dVar3 = dVar7;
                                    if (dVar3 == dVar2) {
                                        i14 = i13;
                                        if (i14 < q() && i14 > 0) {
                                            M(i14);
                                            this.f24507H0 = true;
                                        } else {
                                            i15 = q();
                                            dVar = dVar6;
                                            if (dVar != dVar2) {
                                                i16 = i6;
                                                if (i16 < k() && i16 > 0) {
                                                    J(i16);
                                                    this.f24508I0 = true;
                                                } else {
                                                    i17 = k();
                                                    i8 = i17;
                                                    i9 = i15;
                                                    z5 = true;
                                                    if (U(64) && !U(128)) {
                                                        z6 = false;
                                                    } else {
                                                        z6 = true;
                                                    }
                                                    cVar2.getClass();
                                                    cVar2.f24214h = false;
                                                    if (this.f24506G0 == 0 && z6) {
                                                        c6 = 1;
                                                        cVar2.f24214h = true;
                                                    } else {
                                                        c6 = 1;
                                                    }
                                                    ArrayList arrayList10 = this.f24515t0;
                                                    dVarArr = this.f24451T;
                                                    if (dVarArr[0] == dVar2 && dVarArr[c6] != dVar2) {
                                                        z7 = false;
                                                    } else {
                                                        z7 = true;
                                                    }
                                                    this.f24502C0 = 0;
                                                    this.f24503D0 = 0;
                                                    i10 = i7;
                                                    for (i11 = 0; i11 < i10; i11++) {
                                                        e eVar14 = (e) this.f24515t0.get(i11);
                                                        if (eVar14 instanceof f) {
                                                            ((f) eVar14).S();
                                                        }
                                                    }
                                                    boolean U5 = U(64);
                                                    boolean z19 = z5;
                                                    int i52 = 0;
                                                    z8 = true;
                                                    while (z8) {
                                                        int i53 = i52 + 1;
                                                        try {
                                                            cVar2.t();
                                                            dVar5 = dVar4;
                                                        } catch (Exception e) {
                                                            e = e;
                                                            dVar5 = dVar4;
                                                        }
                                                        try {
                                                            this.f24502C0 = 0;
                                                            this.f24503D0 = 0;
                                                            g(cVar2);
                                                            for (int i54 = 0; i54 < i10; i54++) {
                                                                ((e) this.f24515t0.get(i54)).g(cVar2);
                                                            }
                                                            Q(cVar2);
                                                            try {
                                                                weakReference = this.f24509J0;
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                z10 = z7;
                                                                z11 = z19;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            z10 = z7;
                                                            z11 = z19;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            boolean[] zArr2 = j.f24531a;
                                                            if (z8) {
                                                            }
                                                            if (!z10) {
                                                            }
                                                            max = Math.max(this.f24463c0, q());
                                                            if (max > q()) {
                                                            }
                                                            max2 = Math.max(this.f24465d0, k());
                                                            if (max2 > k()) {
                                                            }
                                                            if (!z11) {
                                                            }
                                                            z19 = z11;
                                                            i12 = 8;
                                                            if (i53 <= i12) {
                                                            }
                                                            i52 = i53;
                                                            z7 = z10;
                                                            dVar4 = dVar5;
                                                        }
                                                        if (weakReference != null) {
                                                            try {
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                            }
                                                            if (weakReference.get() != null) {
                                                                c cVar14 = (c) this.f24509J0.get();
                                                                c cVar15 = cVar3;
                                                                try {
                                                                    k5 = cVar2.k(cVar15);
                                                                    cVar3 = cVar15;
                                                                } catch (Exception e8) {
                                                                    e = e8;
                                                                    cVar3 = cVar15;
                                                                }
                                                                try {
                                                                    cVar4 = this.f24521z0;
                                                                    z10 = z7;
                                                                    z11 = z19;
                                                                } catch (Exception e9) {
                                                                    e = e9;
                                                                    z10 = z7;
                                                                    z11 = z19;
                                                                    z8 = true;
                                                                    e.printStackTrace();
                                                                    System.out.println("EXCEPTION : " + e);
                                                                    boolean[] zArr22 = j.f24531a;
                                                                    if (z8) {
                                                                    }
                                                                    if (!z10) {
                                                                    }
                                                                    max = Math.max(this.f24463c0, q());
                                                                    if (max > q()) {
                                                                    }
                                                                    max2 = Math.max(this.f24465d0, k());
                                                                    if (max2 > k()) {
                                                                    }
                                                                    if (!z11) {
                                                                    }
                                                                    z19 = z11;
                                                                    i12 = 8;
                                                                    if (i53 <= i12) {
                                                                    }
                                                                    i52 = i53;
                                                                    z7 = z10;
                                                                    dVar4 = dVar5;
                                                                }
                                                                try {
                                                                    cVar4.f(cVar4.k(cVar14), k5, 0, 5);
                                                                    this.f24509J0 = null;
                                                                    weakReference2 = this.f24511L0;
                                                                    if (weakReference2 != null && weakReference2.get() != null) {
                                                                        c cVar16 = (c) this.f24511L0.get();
                                                                        u.g k6 = cVar2.k(this.f24443L);
                                                                        u.c cVar17 = this.f24521z0;
                                                                        cVar17.f(k6, cVar17.k(cVar16), 0, 5);
                                                                        this.f24511L0 = null;
                                                                    }
                                                                    weakReference3 = this.f24510K0;
                                                                    if (weakReference3 != null && weakReference3.get() != null) {
                                                                        c cVar18 = (c) this.f24510K0.get();
                                                                        cVar6 = cVar;
                                                                        try {
                                                                            u.g k7 = cVar2.k(cVar6);
                                                                            u.c cVar19 = this.f24521z0;
                                                                            cVar = cVar6;
                                                                            cVar19.f(cVar19.k(cVar18), k7, 0, 5);
                                                                            this.f24510K0 = null;
                                                                        } catch (Exception e10) {
                                                                            e = e10;
                                                                            cVar = cVar6;
                                                                            z8 = true;
                                                                            e.printStackTrace();
                                                                            System.out.println("EXCEPTION : " + e);
                                                                            boolean[] zArr222 = j.f24531a;
                                                                            if (z8) {
                                                                            }
                                                                            if (!z10) {
                                                                            }
                                                                            max = Math.max(this.f24463c0, q());
                                                                            if (max > q()) {
                                                                            }
                                                                            max2 = Math.max(this.f24465d0, k());
                                                                            if (max2 > k()) {
                                                                            }
                                                                            if (!z11) {
                                                                            }
                                                                            z19 = z11;
                                                                            i12 = 8;
                                                                            if (i53 <= i12) {
                                                                            }
                                                                            i52 = i53;
                                                                            z7 = z10;
                                                                            dVar4 = dVar5;
                                                                        }
                                                                    }
                                                                    weakReference4 = this.f24512M0;
                                                                    if (weakReference4 == null && weakReference4.get() != null) {
                                                                        c cVar20 = (c) this.f24512M0.get();
                                                                        u.g k8 = cVar2.k(this.f24442K);
                                                                        try {
                                                                            cVar5 = this.f24521z0;
                                                                        } catch (Exception e11) {
                                                                            e = e11;
                                                                            z8 = true;
                                                                            e.printStackTrace();
                                                                            System.out.println("EXCEPTION : " + e);
                                                                            boolean[] zArr2222 = j.f24531a;
                                                                            if (z8) {
                                                                            }
                                                                            if (!z10) {
                                                                            }
                                                                            max = Math.max(this.f24463c0, q());
                                                                            if (max > q()) {
                                                                            }
                                                                            max2 = Math.max(this.f24465d0, k());
                                                                            if (max2 > k()) {
                                                                            }
                                                                            if (!z11) {
                                                                            }
                                                                            z19 = z11;
                                                                            i12 = 8;
                                                                            if (i53 <= i12) {
                                                                            }
                                                                            i52 = i53;
                                                                            z7 = z10;
                                                                            dVar4 = dVar5;
                                                                        }
                                                                        try {
                                                                            cVar5.f(k8, cVar5.k(cVar20), 0, 5);
                                                                        } catch (Exception e12) {
                                                                            e = e12;
                                                                            z8 = true;
                                                                            e.printStackTrace();
                                                                            System.out.println("EXCEPTION : " + e);
                                                                            boolean[] zArr22222 = j.f24531a;
                                                                            if (z8) {
                                                                            }
                                                                            if (!z10) {
                                                                            }
                                                                            max = Math.max(this.f24463c0, q());
                                                                            if (max > q()) {
                                                                            }
                                                                            max2 = Math.max(this.f24465d0, k());
                                                                            if (max2 > k()) {
                                                                            }
                                                                            if (!z11) {
                                                                            }
                                                                            z19 = z11;
                                                                            i12 = 8;
                                                                            if (i53 <= i12) {
                                                                            }
                                                                            i52 = i53;
                                                                            z7 = z10;
                                                                            dVar4 = dVar5;
                                                                        }
                                                                        try {
                                                                            this.f24512M0 = null;
                                                                        } catch (Exception e13) {
                                                                            e = e13;
                                                                            z8 = true;
                                                                            e.printStackTrace();
                                                                            System.out.println("EXCEPTION : " + e);
                                                                            boolean[] zArr222222 = j.f24531a;
                                                                            if (z8) {
                                                                            }
                                                                            if (!z10) {
                                                                            }
                                                                            max = Math.max(this.f24463c0, q());
                                                                            if (max > q()) {
                                                                            }
                                                                            max2 = Math.max(this.f24465d0, k());
                                                                            if (max2 > k()) {
                                                                            }
                                                                            if (!z11) {
                                                                            }
                                                                            z19 = z11;
                                                                            i12 = 8;
                                                                            if (i53 <= i12) {
                                                                            }
                                                                            i52 = i53;
                                                                            z7 = z10;
                                                                            dVar4 = dVar5;
                                                                        }
                                                                    }
                                                                    cVar2.p();
                                                                    z8 = true;
                                                                } catch (Exception e14) {
                                                                    e = e14;
                                                                    z8 = true;
                                                                    e.printStackTrace();
                                                                    System.out.println("EXCEPTION : " + e);
                                                                    boolean[] zArr2222222 = j.f24531a;
                                                                    if (z8) {
                                                                    }
                                                                    if (!z10) {
                                                                    }
                                                                    max = Math.max(this.f24463c0, q());
                                                                    if (max > q()) {
                                                                    }
                                                                    max2 = Math.max(this.f24465d0, k());
                                                                    if (max2 > k()) {
                                                                    }
                                                                    if (!z11) {
                                                                    }
                                                                    z19 = z11;
                                                                    i12 = 8;
                                                                    if (i53 <= i12) {
                                                                    }
                                                                    i52 = i53;
                                                                    z7 = z10;
                                                                    dVar4 = dVar5;
                                                                }
                                                                boolean[] zArr22222222 = j.f24531a;
                                                                if (z8) {
                                                                    zArr22222222[2] = false;
                                                                    boolean U6 = U(64);
                                                                    O(cVar2, U6);
                                                                    int size14 = this.f24515t0.size();
                                                                    int i55 = 0;
                                                                    z8 = false;
                                                                    while (i55 < size14) {
                                                                        boolean[] zArr3 = zArr22222222;
                                                                        e eVar15 = (e) this.f24515t0.get(i55);
                                                                        eVar15.O(cVar2, U6);
                                                                        int i56 = i55;
                                                                        boolean z20 = U6;
                                                                        if (eVar15.f24469h != -1 || eVar15.f24471i != -1) {
                                                                            z8 = true;
                                                                        }
                                                                        i55 = i56 + 1;
                                                                        zArr22222222 = zArr3;
                                                                        U6 = z20;
                                                                    }
                                                                    zArr = zArr22222222;
                                                                } else {
                                                                    zArr = zArr22222222;
                                                                    O(cVar2, U5);
                                                                    for (int i57 = 0; i57 < i10; i57++) {
                                                                        ((e) this.f24515t0.get(i57)).O(cVar2, U5);
                                                                    }
                                                                    z8 = false;
                                                                }
                                                                if (!z10 && i53 < 8) {
                                                                    if (zArr[2]) {
                                                                        int i58 = 0;
                                                                        int i59 = 0;
                                                                        for (int i60 = 0; i60 < i10; i60++) {
                                                                            e eVar16 = (e) this.f24515t0.get(i60);
                                                                            i59 = Math.max(i59, eVar16.q() + eVar16.f24457Z);
                                                                            i58 = Math.max(i58, eVar16.k() + eVar16.f24459a0);
                                                                        }
                                                                        int max5 = Math.max(this.f24463c0, i59);
                                                                        int max6 = Math.max(this.f24465d0, i58);
                                                                        if (dVar3 == dVar2 && q() < max5) {
                                                                            M(max5);
                                                                            this.f24451T[0] = dVar2;
                                                                            z8 = true;
                                                                            z11 = true;
                                                                        }
                                                                        if (dVar == dVar2 && k() < max6) {
                                                                            J(max6);
                                                                            this.f24451T[1] = dVar2;
                                                                            z8 = true;
                                                                            z11 = true;
                                                                        }
                                                                    }
                                                                }
                                                                max = Math.max(this.f24463c0, q());
                                                                if (max > q()) {
                                                                    M(max);
                                                                    this.f24451T[0] = dVar5;
                                                                    z8 = true;
                                                                    z11 = true;
                                                                }
                                                                max2 = Math.max(this.f24465d0, k());
                                                                if (max2 > k()) {
                                                                    J(max2);
                                                                    r11 = 1;
                                                                    this.f24451T[1] = dVar5;
                                                                    z8 = true;
                                                                    z11 = true;
                                                                } else {
                                                                    r11 = 1;
                                                                }
                                                                if (!z11) {
                                                                    if (this.f24451T[0] == dVar2 && i9 > 0 && q() > i9) {
                                                                        this.f24507H0 = r11;
                                                                        this.f24451T[0] = dVar5;
                                                                        M(i9);
                                                                        z8 = true;
                                                                        z11 = true;
                                                                    }
                                                                    if (this.f24451T[r11] == dVar2 && i8 > 0 && k() > i8) {
                                                                        this.f24508I0 = r11;
                                                                        this.f24451T[r11] = dVar5;
                                                                        J(i8);
                                                                        i12 = 8;
                                                                        z19 = true;
                                                                        z8 = true;
                                                                        if (i53 <= i12) {
                                                                            z8 = false;
                                                                        }
                                                                        i52 = i53;
                                                                        z7 = z10;
                                                                        dVar4 = dVar5;
                                                                    }
                                                                }
                                                                z19 = z11;
                                                                i12 = 8;
                                                                if (i53 <= i12) {
                                                                }
                                                                i52 = i53;
                                                                z7 = z10;
                                                                dVar4 = dVar5;
                                                            }
                                                        }
                                                        z10 = z7;
                                                        z11 = z19;
                                                        weakReference2 = this.f24511L0;
                                                        if (weakReference2 != null) {
                                                            c cVar162 = (c) this.f24511L0.get();
                                                            u.g k62 = cVar2.k(this.f24443L);
                                                            u.c cVar172 = this.f24521z0;
                                                            cVar172.f(k62, cVar172.k(cVar162), 0, 5);
                                                            this.f24511L0 = null;
                                                        }
                                                        weakReference3 = this.f24510K0;
                                                        if (weakReference3 != null) {
                                                            c cVar182 = (c) this.f24510K0.get();
                                                            cVar6 = cVar;
                                                            u.g k72 = cVar2.k(cVar6);
                                                            u.c cVar192 = this.f24521z0;
                                                            cVar = cVar6;
                                                            cVar192.f(cVar192.k(cVar182), k72, 0, 5);
                                                            this.f24510K0 = null;
                                                        }
                                                        weakReference4 = this.f24512M0;
                                                        if (weakReference4 == null) {
                                                        }
                                                        cVar2.p();
                                                        z8 = true;
                                                        boolean[] zArr222222222 = j.f24531a;
                                                        if (z8) {
                                                        }
                                                        if (!z10) {
                                                        }
                                                        max = Math.max(this.f24463c0, q());
                                                        if (max > q()) {
                                                        }
                                                        max2 = Math.max(this.f24465d0, k());
                                                        if (max2 > k()) {
                                                        }
                                                        if (!z11) {
                                                        }
                                                        z19 = z11;
                                                        i12 = 8;
                                                        if (i53 <= i12) {
                                                        }
                                                        i52 = i53;
                                                        z7 = z10;
                                                        dVar4 = dVar5;
                                                    }
                                                    z9 = z19;
                                                    this.f24515t0 = arrayList10;
                                                    if (z9) {
                                                        d[] dVarArr9 = this.f24451T;
                                                        dVarArr9[0] = dVar3;
                                                        dVarArr9[1] = dVar;
                                                    }
                                                    E(cVar2.f24219m);
                                                }
                                            } else {
                                                i16 = i6;
                                            }
                                            i17 = i16;
                                            i8 = i17;
                                            i9 = i15;
                                            z5 = true;
                                            if (U(64)) {
                                            }
                                            z6 = true;
                                            cVar2.getClass();
                                            cVar2.f24214h = false;
                                            if (this.f24506G0 == 0) {
                                            }
                                            c6 = 1;
                                            ArrayList arrayList102 = this.f24515t0;
                                            dVarArr = this.f24451T;
                                            if (dVarArr[0] == dVar2) {
                                            }
                                            z7 = true;
                                            this.f24502C0 = 0;
                                            this.f24503D0 = 0;
                                            i10 = i7;
                                            while (i11 < i10) {
                                            }
                                            boolean U52 = U(64);
                                            boolean z192 = z5;
                                            int i522 = 0;
                                            z8 = true;
                                            while (z8) {
                                            }
                                            z9 = z192;
                                            this.f24515t0 = arrayList102;
                                            if (z9) {
                                            }
                                            E(cVar2.f24219m);
                                        }
                                    } else {
                                        i14 = i13;
                                    }
                                    i15 = i14;
                                    dVar = dVar6;
                                    if (dVar != dVar2) {
                                    }
                                    i17 = i16;
                                    i8 = i17;
                                    i9 = i15;
                                    z5 = true;
                                    if (U(64)) {
                                    }
                                    z6 = true;
                                    cVar2.getClass();
                                    cVar2.f24214h = false;
                                    if (this.f24506G0 == 0) {
                                    }
                                    c6 = 1;
                                    ArrayList arrayList1022 = this.f24515t0;
                                    dVarArr = this.f24451T;
                                    if (dVarArr[0] == dVar2) {
                                    }
                                    z7 = true;
                                    this.f24502C0 = 0;
                                    this.f24503D0 = 0;
                                    i10 = i7;
                                    while (i11 < i10) {
                                    }
                                    boolean U522 = U(64);
                                    boolean z1922 = z5;
                                    int i5222 = 0;
                                    z8 = true;
                                    while (z8) {
                                    }
                                    z9 = z1922;
                                    this.f24515t0 = arrayList1022;
                                    if (z9) {
                                    }
                                    E(cVar2.f24219m);
                                }
                            }
                        }
                        nVar2 = null;
                        if (nVar == null) {
                        }
                        dVar3 = dVar7;
                        if (dVar3 == dVar2) {
                        }
                        i15 = i14;
                        dVar = dVar6;
                        if (dVar != dVar2) {
                        }
                        i17 = i16;
                        i8 = i17;
                        i9 = i15;
                        z5 = true;
                        if (U(64)) {
                        }
                        z6 = true;
                        cVar2.getClass();
                        cVar2.f24214h = false;
                        if (this.f24506G0 == 0) {
                        }
                        c6 = 1;
                        ArrayList arrayList10222 = this.f24515t0;
                        dVarArr = this.f24451T;
                        if (dVarArr[0] == dVar2) {
                        }
                        z7 = true;
                        this.f24502C0 = 0;
                        this.f24503D0 = 0;
                        i10 = i7;
                        while (i11 < i10) {
                        }
                        boolean U5222 = U(64);
                        boolean z19222 = z5;
                        int i52222 = 0;
                        z8 = true;
                        while (z8) {
                        }
                        z9 = z19222;
                        this.f24515t0 = arrayList10222;
                        if (z9) {
                        }
                        E(cVar2.f24219m);
                    }
                } else {
                    cVar2 = cVar12;
                    dVar4 = dVar23;
                }
                nVar = null;
                if (this.f24451T[1] == dVar2) {
                }
                nVar2 = null;
                if (nVar == null) {
                }
                dVar3 = dVar7;
                if (dVar3 == dVar2) {
                }
                i15 = i14;
                dVar = dVar6;
                if (dVar != dVar2) {
                }
                i17 = i16;
                i8 = i17;
                i9 = i15;
                z5 = true;
                if (U(64)) {
                }
                z6 = true;
                cVar2.getClass();
                cVar2.f24214h = false;
                if (this.f24506G0 == 0) {
                }
                c6 = 1;
                ArrayList arrayList102222 = this.f24515t0;
                dVarArr = this.f24451T;
                if (dVarArr[0] == dVar2) {
                }
                z7 = true;
                this.f24502C0 = 0;
                this.f24503D0 = 0;
                i10 = i7;
                while (i11 < i10) {
                }
                boolean U52222 = U(64);
                boolean z192222 = z5;
                int i522222 = 0;
                z8 = true;
                while (z8) {
                }
                z9 = z192222;
                this.f24515t0 = arrayList102222;
                if (z9) {
                }
                E(cVar2.f24219m);
            }
            i8 = i6;
            dVar = dVar6;
            i9 = i13;
            dVar3 = dVar7;
        }
        z5 = false;
        if (U(64)) {
        }
        z6 = true;
        cVar2.getClass();
        cVar2.f24214h = false;
        if (this.f24506G0 == 0) {
        }
        c6 = 1;
        ArrayList arrayList1022222 = this.f24515t0;
        dVarArr = this.f24451T;
        if (dVarArr[0] == dVar2) {
        }
        z7 = true;
        this.f24502C0 = 0;
        this.f24503D0 = 0;
        i10 = i7;
        while (i11 < i10) {
        }
        boolean U522222 = U(64);
        boolean z1922222 = z5;
        int i5222222 = 0;
        z8 = true;
        while (z8) {
        }
        z9 = z1922222;
        this.f24515t0 = arrayList1022222;
        if (z9) {
        }
        E(cVar2.f24219m);
    }

    public final boolean U(int i6) {
        if ((this.f24506G0 & i6) == i6) {
            return true;
        }
        return false;
    }

    @Override // w.e
    public final void n(StringBuilder sb) {
        sb.append(this.f24473j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f24453V);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.f24454W);
        sb.append("\n");
        ArrayList arrayList = this.f24515t0;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((e) obj).n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
