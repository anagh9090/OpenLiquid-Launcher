package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.ads.kD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0860kD {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12766a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12767b;

    /* renamed from: c, reason: collision with root package name */
    public final PF[] f12768c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12769d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public C0904lD f12770f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f12771h;

    /* renamed from: i, reason: collision with root package name */
    public final VE[] f12772i;

    /* renamed from: j, reason: collision with root package name */
    public final C0863kG f12773j;

    /* renamed from: k, reason: collision with root package name */
    public final P2.m f12774k;

    /* renamed from: l, reason: collision with root package name */
    public C0860kD f12775l;

    /* renamed from: m, reason: collision with root package name */
    public VF f12776m;

    /* renamed from: n, reason: collision with root package name */
    public C1039oG f12777n;

    /* renamed from: o, reason: collision with root package name */
    public long f12778o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.google.android.gms.internal.ads.fF] */
    public C0860kD(VE[] veArr, long j6, C0863kG c0863kG, Im im, P2.m mVar, C0904lD c0904lD, C1039oG c1039oG) {
        this.f12772i = veArr;
        this.f12778o = j6;
        this.f12773j = c0863kG;
        this.f12774k = mVar;
        C1389wF c1389wF = c0904lD.f12918a;
        this.f12767b = c1389wF.f15144a;
        this.f12770f = c0904lD;
        this.f12776m = VF.f10611d;
        this.f12777n = c1039oG;
        this.f12768c = new PF[2];
        this.f12771h = new boolean[2];
        mVar.getClass();
        int i6 = C1475yD.f15523k;
        Pair pair = (Pair) c1389wF.f15144a;
        Object obj = pair.first;
        C1389wF a6 = c1389wF.a(pair.second);
        C1211sD c1211sD = (C1211sD) ((HashMap) mVar.e).get(obj);
        c1211sD.getClass();
        ((HashSet) mVar.f2470h).add(c1211sD);
        C1167rD c1167rD = (C1167rD) ((HashMap) mVar.g).get(c1211sD);
        if (c1167rD != null) {
            c1167rD.f13945a.g(c1167rD.f13946b);
        }
        c1211sD.f14079c.add(a6);
        C1082pF b2 = c1211sD.f14077a.b(a6, im, c0904lD.f12919b);
        ((IdentityHashMap) mVar.f2468d).put(b2, c1211sD);
        mVar.l();
        long j7 = c0904lD.f12921d;
        this.f12766a = j7 != -9223372036854775807L ? new C0644fF(b2, j7) : b2;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    public final long a(C1039oG c1039oG, long j6, boolean z5, boolean[] zArr) {
        VE[] veArr;
        boolean z6;
        int i6 = 0;
        while (true) {
            boolean z7 = true;
            if (i6 >= c1039oG.f13366k) {
                break;
            }
            if (z5 || !c1039oG.b(this.f12777n, i6)) {
                z7 = false;
            }
            this.f12771h[i6] = z7;
            i6++;
        }
        int i7 = 0;
        while (true) {
            veArr = this.f12772i;
            if (i7 >= 2) {
                break;
            }
            veArr[i7].getClass();
            i7++;
        }
        i();
        this.f12777n = c1039oG;
        if (this.f12775l == null) {
            int i8 = 0;
            while (true) {
                C1039oG c1039oG2 = this.f12777n;
                if (i8 >= c1039oG2.f13366k) {
                    break;
                }
                c1039oG2.d(i8);
                InterfaceC0951mG interfaceC0951mG = ((InterfaceC0951mG[]) this.f12777n.f13368m)[i8];
                i8++;
            }
        }
        long k5 = this.f12766a.k((InterfaceC0951mG[]) c1039oG.f13368m, this.f12771h, this.f12768c, zArr, j6);
        for (int i9 = 0; i9 < 2; i9++) {
            veArr[i9].getClass();
        }
        this.e = false;
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f12768c[i10] != null) {
                K.W(c1039oG.d(i10));
                veArr[i10].getClass();
                this.e = true;
            } else {
                if (((InterfaceC0951mG[]) c1039oG.f13368m)[i10] == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                K.W(z6);
            }
        }
        return k5;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.gms.internal.ads.QF, java.lang.Object] */
    public final long b() {
        long j6;
        if (!this.f12769d) {
            return this.f12770f.f12919b;
        }
        if (this.e) {
            j6 = this.f12766a.e();
        } else {
            j6 = Long.MIN_VALUE;
        }
        if (j6 == Long.MIN_VALUE) {
            return this.f12770f.e;
        }
        return j6;
    }

    public final long c() {
        return this.f12770f.f12919b + this.f12778o;
    }

    public final C1039oG d() {
        return this.f12777n;
    }

    /* JADX WARN: Type inference failed for: r11v6, types: [com.google.android.gms.internal.ads.Du, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.google.android.gms.internal.ads.ou, com.google.android.gms.internal.ads.lu] */
    public final C1039oG e(AbstractC0519ce abstractC0519ce) {
        VE[] veArr;
        C0601eG c0601eG;
        Pair pair;
        int i6;
        boolean z5;
        String str;
        int i7;
        int i8;
        long j6;
        int[][][] iArr;
        boolean z6;
        int[][][] iArr2;
        boolean z7;
        Iu iu;
        C1519zD c1519zD;
        int[] iArr3;
        int length;
        XF xf;
        Iu f6;
        long j7;
        double d6;
        C0512cE c0512cE;
        long j8;
        C0907lG[] c0907lGArr;
        C0907lG c0907lG;
        C0907lG[] c0907lGArr2;
        V0.b bVar;
        A0[] a0Arr;
        int i9;
        int[] iArr4;
        boolean z8;
        VF vf = this.f12776m;
        C0863kG c0863kG = this.f12773j;
        c0863kG.getClass();
        int[] iArr5 = new int[3];
        C1219se[][] c1219seArr = new C1219se[3];
        int[][][] iArr6 = new int[3][];
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = vf.f10612a;
            c1219seArr[i10] = new C1219se[i11];
            iArr6[i10] = new int[i11];
        }
        int i12 = 2;
        int[] iArr7 = new int[2];
        int i13 = 0;
        while (true) {
            veArr = this.f12772i;
            if (i13 >= 2) {
                break;
            }
            veArr[i13].getClass();
            iArr7[i13] = 8;
            i13++;
        }
        int i14 = 0;
        while (i14 < vf.f10612a) {
            C1219se a6 = vf.a(i14);
            int i15 = 0;
            int i16 = 2;
            int i17 = 0;
            boolean z9 = true;
            while (true) {
                a0Arr = a6.f14107d;
                i9 = a6.f14104a;
                if (i15 >= i12) {
                    break;
                }
                VE ve = veArr[i15];
                VF vf2 = vf;
                int i18 = 0;
                int i19 = 0;
                while (i18 < i9) {
                    int i20 = i18;
                    i19 = Math.max(i19, ve.s(a0Arr[i20]) & 7);
                    i18 = i20 + 1;
                }
                if (iArr5[i15] == 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (i19 <= i17) {
                    if (i19 == i17 && a6.f14106c == 5 && !z9 && z8) {
                        i17 = i19;
                        i16 = i15;
                        z9 = true;
                    }
                } else {
                    z9 = z8;
                    i17 = i19;
                    i16 = i15;
                }
                i15++;
                vf = vf2;
                i12 = 2;
            }
            VF vf3 = vf;
            if (i16 == 2) {
                iArr4 = new int[i9];
            } else {
                VE ve2 = veArr[i16];
                int[] iArr8 = new int[i9];
                for (int i21 = 0; i21 < i9; i21++) {
                    iArr8[i21] = ve2.s(a0Arr[i21]);
                }
                iArr4 = iArr8;
            }
            int i22 = iArr5[i16];
            c1219seArr[i16][i22] = a6;
            iArr6[i16][i22] = iArr4;
            iArr5[i16] = i22 + 1;
            i14++;
            vf = vf3;
            i12 = 2;
        }
        VF[] vfArr = new VF[2];
        String[] strArr = new String[2];
        int[] iArr9 = new int[2];
        int i23 = 0;
        for (int i24 = 2; i23 < i24; i24 = 2) {
            int i25 = iArr5[i23];
            vfArr[i23] = new VF((C1219se[]) AbstractC1230sp.h(i25, c1219seArr[i23]));
            iArr6[i23] = (int[][]) AbstractC1230sp.h(i25, iArr6[i23]);
            strArr[i23] = veArr[i23].o();
            iArr9[i23] = veArr[i23].f10581l;
            i23++;
        }
        C0031n c0031n = new C0031n(iArr9, vfArr, iArr7, iArr6, new VF((C1219se[]) AbstractC1230sp.h(iArr5[2], c1219seArr[2])), 17);
        synchronized (c0863kG.f12784c) {
            try {
                c0601eG = c0863kG.f12786f;
                if (c0601eG.f12010o && AbstractC1230sp.f14158a >= 32 && (bVar = c0863kG.g) != null) {
                    Looper myLooper = Looper.myLooper();
                    K.w(myLooper);
                    if (((C0645fG) bVar.f3639n) == null && ((Handler) bVar.f3638m) == null) {
                        bVar.f3639n = new C0645fG(c0863kG);
                        Handler handler = new Handler(myLooper);
                        bVar.f3638m = handler;
                        ((Spatializer) bVar.f3637l).addOnSpatializerStateChangedListener(new A3(handler, 2), (C0645fG) bVar.f3639n);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i26 = 2;
        C0907lG[] c0907lGArr3 = new C0907lG[2];
        Pair g = C0863kG.g(2, c0031n, iArr6, new C0620es(c0601eG, iArr7), new B2(9));
        int i27 = 4;
        if (g == null) {
            pair = C0863kG.g(4, c0031n, iArr6, new C0513cF(c0601eG), new B2(7));
        } else {
            pair = null;
        }
        int i28 = 0;
        if (pair != null) {
            c0907lGArr3[((Integer) pair.second).intValue()] = (C0907lG) pair.first;
        } else if (g != null) {
            c0907lGArr3[((Integer) g.second).intValue()] = (C0907lG) g.first;
        }
        int i29 = 0;
        while (true) {
            i6 = 1;
            if (i29 < 2) {
                if (((int[]) c0031n.f429l)[i29] == 2 && ((VF[]) c0031n.f430m)[i29].f10612a > 0) {
                    z5 = true;
                    break;
                }
                i29++;
            } else {
                z5 = false;
                break;
            }
        }
        Pair g5 = C0863kG.g(1, c0031n, iArr6, new V0.b(c0863kG, c0601eG, z5, iArr7), new B2(8));
        if (g5 != null) {
            c0907lGArr3[((Integer) g5.second).intValue()] = (C0907lG) g5.first;
        }
        if (g5 == null) {
            str = null;
        } else {
            C0907lG c0907lG2 = (C0907lG) g5.first;
            str = c0907lG2.f12925a.f14107d[c0907lG2.f12926b[0]].f7123d;
        }
        int i30 = 3;
        Pair g6 = C0863kG.g(3, c0031n, iArr6, new C1064oy(c0601eG, str, false), new B2(10));
        if (g6 != null) {
            c0907lGArr3[((Integer) g6.second).intValue()] = (C0907lG) g6.first;
        }
        int i31 = 0;
        while (i31 < i26) {
            int i32 = ((int[]) c0031n.f429l)[i31];
            if (i32 != i26 && i32 != i6 && i32 != i30 && i32 != i27) {
                VF vf4 = ((VF[]) c0031n.f430m)[i31];
                int[][] iArr10 = iArr6[i31];
                int i33 = 0;
                C1219se c1219se = null;
                int i34 = 0;
                C0514cG c0514cG = null;
                while (i33 < vf4.f10612a) {
                    C1219se a7 = vf4.a(i33);
                    int[] iArr11 = iArr10[i33];
                    C0514cG c0514cG2 = c0514cG;
                    while (i28 < a7.f14104a) {
                        if (Ct.t(iArr11[i28], c0601eG.f12011p)) {
                            C0514cG c0514cG3 = new C0514cG(a7.f14107d[i28], iArr11[i28]);
                            if (c0514cG2 != null) {
                                c0907lGArr2 = c0907lGArr3;
                                if (AbstractC0884ku.f12852a.d(c0514cG3.f11618l, c0514cG2.f11618l).d(c0514cG3.f11617k, c0514cG2.f11617k).a() <= 0) {
                                }
                            } else {
                                c0907lGArr2 = c0907lGArr3;
                            }
                            c1219se = a7;
                            i34 = i28;
                            c0514cG2 = c0514cG3;
                        } else {
                            c0907lGArr2 = c0907lGArr3;
                        }
                        i28++;
                        c0907lGArr3 = c0907lGArr2;
                    }
                    i33++;
                    c0514cG = c0514cG2;
                    i28 = 0;
                }
                c0907lGArr = c0907lGArr3;
                if (c1219se == null) {
                    c0907lG = null;
                } else {
                    c0907lG = new C0907lG(c1219se, new int[]{i34});
                }
                c0907lGArr[i31] = c0907lG;
            } else {
                c0907lGArr = c0907lGArr3;
            }
            i31++;
            c0907lGArr3 = c0907lGArr;
            i26 = 2;
            i27 = 4;
            i6 = 1;
            i28 = 0;
            i30 = 3;
        }
        C0907lG[] c0907lGArr4 = c0907lGArr3;
        HashMap hashMap = new HashMap();
        for (int i35 = 0; i35 < 2; i35++) {
            VF vf5 = ((VF[]) c0031n.f430m)[i35];
            for (int i36 = 0; i36 < vf5.f10612a; i36++) {
                if (c0601eG.f14114i.get(vf5.a(i36)) != null) {
                    throw new ClassCastException();
                }
            }
        }
        VF vf6 = (VF) c0031n.f433p;
        for (int i37 = 0; i37 < vf6.f10612a; i37++) {
            if (c0601eG.f14114i.get(vf6.a(i37)) != null) {
                throw new ClassCastException();
            }
        }
        int i38 = 0;
        while (true) {
            int i39 = 2;
            if (i38 < 2) {
                if (hashMap.get(Integer.valueOf(((int[]) c0031n.f429l)[i38])) == null) {
                    i38++;
                } else {
                    throw new ClassCastException();
                }
            } else {
                int i40 = 0;
                while (i40 < i39) {
                    VF vf7 = ((VF[]) c0031n.f430m)[i40];
                    Map map = (Map) c0601eG.f12013r.get(i40);
                    if (map != null && map.containsKey(vf7)) {
                        Map map2 = (Map) c0601eG.f12013r.get(i40);
                        if (map2 != null && map2.get(vf7) != null) {
                            throw new ClassCastException();
                        }
                        c0907lGArr4[i40] = null;
                    }
                    i40++;
                    i39 = 2;
                }
                int i41 = 0;
                while (i41 < i39) {
                    int i42 = ((int[]) c0031n.f429l)[i41];
                    if (c0601eG.f12014s.get(i41) || c0601eG.f14115j.contains(Integer.valueOf(i42))) {
                        c0907lGArr4[i41] = null;
                    }
                    i41++;
                    i39 = 2;
                }
                C0512cE c0512cE2 = c0863kG.f12788i;
                K.w(c0863kG.f12783b);
                ArrayList arrayList = new ArrayList();
                int i43 = 0;
                int i44 = 0;
                while (true) {
                    i7 = 1;
                    if (i44 >= 2) {
                        break;
                    }
                    C0907lG c0907lG3 = c0907lGArr4[i44];
                    if (c0907lG3 != null && c0907lG3.f12926b.length > 1) {
                        AbstractC0928lu abstractC0928lu = new AbstractC0928lu(4);
                        abstractC0928lu.a(new WF(0L, 0L));
                        arrayList.add(abstractC0928lu);
                    } else {
                        arrayList.add(null);
                    }
                    i44++;
                }
                long[][] jArr = new long[2];
                int i45 = 0;
                while (true) {
                    j6 = -1;
                    if (i45 >= 2) {
                        break;
                    }
                    C0907lG c0907lG4 = c0907lGArr4[i45];
                    if (c0907lG4 == null) {
                        jArr[i45] = new long[i43];
                    } else {
                        int[] iArr12 = c0907lG4.f12926b;
                        jArr[i45] = new long[iArr12.length];
                        for (int i46 = 0; i46 < iArr12.length; i46++) {
                            long j9 = c0907lG4.f12925a.f14107d[iArr12[i46]].f7126i;
                            long[] jArr2 = jArr[i45];
                            if (j9 == -1) {
                                j9 = 0;
                            }
                            jArr2[i46] = j9;
                        }
                        Arrays.sort(jArr[i45]);
                    }
                    i45++;
                    i43 = 0;
                }
                int[] iArr13 = new int[2];
                long[] jArr3 = new long[2];
                for (int i47 = 0; i47 < 2; i47++) {
                    long[] jArr4 = jArr[i47];
                    if (jArr4.length == 0) {
                        j8 = 0;
                    } else {
                        j8 = jArr4[0];
                    }
                    jArr3[i47] = j8;
                }
                XF.d(arrayList, jArr3);
                Eu eu = new Eu(new TreeMap(Gu.f8475l), new Object());
                int i48 = 0;
                for (i8 = 2; i48 < i8; i8 = 2) {
                    int length2 = jArr[i48].length;
                    if (length2 <= i7) {
                        j7 = j6;
                    } else {
                        double[] dArr = new double[length2];
                        j7 = j6;
                        int i49 = 0;
                        while (true) {
                            long[] jArr5 = jArr[i48];
                            double d7 = 0.0d;
                            if (i49 >= jArr5.length) {
                                break;
                            }
                            int i50 = length2;
                            long j10 = jArr5[i49];
                            if (j10 != j7) {
                                d7 = Math.log(j10);
                            }
                            dArr[i49] = d7;
                            i49++;
                            length2 = i50;
                        }
                        int i51 = length2 - 1;
                        double d8 = dArr[i51] - dArr[0];
                        int i52 = 0;
                        while (i52 < i51) {
                            double d9 = dArr[i52];
                            i52++;
                            double d10 = d9 + dArr[i52];
                            if (d8 == 0.0d) {
                                d6 = 1.0d;
                            } else {
                                d6 = ((d10 * 0.5d) - dArr[0]) / d8;
                            }
                            Double valueOf = Double.valueOf(d6);
                            Integer valueOf2 = Integer.valueOf(i48);
                            Map map3 = eu.f7934n;
                            Collection collection = (Collection) map3.get(valueOf);
                            if (collection == null) {
                                Collection b2 = eu.b();
                                c0512cE = c0512cE2;
                                if (((ArrayList) b2).add(valueOf2)) {
                                    eu.f7935o++;
                                    map3.put(valueOf, b2);
                                } else {
                                    throw new AssertionError("New Collection violated the Collection spec");
                                }
                            } else {
                                c0512cE = c0512cE2;
                                if (collection.add(valueOf2)) {
                                    eu.f7935o++;
                                }
                            }
                            c0512cE2 = c0512cE;
                        }
                    }
                    i48++;
                    c0512cE2 = c0512cE2;
                    j6 = j7;
                    i7 = 1;
                }
                C0512cE c0512cE3 = c0512cE2;
                C0492bu c0492bu = eu.f11670l;
                if (c0492bu == null) {
                    c0492bu = new C0492bu(0, eu);
                    eu.f11670l = c0492bu;
                }
                AbstractC1191ru m5 = AbstractC1191ru.m(c0492bu);
                for (int i53 = 0; i53 < m5.size(); i53++) {
                    int intValue = ((Integer) m5.get(i53)).intValue();
                    int i54 = iArr13[intValue] + 1;
                    iArr13[intValue] = i54;
                    jArr3[intValue] = jArr[intValue][i54];
                    XF.d(arrayList, jArr3);
                }
                for (int i55 = 0; i55 < 2; i55++) {
                    if (arrayList.get(i55) != null) {
                        long j11 = jArr3[i55];
                        jArr3[i55] = j11 + j11;
                    }
                }
                XF.d(arrayList, jArr3);
                Object[] objArr = new Object[4];
                int i56 = 0;
                int i57 = 0;
                while (i56 < arrayList.size()) {
                    C1060ou c1060ou = (C1060ou) arrayList.get(i56);
                    if (c1060ou == null) {
                        f6 = Iu.f8795o;
                    } else {
                        f6 = c1060ou.f();
                    }
                    f6.getClass();
                    int i58 = i57 + 1;
                    int length3 = objArr.length;
                    if (length3 < i58) {
                        objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length3, i58));
                    }
                    objArr[i57] = f6;
                    i56++;
                    i57 = i58;
                }
                Iu l2 = AbstractC1191ru.l(i57, objArr);
                int i59 = 2;
                InterfaceC0951mG[] interfaceC0951mGArr = new InterfaceC0951mG[2];
                int i60 = 0;
                while (i60 < i59) {
                    C0907lG c0907lG5 = c0907lGArr4[i60];
                    if (c0907lG5 != null && (length = (iArr3 = c0907lG5.f12926b).length) != 0) {
                        if (length == 1) {
                            xf = new XF(c0907lG5.f12925a, new int[]{iArr3[0]});
                        } else {
                            C1219se c1219se2 = c0907lG5.f12925a;
                            AbstractC1191ru abstractC1191ru = (AbstractC1191ru) l2.get(i60);
                            c0512cE3.getClass();
                            XF xf2 = new XF(c1219se2, iArr3);
                            AbstractC1191ru.m(abstractC1191ru);
                            xf = xf2;
                        }
                        interfaceC0951mGArr[i60] = xf;
                    }
                    i60++;
                    i59 = 2;
                }
                C1519zD[] c1519zDArr = new C1519zD[i59];
                for (int i61 = 0; i61 < i59; i61++) {
                    int i62 = ((int[]) c0031n.f429l)[i61];
                    if (c0601eG.f12014s.get(i61) || c0601eG.f14115j.contains(Integer.valueOf(i62)) || (((int[]) c0031n.f429l)[i61] != -2 && interfaceC0951mGArr[i61] == null)) {
                        c1519zD = null;
                    } else {
                        c1519zD = C1519zD.f15761a;
                    }
                    c1519zDArr[i61] = c1519zD;
                }
                Pair create = Pair.create(c1519zDArr, interfaceC0951mGArr);
                InterfaceC0951mG[] interfaceC0951mGArr2 = (InterfaceC0951mG[]) create.second;
                List[] listArr = new List[interfaceC0951mGArr2.length];
                for (int i63 = 0; i63 < interfaceC0951mGArr2.length; i63++) {
                    InterfaceC0951mG interfaceC0951mG = interfaceC0951mGArr2[i63];
                    if (interfaceC0951mG != null) {
                        iu = AbstractC1191ru.o(interfaceC0951mG);
                    } else {
                        iu = Iu.f8795o;
                    }
                    listArr[i63] = iu;
                }
                int i64 = 4;
                ?? abstractC0928lu2 = new AbstractC0928lu(4);
                int i65 = 0;
                while (i65 < 2) {
                    VF[] vfArr2 = (VF[]) c0031n.f430m;
                    VF vf8 = vfArr2[i65];
                    List list = listArr[i65];
                    int i66 = 0;
                    while (i66 < vf8.f10612a) {
                        C1219se a8 = vf8.a(i66);
                        int i67 = vfArr2[i65].a(i66).f14104a;
                        int[] iArr14 = new int[i67];
                        int i68 = 0;
                        int i69 = 0;
                        while (true) {
                            iArr = (int[][][]) c0031n.f432o;
                            if (i68 >= i67) {
                                break;
                            }
                            if ((iArr[i65][i66][i68] & 7) == i64) {
                                iArr14[i69] = i68;
                                i69++;
                            }
                            i68++;
                        }
                        int[] copyOf = Arrays.copyOf(iArr14, i69);
                        String str2 = null;
                        int i70 = 16;
                        int i71 = 0;
                        boolean z10 = false;
                        int i72 = 0;
                        while (i71 < copyOf.length) {
                            List[] listArr2 = listArr;
                            String str3 = vfArr2[i65].a(i66).f14107d[copyOf[i71]].f7130m;
                            int i73 = i72 + 1;
                            if (i72 == 0) {
                                str2 = str3;
                            } else {
                                z10 |= !AbstractC1230sp.c(str2, str3);
                            }
                            i70 = Math.min(i70, iArr[i65][i66][i71] & 24);
                            i71++;
                            i72 = i73;
                            listArr = listArr2;
                        }
                        List[] listArr3 = listArr;
                        if (z10) {
                            i70 = Math.min(i70, ((int[]) c0031n.f431n)[i65]);
                        }
                        if (i70 != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        int i74 = a8.f14104a;
                        int[] iArr15 = new int[i74];
                        boolean[] zArr = new boolean[i74];
                        int i75 = 0;
                        while (i75 < i74) {
                            iArr15[i75] = iArr[i65][i66][i75] & 7;
                            int i76 = i74;
                            int i77 = 0;
                            while (true) {
                                if (i77 < list.size()) {
                                    InterfaceC0951mG interfaceC0951mG2 = (InterfaceC0951mG) list.get(i77);
                                    iArr2 = iArr;
                                    if (interfaceC0951mG2.a().equals(a8) && interfaceC0951mG2.v(i75) != -1) {
                                        z7 = true;
                                        break;
                                    }
                                    i77++;
                                    iArr = iArr2;
                                } else {
                                    iArr2 = iArr;
                                    z7 = false;
                                    break;
                                }
                            }
                            zArr[i75] = z7;
                            i75++;
                            i74 = i76;
                            iArr = iArr2;
                        }
                        abstractC0928lu2.a(new C0252Af(a8, z6, iArr15, zArr));
                        i66++;
                        listArr = listArr3;
                        i64 = 4;
                    }
                    i65++;
                    i64 = 4;
                }
                int i78 = 0;
                while (true) {
                    VF vf9 = (VF) c0031n.f433p;
                    if (i78 >= vf9.f10612a) {
                        break;
                    }
                    C1219se a9 = vf9.a(i78);
                    int i79 = a9.f14104a;
                    int[] iArr16 = new int[i79];
                    Arrays.fill(iArr16, 0);
                    abstractC0928lu2.a(new C0252Af(a9, false, iArr16, new boolean[i79]));
                    i78++;
                }
                C1039oG c1039oG = new C1039oG((C1519zD[]) create.first, (InterfaceC0951mG[]) create.second, new C0280Ef(abstractC0928lu2.f()), c0031n);
                for (InterfaceC0951mG interfaceC0951mG3 : (InterfaceC0951mG[]) c1039oG.f13368m) {
                }
                return c1039oG;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    public final void f(AbstractC0519ce abstractC0519ce) {
        this.f12769d = true;
        this.f12776m = this.f12766a.d();
        C1039oG e = e(abstractC0519ce);
        C0904lD c0904lD = this.f12770f;
        long j6 = c0904lD.f12919b;
        long j7 = c0904lD.e;
        if (j7 != -9223372036854775807L && j6 >= j7) {
            j6 = Math.max(0L, j7 - 1);
        }
        long a6 = a(e, j6, false, new boolean[2]);
        long j8 = this.f12778o;
        C0904lD c0904lD2 = this.f12770f;
        long j9 = c0904lD2.f12919b;
        this.f12778o = (j9 - a6) + j8;
        if (a6 != j9) {
            c0904lD2 = new C0904lD(c0904lD2.f12918a, a6, c0904lD2.f12920c, c0904lD2.f12921d, c0904lD2.e, c0904lD2.f12922f, c0904lD2.g, c0904lD2.f12923h);
        }
        this.f12770f = c0904lD2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.vF, java.lang.Object] */
    public final void g() {
        i();
        ?? r02 = this.f12766a;
        try {
            boolean z5 = r02 instanceof C0644fF;
            P2.m mVar = this.f12774k;
            if (z5) {
                mVar.f(((C0644fF) r02).f12112k);
            } else {
                mVar.f(r02);
            }
        } catch (RuntimeException e) {
            AbstractC0821jb.s("Period release failed.", e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.QF, java.lang.Object] */
    public final boolean h() {
        if (this.f12769d) {
            if (!this.e || this.f12766a.e() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i() {
        if (this.f12775l == null) {
            int i6 = 0;
            while (true) {
                C1039oG c1039oG = this.f12777n;
                if (i6 < c1039oG.f13366k) {
                    c1039oG.d(i6);
                    InterfaceC0951mG interfaceC0951mG = ((InterfaceC0951mG[]) this.f12777n.f13368m)[i6];
                    i6++;
                } else {
                    return;
                }
            }
        }
    }
}
