package x;

import java.util.ArrayList;

/* renamed from: x.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2217c extends o {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f24956k;

    /* renamed from: l, reason: collision with root package name */
    public int f24957l;

    public C2217c(w.e eVar, int i6) {
        super(eVar);
        w.e eVar2;
        o oVar;
        int i7;
        o oVar2;
        this.f24956k = new ArrayList();
        this.f24990f = i6;
        w.e eVar3 = this.f24987b;
        w.e m5 = eVar3.m(i6);
        while (true) {
            w.e eVar4 = m5;
            eVar2 = eVar3;
            eVar3 = eVar4;
            if (eVar3 == null) {
                break;
            } else {
                m5 = eVar3.m(this.f24990f);
            }
        }
        this.f24987b = eVar2;
        int i8 = this.f24990f;
        if (i8 == 0) {
            oVar = eVar2.f24464d;
        } else if (i8 == 1) {
            oVar = eVar2.e;
        } else {
            oVar = null;
        }
        ArrayList arrayList = this.f24956k;
        arrayList.add(oVar);
        w.e l2 = eVar2.l(this.f24990f);
        while (l2 != null) {
            int i9 = this.f24990f;
            if (i9 == 0) {
                oVar2 = l2.f24464d;
            } else if (i9 == 1) {
                oVar2 = l2.e;
            } else {
                oVar2 = null;
            }
            arrayList.add(oVar2);
            l2 = l2.l(this.f24990f);
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            o oVar3 = (o) obj;
            int i11 = this.f24990f;
            if (i11 == 0) {
                oVar3.f24987b.f24460b = this;
            } else if (i11 == 1) {
                oVar3.f24987b.f24462c = this;
            }
        }
        if (this.f24990f == 0 && ((w.f) this.f24987b.f24452U).f24520y0 && arrayList.size() > 1) {
            this.f24987b = ((o) arrayList.get(arrayList.size() - 1)).f24987b;
        }
        if (this.f24990f == 0) {
            i7 = this.f24987b.f24476k0;
        } else {
            i7 = this.f24987b.f24478l0;
        }
        this.f24957l = i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:289:0x03a3, code lost:
    
        r2 = r2 - r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e4  */
    @Override // x.InterfaceC2218d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(InterfaceC2218d interfaceC2218d) {
        boolean z5;
        int i6;
        w.d dVar;
        boolean z6;
        int i7;
        int i8;
        int i9;
        float f6;
        int i10;
        int i11;
        float f7;
        float f8;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z7;
        boolean z8;
        int i27;
        int i28;
        C2220f c2220f = this.f24991h;
        if (c2220f.f24971j) {
            C2220f c2220f2 = this.f24992i;
            if (c2220f2.f24971j) {
                w.e eVar = this.f24987b.f24452U;
                if (eVar instanceof w.f) {
                    z5 = ((w.f) eVar).f24520y0;
                } else {
                    z5 = false;
                }
                int i29 = c2220f2.g - c2220f.g;
                ArrayList arrayList = this.f24956k;
                int size = arrayList.size();
                int i30 = 0;
                while (true) {
                    i6 = -1;
                    if (i30 < size) {
                        if (((o) arrayList.get(i30)).f24987b.f24470h0 != 8) {
                            break;
                        } else {
                            i30++;
                        }
                    } else {
                        i30 = -1;
                        break;
                    }
                }
                int i31 = size - 1;
                int i32 = i31;
                while (true) {
                    if (i32 < 0) {
                        break;
                    }
                    if (((o) arrayList.get(i32)).f24987b.f24470h0 != 8) {
                        i6 = i32;
                        break;
                    }
                    i32--;
                }
                int i33 = 0;
                while (true) {
                    dVar = w.d.f24429m;
                    if (i33 < 2) {
                        int i34 = 0;
                        i9 = 0;
                        i25 = 0;
                        i26 = 0;
                        f6 = 0.0f;
                        while (i34 < size) {
                            o oVar = (o) arrayList.get(i34);
                            w.e eVar2 = oVar.f24987b;
                            boolean z9 = z5;
                            int i35 = i33;
                            if (eVar2.f24470h0 != 8) {
                                i26++;
                                if (i34 > 0 && i34 >= i30) {
                                    i9 += oVar.f24991h.f24968f;
                                }
                                g gVar = oVar.e;
                                int i36 = gVar.g;
                                if (oVar.f24989d != dVar) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (z7) {
                                    int i37 = this.f24990f;
                                    z8 = z7;
                                    if (i37 != 0 || eVar2.f24464d.e.f24971j) {
                                        if (i37 != 1 || eVar2.e.e.f24971j) {
                                            i27 = i9;
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                    z8 = z7;
                                    i27 = i9;
                                    if (oVar.f24986a == 1 && i35 == 0) {
                                        i28 = gVar.f24974m;
                                        i25++;
                                    } else if (gVar.f24971j) {
                                        i28 = i36;
                                    }
                                    z8 = true;
                                    if (z8) {
                                        i25++;
                                        float f9 = eVar2.f24480m0[this.f24990f];
                                        if (f9 >= 0.0f) {
                                            f6 += f9;
                                        }
                                        i9 = i27;
                                    } else {
                                        i9 = i27 + i28;
                                    }
                                    if (i34 < i31 && i34 < i6) {
                                        i9 += -oVar.f24992i.f24968f;
                                    }
                                }
                                i28 = i36;
                                if (z8) {
                                }
                                if (i34 < i31) {
                                    i9 += -oVar.f24992i.f24968f;
                                }
                            }
                            i34++;
                            z5 = z9;
                            i33 = i35;
                        }
                        z6 = z5;
                        int i38 = i33;
                        if (i9 < i29 || i25 == 0) {
                            break;
                        }
                        i33 = i38 + 1;
                        z5 = z6;
                    } else {
                        z6 = z5;
                        i7 = 0;
                        i8 = 0;
                        i9 = 0;
                        f6 = 0.0f;
                        break;
                    }
                }
                i7 = i25;
                i8 = i26;
                int i39 = c2220f.g;
                if (z6) {
                    i39 = c2220f2.g;
                }
                if (i9 > i29) {
                    if (z6) {
                        i39 += (int) (((i9 - i29) / 2.0f) + 0.5f);
                    } else {
                        i39 -= (int) (((i9 - i29) / 2.0f) + 0.5f);
                    }
                }
                if (i7 > 0) {
                    float f10 = i29 - i9;
                    int i40 = (int) ((f10 / i7) + 0.5f);
                    int i41 = 0;
                    int i42 = 0;
                    while (i41 < size) {
                        o oVar2 = (o) arrayList.get(i41);
                        int i43 = i39;
                        w.e eVar3 = oVar2.f24987b;
                        int i44 = i7;
                        float f11 = f10;
                        if (eVar3.f24470h0 != 8 && oVar2.f24989d == dVar) {
                            g gVar2 = oVar2.e;
                            if (!gVar2.f24971j) {
                                if (f6 > 0.0f) {
                                    i19 = (int) (((eVar3.f24480m0[this.f24990f] * f11) / f6) + 0.5f);
                                    i20 = i40;
                                } else {
                                    i19 = i40;
                                    i20 = i19;
                                }
                                if (this.f24990f == 0) {
                                    i21 = eVar3.f24495v;
                                    i22 = eVar3.f24494u;
                                } else {
                                    i21 = eVar3.f24498y;
                                    i22 = eVar3.f24497x;
                                }
                                i23 = i41;
                                if (oVar2.f24986a == 1) {
                                    i24 = Math.min(i19, gVar2.f24974m);
                                } else {
                                    i24 = i19;
                                }
                                int max = Math.max(i22, i24);
                                if (i21 > 0) {
                                    max = Math.min(i21, max);
                                }
                                if (max != i19) {
                                    i42++;
                                    i19 = max;
                                }
                                gVar2.d(i19);
                                i41 = i23 + 1;
                                i39 = i43;
                                i7 = i44;
                                f10 = f11;
                                i40 = i20;
                            }
                        }
                        i20 = i40;
                        i23 = i41;
                        i41 = i23 + 1;
                        i39 = i43;
                        i7 = i44;
                        f10 = f11;
                        i40 = i20;
                    }
                    i10 = i39;
                    int i45 = i7;
                    f7 = 0.5f;
                    if (i42 > 0) {
                        i7 = i45 - i42;
                        i9 = 0;
                        for (int i46 = 0; i46 < size; i46++) {
                            o oVar3 = (o) arrayList.get(i46);
                            if (oVar3.f24987b.f24470h0 != 8) {
                                if (i46 > 0 && i46 >= i30) {
                                    i9 += oVar3.f24991h.f24968f;
                                }
                                i9 += oVar3.e.g;
                                if (i46 < i31 && i46 < i6) {
                                    i9 += -oVar3.f24992i.f24968f;
                                }
                            }
                        }
                    } else {
                        i7 = i45;
                    }
                    i11 = 2;
                    if (this.f24957l == 2 && i42 == 0) {
                        this.f24957l = 0;
                    }
                } else {
                    i10 = i39;
                    i11 = 2;
                    f7 = 0.5f;
                }
                if (i9 > i29) {
                    this.f24957l = i11;
                }
                if (i8 > 0 && i7 == 0 && i30 == i6) {
                    this.f24957l = i11;
                }
                int i47 = this.f24957l;
                if (i47 == 1) {
                    if (i8 > 1) {
                        i16 = (i29 - i9) / (i8 - 1);
                    } else if (i8 == 1) {
                        i16 = (i29 - i9) / 2;
                    } else {
                        i16 = 0;
                    }
                    if (i7 > 0) {
                        i16 = 0;
                    }
                    int i48 = i10;
                    for (int i49 = 0; i49 < size; i49++) {
                        if (z6) {
                            i17 = size - (i49 + 1);
                        } else {
                            i17 = i49;
                        }
                        o oVar4 = (o) arrayList.get(i17);
                        int i50 = oVar4.f24987b.f24470h0;
                        C2220f c2220f3 = oVar4.f24992i;
                        C2220f c2220f4 = oVar4.f24991h;
                        if (i50 == 8) {
                            c2220f4.d(i48);
                            c2220f3.d(i48);
                        } else {
                            if (i49 > 0) {
                                if (z6) {
                                    i48 -= i16;
                                } else {
                                    i48 += i16;
                                }
                            }
                            if (i49 > 0 && i49 >= i30) {
                                if (z6) {
                                    i48 -= c2220f4.f24968f;
                                } else {
                                    i48 += c2220f4.f24968f;
                                }
                            }
                            if (z6) {
                                c2220f3.d(i48);
                            } else {
                                c2220f4.d(i48);
                            }
                            g gVar3 = oVar4.e;
                            int i51 = gVar3.g;
                            if (oVar4.f24989d == dVar) {
                                i18 = i48;
                                if (oVar4.f24986a == 1) {
                                    i51 = gVar3.f24974m;
                                }
                            } else {
                                i18 = i48;
                            }
                            if (z6) {
                                i48 = i18 - i51;
                            } else {
                                i48 = i18 + i51;
                            }
                            if (z6) {
                                c2220f4.d(i48);
                            } else {
                                c2220f3.d(i48);
                            }
                            oVar4.g = true;
                            if (i49 < i31 && i49 < i6) {
                                if (z6) {
                                    i48 -= -c2220f3.f24968f;
                                } else {
                                    i48 += -c2220f3.f24968f;
                                }
                            }
                        }
                    }
                    return;
                }
                if (i47 == 0) {
                    int i52 = (i29 - i9) / (i8 + 1);
                    if (i7 > 0) {
                        i52 = 0;
                    }
                    int i53 = i10;
                    for (int i54 = 0; i54 < size; i54++) {
                        if (z6) {
                            i14 = size - (i54 + 1);
                        } else {
                            i14 = i54;
                        }
                        o oVar5 = (o) arrayList.get(i14);
                        int i55 = oVar5.f24987b.f24470h0;
                        C2220f c2220f5 = oVar5.f24992i;
                        C2220f c2220f6 = oVar5.f24991h;
                        if (i55 == 8) {
                            c2220f6.d(i53);
                            c2220f5.d(i53);
                        } else {
                            if (z6) {
                                i15 = i53 - i52;
                            } else {
                                i15 = i53 + i52;
                            }
                            if (i54 > 0 && i54 >= i30) {
                                if (z6) {
                                    i15 -= c2220f6.f24968f;
                                } else {
                                    i15 += c2220f6.f24968f;
                                }
                            }
                            if (z6) {
                                c2220f5.d(i15);
                            } else {
                                c2220f6.d(i15);
                            }
                            g gVar4 = oVar5.e;
                            int i56 = gVar4.g;
                            if (oVar5.f24989d == dVar && oVar5.f24986a == 1) {
                                i56 = Math.min(i56, gVar4.f24974m);
                            }
                            if (z6) {
                                i53 = i15 - i56;
                            } else {
                                i53 = i15 + i56;
                            }
                            if (z6) {
                                c2220f6.d(i53);
                            } else {
                                c2220f5.d(i53);
                            }
                            if (i54 < i31 && i54 < i6) {
                                if (z6) {
                                    i53 -= -c2220f5.f24968f;
                                } else {
                                    i53 += -c2220f5.f24968f;
                                }
                            }
                        }
                    }
                    return;
                }
                if (i47 == 2) {
                    if (this.f24990f == 0) {
                        f8 = this.f24987b.f24466e0;
                    } else {
                        f8 = this.f24987b.f0;
                    }
                    if (z6) {
                        f8 = 1.0f - f8;
                    }
                    int i57 = (int) (((i29 - i9) * f8) + f7);
                    if (i57 < 0 || i7 > 0) {
                        i57 = 0;
                    }
                    if (z6) {
                        i12 = i10 - i57;
                    } else {
                        i12 = i10 + i57;
                    }
                    for (int i58 = 0; i58 < size; i58++) {
                        if (z6) {
                            i13 = size - (i58 + 1);
                        } else {
                            i13 = i58;
                        }
                        o oVar6 = (o) arrayList.get(i13);
                        int i59 = oVar6.f24987b.f24470h0;
                        C2220f c2220f7 = oVar6.f24992i;
                        C2220f c2220f8 = oVar6.f24991h;
                        if (i59 == 8) {
                            c2220f8.d(i12);
                            c2220f7.d(i12);
                        } else {
                            if (i58 > 0 && i58 >= i30) {
                                if (z6) {
                                    i12 -= c2220f8.f24968f;
                                } else {
                                    i12 += c2220f8.f24968f;
                                }
                            }
                            if (z6) {
                                c2220f7.d(i12);
                            } else {
                                c2220f8.d(i12);
                            }
                            g gVar5 = oVar6.e;
                            int i60 = gVar5.g;
                            if (oVar6.f24989d == dVar && oVar6.f24986a == 1) {
                                i60 = gVar5.f24974m;
                            }
                            i12 += i60;
                            if (z6) {
                                c2220f8.d(i12);
                            } else {
                                c2220f7.d(i12);
                            }
                            if (i58 < i31 && i58 < i6) {
                                if (z6) {
                                    i12 -= -c2220f7.f24968f;
                                } else {
                                    i12 += -c2220f7.f24968f;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // x.o
    public final void d() {
        ArrayList arrayList = this.f24956k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((o) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        w.e eVar = ((o) arrayList.get(0)).f24987b;
        w.e eVar2 = ((o) arrayList.get(size2 - 1)).f24987b;
        int i7 = this.f24990f;
        C2220f c2220f = this.f24992i;
        C2220f c2220f2 = this.f24991h;
        if (i7 == 0) {
            w.c cVar = eVar.f24440I;
            w.c cVar2 = eVar2.f24442K;
            C2220f i8 = o.i(cVar, 0);
            int e = cVar.e();
            w.e m5 = m();
            if (m5 != null) {
                e = m5.f24440I.e();
            }
            if (i8 != null) {
                o.b(c2220f2, i8, e);
            }
            C2220f i9 = o.i(cVar2, 0);
            int e4 = cVar2.e();
            w.e n2 = n();
            if (n2 != null) {
                e4 = n2.f24442K.e();
            }
            if (i9 != null) {
                o.b(c2220f, i9, -e4);
            }
        } else {
            w.c cVar3 = eVar.f24441J;
            w.c cVar4 = eVar2.f24443L;
            C2220f i10 = o.i(cVar3, 1);
            int e6 = cVar3.e();
            w.e m6 = m();
            if (m6 != null) {
                e6 = m6.f24441J.e();
            }
            if (i10 != null) {
                o.b(c2220f2, i10, e6);
            }
            C2220f i11 = o.i(cVar4, 1);
            int e7 = cVar4.e();
            w.e n5 = n();
            if (n5 != null) {
                e7 = n5.f24443L.e();
            }
            if (i11 != null) {
                o.b(c2220f, i11, -e7);
            }
        }
        c2220f2.f24964a = this;
        c2220f.f24964a = this;
    }

    @Override // x.o
    public final void e() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f24956k;
            if (i6 < arrayList.size()) {
                ((o) arrayList.get(i6)).e();
                i6++;
            } else {
                return;
            }
        }
    }

    @Override // x.o
    public final void f() {
        this.f24988c = null;
        ArrayList arrayList = this.f24956k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((o) obj).f();
        }
    }

    @Override // x.o
    public final long j() {
        ArrayList arrayList = this.f24956k;
        int size = arrayList.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            j6 = r5.f24992i.f24968f + ((o) arrayList.get(i6)).j() + j6 + r5.f24991h.f24968f;
        }
        return j6;
    }

    @Override // x.o
    public final boolean k() {
        ArrayList arrayList = this.f24956k;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!((o) arrayList.get(i6)).k()) {
                return false;
            }
        }
        return true;
    }

    public final w.e m() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f24956k;
            if (i6 < arrayList.size()) {
                w.e eVar = ((o) arrayList.get(i6)).f24987b;
                if (eVar.f24470h0 != 8) {
                    return eVar;
                }
                i6++;
            } else {
                return null;
            }
        }
    }

    public final w.e n() {
        ArrayList arrayList = this.f24956k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w.e eVar = ((o) arrayList.get(size)).f24987b;
            if (eVar.f24470h0 != 8) {
                return eVar;
            }
        }
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ChainRun ");
        if (this.f24990f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb.append(str);
        ArrayList arrayList = this.f24956k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            sb.append("<");
            sb.append((o) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
