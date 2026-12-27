package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.gms.internal.ads.oy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1064oy implements AF, CE, InterfaceC0440am, InterfaceC0733hG {

    /* renamed from: k, reason: collision with root package name */
    public final Object f13483k;

    /* renamed from: l, reason: collision with root package name */
    public Object f13484l;

    public C1064oy(Context context) {
        this.f13483k = context;
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void a(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF) {
        Pair o5 = o(c1389wF);
        if (o5 != null) {
            ((C0530cp) ((P2.m) this.f13484l).f2472j).b(new RunnableC1124qD(this, o5, c0994nF, c1257tF, 0));
        }
    }

    public synchronized Map b() {
        try {
            if (((Map) this.f13484l) == null) {
                this.f13484l = Collections.unmodifiableMap(new HashMap((HashMap) this.f13483k));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.f13484l;
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void c(int i6, C1389wF c1389wF, C1257tF c1257tF) {
        Pair o5 = o(c1389wF);
        if (o5 != null) {
            ((C0530cp) ((P2.m) this.f13484l).f2472j).b(new RunnableC1022o(this, o5, c1257tF, 11));
        }
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void d(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF) {
        Pair o5 = o(c1389wF);
        if (o5 != null) {
            ((C0530cp) ((P2.m) this.f13484l).f2472j).b(new RunnableC1124qD(this, o5, c0994nF, c1257tF, 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, com.google.android.gms.internal.ads.es] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0440am
    public void e(Object obj, r rVar) {
        ED ed = (ED) obj;
        SparseArray sparseArray = ((HD) this.f13483k).f8551o;
        ?? obj2 = new Object();
        obj2.f12061k = rVar;
        SparseBooleanArray sparseBooleanArray = rVar.f13914a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i6 = 0; i6 < sparseBooleanArray.size(); i6++) {
            int a6 = rVar.a(i6);
            DD dd = (DD) sparseArray.get(a6);
            dd.getClass();
            sparseArray2.append(a6, dd);
        }
        obj2.f12062l = sparseArray2;
        ed.m((BD) this.f13484l, obj2);
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void f(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF, IOException iOException, boolean z5) {
        Pair o5 = o(c1389wF);
        if (o5 != null) {
            ((C0530cp) ((P2.m) this.f13484l).f2472j).b(new RunnableC1080pD(this, o5, c0994nF, c1257tF, iOException, z5, 0));
        }
    }

    @Override // com.google.android.gms.internal.ads.AF
    public void g(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF) {
        Pair o5 = o(c1389wF);
        if (o5 != null) {
            ((C0530cp) ((P2.m) this.f13484l).f2472j).b(new RunnableC1124qD(this, o5, c0994nF, c1257tF, 1));
        }
    }

    public void h(CC cc) {
        ((List) this.f13484l).add(cc);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0733hG
    public Iu i(int i6, C1219se c1219se, int[] iArr) {
        Object[] objArr = new Object[4];
        int i7 = 0;
        int i8 = 0;
        while (i7 < c1219se.f14104a) {
            int i9 = iArr[i7];
            int i10 = i6;
            C1219se c1219se2 = c1219se;
            C0689gG c0689gG = new C0689gG(i10, c1219se2, i7, (C0601eG) this.f13483k, i9, (String) this.f13484l);
            int i11 = i8 + 1;
            int length = objArr.length;
            if (length < i11) {
                objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i11));
            }
            objArr[i8] = c0689gG;
            i7++;
            i8 = i11;
            i6 = i10;
            c1219se = c1219se2;
        }
        return AbstractC1191ru.l(i8, objArr);
    }

    public void j(CC cc) {
        ((List) this.f13483k).add(cc);
    }

    public DC k() {
        return new DC((List) this.f13483k, (List) this.f13484l);
    }

    public void l(C1257tF c1257tF) {
        Iterator it = ((CopyOnWriteArrayList) this.f13484l).iterator();
        while (it.hasNext()) {
            C1521zF c1521zF = (C1521zF) it.next();
            AbstractC1230sp.g(c1521zF.f15769a, new RunnableC1022o(this, c1521zF.f15770b, c1257tF, 13));
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.gms.internal.ads.AF, java.lang.Object] */
    public void m(C0994nF c0994nF, C1257tF c1257tF) {
        Iterator it = ((CopyOnWriteArrayList) this.f13484l).iterator();
        while (it.hasNext()) {
            C1521zF c1521zF = (C1521zF) it.next();
            C0994nF c0994nF2 = c0994nF;
            AbstractC1230sp.g(c1521zF.f15769a, new RunnableC1477yF(this, c1521zF.f15770b, c0994nF2, c1257tF, 2));
            c0994nF = c0994nF2;
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.gms.internal.ads.AF, java.lang.Object] */
    public void n(C0994nF c0994nF, C1257tF c1257tF) {
        Iterator it = ((CopyOnWriteArrayList) this.f13484l).iterator();
        while (it.hasNext()) {
            C1521zF c1521zF = (C1521zF) it.next();
            C0994nF c0994nF2 = c0994nF;
            AbstractC1230sp.g(c1521zF.f15769a, new RunnableC1477yF(this, c1521zF.f15770b, c0994nF2, c1257tF, 1));
            c0994nF = c0994nF2;
        }
    }

    public Pair o(C1389wF c1389wF) {
        C1389wF c1389wF2;
        C1211sD c1211sD = (C1211sD) this.f13483k;
        C1389wF c1389wF3 = null;
        if (c1389wF != null) {
            int i6 = 0;
            while (true) {
                if (i6 < c1211sD.f14079c.size()) {
                    if (((C1389wF) c1211sD.f14079c.get(i6)).f15147d == c1389wF.f15147d) {
                        c1389wF2 = c1389wF.a(Pair.create(c1211sD.f14078b, c1389wF.f15144a));
                        break;
                    }
                    i6++;
                } else {
                    c1389wF2 = null;
                    break;
                }
            }
            if (c1389wF2 == null) {
                return null;
            }
            c1389wF3 = c1389wF2;
        }
        return Pair.create(Integer.valueOf(c1211sD.f14080d), c1389wF3);
    }

    public void p(C0994nF c0994nF, C1257tF c1257tF, IOException iOException, boolean z5) {
        Iterator it = ((CopyOnWriteArrayList) this.f13484l).iterator();
        while (it.hasNext()) {
            C1521zF c1521zF = (C1521zF) it.next();
            C0994nF c0994nF2 = c0994nF;
            AbstractC1230sp.g(c1521zF.f15769a, new RunnableC1080pD(this, c1521zF.f15770b, c0994nF2, c1257tF, iOException, z5, 1));
            c0994nF = c0994nF2;
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.gms.internal.ads.AF, java.lang.Object] */
    public void q(C0994nF c0994nF, C1257tF c1257tF) {
        Iterator it = ((CopyOnWriteArrayList) this.f13484l).iterator();
        while (it.hasNext()) {
            C1521zF c1521zF = (C1521zF) it.next();
            C0994nF c0994nF2 = c0994nF;
            AbstractC1230sp.g(c1521zF.f15769a, new RunnableC1477yF(this, c1521zF.f15770b, c0994nF2, c1257tF, 0));
            c0994nF = c0994nF2;
        }
    }

    public /* synthetic */ C1064oy(Object obj, Object obj2) {
        this.f13484l = obj;
        this.f13483k = obj2;
    }

    public /* synthetic */ C1064oy(Object obj, Object obj2, boolean z5) {
        this.f13483k = obj;
        this.f13484l = obj2;
    }

    public C1064oy() {
        this.f13483k = new HashMap();
    }

    public C1064oy(int i6, int i7) {
        List arrayList;
        Object arrayList2;
        if (i6 == 0) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList(i6);
        }
        this.f13483k = arrayList;
        if (i7 == 0) {
            arrayList2 = Collections.EMPTY_LIST;
        } else {
            arrayList2 = new ArrayList(i7);
        }
        this.f13484l = arrayList2;
    }
}
