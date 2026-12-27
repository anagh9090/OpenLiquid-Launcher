package com.luutinhit.launcher6;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import r0.AbstractC2057L;

/* loaded from: classes.dex */
public class s3 implements I2 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19115k;

    /* renamed from: l, reason: collision with root package name */
    public int f19116l;

    /* renamed from: m, reason: collision with root package name */
    public int f19117m;

    /* renamed from: n, reason: collision with root package name */
    public int f19118n;

    /* renamed from: o, reason: collision with root package name */
    public int f19119o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f19120p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f19121q;

    public s3(int i6) {
        this.f19115k = 1;
        this.f19116l = i6;
        if (i6 > 0) {
            this.f19120p = new androidx.media.j(21);
            this.f19121q = new com.bumptech.glide.manager.d(20);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public void a(View view) {
        r0.j0 j0Var = (r0.j0) view.getLayoutParams();
        j0Var.e = this;
        ArrayList arrayList = (ArrayList) this.f19120p;
        arrayList.add(view);
        this.f19117m = Integer.MIN_VALUE;
        if (arrayList.size() == 1) {
            this.f19116l = Integer.MIN_VALUE;
        }
        if (!j0Var.f23611a.w() && !j0Var.f23611a.z()) {
            return;
        }
        this.f19118n = ((StaggeredGridLayoutManager) this.f19121q).f6490r.c(view) + this.f19118n;
    }

    public void b() {
        r0.k0 S5;
        int i6;
        ArrayList arrayList = (ArrayList) this.f19120p;
        View view = (View) arrayList.get(arrayList.size() - 1);
        r0.j0 j0Var = (r0.j0) view.getLayoutParams();
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f19121q;
        this.f19117m = staggeredGridLayoutManager.f6490r.b(view);
        if (j0Var.f23763f && (S5 = staggeredGridLayoutManager.f6476B.S(j0Var.f23611a.j())) != null && S5.f23771l == 1) {
            int i7 = this.f19117m;
            int[] iArr = S5.f23772m;
            if (iArr == null) {
                i6 = 0;
            } else {
                i6 = iArr[this.f19119o];
            }
            this.f19117m = i6 + i7;
        }
    }

    public void c() {
        r0.k0 S5;
        int i6 = 0;
        View view = (View) ((ArrayList) this.f19120p).get(0);
        r0.j0 j0Var = (r0.j0) view.getLayoutParams();
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f19121q;
        this.f19116l = staggeredGridLayoutManager.f6490r.e(view);
        if (j0Var.f23763f && (S5 = staggeredGridLayoutManager.f6476B.S(j0Var.f23611a.j())) != null && S5.f23771l == -1) {
            int i7 = this.f19116l;
            int[] iArr = S5.f23772m;
            if (iArr != null) {
                i6 = iArr[this.f19119o];
            }
            this.f19116l = i7 - i6;
        }
    }

    public void d() {
        ((ArrayList) this.f19120p).clear();
        this.f19116l = Integer.MIN_VALUE;
        this.f19117m = Integer.MIN_VALUE;
        this.f19118n = 0;
    }

    public int e() {
        boolean z5 = ((StaggeredGridLayoutManager) this.f19121q).f6495w;
        ArrayList arrayList = (ArrayList) this.f19120p;
        if (z5) {
            return g(arrayList.size() - 1, -1);
        }
        return g(0, arrayList.size());
    }

    public int f() {
        boolean z5 = ((StaggeredGridLayoutManager) this.f19121q).f6495w;
        ArrayList arrayList = (ArrayList) this.f19120p;
        if (z5) {
            return g(0, arrayList.size());
        }
        return g(arrayList.size() - 1, -1);
    }

    public int g(int i6, int i7) {
        int i8;
        boolean z5;
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f19121q;
        int k5 = staggeredGridLayoutManager.f6490r.k();
        int g = staggeredGridLayoutManager.f6490r.g();
        if (i7 > i6) {
            i8 = 1;
        } else {
            i8 = -1;
        }
        while (i6 != i7) {
            View view = (View) ((ArrayList) this.f19120p).get(i6);
            int e = staggeredGridLayoutManager.f6490r.e(view);
            int b2 = staggeredGridLayoutManager.f6490r.b(view);
            boolean z6 = false;
            if (e <= g) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (b2 >= k5) {
                z6 = true;
            }
            if (z5 && z6 && (e < k5 || b2 > g)) {
                return AbstractC2057L.I(view);
            }
            i6 += i8;
        }
        return -1;
    }

    public Object h(Object obj) {
        I4.d.e(obj, "key");
        synchronized (((com.bumptech.glide.manager.d) this.f19121q)) {
            androidx.media.j jVar = (androidx.media.j) this.f19120p;
            jVar.getClass();
            Object obj2 = ((LinkedHashMap) jVar.f6352l).get(obj);
            if (obj2 != null) {
                this.f19118n++;
                return obj2;
            }
            this.f19119o++;
            return null;
        }
    }

    public int i(int i6) {
        int i7 = this.f19117m;
        if (i7 != Integer.MIN_VALUE) {
            return i7;
        }
        if (((ArrayList) this.f19120p).size() == 0) {
            return i6;
        }
        b();
        return this.f19117m;
    }

    @Override // com.luutinhit.launcher6.I2
    public void j(RunnableC1550a runnableC1550a) {
        Objects.toString(runnableC1550a);
        Workspace workspace = (Workspace) this.f19121q;
        float[] fArr = workspace.f17492g1;
        workspace.f17468O0 = Workspace.O0((int) fArr[0], (int) fArr[1], this.f19116l, this.f19117m, workspace.f17484Y0, workspace.f17468O0);
        int[] iArr = workspace.f17468O0;
        workspace.f17458I1 = iArr[0];
        workspace.f17460J1 = iArr[1];
        CellLayout cellLayout = workspace.f17484Y0;
        float[] fArr2 = workspace.f17492g1;
        int i6 = (int) fArr2[0];
        int i7 = (int) fArr2[1];
        View view = (View) this.f19120p;
        int[] B5 = cellLayout.B(i6, i7, this.f19116l, this.f19117m, this.f19118n, this.f19119o, view, iArr, new int[2], 1);
        workspace.f17468O0 = B5;
        if (B5[0] >= 0 && B5[1] >= 0) {
            workspace.setDragMode(3);
        } else {
            workspace.f17484Y0.G();
        }
    }

    public View k(int i6, int i7) {
        ArrayList arrayList = (ArrayList) this.f19120p;
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f19121q;
        View view = null;
        if (i7 == -1) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                View view2 = (View) arrayList.get(i8);
                if ((staggeredGridLayoutManager.f6495w && AbstractC2057L.I(view2) <= i6) || ((!staggeredGridLayoutManager.f6495w && AbstractC2057L.I(view2) >= i6) || !view2.hasFocusable())) {
                    break;
                }
                i8++;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size() - 1;
        while (size2 >= 0) {
            View view3 = (View) arrayList.get(size2);
            if ((staggeredGridLayoutManager.f6495w && AbstractC2057L.I(view3) >= i6) || ((!staggeredGridLayoutManager.f6495w && AbstractC2057L.I(view3) <= i6) || !view3.hasFocusable())) {
                break;
            }
            size2--;
            view = view3;
        }
        return view;
    }

    public int l(int i6) {
        int i7 = this.f19116l;
        if (i7 != Integer.MIN_VALUE) {
            return i7;
        }
        if (((ArrayList) this.f19120p).size() == 0) {
            return i6;
        }
        c();
        return this.f19116l;
    }

    public void m() {
        ArrayList arrayList = (ArrayList) this.f19120p;
        int size = arrayList.size();
        View view = (View) arrayList.remove(size - 1);
        r0.j0 j0Var = (r0.j0) view.getLayoutParams();
        j0Var.e = null;
        if (j0Var.f23611a.w() || j0Var.f23611a.z()) {
            this.f19118n -= ((StaggeredGridLayoutManager) this.f19121q).f6490r.c(view);
        }
        if (size == 1) {
            this.f19116l = Integer.MIN_VALUE;
        }
        this.f19117m = Integer.MIN_VALUE;
    }

    public void n() {
        ArrayList arrayList = (ArrayList) this.f19120p;
        View view = (View) arrayList.remove(0);
        r0.j0 j0Var = (r0.j0) view.getLayoutParams();
        j0Var.e = null;
        if (arrayList.size() == 0) {
            this.f19117m = Integer.MIN_VALUE;
        }
        if (j0Var.f23611a.w() || j0Var.f23611a.z()) {
            this.f19118n -= ((StaggeredGridLayoutManager) this.f19121q).f6490r.c(view);
        }
        this.f19116l = Integer.MIN_VALUE;
    }

    public void o(View view) {
        r0.j0 j0Var = (r0.j0) view.getLayoutParams();
        j0Var.e = this;
        ArrayList arrayList = (ArrayList) this.f19120p;
        arrayList.add(0, view);
        this.f19116l = Integer.MIN_VALUE;
        if (arrayList.size() == 1) {
            this.f19117m = Integer.MIN_VALUE;
        }
        if (!j0Var.f23611a.w() && !j0Var.f23611a.z()) {
            return;
        }
        this.f19118n = ((StaggeredGridLayoutManager) this.f19121q).f6490r.c(view) + this.f19118n;
    }

    public Object p(Object obj, Object obj2) {
        Object put;
        I4.d.e(obj, "key");
        synchronized (((com.bumptech.glide.manager.d) this.f19121q)) {
            this.f19117m++;
            androidx.media.j jVar = (androidx.media.j) this.f19120p;
            jVar.getClass();
            put = ((LinkedHashMap) jVar.f6352l).put(obj, obj2);
            if (put != null) {
                this.f19117m--;
            }
        }
        q(this.f19116l);
        return put;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00a0, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(int i6) {
        while (true) {
            synchronized (((com.bumptech.glide.manager.d) this.f19121q)) {
                try {
                    if (this.f19117m < 0 || (((LinkedHashMap) ((androidx.media.j) this.f19120p).f6352l).isEmpty() && this.f19117m != 0)) {
                        break;
                    }
                    if (this.f19117m <= i6 || ((LinkedHashMap) ((androidx.media.j) this.f19120p).f6352l).isEmpty()) {
                        break;
                    }
                    Set entrySet = ((LinkedHashMap) ((androidx.media.j) this.f19120p).f6352l).entrySet();
                    I4.d.d(entrySet, "map.entries");
                    Set set = entrySet;
                    Object obj = null;
                    if (set instanceof List) {
                        List list = (List) set;
                        if (!list.isEmpty()) {
                            obj = list.get(0);
                        }
                    } else {
                        Iterator it = set.iterator();
                        if (it.hasNext()) {
                            obj = it.next();
                        }
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry == null) {
                        return;
                    }
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    androidx.media.j jVar = (androidx.media.j) this.f19120p;
                    jVar.getClass();
                    I4.d.e(key, "key");
                    ((LinkedHashMap) jVar.f6352l).remove(key);
                    int i7 = this.f19117m;
                    I4.d.e(value, "value");
                    this.f19117m = i7 - 1;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public String toString() {
        int i6;
        String str;
        switch (this.f19115k) {
            case 1:
                synchronized (((com.bumptech.glide.manager.d) this.f19121q)) {
                    try {
                        int i7 = this.f19118n;
                        int i8 = this.f19119o + i7;
                        if (i8 != 0) {
                            i6 = (i7 * 100) / i8;
                        } else {
                            i6 = 0;
                        }
                        str = "LruCache[maxSize=" + this.f19116l + ",hits=" + this.f19118n + ",misses=" + this.f19119o + ",hitRate=" + i6 + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public s3(StaggeredGridLayoutManager staggeredGridLayoutManager, int i6) {
        this.f19115k = 2;
        this.f19121q = staggeredGridLayoutManager;
        this.f19120p = new ArrayList();
        this.f19116l = Integer.MIN_VALUE;
        this.f19117m = Integer.MIN_VALUE;
        this.f19118n = 0;
        this.f19119o = i6;
    }

    public s3(Workspace workspace, int i6, int i7, int i8, int i9, View view) {
        this.f19115k = 0;
        this.f19121q = workspace;
        this.f19116l = i6;
        this.f19117m = i7;
        this.f19118n = i8;
        this.f19119o = i9;
        this.f19120p = view;
    }
}
