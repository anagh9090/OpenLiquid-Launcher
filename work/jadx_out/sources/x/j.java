package x;

import java.util.ArrayList;
import w.C2173a;

/* loaded from: classes.dex */
public final class j extends o {
    @Override // x.InterfaceC2218d
    public final void a(InterfaceC2218d interfaceC2218d) {
        C2173a c2173a = (C2173a) this.f24987b;
        int i6 = c2173a.f24401v0;
        C2220f c2220f = this.f24991h;
        ArrayList arrayList = c2220f.f24973l;
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        int i9 = -1;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            int i10 = ((C2220f) obj).g;
            if (i9 == -1 || i10 < i9) {
                i9 = i10;
            }
            if (i7 < i10) {
                i7 = i10;
            }
        }
        if (i6 != 0 && i6 != 2) {
            c2220f.d(i7 + c2173a.f24403x0);
        } else {
            c2220f.d(i9 + c2173a.f24403x0);
        }
    }

    @Override // x.o
    public final void d() {
        w.e eVar = this.f24987b;
        if (eVar instanceof C2173a) {
            C2220f c2220f = this.f24991h;
            c2220f.f24965b = true;
            C2173a c2173a = (C2173a) eVar;
            int i6 = c2173a.f24401v0;
            boolean z5 = c2173a.f24402w0;
            int i7 = 0;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            c2220f.e = 7;
                            while (i7 < c2173a.f24530u0) {
                                w.e eVar2 = c2173a.f24529t0[i7];
                                if (z5 || eVar2.f24470h0 != 8) {
                                    C2220f c2220f2 = eVar2.e.f24992i;
                                    c2220f2.f24972k.add(c2220f);
                                    c2220f.f24973l.add(c2220f2);
                                }
                                i7++;
                            }
                            m(this.f24987b.e.f24991h);
                            m(this.f24987b.e.f24992i);
                            return;
                        }
                        return;
                    }
                    c2220f.e = 6;
                    while (i7 < c2173a.f24530u0) {
                        w.e eVar3 = c2173a.f24529t0[i7];
                        if (z5 || eVar3.f24470h0 != 8) {
                            C2220f c2220f3 = eVar3.e.f24991h;
                            c2220f3.f24972k.add(c2220f);
                            c2220f.f24973l.add(c2220f3);
                        }
                        i7++;
                    }
                    m(this.f24987b.e.f24991h);
                    m(this.f24987b.e.f24992i);
                    return;
                }
                c2220f.e = 5;
                while (i7 < c2173a.f24530u0) {
                    w.e eVar4 = c2173a.f24529t0[i7];
                    if (z5 || eVar4.f24470h0 != 8) {
                        C2220f c2220f4 = eVar4.f24464d.f24992i;
                        c2220f4.f24972k.add(c2220f);
                        c2220f.f24973l.add(c2220f4);
                    }
                    i7++;
                }
                m(this.f24987b.f24464d.f24991h);
                m(this.f24987b.f24464d.f24992i);
                return;
            }
            c2220f.e = 4;
            while (i7 < c2173a.f24530u0) {
                w.e eVar5 = c2173a.f24529t0[i7];
                if (z5 || eVar5.f24470h0 != 8) {
                    C2220f c2220f5 = eVar5.f24464d.f24991h;
                    c2220f5.f24972k.add(c2220f);
                    c2220f.f24973l.add(c2220f5);
                }
                i7++;
            }
            m(this.f24987b.f24464d.f24991h);
            m(this.f24987b.f24464d.f24992i);
        }
    }

    @Override // x.o
    public final void e() {
        w.e eVar = this.f24987b;
        if (eVar instanceof C2173a) {
            int i6 = ((C2173a) eVar).f24401v0;
            C2220f c2220f = this.f24991h;
            if (i6 != 0 && i6 != 1) {
                eVar.f24459a0 = c2220f.g;
            } else {
                eVar.f24457Z = c2220f.g;
            }
        }
    }

    @Override // x.o
    public final void f() {
        this.f24988c = null;
        this.f24991h.c();
    }

    @Override // x.o
    public final boolean k() {
        return false;
    }

    public final void m(C2220f c2220f) {
        C2220f c2220f2 = this.f24991h;
        c2220f2.f24972k.add(c2220f);
        c2220f.f24973l.add(c2220f2);
    }
}
