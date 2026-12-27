package Q3;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements R3.a, I3.e {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2796k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ n f2797l;

    public /* synthetic */ l(n nVar, int i6) {
        this.f2796k = i6;
        this.f2797l = nVar;
    }

    @Override // R3.a
    public void b(int i6, boolean z5) {
        switch (this.f2796k) {
            case 0:
                n nVar = this.f2797l;
                if (z5) {
                    P3.n nVar2 = nVar.f2804b;
                    nVar2.getClass();
                    int b2 = P3.n.b(i6, 0, 100);
                    if (nVar2.f2572k != b2) {
                        nVar2.f2572k = b2;
                        nVar2.d();
                        nVar2.f(5);
                        return;
                    }
                    return;
                }
                nVar.getClass();
                return;
            default:
                n nVar3 = this.f2797l;
                if (z5) {
                    P3.n nVar4 = nVar3.f2804b;
                    nVar4.getClass();
                    int b6 = P3.n.b(i6, 0, 100);
                    if (nVar4.f2573l != b6) {
                        nVar4.f2573l = b6;
                        nVar4.d();
                        nVar4.f(2);
                        return;
                    }
                    return;
                }
                nVar3.getClass();
                return;
        }
    }

    @Override // I3.e
    public void d(int i6, int i7, int i8) {
        boolean z5;
        P3.n nVar = this.f2797l.f2804b;
        if (nVar.f2570i == i6 && nVar.f2571j == i7 && nVar.f2569h == i8) {
            z5 = false;
        } else {
            z5 = true;
        }
        nVar.f2570i = P3.n.b(i6, 0, 256);
        nVar.f2571j = P3.n.b(i7, 0, 255);
        nVar.f2569h = i8;
        if (z5) {
            nVar.d();
            nVar.f(2);
        }
    }
}
