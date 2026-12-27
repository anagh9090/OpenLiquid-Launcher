package B0;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import com.google.android.gms.internal.ads.C0431ad;
import java.util.ArrayList;
import r.C2039e;
import r.C2042h;
import r.C2044j;

/* loaded from: classes.dex */
public final class r implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public o f273k;

    /* renamed from: l, reason: collision with root package name */
    public ViewGroup f274l;

    /* JADX WARN: Removed duplicated region for block: B:116:0x01de A[EDGE_INSN: B:116:0x01de->B:117:0x01de BREAK  A[LOOP:1: B:16:0x0085->B:28:0x01d6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onPreDraw() {
        ArrayList arrayList;
        o oVar;
        C2044j c2044j;
        C2044j c2044j2;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        m mVar;
        View view;
        v vVar;
        View view2;
        View view3;
        int i10 = 1;
        ViewGroup viewGroup = this.f274l;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList2 = s.f277c;
        ViewGroup viewGroup2 = this.f274l;
        if (!arrayList2.remove(viewGroup2)) {
            return true;
        }
        C2039e b2 = s.b();
        ArrayList arrayList3 = (ArrayList) b2.get(viewGroup2);
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            b2.put(viewGroup2, arrayList3);
        } else if (arrayList3.size() > 0) {
            arrayList = new ArrayList(arrayList3);
            oVar = this.f273k;
            arrayList3.add(oVar);
            oVar.a(new q(this, b2));
            oVar.i(viewGroup2, false);
            if (arrayList != null) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    ((o) obj).A(viewGroup2);
                }
            }
            oVar.f265u = new ArrayList();
            oVar.f266v = new ArrayList();
            C0431ad c0431ad = oVar.f261q;
            C0431ad c0431ad2 = oVar.f262r;
            c2044j = new C2044j((C2039e) c0431ad.f11332l);
            c2044j2 = new C2044j((C2039e) c0431ad2.f11332l);
            i6 = 0;
            while (true) {
                iArr = oVar.f264t;
                if (i6 < iArr.length) {
                    break;
                }
                int i12 = iArr[i6];
                if (i12 != i10) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 == 4) {
                                C2042h c2042h = (C2042h) c0431ad.f11334n;
                                int k5 = c2042h.k();
                                for (int i13 = 0; i13 < k5; i13++) {
                                    View view4 = (View) c2042h.m(i13);
                                    if (view4 != null && oVar.w(view4)) {
                                        View view5 = (View) ((C2042h) c0431ad2.f11334n).e(c2042h.h(i13));
                                        if (view5 != null && oVar.w(view5)) {
                                            v vVar2 = (v) c2044j.get(view4);
                                            v vVar3 = (v) c2044j2.get(view5);
                                            if (vVar2 != null && vVar3 != null) {
                                                oVar.f265u.add(vVar2);
                                                oVar.f266v.add(vVar3);
                                                c2044j.remove(view4);
                                                c2044j2.remove(view5);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            SparseArray sparseArray = (SparseArray) c0431ad.f11333m;
                            SparseArray sparseArray2 = (SparseArray) c0431ad2.f11333m;
                            int size2 = sparseArray.size();
                            for (int i14 = 0; i14 < size2; i14++) {
                                View view6 = (View) sparseArray.valueAt(i14);
                                if (view6 != null && oVar.w(view6) && (view3 = (View) sparseArray2.get(sparseArray.keyAt(i14))) != null && oVar.w(view3)) {
                                    v vVar4 = (v) c2044j.get(view6);
                                    v vVar5 = (v) c2044j2.get(view3);
                                    if (vVar4 != null && vVar5 != null) {
                                        oVar.f265u.add(vVar4);
                                        oVar.f266v.add(vVar5);
                                        c2044j.remove(view6);
                                        c2044j2.remove(view3);
                                    }
                                }
                            }
                        }
                    } else {
                        C2039e c2039e = (C2039e) c0431ad.f11335o;
                        C2039e c2039e2 = (C2039e) c0431ad2.f11335o;
                        int i15 = c2039e.f23575m;
                        for (int i16 = 0; i16 < i15; i16++) {
                            View view7 = (View) c2039e.j(i16);
                            if (view7 != null && oVar.w(view7) && (view2 = (View) c2039e2.get(c2039e.f(i16))) != null && oVar.w(view2)) {
                                v vVar6 = (v) c2044j.get(view7);
                                v vVar7 = (v) c2044j2.get(view2);
                                if (vVar6 != null && vVar7 != null) {
                                    oVar.f265u.add(vVar6);
                                    oVar.f266v.add(vVar7);
                                    c2044j.remove(view7);
                                    c2044j2.remove(view2);
                                }
                            }
                        }
                    }
                } else {
                    for (int i17 = c2044j.f23575m - 1; i17 >= 0; i17--) {
                        View view8 = (View) c2044j.f(i17);
                        if (view8 != null && oVar.w(view8) && (vVar = (v) c2044j2.remove(view8)) != null && oVar.w(vVar.f282b)) {
                            oVar.f265u.add((v) c2044j.h(i17));
                            oVar.f266v.add(vVar);
                        }
                    }
                }
                i6++;
                i10 = 1;
            }
            for (i7 = 0; i7 < c2044j.f23575m; i7++) {
                v vVar8 = (v) c2044j.j(i7);
                if (oVar.w(vVar8.f282b)) {
                    oVar.f265u.add(vVar8);
                    oVar.f266v.add(null);
                }
            }
            for (i8 = 0; i8 < c2044j2.f23575m; i8++) {
                v vVar9 = (v) c2044j2.j(i8);
                if (oVar.w(vVar9.f282b)) {
                    oVar.f266v.add(vVar9);
                    oVar.f265u.add(null);
                }
            }
            C2039e s4 = o.s();
            int i18 = s4.f23575m;
            x xVar = w.f284a;
            WindowId windowId = viewGroup2.getWindowId();
            for (i9 = i18 - 1; i9 >= 0; i9--) {
                Animator animator = (Animator) s4.f(i9);
                if (animator != null && (mVar = (m) s4.get(animator)) != null && (view = mVar.f245a) != null && mVar.f248d.f211a.equals(windowId)) {
                    v u4 = oVar.u(view, true);
                    v r5 = oVar.r(view, true);
                    if (u4 == null && r5 == null) {
                        r5 = (v) ((C2039e) oVar.f262r.f11332l).get(view);
                    }
                    if ((u4 != null || r5 != null) && mVar.e.v(mVar.f247c, r5)) {
                        if (!animator.isRunning() && !animator.isStarted()) {
                            s4.remove(animator);
                        } else {
                            animator.cancel();
                        }
                    }
                }
            }
            oVar.o(viewGroup2, oVar.f261q, oVar.f262r, oVar.f265u, oVar.f266v);
            oVar.B();
            return true;
        }
        arrayList = null;
        oVar = this.f273k;
        arrayList3.add(oVar);
        oVar.a(new q(this, b2));
        oVar.i(viewGroup2, false);
        if (arrayList != null) {
        }
        oVar.f265u = new ArrayList();
        oVar.f266v = new ArrayList();
        C0431ad c0431ad3 = oVar.f261q;
        C0431ad c0431ad22 = oVar.f262r;
        c2044j = new C2044j((C2039e) c0431ad3.f11332l);
        c2044j2 = new C2044j((C2039e) c0431ad22.f11332l);
        i6 = 0;
        while (true) {
            iArr = oVar.f264t;
            if (i6 < iArr.length) {
            }
            i6++;
            i10 = 1;
        }
        while (i7 < c2044j.f23575m) {
        }
        while (i8 < c2044j2.f23575m) {
        }
        C2039e s42 = o.s();
        int i182 = s42.f23575m;
        x xVar2 = w.f284a;
        WindowId windowId2 = viewGroup2.getWindowId();
        while (i9 >= 0) {
        }
        oVar.o(viewGroup2, oVar.f261q, oVar.f262r, oVar.f265u, oVar.f266v);
        oVar.B();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f274l;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        ArrayList arrayList = s.f277c;
        ViewGroup viewGroup2 = this.f274l;
        arrayList.remove(viewGroup2);
        ArrayList arrayList2 = (ArrayList) s.b().get(viewGroup2);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                ((o) obj).A(viewGroup2);
            }
        }
        this.f273k.k(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
