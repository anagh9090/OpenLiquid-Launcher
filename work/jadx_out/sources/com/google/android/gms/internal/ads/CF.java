package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class CF implements InterfaceC1345vF, InterfaceC1301uF {

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC1345vF[] f7454k;

    /* renamed from: l, reason: collision with root package name */
    public final IdentityHashMap f7455l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f7456m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f7457n = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC1301uF f7458o;

    /* renamed from: p, reason: collision with root package name */
    public VF f7459p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC1345vF[] f7460q;

    /* renamed from: r, reason: collision with root package name */
    public C0862kF f7461r;

    public CF(long[] jArr, InterfaceC1345vF... interfaceC1345vFArr) {
        this.f7454k = interfaceC1345vFArr;
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Iu iu = Iu.f8795o;
        this.f7461r = new C0862kF(iu, iu);
        this.f7455l = new IdentityHashMap();
        this.f7460q = new InterfaceC1345vF[0];
        for (int i6 = 0; i6 < interfaceC1345vFArr.length; i6++) {
            long j6 = jArr[i6];
            if (j6 != 0) {
                this.f7454k[i6] = new UF(interfaceC1345vFArr[i6], j6);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long a(long j6) {
        long a6 = this.f7460q[0].a(j6);
        int i6 = 1;
        while (true) {
            InterfaceC1345vF[] interfaceC1345vFArr = this.f7460q;
            if (i6 < interfaceC1345vFArr.length) {
                if (interfaceC1345vFArr[i6].a(a6) == a6) {
                    i6++;
                } else {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else {
                return a6;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final void b(long j6) {
        this.f7461r.b(j6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void c() {
        int i6 = 0;
        while (true) {
            InterfaceC1345vF[] interfaceC1345vFArr = this.f7454k;
            if (i6 < interfaceC1345vFArr.length) {
                interfaceC1345vFArr[i6].c();
                i6++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final VF d() {
        VF vf = this.f7459p;
        vf.getClass();
        return vf;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long e() {
        return this.f7461r.e();
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final long f() {
        return this.f7461r.f();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final /* bridge */ /* synthetic */ void g(QF qf) {
        InterfaceC1301uF interfaceC1301uF = this.f7458o;
        interfaceC1301uF.getClass();
        interfaceC1301uF.g(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void h(long j6) {
        for (InterfaceC1345vF interfaceC1345vF : this.f7460q) {
            interfaceC1345vF.h(j6);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1301uF
    public final void i(InterfaceC1345vF interfaceC1345vF) {
        InterfaceC1345vF[] interfaceC1345vFArr;
        ArrayList arrayList = this.f7456m;
        arrayList.remove(interfaceC1345vF);
        if (!arrayList.isEmpty()) {
            return;
        }
        int i6 = 0;
        int i7 = 0;
        while (true) {
            interfaceC1345vFArr = this.f7454k;
            if (i6 >= interfaceC1345vFArr.length) {
                break;
            }
            i7 += interfaceC1345vFArr[i6].d().f10612a;
            i6++;
        }
        C1219se[] c1219seArr = new C1219se[i7];
        int i8 = 0;
        for (int i9 = 0; i9 < interfaceC1345vFArr.length; i9++) {
            VF d6 = interfaceC1345vFArr[i9].d();
            int i10 = d6.f10612a;
            int i11 = 0;
            while (i11 < i10) {
                C1219se a6 = d6.a(i11);
                int i12 = a6.f14104a;
                A0[] a0Arr = new A0[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    A0 a02 = a6.f14107d[i13];
                    a02.getClass();
                    S s4 = new S(a02);
                    String str = a02.f7120a;
                    if (str == null) {
                        str = "";
                    }
                    s4.f10043a = i9 + ":" + str;
                    a0Arr[i13] = new A0(s4);
                }
                C1219se c1219se = new C1219se(i9 + ":" + a6.f14105b, a0Arr);
                this.f7457n.put(c1219se, a6);
                c1219seArr[i8] = c1219se;
                i11++;
                i8++;
            }
        }
        this.f7459p = new VF(c1219seArr);
        InterfaceC1301uF interfaceC1301uF = this.f7458o;
        interfaceC1301uF.getClass();
        interfaceC1301uF.i(this);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long j() {
        long j6 = -9223372036854775807L;
        for (InterfaceC1345vF interfaceC1345vF : this.f7460q) {
            long j7 = interfaceC1345vF.j();
            if (j7 != -9223372036854775807L) {
                if (j6 == -9223372036854775807L) {
                    for (InterfaceC1345vF interfaceC1345vF2 : this.f7460q) {
                        if (interfaceC1345vF2 == interfaceC1345vF) {
                            break;
                        }
                        if (interfaceC1345vF2.a(j7) != j7) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j6 = j7;
                } else if (j7 != j6) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (j6 != -9223372036854775807L && interfaceC1345vF.a(j6) != j6) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long k(InterfaceC0951mG[] interfaceC0951mGArr, boolean[] zArr, PF[] pfArr, boolean[] zArr2, long j6) {
        int length;
        IdentityHashMap identityHashMap;
        List bu;
        PF pf;
        int[] iArr;
        int[] iArr2;
        Integer num;
        int intValue;
        int length2 = interfaceC0951mGArr.length;
        int[] iArr3 = new int[length2];
        int[] iArr4 = new int[length2];
        int i6 = 0;
        while (true) {
            length = interfaceC0951mGArr.length;
            identityHashMap = this.f7455l;
            if (i6 >= length) {
                break;
            }
            PF pf2 = pfArr[i6];
            if (pf2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(pf2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr3[i6] = intValue;
            InterfaceC0951mG interfaceC0951mG = interfaceC0951mGArr[i6];
            if (interfaceC0951mG != null) {
                String str = interfaceC0951mG.a().f14105b;
                iArr4[i6] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr4[i6] = -1;
            }
            i6++;
        }
        identityHashMap.clear();
        PF[] pfArr2 = new PF[length];
        PF[] pfArr3 = new PF[length];
        InterfaceC0951mG[] interfaceC0951mGArr2 = new InterfaceC0951mG[length];
        InterfaceC1345vF[] interfaceC1345vFArr = this.f7454k;
        ArrayList arrayList = new ArrayList(interfaceC1345vFArr.length);
        long j7 = j6;
        int i7 = 0;
        while (i7 < interfaceC1345vFArr.length) {
            int i8 = 0;
            while (i8 < interfaceC0951mGArr.length) {
                if (iArr3[i8] == i7) {
                    pf = pfArr[i8];
                } else {
                    pf = null;
                }
                pfArr3[i8] = pf;
                if (iArr4[i8] == i7) {
                    InterfaceC0951mG interfaceC0951mG2 = interfaceC0951mGArr[i8];
                    interfaceC0951mG2.getClass();
                    iArr = iArr4;
                    iArr2 = iArr3;
                    C1219se c1219se = (C1219se) this.f7457n.get(interfaceC0951mG2.a());
                    c1219se.getClass();
                    interfaceC0951mGArr2[i8] = new BF(interfaceC0951mG2, c1219se);
                } else {
                    iArr = iArr4;
                    iArr2 = iArr3;
                    interfaceC0951mGArr2[i8] = null;
                }
                i8++;
                iArr4 = iArr;
                iArr3 = iArr2;
            }
            int[] iArr5 = iArr4;
            int[] iArr6 = iArr3;
            ArrayList arrayList2 = arrayList;
            InterfaceC1345vF[] interfaceC1345vFArr2 = interfaceC1345vFArr;
            int i9 = i7;
            long k5 = interfaceC1345vFArr[i7].k(interfaceC0951mGArr2, zArr, pfArr3, zArr2, j7);
            if (i9 == 0) {
                j7 = k5;
            } else if (k5 != j7) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z5 = false;
            for (int i10 = 0; i10 < interfaceC0951mGArr.length; i10++) {
                boolean z6 = true;
                if (iArr5[i10] == i9) {
                    PF pf3 = pfArr3[i10];
                    pf3.getClass();
                    pfArr2[i10] = pf3;
                    identityHashMap.put(pf3, Integer.valueOf(i9));
                    z5 = true;
                } else if (iArr6[i10] == i9) {
                    if (pfArr3[i10] != null) {
                        z6 = false;
                    }
                    K.W(z6);
                }
            }
            if (z5) {
                arrayList2.add(interfaceC1345vFArr2[i9]);
            }
            i7 = i9 + 1;
            arrayList = arrayList2;
            interfaceC1345vFArr = interfaceC1345vFArr2;
            iArr4 = iArr5;
            iArr3 = iArr6;
        }
        ArrayList arrayList3 = arrayList;
        System.arraycopy(pfArr2, 0, pfArr, 0, length);
        this.f7460q = (InterfaceC1345vF[]) arrayList3.toArray(new InterfaceC1345vF[0]);
        C1375w1 c1375w1 = new C1375w1(24);
        if (AbstractC1854a.v(arrayList3)) {
            bu = new Au(arrayList3, c1375w1);
        } else {
            bu = new Bu(arrayList3, c1375w1);
        }
        this.f7461r = new C0862kF(arrayList3, bu);
        return j7;
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean l(C0774iD c0774iD) {
        ArrayList arrayList = this.f7456m;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((InterfaceC1345vF) arrayList.get(i6)).l(c0774iD);
            }
            return false;
        }
        return this.f7461r.l(c0774iD);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final void m(InterfaceC1301uF interfaceC1301uF, long j6) {
        this.f7458o = interfaceC1301uF;
        ArrayList arrayList = this.f7456m;
        InterfaceC1345vF[] interfaceC1345vFArr = this.f7454k;
        Collections.addAll(arrayList, interfaceC1345vFArr);
        for (InterfaceC1345vF interfaceC1345vF : interfaceC1345vFArr) {
            interfaceC1345vF.m(this, j6);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1345vF
    public final long n(long j6, AD ad) {
        InterfaceC1345vF interfaceC1345vF;
        InterfaceC1345vF[] interfaceC1345vFArr = this.f7460q;
        if (interfaceC1345vFArr.length > 0) {
            interfaceC1345vF = interfaceC1345vFArr[0];
        } else {
            interfaceC1345vF = this.f7454k[0];
        }
        return interfaceC1345vF.n(j6, ad);
    }

    @Override // com.google.android.gms.internal.ads.QF
    public final boolean p() {
        return this.f7461r.p();
    }
}
