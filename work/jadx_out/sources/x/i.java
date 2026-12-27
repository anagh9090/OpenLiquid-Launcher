package x;

/* loaded from: classes.dex */
public final class i extends o {
    @Override // x.InterfaceC2218d
    public final void a(InterfaceC2218d interfaceC2218d) {
        C2220f c2220f = this.f24991h;
        if (!c2220f.f24966c || c2220f.f24971j) {
            return;
        }
        c2220f.d((int) ((((C2220f) c2220f.f24973l.get(0)).g * ((w.h) this.f24987b).f24523t0) + 0.5f));
    }

    @Override // x.o
    public final void d() {
        w.e eVar = this.f24987b;
        w.h hVar = (w.h) eVar;
        int i6 = hVar.f24524u0;
        int i7 = hVar.f24525v0;
        int i8 = hVar.f24527x0;
        C2220f c2220f = this.f24991h;
        if (i8 == 1) {
            if (i6 != -1) {
                c2220f.f24973l.add(eVar.f24452U.f24464d.f24991h);
                this.f24987b.f24452U.f24464d.f24991h.f24972k.add(c2220f);
                c2220f.f24968f = i6;
            } else if (i7 != -1) {
                c2220f.f24973l.add(eVar.f24452U.f24464d.f24992i);
                this.f24987b.f24452U.f24464d.f24992i.f24972k.add(c2220f);
                c2220f.f24968f = -i7;
            } else {
                c2220f.f24965b = true;
                c2220f.f24973l.add(eVar.f24452U.f24464d.f24992i);
                this.f24987b.f24452U.f24464d.f24992i.f24972k.add(c2220f);
            }
            m(this.f24987b.f24464d.f24991h);
            m(this.f24987b.f24464d.f24992i);
            return;
        }
        if (i6 != -1) {
            c2220f.f24973l.add(eVar.f24452U.e.f24991h);
            this.f24987b.f24452U.e.f24991h.f24972k.add(c2220f);
            c2220f.f24968f = i6;
        } else if (i7 != -1) {
            c2220f.f24973l.add(eVar.f24452U.e.f24992i);
            this.f24987b.f24452U.e.f24992i.f24972k.add(c2220f);
            c2220f.f24968f = -i7;
        } else {
            c2220f.f24965b = true;
            c2220f.f24973l.add(eVar.f24452U.e.f24992i);
            this.f24987b.f24452U.e.f24992i.f24972k.add(c2220f);
        }
        m(this.f24987b.e.f24991h);
        m(this.f24987b.e.f24992i);
    }

    @Override // x.o
    public final void e() {
        w.e eVar = this.f24987b;
        int i6 = ((w.h) eVar).f24527x0;
        C2220f c2220f = this.f24991h;
        if (i6 == 1) {
            eVar.f24457Z = c2220f.g;
        } else {
            eVar.f24459a0 = c2220f.g;
        }
    }

    @Override // x.o
    public final void f() {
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
