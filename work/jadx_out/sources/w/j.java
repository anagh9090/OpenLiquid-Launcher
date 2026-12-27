package w;

import java.util.ArrayList;
import u.C2144b;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean[] f24531a = new boolean[3];

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0291, code lost:
    
        if (r9.f24423d == r7) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x010d, code lost:
    
        if (r4.f24423d == r8) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:190:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x043e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0685 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x06c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06dc A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x049d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0571 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x057e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0675 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0117 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(f fVar, u.c cVar, ArrayList arrayList, int i6) {
        int i7;
        b[] bVarArr;
        int i8;
        int i9;
        float f6;
        boolean z5;
        float f7;
        boolean z6;
        boolean z7;
        boolean z8;
        e eVar;
        boolean z9;
        boolean z10;
        c[] cVarArr;
        int i10;
        b[] bVarArr2;
        ArrayList arrayList2;
        e eVar2;
        int i11;
        boolean z11;
        e eVar3;
        c cVar2;
        c cVar3;
        u.c cVar4;
        u.g gVar;
        u.g gVar2;
        c cVar5;
        u.g gVar3;
        int i12;
        e eVar4;
        boolean z12;
        u.g gVar4;
        c cVar6;
        u.g gVar5;
        int i13;
        e eVar5;
        e eVar6;
        int i14;
        c cVar7;
        int i15;
        c[] cVarArr2;
        c cVar8;
        c cVar9;
        u.g gVar6;
        c cVar10;
        u.g gVar7;
        u.g gVar8;
        u.g gVar9;
        float f8;
        int size;
        int i16;
        ArrayList arrayList3;
        int i17;
        e eVar7;
        int i18;
        float f9;
        int i19;
        boolean z13;
        int i20;
        b[] bVarArr3;
        e eVar8;
        int i21;
        int i22;
        boolean z14;
        boolean z15;
        int i23;
        int i24;
        c cVar11;
        e eVar9;
        float f10;
        f fVar2 = fVar;
        u.c cVar12 = cVar;
        ArrayList arrayList4 = arrayList;
        if (i6 == 0) {
            i7 = fVar2.f24502C0;
            bVarArr = fVar2.f24505F0;
            i8 = 0;
        } else {
            i7 = fVar2.f24503D0;
            bVarArr = fVar2.f24504E0;
            i8 = 2;
        }
        int i25 = i7;
        b[] bVarArr4 = bVarArr;
        int i26 = 0;
        while (i26 < i25) {
            b bVar = bVarArr4[i26];
            boolean z16 = bVar.f24419q;
            d dVar = d.f24429m;
            e eVar10 = bVar.f24405a;
            int i27 = 8;
            u.g gVar10 = null;
            if (!z16) {
                int i28 = bVar.f24414l;
                int i29 = i28 * 2;
                e eVar11 = eVar10;
                e eVar12 = eVar11;
                boolean z17 = false;
                f6 = 0.0f;
                while (!z17) {
                    bVar.f24411i++;
                    eVar11.f24484o0[i28] = null;
                    eVar11.f24482n0[i28] = null;
                    int i30 = eVar11.f24470h0;
                    c[] cVarArr3 = eVar11.f24448Q;
                    if (i30 != i27) {
                        eVar11.j(i28);
                        cVarArr3[i29].e();
                        int i31 = i29 + 1;
                        cVarArr3[i31].e();
                        cVarArr3[i29].e();
                        cVarArr3[i31].e();
                        if (bVar.f24406b == null) {
                            bVar.f24406b = eVar11;
                        }
                        bVar.f24408d = eVar11;
                        d dVar2 = eVar11.f24451T[i28];
                        if (dVar2 == dVar) {
                            int i32 = eVar11.f24493t[i28];
                            i23 = i26;
                            if (i32 != 0 && i32 != 3 && i32 != 2) {
                                i24 = i28;
                            } else {
                                bVar.f24412j++;
                                float f11 = eVar11.f24480m0[i28];
                                if (f11 > 0.0f) {
                                    f10 = f11;
                                    bVar.f24413k += f10;
                                } else {
                                    f10 = f11;
                                }
                                i24 = i28;
                                if (eVar11.f24470h0 != 8 && dVar2 == dVar && (i32 == 0 || i32 == 3)) {
                                    if (f10 < 0.0f) {
                                        bVar.f24416n = true;
                                    } else {
                                        bVar.f24417o = true;
                                    }
                                    if (bVar.f24410h == null) {
                                        bVar.f24410h = new ArrayList();
                                    }
                                    bVar.f24410h.add(eVar11);
                                }
                                if (bVar.f24409f == null) {
                                    bVar.f24409f = eVar11;
                                }
                                e eVar13 = bVar.g;
                                if (eVar13 != null) {
                                    eVar13.f24482n0[i24] = eVar11;
                                }
                                bVar.g = eVar11;
                            }
                            if (i24 == 0) {
                                if (eVar11.f24489r == 0 && eVar11.f24494u == 0) {
                                    int i33 = eVar11.f24495v;
                                }
                            } else if (eVar11.f24491s == 0 && eVar11.f24497x == 0) {
                                int i34 = eVar11.f24498y;
                            }
                            if (eVar12 != eVar11) {
                                eVar12.f24484o0[i24] = eVar11;
                            }
                            cVar11 = cVarArr3[i29 + 1].f24424f;
                            if (cVar11 != null) {
                                eVar9 = cVar11.f24423d;
                                c cVar13 = eVar9.f24448Q[i29].f24424f;
                                if (cVar13 != null) {
                                }
                            }
                            eVar9 = null;
                            if (eVar9 != null) {
                                eVar9 = eVar11;
                                z17 = true;
                            }
                            eVar12 = eVar11;
                            i28 = i24;
                            i27 = 8;
                            eVar11 = eVar9;
                            i26 = i23;
                        }
                    }
                    i23 = i26;
                    i24 = i28;
                    if (eVar12 != eVar11) {
                    }
                    cVar11 = cVarArr3[i29 + 1].f24424f;
                    if (cVar11 != null) {
                    }
                    eVar9 = null;
                    if (eVar9 != null) {
                    }
                    eVar12 = eVar11;
                    i28 = i24;
                    i27 = 8;
                    eVar11 = eVar9;
                    i26 = i23;
                }
                i9 = i26;
                int i35 = i28;
                e eVar14 = bVar.f24406b;
                if (eVar14 != null) {
                    eVar14.f24448Q[i29].e();
                }
                e eVar15 = bVar.f24408d;
                if (eVar15 != null) {
                    eVar15.f24448Q[i29 + 1].e();
                }
                bVar.f24407c = eVar11;
                if (i35 == 0 && bVar.f24415m) {
                    bVar.e = eVar11;
                } else {
                    bVar.e = eVar10;
                }
                if (bVar.f24417o && bVar.f24416n) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                bVar.f24418p = z15;
            } else {
                i9 = i26;
                f6 = 0.0f;
            }
            bVar.f24419q = true;
            if (arrayList4 != null && !arrayList4.contains(eVar10)) {
                i10 = i25;
                bVarArr2 = bVarArr4;
            } else {
                e eVar16 = bVar.f24407c;
                e eVar17 = bVar.f24406b;
                e eVar18 = bVar.f24408d;
                e eVar19 = bVar.e;
                float f12 = bVar.f24413k;
                if (fVar2.f24451T[i6] == d.f24428l) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (i6 == 0) {
                    int i36 = eVar19.f24476k0;
                    if (i36 == 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    f7 = f12;
                    if (i36 == 1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (i36 == 2) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    eVar = eVar10;
                    z9 = z5;
                    z10 = z14;
                } else {
                    f7 = f12;
                    int i37 = eVar19.f24478l0;
                    if (i37 == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (i37 == 1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (i37 == 2) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    eVar = eVar10;
                    z9 = z5;
                    z10 = z6;
                }
                boolean z18 = false;
                while (true) {
                    cVarArr = fVar2.f24448Q;
                    if (z18) {
                        break;
                    }
                    c cVar14 = eVar.f24448Q[i8];
                    if (z8) {
                        i19 = 1;
                    } else {
                        i19 = 4;
                    }
                    int e = cVar14.e();
                    boolean z19 = z8;
                    if (eVar.f24451T[i6] == dVar && eVar.f24493t[i6] == 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    c cVar15 = cVar14.f24424f;
                    if (cVar15 != null && eVar != eVar10) {
                        e = cVar15.e() + e;
                    }
                    int i38 = e;
                    if (z19 && eVar != eVar10 && eVar != eVar17) {
                        i19 = 8;
                    }
                    c cVar16 = cVar14.f24424f;
                    if (cVar16 != null) {
                        if (eVar == eVar17) {
                            i20 = i25;
                            bVarArr3 = bVarArr4;
                            cVar12.f(cVar14.f24426i, cVar16.f24426i, i38, 6);
                        } else {
                            i20 = i25;
                            bVarArr3 = bVarArr4;
                            cVar12.f(cVar14.f24426i, cVar16.f24426i, i38, 8);
                        }
                        if (z13 && !z19) {
                            i19 = 5;
                        }
                        if (eVar == eVar17 && z19 && eVar.f24450S[i6]) {
                            i22 = 5;
                        } else {
                            i22 = i19;
                        }
                        cVar12.e(cVar14.f24426i, cVar14.f24424f.f24426i, i38, i22);
                    } else {
                        i20 = i25;
                        bVarArr3 = bVarArr4;
                    }
                    c[] cVarArr4 = eVar.f24448Q;
                    if (z9) {
                        if (eVar.f24470h0 != 8 && eVar.f24451T[i6] == dVar) {
                            i21 = 0;
                            cVar12.f(cVarArr4[i8 + 1].f24426i, cVarArr4[i8].f24426i, 0, 5);
                        } else {
                            i21 = 0;
                        }
                        cVar12.f(cVarArr4[i8].f24426i, cVarArr[i8].f24426i, i21, 8);
                    }
                    c cVar17 = cVarArr4[i8 + 1].f24424f;
                    if (cVar17 != null) {
                        eVar8 = cVar17.f24423d;
                        c cVar18 = eVar8.f24448Q[i8].f24424f;
                        if (cVar18 != null) {
                        }
                    }
                    eVar8 = null;
                    if (eVar8 != null) {
                        eVar = eVar8;
                    } else {
                        z18 = true;
                    }
                    i25 = i20;
                    z8 = z19;
                    bVarArr4 = bVarArr3;
                }
                boolean z20 = z8;
                i10 = i25;
                bVarArr2 = bVarArr4;
                if (eVar18 != null) {
                    int i39 = i8 + 1;
                    if (eVar16.f24448Q[i39].f24424f != null) {
                        c cVar19 = eVar18.f24448Q[i39];
                        if (eVar18.f24451T[i6] == dVar && eVar18.f24493t[i6] == 0 && !z20) {
                            c cVar20 = cVar19.f24424f;
                            if (cVar20.f24423d == fVar2) {
                                cVar12.e(cVar19.f24426i, cVar20.f24426i, -cVar19.e(), 5);
                                cVar12.g(cVar19.f24426i, eVar16.f24448Q[i39].f24424f.f24426i, -cVar19.e(), 6);
                                if (z9) {
                                    int i40 = i8 + 1;
                                    u.g gVar11 = cVarArr[i40].f24426i;
                                    c cVar21 = eVar16.f24448Q[i40];
                                    cVar12.f(gVar11, cVar21.f24426i, cVar21.e(), 8);
                                }
                                arrayList2 = bVar.f24410h;
                                if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                                    if (bVar.f24416n && !bVar.f24418p) {
                                        f7 = bVar.f24412j;
                                    }
                                    e eVar20 = null;
                                    float f13 = 0.0f;
                                    i16 = 0;
                                    while (i16 < size) {
                                        e eVar21 = (e) arrayList2.get(i16);
                                        float f14 = eVar21.f24480m0[i6];
                                        c[] cVarArr5 = eVar21.f24448Q;
                                        if (f14 < f6) {
                                            if (bVar.f24418p) {
                                                arrayList3 = arrayList2;
                                                cVar12.e(cVarArr5[i8 + 1].f24426i, cVarArr5[i8].f24426i, 0, 4);
                                                i17 = size;
                                                i18 = i16;
                                                i16 = i18 + 1;
                                                arrayList2 = arrayList3;
                                                size = i17;
                                            } else {
                                                f14 = 1.0f;
                                            }
                                        }
                                        arrayList3 = arrayList2;
                                        if (f14 == f6) {
                                            cVar12.e(cVarArr5[i8 + 1].f24426i, cVarArr5[i8].f24426i, 0, 8);
                                            i17 = size;
                                            i18 = i16;
                                            i16 = i18 + 1;
                                            arrayList2 = arrayList3;
                                            size = i17;
                                        } else {
                                            if (eVar20 != null) {
                                                c[] cVarArr6 = eVar20.f24448Q;
                                                u.g gVar12 = cVarArr6[i8].f24426i;
                                                int i41 = i8 + 1;
                                                u.g gVar13 = cVarArr6[i41].f24426i;
                                                u.g gVar14 = cVarArr5[i8].f24426i;
                                                i17 = size;
                                                u.g gVar15 = cVarArr5[i41].f24426i;
                                                eVar7 = eVar21;
                                                C2144b l2 = cVar12.l();
                                                float f15 = f13;
                                                l2.f24205b = 0.0f;
                                                f6 = 0.0f;
                                                if (f7 == 0.0f || f15 == f14) {
                                                    i18 = i16;
                                                    f9 = f14;
                                                    l2.f24207d.g(gVar12, 1.0f);
                                                    l2.f24207d.g(gVar13, -1.0f);
                                                    l2.f24207d.g(gVar15, 1.0f);
                                                    l2.f24207d.g(gVar14, -1.0f);
                                                } else {
                                                    if (f15 == 0.0f) {
                                                        l2.f24207d.g(gVar12, 1.0f);
                                                        l2.f24207d.g(gVar13, -1.0f);
                                                    } else if (f14 == f6) {
                                                        l2.f24207d.g(gVar14, 1.0f);
                                                        l2.f24207d.g(gVar15, -1.0f);
                                                    } else {
                                                        i18 = i16;
                                                        float f16 = (f15 / f7) / (f14 / f7);
                                                        f9 = f14;
                                                        l2.f24207d.g(gVar12, 1.0f);
                                                        l2.f24207d.g(gVar13, -1.0f);
                                                        l2.f24207d.g(gVar15, f16);
                                                        l2.f24207d.g(gVar14, -f16);
                                                    }
                                                    i18 = i16;
                                                    f9 = f14;
                                                }
                                                cVar12.c(l2);
                                            } else {
                                                i17 = size;
                                                eVar7 = eVar21;
                                                i18 = i16;
                                                f9 = f14;
                                            }
                                            eVar20 = eVar7;
                                            f13 = f9;
                                            i16 = i18 + 1;
                                            arrayList2 = arrayList3;
                                            size = i17;
                                        }
                                    }
                                }
                                if (eVar17 != null || (eVar17 != eVar18 && !z20)) {
                                    eVar2 = eVar18;
                                    if (!z10 && eVar17 != null) {
                                        int i42 = bVar.f24412j;
                                        if (i42 > 0 && bVar.f24411i == i42) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        e eVar22 = eVar17;
                                        e eVar23 = eVar22;
                                        while (eVar22 != null) {
                                            e eVar24 = eVar22.f24484o0[i6];
                                            while (eVar24 != null && eVar24.f24470h0 == 8) {
                                                eVar24 = eVar24.f24484o0[i6];
                                            }
                                            if (eVar24 != null || eVar22 == eVar2) {
                                                c[] cVarArr7 = eVar22.f24448Q;
                                                c cVar22 = cVarArr7[i8];
                                                u.g gVar16 = cVar22.f24426i;
                                                c cVar23 = cVar22.f24424f;
                                                if (cVar23 != null) {
                                                    gVar4 = cVar23.f24426i;
                                                } else {
                                                    gVar4 = null;
                                                }
                                                if (eVar23 != eVar22) {
                                                    gVar4 = eVar23.f24448Q[i8 + 1].f24426i;
                                                } else if (eVar22 == eVar17) {
                                                    c cVar24 = eVar10.f24448Q[i8].f24424f;
                                                    if (cVar24 != null) {
                                                        gVar4 = cVar24.f24426i;
                                                    } else {
                                                        gVar4 = null;
                                                    }
                                                }
                                                int e4 = cVar22.e();
                                                int i43 = i8 + 1;
                                                int e6 = cVarArr7[i43].e();
                                                if (eVar24 != null) {
                                                    cVar6 = eVar24.f24448Q[i8];
                                                    gVar5 = cVar6.f24426i;
                                                } else {
                                                    cVar6 = eVar16.f24448Q[i43].f24424f;
                                                    if (cVar6 != null) {
                                                        gVar5 = cVar6.f24426i;
                                                    } else {
                                                        gVar5 = null;
                                                    }
                                                }
                                                u.g gVar17 = cVarArr7[i43].f24426i;
                                                if (cVar6 != null) {
                                                    e6 += cVar6.e();
                                                }
                                                int e7 = eVar23.f24448Q[i43].e() + e4;
                                                if (gVar16 != null && gVar4 != null && gVar5 != null && gVar17 != null) {
                                                    if (eVar22 == eVar17) {
                                                        e7 = eVar17.f24448Q[i8].e();
                                                    }
                                                    if (eVar22 == eVar2) {
                                                        e6 = eVar2.f24448Q[i43].e();
                                                    }
                                                    e eVar25 = eVar10;
                                                    u.g gVar18 = gVar5;
                                                    int i44 = e7;
                                                    if (z12) {
                                                        i13 = 8;
                                                    } else {
                                                        i13 = 5;
                                                    }
                                                    eVar5 = eVar25;
                                                    eVar6 = eVar23;
                                                    i14 = 8;
                                                    cVar.b(gVar16, gVar4, i44, 0.5f, gVar18, gVar17, e6, i13);
                                                    if (eVar22.f24470h0 == i14) {
                                                        eVar6 = eVar22;
                                                    }
                                                    eVar22 = eVar24;
                                                    eVar23 = eVar6;
                                                    eVar10 = eVar5;
                                                }
                                            }
                                            eVar5 = eVar10;
                                            eVar6 = eVar23;
                                            i14 = 8;
                                            if (eVar22.f24470h0 == i14) {
                                            }
                                            eVar22 = eVar24;
                                            eVar23 = eVar6;
                                            eVar10 = eVar5;
                                        }
                                    } else if (z7 && eVar17 != null) {
                                        i11 = bVar.f24412j;
                                        if (i11 <= 0 && bVar.f24411i == i11) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        eVar3 = eVar17;
                                        e eVar26 = eVar3;
                                        while (eVar3 != null) {
                                            e eVar27 = eVar3.f24484o0[i6];
                                            while (eVar27 != null && eVar27.f24470h0 == 8) {
                                                eVar27 = eVar27.f24484o0[i6];
                                            }
                                            if (eVar3 != eVar17 && eVar3 != eVar2 && eVar27 != null) {
                                                if (eVar27 == eVar2) {
                                                    eVar27 = null;
                                                }
                                                c[] cVarArr8 = eVar3.f24448Q;
                                                c cVar25 = cVarArr8[i8];
                                                u.g gVar19 = cVar25.f24426i;
                                                int i45 = i8 + 1;
                                                u.g gVar20 = eVar26.f24448Q[i45].f24426i;
                                                int e8 = cVar25.e();
                                                int e9 = cVarArr8[i45].e();
                                                if (eVar27 != null) {
                                                    cVar5 = eVar27.f24448Q[i8];
                                                    gVar3 = cVar5.f24426i;
                                                    c cVar26 = cVar5.f24424f;
                                                    if (cVar26 != null) {
                                                        gVar2 = cVar26.f24426i;
                                                    } else {
                                                        gVar2 = null;
                                                    }
                                                } else {
                                                    c cVar27 = eVar2.f24448Q[i8];
                                                    if (cVar27 != null) {
                                                        gVar = cVar27.f24426i;
                                                    } else {
                                                        gVar = null;
                                                    }
                                                    u.g gVar21 = gVar;
                                                    gVar2 = cVarArr8[i45].f24426i;
                                                    cVar5 = cVar27;
                                                    gVar3 = gVar21;
                                                }
                                                if (cVar5 != null) {
                                                    e9 += cVar5.e();
                                                }
                                                int e10 = eVar26.f24448Q[i45].e() + e8;
                                                u.g gVar22 = gVar3;
                                                int i46 = e9;
                                                u.g gVar23 = gVar2;
                                                if (z11) {
                                                    i12 = 8;
                                                } else {
                                                    i12 = 4;
                                                }
                                                if (gVar19 != null && gVar20 != null && gVar22 != null && gVar23 != null) {
                                                    eVar4 = eVar27;
                                                    cVar.b(gVar19, gVar20, e10, 0.5f, gVar22, gVar23, i46, i12);
                                                } else {
                                                    eVar4 = eVar27;
                                                }
                                                eVar27 = eVar4;
                                            }
                                            if (eVar3.f24470h0 != 8) {
                                                eVar26 = eVar3;
                                            }
                                            eVar3 = eVar27;
                                        }
                                        c cVar28 = eVar17.f24448Q[i8];
                                        cVar2 = eVar10.f24448Q[i8].f24424f;
                                        int i47 = i8 + 1;
                                        c cVar29 = eVar2.f24448Q[i47];
                                        cVar3 = eVar16.f24448Q[i47].f24424f;
                                        if (cVar2 != null) {
                                            if (eVar17 != eVar2) {
                                                cVar.e(cVar28.f24426i, cVar2.f24426i, cVar28.e(), 5);
                                            } else if (cVar3 != null) {
                                                cVar4 = cVar;
                                                cVar4.b(cVar28.f24426i, cVar2.f24426i, cVar28.e(), 0.5f, cVar29.f24426i, cVar3.f24426i, cVar29.e(), 5);
                                                if (cVar3 != null && eVar17 != eVar2) {
                                                    cVar4.e(cVar29.f24426i, cVar3.f24426i, -cVar29.e(), 5);
                                                }
                                                if ((!z10 || z7) && eVar17 != null && eVar17 != eVar2) {
                                                    c[] cVarArr9 = eVar17.f24448Q;
                                                    cVar7 = cVarArr9[i8];
                                                    if (eVar2 == null) {
                                                        eVar2 = eVar17;
                                                    }
                                                    i15 = i8 + 1;
                                                    cVarArr2 = eVar2.f24448Q;
                                                    cVar8 = cVarArr2[i15];
                                                    cVar9 = cVar7.f24424f;
                                                    if (cVar9 == null) {
                                                        gVar6 = cVar9.f24426i;
                                                    } else {
                                                        gVar6 = null;
                                                    }
                                                    cVar10 = cVar8.f24424f;
                                                    if (cVar10 == null) {
                                                        gVar7 = cVar10.f24426i;
                                                    } else {
                                                        gVar7 = null;
                                                    }
                                                    if (eVar16 != eVar2) {
                                                        c cVar30 = eVar16.f24448Q[i15].f24424f;
                                                        if (cVar30 != null) {
                                                            gVar10 = cVar30.f24426i;
                                                        }
                                                        gVar7 = gVar10;
                                                    }
                                                    if (eVar17 == eVar2) {
                                                        cVar8 = cVarArr9[i15];
                                                    }
                                                    if (gVar6 != null && gVar7 != null) {
                                                        cVar4.b(cVar7.f24426i, gVar6, cVar7.e(), 0.5f, gVar7, cVar8.f24426i, cVarArr2[i15].e(), 5);
                                                    }
                                                }
                                            }
                                        }
                                        cVar4 = cVar;
                                        if (cVar3 != null) {
                                            cVar4.e(cVar29.f24426i, cVar3.f24426i, -cVar29.e(), 5);
                                        }
                                        if (!z10) {
                                        }
                                        c[] cVarArr92 = eVar17.f24448Q;
                                        cVar7 = cVarArr92[i8];
                                        if (eVar2 == null) {
                                        }
                                        i15 = i8 + 1;
                                        cVarArr2 = eVar2.f24448Q;
                                        cVar8 = cVarArr2[i15];
                                        cVar9 = cVar7.f24424f;
                                        if (cVar9 == null) {
                                        }
                                        cVar10 = cVar8.f24424f;
                                        if (cVar10 == null) {
                                        }
                                        if (eVar16 != eVar2) {
                                        }
                                        if (eVar17 == eVar2) {
                                        }
                                        if (gVar6 != null) {
                                            cVar4.b(cVar7.f24426i, gVar6, cVar7.e(), 0.5f, gVar7, cVar8.f24426i, cVarArr2[i15].e(), 5);
                                        }
                                    }
                                } else {
                                    c cVar31 = eVar10.f24448Q[i8];
                                    int i48 = i8 + 1;
                                    c cVar32 = eVar16.f24448Q[i48];
                                    c cVar33 = cVar31.f24424f;
                                    if (cVar33 != null) {
                                        gVar8 = cVar33.f24426i;
                                    } else {
                                        gVar8 = null;
                                    }
                                    c cVar34 = cVar32.f24424f;
                                    if (cVar34 != null) {
                                        gVar9 = cVar34.f24426i;
                                    } else {
                                        gVar9 = null;
                                    }
                                    c cVar35 = eVar17.f24448Q[i8];
                                    if (eVar18 != null) {
                                        cVar32 = eVar18.f24448Q[i48];
                                    }
                                    if (gVar8 != null && gVar9 != null) {
                                        if (i6 == 0) {
                                            f8 = eVar19.f24466e0;
                                        } else {
                                            f8 = eVar19.f0;
                                        }
                                        float f17 = f8;
                                        int e11 = cVar35.e();
                                        int e12 = cVar32.e();
                                        u.g gVar24 = cVar35.f24426i;
                                        u.g gVar25 = cVar32.f24426i;
                                        u.g gVar26 = gVar8;
                                        eVar2 = eVar18;
                                        cVar12.b(gVar24, gVar26, e11, f17, gVar9, gVar25, e12, 7);
                                    } else {
                                        eVar2 = eVar18;
                                    }
                                }
                                cVar4 = cVar;
                                if (!z10) {
                                }
                                c[] cVarArr922 = eVar17.f24448Q;
                                cVar7 = cVarArr922[i8];
                                if (eVar2 == null) {
                                }
                                i15 = i8 + 1;
                                cVarArr2 = eVar2.f24448Q;
                                cVar8 = cVarArr2[i15];
                                cVar9 = cVar7.f24424f;
                                if (cVar9 == null) {
                                }
                                cVar10 = cVar8.f24424f;
                                if (cVar10 == null) {
                                }
                                if (eVar16 != eVar2) {
                                }
                                if (eVar17 == eVar2) {
                                }
                                if (gVar6 != null) {
                                }
                            }
                        }
                        if (z20) {
                            c cVar36 = cVar19.f24424f;
                            if (cVar36.f24423d == fVar2) {
                                cVar12.e(cVar19.f24426i, cVar36.f24426i, -cVar19.e(), 4);
                            }
                        }
                        cVar12.g(cVar19.f24426i, eVar16.f24448Q[i39].f24424f.f24426i, -cVar19.e(), 6);
                        if (z9) {
                        }
                        arrayList2 = bVar.f24410h;
                        if (arrayList2 != null) {
                            if (bVar.f24416n) {
                                f7 = bVar.f24412j;
                            }
                            e eVar202 = null;
                            float f132 = 0.0f;
                            i16 = 0;
                            while (i16 < size) {
                            }
                        }
                        if (eVar17 != null) {
                        }
                        eVar2 = eVar18;
                        if (!z10) {
                        }
                        if (z7) {
                            i11 = bVar.f24412j;
                            if (i11 <= 0) {
                            }
                            z11 = false;
                            eVar3 = eVar17;
                            e eVar262 = eVar3;
                            while (eVar3 != null) {
                            }
                            c cVar282 = eVar17.f24448Q[i8];
                            cVar2 = eVar10.f24448Q[i8].f24424f;
                            int i472 = i8 + 1;
                            c cVar292 = eVar2.f24448Q[i472];
                            cVar3 = eVar16.f24448Q[i472].f24424f;
                            if (cVar2 != null) {
                            }
                            cVar4 = cVar;
                            if (cVar3 != null) {
                            }
                            if (!z10) {
                            }
                            c[] cVarArr9222 = eVar17.f24448Q;
                            cVar7 = cVarArr9222[i8];
                            if (eVar2 == null) {
                            }
                            i15 = i8 + 1;
                            cVarArr2 = eVar2.f24448Q;
                            cVar8 = cVarArr2[i15];
                            cVar9 = cVar7.f24424f;
                            if (cVar9 == null) {
                            }
                            cVar10 = cVar8.f24424f;
                            if (cVar10 == null) {
                            }
                            if (eVar16 != eVar2) {
                            }
                            if (eVar17 == eVar2) {
                            }
                            if (gVar6 != null) {
                            }
                        }
                        cVar4 = cVar;
                        if (!z10) {
                        }
                        c[] cVarArr92222 = eVar17.f24448Q;
                        cVar7 = cVarArr92222[i8];
                        if (eVar2 == null) {
                        }
                        i15 = i8 + 1;
                        cVarArr2 = eVar2.f24448Q;
                        cVar8 = cVarArr2[i15];
                        cVar9 = cVar7.f24424f;
                        if (cVar9 == null) {
                        }
                        cVar10 = cVar8.f24424f;
                        if (cVar10 == null) {
                        }
                        if (eVar16 != eVar2) {
                        }
                        if (eVar17 == eVar2) {
                        }
                        if (gVar6 != null) {
                        }
                    }
                }
                if (z9) {
                }
                arrayList2 = bVar.f24410h;
                if (arrayList2 != null) {
                }
                if (eVar17 != null) {
                }
                eVar2 = eVar18;
                if (!z10) {
                }
                if (z7) {
                }
                cVar4 = cVar;
                if (!z10) {
                }
                c[] cVarArr922222 = eVar17.f24448Q;
                cVar7 = cVarArr922222[i8];
                if (eVar2 == null) {
                }
                i15 = i8 + 1;
                cVarArr2 = eVar2.f24448Q;
                cVar8 = cVarArr2[i15];
                cVar9 = cVar7.f24424f;
                if (cVar9 == null) {
                }
                cVar10 = cVar8.f24424f;
                if (cVar10 == null) {
                }
                if (eVar16 != eVar2) {
                }
                if (eVar17 == eVar2) {
                }
                if (gVar6 != null) {
                }
            }
            i26 = i9 + 1;
            fVar2 = fVar;
            cVar12 = cVar;
            arrayList4 = arrayList;
            i25 = i10;
            bVarArr4 = bVarArr2;
        }
    }

    public static void b(f fVar, u.c cVar, e eVar) {
        eVar.f24483o = -1;
        eVar.f24485p = -1;
        d dVar = fVar.f24451T[0];
        d dVar2 = d.f24428l;
        d dVar3 = d.f24430n;
        if (dVar != dVar2 && eVar.f24451T[0] == dVar3) {
            c cVar2 = eVar.f24440I;
            int i6 = cVar2.g;
            int q5 = fVar.q();
            c cVar3 = eVar.f24442K;
            int i7 = q5 - cVar3.g;
            cVar2.f24426i = cVar.k(cVar2);
            cVar3.f24426i = cVar.k(cVar3);
            cVar.d(cVar2.f24426i, i6);
            cVar.d(cVar3.f24426i, i7);
            eVar.f24483o = 2;
            eVar.f24457Z = i6;
            int i8 = i7 - i6;
            eVar.f24453V = i8;
            int i9 = eVar.f24463c0;
            if (i8 < i9) {
                eVar.f24453V = i9;
            }
        }
        if (fVar.f24451T[1] != dVar2 && eVar.f24451T[1] == dVar3) {
            c cVar4 = eVar.f24441J;
            int i10 = cVar4.g;
            int k5 = fVar.k();
            c cVar5 = eVar.f24443L;
            int i11 = k5 - cVar5.g;
            cVar4.f24426i = cVar.k(cVar4);
            cVar5.f24426i = cVar.k(cVar5);
            cVar.d(cVar4.f24426i, i10);
            cVar.d(cVar5.f24426i, i11);
            if (eVar.f24461b0 > 0 || eVar.f24470h0 == 8) {
                c cVar6 = eVar.f24444M;
                cVar6.f24426i = cVar.k(cVar6);
                cVar.d(cVar6.f24426i, eVar.f24461b0 + i10);
            }
            eVar.f24485p = 2;
            eVar.f24459a0 = i10;
            int i12 = i11 - i10;
            eVar.f24454W = i12;
            int i13 = eVar.f24465d0;
            if (i12 < i13) {
                eVar.f24454W = i13;
            }
        }
    }

    public static final boolean c(int i6, int i7) {
        if ((i6 & i7) == i7) {
            return true;
        }
        return false;
    }
}
