package B0;

import O.I;
import O.S;
import android.animation.Animator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ListView;
import com.google.android.gms.internal.ads.C0431ad;
import com.google.android.gms.internal.ads.Up;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import r.AbstractC2043i;
import r.C2039e;
import r.C2042h;
import r.C2044j;
import s.AbstractC2098a;

/* loaded from: classes.dex */
public abstract class o implements Cloneable {

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f249D = {2, 1, 3, 4};

    /* renamed from: E, reason: collision with root package name */
    public static final P2.e f250E = new P2.e(1);

    /* renamed from: F, reason: collision with root package name */
    public static final ThreadLocal f251F = new ThreadLocal();

    /* renamed from: u, reason: collision with root package name */
    public ArrayList f265u;

    /* renamed from: v, reason: collision with root package name */
    public ArrayList f266v;

    /* renamed from: k, reason: collision with root package name */
    public final String f255k = getClass().getName();

    /* renamed from: l, reason: collision with root package name */
    public long f256l = -1;

    /* renamed from: m, reason: collision with root package name */
    public long f257m = -1;

    /* renamed from: n, reason: collision with root package name */
    public LinearInterpolator f258n = null;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f259o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f260p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public C0431ad f261q = new C0431ad(1);

    /* renamed from: r, reason: collision with root package name */
    public C0431ad f262r = new C0431ad(1);

    /* renamed from: s, reason: collision with root package name */
    public C0000a f263s = null;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f264t = f249D;

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f267w = new ArrayList();

    /* renamed from: x, reason: collision with root package name */
    public int f268x = 0;

    /* renamed from: y, reason: collision with root package name */
    public boolean f269y = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f270z = false;

    /* renamed from: A, reason: collision with root package name */
    public ArrayList f252A = null;

    /* renamed from: B, reason: collision with root package name */
    public ArrayList f253B = new ArrayList();

    /* renamed from: C, reason: collision with root package name */
    public P2.e f254C = f250E;

    public static void b(C0431ad c0431ad, View view, v vVar) {
        ((C2039e) c0431ad.f11332l).put(view, vVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) c0431ad.f11333m;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = S.f2213a;
        String g = I.g(view);
        if (g != null) {
            C2039e c2039e = (C2039e) c0431ad.f11335o;
            if (c2039e.containsKey(g)) {
                c2039e.put(g, null);
            } else {
                c2039e.put(g, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C2042h c2042h = (C2042h) c0431ad.f11334n;
                if (c2042h.f23567k) {
                    int i6 = c2042h.f23570n;
                    long[] jArr = c2042h.f23568l;
                    Object[] objArr = c2042h.f23569m;
                    int i7 = 0;
                    for (int i8 = 0; i8 < i6; i8++) {
                        Object obj = objArr[i8];
                        if (obj != AbstractC2043i.f23571a) {
                            if (i8 != i7) {
                                jArr[i7] = jArr[i8];
                                objArr[i7] = obj;
                                objArr[i8] = null;
                            }
                            i7++;
                        }
                    }
                    c2042h.f23567k = false;
                    c2042h.f23570n = i7;
                }
                if (AbstractC2098a.b(c2042h.f23568l, c2042h.f23570n, itemIdAtPosition) >= 0) {
                    View view2 = (View) c2042h.e(itemIdAtPosition);
                    if (view2 != null) {
                        view2.setHasTransientState(false);
                        c2042h.i(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                view.setHasTransientState(true);
                c2042h.i(itemIdAtPosition, view);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [r.e, java.lang.Object, r.j] */
    public static C2039e s() {
        ThreadLocal threadLocal = f251F;
        C2039e c2039e = (C2039e) threadLocal.get();
        if (c2039e == null) {
            ?? c2044j = new C2044j(0);
            threadLocal.set(c2044j);
            return c2044j;
        }
        return c2039e;
    }

    public static boolean x(v vVar, v vVar2, String str) {
        Object obj = vVar.f281a.get(str);
        Object obj2 = vVar2.f281a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        if (this.f269y) {
            if (!this.f270z) {
                ArrayList arrayList = this.f267w;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((Animator) arrayList.get(size)).resume();
                }
                ArrayList arrayList2 = this.f252A;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = (ArrayList) this.f252A.clone();
                    int size2 = arrayList3.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        ((n) arrayList3.get(i6)).d();
                    }
                }
            }
            this.f269y = false;
        }
    }

    public void B() {
        I();
        C2039e s4 = s();
        ArrayList arrayList = this.f253B;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            Animator animator = (Animator) obj;
            if (s4.containsKey(animator)) {
                I();
                if (animator != null) {
                    animator.addListener(new k(0, this, s4));
                    long j6 = this.f257m;
                    if (j6 >= 0) {
                        animator.setDuration(j6);
                    }
                    long j7 = this.f256l;
                    if (j7 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j7);
                    }
                    LinearInterpolator linearInterpolator = this.f258n;
                    if (linearInterpolator != null) {
                        animator.setInterpolator(linearInterpolator);
                    }
                    animator.addListener(new l(0, this));
                    animator.start();
                }
            }
        }
        this.f253B.clear();
        q();
    }

    public void C(long j6) {
        this.f257m = j6;
    }

    public void E(LinearInterpolator linearInterpolator) {
        this.f258n = linearInterpolator;
    }

    public void F(P2.e eVar) {
        if (eVar == null) {
            this.f254C = f250E;
        } else {
            this.f254C = eVar;
        }
    }

    public void H(long j6) {
        this.f256l = j6;
    }

    public final void I() {
        if (this.f268x == 0) {
            ArrayList arrayList = this.f252A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f252A.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((n) arrayList2.get(i6)).a(this);
                }
            }
            this.f270z = false;
        }
        this.f268x++;
    }

    public String J(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f257m != -1) {
            str2 = str2 + "dur(" + this.f257m + ") ";
        }
        if (this.f256l != -1) {
            str2 = str2 + "dly(" + this.f256l + ") ";
        }
        if (this.f258n != null) {
            str2 = str2 + "interp(" + this.f258n + ") ";
        }
        ArrayList arrayList = this.f259o;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f260p;
        if (size <= 0 && arrayList2.size() <= 0) {
            return str2;
        }
        String n2 = Up.n(str2, "tgts(");
        if (arrayList.size() > 0) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                if (i6 > 0) {
                    n2 = Up.n(n2, ", ");
                }
                n2 = n2 + arrayList.get(i6);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                if (i7 > 0) {
                    n2 = Up.n(n2, ", ");
                }
                n2 = n2 + arrayList2.get(i7);
            }
        }
        return Up.n(n2, ")");
    }

    public void a(n nVar) {
        if (this.f252A == null) {
            this.f252A = new ArrayList();
        }
        this.f252A.add(nVar);
    }

    public void cancel() {
        ArrayList arrayList = this.f267w;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Animator) arrayList.get(size)).cancel();
        }
        ArrayList arrayList2 = this.f252A;
        if (arrayList2 != null && arrayList2.size() > 0) {
            ArrayList arrayList3 = (ArrayList) this.f252A.clone();
            int size2 = arrayList3.size();
            for (int i6 = 0; i6 < size2; i6++) {
                ((n) arrayList3.get(i6)).e();
            }
        }
    }

    public abstract void d(v vVar);

    public final void e(View view, boolean z5) {
        if (view != null) {
            view.getId();
            if (view.getParent() instanceof ViewGroup) {
                v vVar = new v(view);
                if (z5) {
                    h(vVar);
                } else {
                    d(vVar);
                }
                vVar.f283c.add(this);
                f(vVar);
                if (z5) {
                    b(this.f261q, view, vVar);
                } else {
                    b(this.f262r, view, vVar);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                    e(viewGroup.getChildAt(i6), z5);
                }
            }
        }
    }

    public abstract void h(v vVar);

    public final void i(ViewGroup viewGroup, boolean z5) {
        k(z5);
        ArrayList arrayList = this.f259o;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f260p;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z5);
            return;
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i6)).intValue());
            if (findViewById != null) {
                v vVar = new v(findViewById);
                if (z5) {
                    h(vVar);
                } else {
                    d(vVar);
                }
                vVar.f283c.add(this);
                f(vVar);
                if (z5) {
                    b(this.f261q, findViewById, vVar);
                } else {
                    b(this.f262r, findViewById, vVar);
                }
            }
        }
        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
            View view = (View) arrayList2.get(i7);
            v vVar2 = new v(view);
            if (z5) {
                h(vVar2);
            } else {
                d(vVar2);
            }
            vVar2.f283c.add(this);
            f(vVar2);
            if (z5) {
                b(this.f261q, view, vVar2);
            } else {
                b(this.f262r, view, vVar2);
            }
        }
    }

    public final void k(boolean z5) {
        if (z5) {
            ((C2039e) this.f261q.f11332l).clear();
            ((SparseArray) this.f261q.f11333m).clear();
            ((C2042h) this.f261q.f11334n).b();
        } else {
            ((C2039e) this.f262r.f11332l).clear();
            ((SparseArray) this.f262r.f11333m).clear();
            ((C2042h) this.f262r.f11334n).b();
        }
    }

    @Override // 
    /* renamed from: m */
    public o clone() {
        try {
            o oVar = (o) super.clone();
            oVar.f253B = new ArrayList();
            oVar.f261q = new C0431ad(1);
            oVar.f262r = new C0431ad(1);
            oVar.f265u = null;
            oVar.f266v = null;
            return oVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator n(ViewGroup viewGroup, v vVar, v vVar2) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [B0.m, java.lang.Object] */
    public void o(ViewGroup viewGroup, C0431ad c0431ad, C0431ad c0431ad2, ArrayList arrayList, ArrayList arrayList2) {
        Animator n2;
        int i6;
        int i7;
        View view;
        v vVar;
        Animator animator;
        v vVar2;
        C2039e s4 = s();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            v vVar3 = (v) arrayList.get(i8);
            v vVar4 = (v) arrayList2.get(i8);
            if (vVar3 != null && !vVar3.f283c.contains(this)) {
                vVar3 = null;
            }
            if (vVar4 != null && !vVar4.f283c.contains(this)) {
                vVar4 = null;
            }
            if ((vVar3 == null && vVar4 == null) || ((vVar3 != null && vVar4 != null && !v(vVar3, vVar4)) || (n2 = n(viewGroup, vVar3, vVar4)) == null)) {
                i6 = size;
                i7 = i8;
            } else {
                String str = this.f255k;
                if (vVar4 != null) {
                    String[] t5 = t();
                    view = vVar4.f282b;
                    if (t5 != null && t5.length > 0) {
                        vVar2 = new v(view);
                        v vVar5 = (v) ((C2039e) c0431ad2.f11332l).get(view);
                        i6 = size;
                        if (vVar5 != null) {
                            int i9 = 0;
                            while (i9 < t5.length) {
                                HashMap hashMap = vVar2.f281a;
                                int i10 = i8;
                                String str2 = t5[i9];
                                hashMap.put(str2, vVar5.f281a.get(str2));
                                i9++;
                                i8 = i10;
                            }
                        }
                        i7 = i8;
                        int i11 = s4.f23575m;
                        int i12 = 0;
                        while (true) {
                            if (i12 < i11) {
                                m mVar = (m) s4.get((Animator) s4.f(i12));
                                if (mVar.f247c != null && mVar.f245a == view && mVar.f246b.equals(str) && mVar.f247c.equals(vVar2)) {
                                    animator = null;
                                    break;
                                }
                                i12++;
                            } else {
                                animator = n2;
                                break;
                            }
                        }
                    } else {
                        i6 = size;
                        i7 = i8;
                        animator = n2;
                        vVar2 = null;
                    }
                    n2 = animator;
                    vVar = vVar2;
                } else {
                    i6 = size;
                    i7 = i8;
                    view = vVar3.f282b;
                    vVar = null;
                }
                if (n2 != null) {
                    x xVar = w.f284a;
                    E e = new E(viewGroup);
                    ?? obj = new Object();
                    obj.f245a = view;
                    obj.f246b = str;
                    obj.f247c = vVar;
                    obj.f248d = e;
                    obj.e = this;
                    s4.put(n2, obj);
                    this.f253B.add(n2);
                }
            }
            i8 = i7 + 1;
            size = i6;
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                Animator animator2 = (Animator) this.f253B.get(sparseIntArray.keyAt(i13));
                animator2.setStartDelay(animator2.getStartDelay() + (sparseIntArray.valueAt(i13) - Long.MAX_VALUE));
            }
        }
    }

    public final void q() {
        int i6 = this.f268x - 1;
        this.f268x = i6;
        if (i6 == 0) {
            ArrayList arrayList = this.f252A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f252A.clone();
                int size = arrayList2.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((n) arrayList2.get(i7)).c(this);
                }
            }
            for (int i8 = 0; i8 < ((C2042h) this.f261q.f11334n).k(); i8++) {
                View view = (View) ((C2042h) this.f261q.f11334n).m(i8);
                if (view != null) {
                    WeakHashMap weakHashMap = S.f2213a;
                    view.setHasTransientState(false);
                }
            }
            for (int i9 = 0; i9 < ((C2042h) this.f262r.f11334n).k(); i9++) {
                View view2 = (View) ((C2042h) this.f262r.f11334n).m(i9);
                if (view2 != null) {
                    WeakHashMap weakHashMap2 = S.f2213a;
                    view2.setHasTransientState(false);
                }
            }
            this.f270z = true;
        }
    }

    public final v r(View view, boolean z5) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C0000a c0000a = this.f263s;
        if (c0000a != null) {
            return c0000a.r(view, z5);
        }
        if (z5) {
            arrayList = this.f265u;
        } else {
            arrayList = this.f266v;
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (true) {
                if (i6 < size) {
                    v vVar = (v) arrayList.get(i6);
                    if (vVar != null) {
                        if (vVar.f282b == view) {
                            break;
                        }
                        i6++;
                    } else {
                        return null;
                    }
                } else {
                    i6 = -1;
                    break;
                }
            }
            if (i6 >= 0) {
                if (z5) {
                    arrayList2 = this.f266v;
                } else {
                    arrayList2 = this.f265u;
                }
                return (v) arrayList2.get(i6);
            }
            return null;
        }
        return null;
    }

    public String[] t() {
        return null;
    }

    public final String toString() {
        return J("");
    }

    public final v u(View view, boolean z5) {
        C0431ad c0431ad;
        C0000a c0000a = this.f263s;
        if (c0000a != null) {
            return c0000a.u(view, z5);
        }
        if (z5) {
            c0431ad = this.f261q;
        } else {
            c0431ad = this.f262r;
        }
        return (v) ((C2039e) c0431ad.f11332l).get(view);
    }

    public boolean v(v vVar, v vVar2) {
        if (vVar != null && vVar2 != null) {
            String[] t5 = t();
            if (t5 != null) {
                for (String str : t5) {
                    if (x(vVar, vVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = vVar.f281a.keySet().iterator();
                while (it.hasNext()) {
                    if (x(vVar, vVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean w(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f259o;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f260p;
        if ((size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view)) {
            return true;
        }
        return false;
    }

    public void y(ViewGroup viewGroup) {
        if (!this.f270z) {
            ArrayList arrayList = this.f267w;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Animator) arrayList.get(size)).pause();
            }
            ArrayList arrayList2 = this.f252A;
            if (arrayList2 != null && arrayList2.size() > 0) {
                ArrayList arrayList3 = (ArrayList) this.f252A.clone();
                int size2 = arrayList3.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    ((n) arrayList3.get(i6)).b();
                }
            }
            this.f269y = true;
        }
    }

    public void z(n nVar) {
        ArrayList arrayList = this.f252A;
        if (arrayList != null) {
            arrayList.remove(nVar);
            if (this.f252A.size() == 0) {
                this.f252A = null;
            }
        }
    }

    public void G() {
    }

    public void D(c2.a aVar) {
    }

    public void f(v vVar) {
    }
}
