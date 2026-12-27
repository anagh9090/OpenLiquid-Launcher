package Q3;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements R3.a, I3.e, R3.e {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2759k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f2760l;

    public /* synthetic */ f(g gVar, int i6) {
        this.f2759k = i6;
        this.f2760l = gVar;
    }

    @Override // R3.e
    public void a(boolean z5) {
        g gVar = this.f2760l;
        P3.n nVar = gVar.f2762b;
        if (nVar.f2578q != z5) {
            nVar.f2578q = z5;
            nVar.f2565b = "";
            nVar.f(10);
        }
        gVar.d(z5, nVar.f2580s);
    }

    @Override // R3.a
    public void b(int i6, boolean z5) {
        switch (this.f2759k) {
            case 0:
                g gVar = this.f2760l;
                if (z5) {
                    P3.n nVar = gVar.f2762b;
                    nVar.getClass();
                    int b2 = P3.n.b(i6, 0, 100);
                    if (nVar.f2575n != b2) {
                        nVar.f2575n = b2;
                        nVar.d();
                        nVar.f(6);
                        return;
                    }
                    return;
                }
                gVar.getClass();
                return;
            case 1:
            default:
                g gVar2 = this.f2760l;
                if (z5) {
                    P3.n nVar2 = gVar2.f2762b;
                    nVar2.getClass();
                    int b6 = P3.n.b(i6, 80, 120);
                    if (nVar2.f2579r != b6) {
                        nVar2.f2579r = b6;
                        nVar2.f2565b = "";
                        nVar2.f(2);
                        return;
                    }
                    return;
                }
                gVar2.getClass();
                return;
            case 2:
                g gVar3 = this.f2760l;
                if (z5) {
                    P3.n nVar3 = gVar3.f2762b;
                    nVar3.getClass();
                    int b7 = P3.n.b(i6, 80, 130);
                    if (nVar3.f2577p != b7) {
                        nVar3.f2577p = b7;
                        nVar3.f2565b = "";
                        nVar3.f(10);
                        return;
                    }
                    return;
                }
                gVar3.getClass();
                return;
        }
    }

    @Override // I3.e
    public void d(int i6, int i7, int i8) {
        boolean z5;
        switch (this.f2759k) {
            case 1:
                g gVar = this.f2760l;
                if (!gVar.f2767i) {
                    int i9 = (-16777216) | i8;
                    P3.n nVar = gVar.f2762b;
                    if (nVar.f2574m != i9) {
                        nVar.f2574m = i9;
                        nVar.d();
                        nVar.f(6);
                    }
                    if (nVar.f2575n == 0) {
                        int b2 = P3.n.b(20, 0, 100);
                        if (nVar.f2575n != b2) {
                            nVar.f2575n = b2;
                            nVar.d();
                            nVar.f(6);
                        }
                        gVar.f2765f.b(20);
                        return;
                    }
                    return;
                }
                return;
            default:
                g gVar2 = this.f2760l;
                if (!gVar2.f2775q) {
                    P3.n nVar2 = gVar2.f2762b;
                    if (nVar2.f2578q) {
                        int i10 = i8 | (-16777216);
                        if (nVar2.f2581t == i10 && !nVar2.f2580s) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        nVar2.f2581t = i10;
                        nVar2.f2580s = false;
                        if (z5) {
                            nVar2.f2565b = "";
                            nVar2.f(2);
                        }
                        gVar2.c(false);
                        gVar2.d(true, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
