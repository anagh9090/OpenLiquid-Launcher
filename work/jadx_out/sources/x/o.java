package x;

/* loaded from: classes.dex */
public abstract class o implements InterfaceC2218d {

    /* renamed from: a, reason: collision with root package name */
    public int f24986a;

    /* renamed from: b, reason: collision with root package name */
    public w.e f24987b;

    /* renamed from: c, reason: collision with root package name */
    public l f24988c;

    /* renamed from: d, reason: collision with root package name */
    public w.d f24989d;
    public final g e = new g(this);

    /* renamed from: f, reason: collision with root package name */
    public int f24990f = 0;
    public boolean g = false;

    /* renamed from: h, reason: collision with root package name */
    public final C2220f f24991h = new C2220f(this);

    /* renamed from: i, reason: collision with root package name */
    public final C2220f f24992i = new C2220f(this);

    /* renamed from: j, reason: collision with root package name */
    public int f24993j = 1;

    public o(w.e eVar) {
        this.f24987b = eVar;
    }

    public static void b(C2220f c2220f, C2220f c2220f2, int i6) {
        c2220f.f24973l.add(c2220f2);
        c2220f.f24968f = i6;
        c2220f2.f24972k.add(c2220f);
    }

    public static C2220f h(w.c cVar) {
        w.c cVar2 = cVar.f24424f;
        if (cVar2 != null) {
            int a6 = u.f.a(cVar2.e);
            w.e eVar = cVar2.f24423d;
            if (a6 != 1) {
                if (a6 != 2) {
                    if (a6 != 3) {
                        if (a6 != 4) {
                            if (a6 != 5) {
                                return null;
                            }
                            return eVar.e.f24979k;
                        }
                        return eVar.e.f24992i;
                    }
                    return eVar.f24464d.f24992i;
                }
                return eVar.e.f24991h;
            }
            return eVar.f24464d.f24991h;
        }
        return null;
    }

    public static C2220f i(w.c cVar, int i6) {
        o oVar;
        w.c cVar2 = cVar.f24424f;
        if (cVar2 != null) {
            w.e eVar = cVar2.f24423d;
            if (i6 == 0) {
                oVar = eVar.f24464d;
            } else {
                oVar = eVar.e;
            }
            int a6 = u.f.a(cVar2.e);
            if (a6 != 1 && a6 != 2) {
                if (a6 != 3 && a6 != 4) {
                    return null;
                }
                return oVar.f24992i;
            }
            return oVar.f24991h;
        }
        return null;
    }

    public final void c(C2220f c2220f, C2220f c2220f2, int i6, g gVar) {
        c2220f.f24973l.add(c2220f2);
        c2220f.f24973l.add(this.e);
        c2220f.f24969h = i6;
        c2220f.f24970i = gVar;
        c2220f2.f24972k.add(c2220f);
        gVar.f24972k.add(c2220f);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i6, int i7) {
        if (i7 == 0) {
            w.e eVar = this.f24987b;
            int i8 = eVar.f24495v;
            int max = Math.max(eVar.f24494u, i6);
            if (i8 > 0) {
                max = Math.min(i8, i6);
            }
            if (max != i6) {
                return max;
            }
        } else {
            w.e eVar2 = this.f24987b;
            int i9 = eVar2.f24498y;
            int max2 = Math.max(eVar2.f24497x, i6);
            if (i9 > 0) {
                max2 = Math.min(i9, i6);
            }
            if (max2 != i6) {
                return max2;
            }
        }
        return i6;
    }

    public long j() {
        if (this.e.f24971j) {
            return r0.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r10.f24986a == 3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(w.c cVar, w.c cVar2, int i6) {
        float f6;
        o oVar;
        float f7;
        int i7;
        C2220f h6 = h(cVar);
        C2220f h7 = h(cVar2);
        if (h6.f24971j && h7.f24971j) {
            int e = cVar.e() + h6.g;
            int e4 = h7.g - cVar2.e();
            int i8 = e4 - e;
            g gVar = this.e;
            if (!gVar.f24971j) {
                w.d dVar = this.f24989d;
                w.d dVar2 = w.d.f24429m;
                if (dVar == dVar2) {
                    int i9 = this.f24986a;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                if (i9 == 3) {
                                    w.e eVar = this.f24987b;
                                    o oVar2 = eVar.f24464d;
                                    if (oVar2.f24989d == dVar2 && oVar2.f24986a == 3) {
                                        m mVar = eVar.e;
                                        if (mVar.f24989d == dVar2) {
                                        }
                                    }
                                    if (i6 == 0) {
                                        oVar2 = eVar.e;
                                    }
                                    if (oVar2.e.f24971j) {
                                        float f8 = eVar.f24455X;
                                        if (i6 == 1) {
                                            i7 = (int) ((r6.g / f8) + 0.5f);
                                        } else {
                                            i7 = (int) ((f8 * r6.g) + 0.5f);
                                        }
                                        gVar.d(i7);
                                    }
                                }
                            } else {
                                w.e eVar2 = this.f24987b;
                                w.e eVar3 = eVar2.f24452U;
                                if (eVar3 != null) {
                                    if (i6 == 0) {
                                        oVar = eVar3.f24464d;
                                    } else {
                                        oVar = eVar3.e;
                                    }
                                    if (oVar.e.f24971j) {
                                        if (i6 == 0) {
                                            f7 = eVar2.f24496w;
                                        } else {
                                            f7 = eVar2.f24499z;
                                        }
                                        gVar.d(g((int) ((r6.g * f7) + 0.5f), i6));
                                    }
                                }
                            }
                        } else {
                            gVar.d(Math.min(g(gVar.f24974m, i6), i8));
                        }
                    } else {
                        gVar.d(g(i8, i6));
                    }
                }
            }
            if (gVar.f24971j) {
                int i10 = gVar.g;
                C2220f c2220f = this.f24992i;
                C2220f c2220f2 = this.f24991h;
                if (i10 == i8) {
                    c2220f2.d(e);
                    c2220f.d(e4);
                    return;
                }
                if (i6 == 0) {
                    f6 = this.f24987b.f24466e0;
                } else {
                    f6 = this.f24987b.f0;
                }
                if (h6 == h7) {
                    e = h6.g;
                    e4 = h7.g;
                    f6 = 0.5f;
                }
                c2220f2.d((int) ((((e4 - e) - i10) * f6) + e + 0.5f));
                c2220f.d(c2220f2.g + gVar.g);
            }
        }
    }
}
