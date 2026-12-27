package P2;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.ads.AbstractC0519ce;
import com.google.android.gms.internal.ads.AbstractC0557dF;
import com.google.android.gms.internal.ads.AbstractC1230sp;
import com.google.android.gms.internal.ads.BE;
import com.google.android.gms.internal.ads.C0530cp;
import com.google.android.gms.internal.ads.C0555dD;
import com.google.android.gms.internal.ads.C0620es;
import com.google.android.gms.internal.ads.C1036oD;
import com.google.android.gms.internal.ads.C1064oy;
import com.google.android.gms.internal.ads.C1082pF;
import com.google.android.gms.internal.ads.C1167rD;
import com.google.android.gms.internal.ads.C1211sD;
import com.google.android.gms.internal.ads.C1213sF;
import com.google.android.gms.internal.ads.C1258tG;
import com.google.android.gms.internal.ads.C1337v7;
import com.google.android.gms.internal.ads.C1475yD;
import com.google.android.gms.internal.ads.C1521zF;
import com.google.android.gms.internal.ads.HD;
import com.google.android.gms.internal.ads.InterfaceC1345vF;
import com.google.android.gms.internal.ads.InterfaceC1433xF;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.OD;
import com.google.android.gms.internal.ads.RF;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2465a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2466b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2467c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f2468d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f2469f;
    public final Object g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f2470h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f2471i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f2472j;

    /* renamed from: k, reason: collision with root package name */
    public Object f2473k;

    /* renamed from: l, reason: collision with root package name */
    public Object f2474l;

    public m(C0555dD c0555dD, HD hd, C0530cp c0530cp, OD od) {
        this.f2466b = od;
        this.f2469f = c0555dD;
        this.f2474l = new RF();
        this.f2468d = new IdentityHashMap();
        this.e = new HashMap();
        this.f2467c = new ArrayList();
        this.f2471i = hd;
        this.f2472j = c0530cp;
        this.g = new HashMap();
        this.f2470h = new HashSet();
    }

    public void a(k kVar, float f6, RectF rectF, I0.j jVar, Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        u[] uVarArr;
        int i6;
        char c6;
        float[] fArr;
        float f7;
        e eVar;
        c cVar;
        e2.e eVar2;
        int i7;
        m mVar = this;
        path.rewind();
        Path path2 = (Path) mVar.f2469f;
        path2.rewind();
        Path path3 = (Path) mVar.g;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i8 = 0;
        while (true) {
            matrixArr = (Matrix[]) mVar.f2468d;
            matrixArr2 = (Matrix[]) mVar.f2467c;
            uVarArr = (u[]) mVar.f2466b;
            i6 = 4;
            c6 = 0;
            fArr = (float[]) mVar.f2473k;
            if (i8 >= 4) {
                break;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        cVar = kVar.f2458f;
                    } else {
                        cVar = kVar.e;
                    }
                } else {
                    cVar = kVar.f2459h;
                }
            } else {
                cVar = kVar.g;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        eVar2 = kVar.f2455b;
                    } else {
                        eVar2 = kVar.f2454a;
                    }
                } else {
                    eVar2 = kVar.f2457d;
                }
            } else {
                eVar2 = kVar.f2456c;
            }
            u uVar = uVarArr[i8];
            eVar2.getClass();
            eVar2.r(uVar, f6, cVar.a(rectF));
            int i9 = i8 + 1;
            float f8 = i9 * 90;
            matrixArr2[i8].reset();
            PointF pointF = (PointF) mVar.e;
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        i7 = i8;
                        pointF.set(rectF.right, rectF.top);
                    } else {
                        i7 = i8;
                        pointF.set(rectF.left, rectF.top);
                    }
                } else {
                    i7 = i8;
                    pointF.set(rectF.left, rectF.bottom);
                }
            } else {
                i7 = i8;
                pointF.set(rectF.right, rectF.bottom);
            }
            matrixArr2[i7].setTranslate(pointF.x, pointF.y);
            matrixArr2[i7].preRotate(f8);
            u uVar2 = uVarArr[i7];
            fArr[0] = uVar2.f2491b;
            fArr[1] = uVar2.f2492c;
            matrixArr2[i7].mapPoints(fArr);
            matrixArr[i7].reset();
            matrixArr[i7].setTranslate(fArr[0], fArr[1]);
            matrixArr[i7].preRotate(f8);
            i8 = i9;
        }
        int i10 = 0;
        while (i10 < i6) {
            u uVar3 = uVarArr[i10];
            uVar3.getClass();
            fArr[c6] = 0.0f;
            fArr[1] = uVar3.f2490a;
            matrixArr2[i10].mapPoints(fArr);
            if (i10 == 0) {
                path.moveTo(fArr[c6], fArr[1]);
            } else {
                path.lineTo(fArr[c6], fArr[1]);
            }
            uVarArr[i10].b(matrixArr2[i10], path);
            if (jVar != null) {
                u uVar4 = uVarArr[i10];
                Matrix matrix = matrixArr2[i10];
                g gVar = (g) jVar.f1536l;
                BitSet bitSet = gVar.f2429n;
                uVar4.getClass();
                f7 = 0.0f;
                bitSet.set(i10, false);
                uVar4.a(uVar4.e);
                gVar.f2427l[i10] = new n(new ArrayList(uVar4.g), new Matrix(matrix));
            } else {
                f7 = 0.0f;
            }
            int i11 = i10 + 1;
            int i12 = i11 % 4;
            u uVar5 = uVarArr[i10];
            fArr[0] = uVar5.f2491b;
            fArr[1] = uVar5.f2492c;
            matrixArr2[i10].mapPoints(fArr);
            u uVar6 = uVarArr[i12];
            uVar6.getClass();
            float[] fArr2 = (float[]) mVar.f2474l;
            fArr2[0] = f7;
            fArr2[1] = uVar6.f2490a;
            matrixArr2[i12].mapPoints(fArr2);
            Matrix[] matrixArr3 = matrixArr2;
            u[] uVarArr2 = uVarArr;
            float max = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            u uVar7 = uVarArr2[i10];
            fArr[0] = uVar7.f2491b;
            fArr[1] = uVar7.f2492c;
            matrixArr3[i10].mapPoints(fArr);
            if (i10 != 1 && i10 != 3) {
                Math.abs(rectF.centerY() - fArr[1]);
            } else {
                Math.abs(rectF.centerX() - fArr[0]);
            }
            u uVar8 = (u) mVar.f2472j;
            uVar8.d(0.0f, 270.0f, 0.0f);
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        eVar = kVar.f2461j;
                    } else {
                        eVar = kVar.f2460i;
                    }
                } else {
                    eVar = kVar.f2463l;
                }
            } else {
                eVar = kVar.f2462k;
            }
            eVar.getClass();
            uVar8.c(max, 0.0f);
            Path path4 = (Path) mVar.f2470h;
            path4.reset();
            uVar8.b(matrixArr[i10], path4);
            if (mVar.f2465a && (mVar.b(path4, i10) || mVar.b(path4, i12))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = uVar8.f2490a;
                matrixArr[i10].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                uVar8.b(matrixArr[i10], path2);
            } else {
                uVar8.b(matrixArr[i10], path);
            }
            if (jVar != null) {
                Matrix matrix2 = matrixArr[i10];
                g gVar2 = (g) jVar.f1536l;
                gVar2.f2429n.set(i10 + 4, false);
                uVar8.a(uVar8.e);
                gVar2.f2428m[i10] = new n(new ArrayList(uVar8.g), new Matrix(matrix2));
            }
            mVar = this;
            i10 = i11;
            uVarArr = uVarArr2;
            matrixArr2 = matrixArr3;
            i6 = 4;
            c6 = 0;
        }
        path.close();
        path2.close();
        if (!path2.isEmpty()) {
            path.op(path2, Path.Op.UNION);
        }
    }

    public boolean b(Path path, int i6) {
        Path path2 = (Path) this.f2471i;
        path2.reset();
        ((u[]) this.f2466b)[i6].b(((Matrix[]) this.f2467c)[i6], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (!rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f)) {
            return true;
        }
        return false;
    }

    public AbstractC0519ce c() {
        ArrayList arrayList = (ArrayList) this.f2467c;
        if (!arrayList.isEmpty()) {
            int i6 = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                C1211sD c1211sD = (C1211sD) arrayList.get(i7);
                c1211sD.f14080d = i6;
                i6 += c1211sD.f14077a.f14086o.f12924b.c();
            }
            return new C1475yD(arrayList, (RF) this.f2474l);
        }
        return AbstractC0519ce.f11622a;
    }

    public AbstractC0519ce d(int i6, int i7, List list) {
        boolean z5;
        ArrayList arrayList = (ArrayList) this.f2467c;
        boolean z6 = true;
        if (i6 >= 0 && i6 <= i7 && i7 <= arrayList.size()) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        if (list.size() != i7 - i6) {
            z6 = false;
        }
        K.M(z6);
        for (int i8 = i6; i8 < i7; i8++) {
            ((C1211sD) arrayList.get(i8)).f14077a.p((C1337v7) list.get(i8 - i6));
        }
        return c();
    }

    public void e(C1258tG c1258tG) {
        K.W(!this.f2465a);
        this.f2473k = c1258tG;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f2467c;
            if (i6 < arrayList.size()) {
                C1211sD c1211sD = (C1211sD) arrayList.get(i6);
                n(c1211sD);
                ((HashSet) this.f2470h).add(c1211sD);
                i6++;
            } else {
                this.f2465a = true;
                return;
            }
        }
    }

    public void f(InterfaceC1345vF interfaceC1345vF) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.f2468d;
        C1211sD c1211sD = (C1211sD) identityHashMap.remove(interfaceC1345vF);
        c1211sD.getClass();
        c1211sD.f14077a.a(interfaceC1345vF);
        c1211sD.f14079c.remove(((C1082pF) interfaceC1345vF).f13536k);
        if (!identityHashMap.isEmpty()) {
            l();
        }
        m(c1211sD);
    }

    public boolean g() {
        return this.f2465a;
    }

    public AbstractC0519ce h(int i6, List list, RF rf) {
        if (!list.isEmpty()) {
            this.f2474l = rf;
            for (int i7 = i6; i7 < list.size() + i6; i7++) {
                C1211sD c1211sD = (C1211sD) list.get(i7 - i6);
                ArrayList arrayList = (ArrayList) this.f2467c;
                if (i7 > 0) {
                    C1211sD c1211sD2 = (C1211sD) arrayList.get(i7 - 1);
                    c1211sD.f14080d = c1211sD2.f14077a.f14086o.f12924b.c() + c1211sD2.f14080d;
                    c1211sD.e = false;
                    c1211sD.f14079c.clear();
                } else {
                    c1211sD.f14080d = 0;
                    c1211sD.e = false;
                    c1211sD.f14079c.clear();
                }
                int c6 = c1211sD.f14077a.f14086o.f12924b.c();
                for (int i8 = i7; i8 < arrayList.size(); i8++) {
                    ((C1211sD) arrayList.get(i8)).f14080d += c6;
                }
                arrayList.add(i7, c1211sD);
                ((HashMap) this.e).put(c1211sD.f14078b, c1211sD);
                if (this.f2465a) {
                    n(c1211sD);
                    if (((IdentityHashMap) this.f2468d).isEmpty()) {
                        ((HashSet) this.f2470h).add(c1211sD);
                    } else {
                        C1167rD c1167rD = (C1167rD) ((HashMap) this.g).get(c1211sD);
                        if (c1167rD != null) {
                            c1167rD.f13945a.e(c1167rD.f13946b);
                        }
                    }
                }
            }
        }
        return c();
    }

    public AbstractC0519ce i(int i6, int i7, RF rf) {
        boolean z5 = false;
        if (i6 >= 0 && i6 <= i7 && i7 <= ((ArrayList) this.f2467c).size()) {
            z5 = true;
        }
        K.M(z5);
        this.f2474l = rf;
        o(i6, i7);
        return c();
    }

    public AbstractC0519ce j(List list, RF rf) {
        ArrayList arrayList = (ArrayList) this.f2467c;
        o(0, arrayList.size());
        return h(arrayList.size(), list, rf);
    }

    public AbstractC0519ce k(RF rf) {
        int size = ((ArrayList) this.f2467c).size();
        if (rf.f9976b.length != size) {
            rf = new RF(new Random(rf.f9975a.nextLong())).a(size);
        }
        this.f2474l = rf;
        return c();
    }

    public void l() {
        Iterator it = ((HashSet) this.f2470h).iterator();
        while (it.hasNext()) {
            C1211sD c1211sD = (C1211sD) it.next();
            if (c1211sD.f14079c.isEmpty()) {
                C1167rD c1167rD = (C1167rD) ((HashMap) this.g).get(c1211sD);
                if (c1167rD != null) {
                    c1167rD.f13945a.e(c1167rD.f13946b);
                }
                it.remove();
            }
        }
    }

    public void m(C1211sD c1211sD) {
        if (c1211sD.e && c1211sD.f14079c.isEmpty()) {
            C1167rD c1167rD = (C1167rD) ((HashMap) this.g).remove(c1211sD);
            c1167rD.getClass();
            C1036oD c1036oD = c1167rD.f13946b;
            AbstractC0557dF abstractC0557dF = c1167rD.f13945a;
            abstractC0557dF.l(c1036oD);
            C1064oy c1064oy = c1167rD.f13947c;
            abstractC0557dF.o(c1064oy);
            abstractC0557dF.n(c1064oy);
            ((HashSet) this.f2470h).remove(c1211sD);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.oD, com.google.android.gms.internal.ads.xF] */
    public void n(C1211sD c1211sD) {
        C1213sF c1213sF = c1211sD.f14077a;
        ?? r12 = new InterfaceC1433xF() { // from class: com.google.android.gms.internal.ads.oD
            @Override // com.google.android.gms.internal.ads.InterfaceC1433xF
            public final void a(AbstractC0557dF abstractC0557dF, AbstractC0519ce abstractC0519ce) {
                C0530cp c0530cp = ((C0555dD) P2.m.this.f2469f).f11813r;
                c0530cp.f11659a.removeMessages(2);
                c0530cp.c(22);
            }
        };
        C1064oy c1064oy = new C1064oy(this, c1211sD);
        ((HashMap) this.g).put(c1211sD, new C1167rD(c1213sF, r12, c1064oy));
        int i6 = AbstractC1230sp.f14158a;
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            myLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(myLooper, null);
        C1064oy c1064oy2 = c1213sF.f11825c;
        c1064oy2.getClass();
        ((CopyOnWriteArrayList) c1064oy2.f13484l).add(new C1521zF(handler, c1064oy));
        Looper myLooper2 = Looper.myLooper();
        if (myLooper2 == null) {
            myLooper2 = Looper.getMainLooper();
        }
        new Handler(myLooper2, null);
        C0620es c0620es = c1213sF.f11826d;
        c0620es.getClass();
        ((CopyOnWriteArrayList) c0620es.f12062l).add(new BE(c1064oy));
        c1213sF.i(r12, (C1258tG) this.f2473k, (OD) this.f2466b);
    }

    public void o(int i6, int i7) {
        while (true) {
            i7--;
            if (i7 >= i6) {
                ArrayList arrayList = (ArrayList) this.f2467c;
                C1211sD c1211sD = (C1211sD) arrayList.remove(i7);
                ((HashMap) this.e).remove(c1211sD.f14078b);
                int i8 = -c1211sD.f14077a.f14086o.f12924b.c();
                for (int i9 = i7; i9 < arrayList.size(); i9++) {
                    ((C1211sD) arrayList.get(i9)).f14080d += i8;
                }
                c1211sD.e = true;
                if (this.f2465a) {
                    m(c1211sD);
                }
            } else {
                return;
            }
        }
    }

    public m() {
        this.f2466b = new u[4];
        this.f2467c = new Matrix[4];
        this.f2468d = new Matrix[4];
        this.e = new PointF();
        this.f2469f = new Path();
        this.g = new Path();
        this.f2472j = new u();
        this.f2473k = new float[2];
        this.f2474l = new float[2];
        this.f2470h = new Path();
        this.f2471i = new Path();
        this.f2465a = true;
        for (int i6 = 0; i6 < 4; i6++) {
            ((u[]) this.f2466b)[i6] = new u();
            ((Matrix[]) this.f2467c)[i6] = new Matrix();
            ((Matrix[]) this.f2468d)[i6] = new Matrix();
        }
    }
}
