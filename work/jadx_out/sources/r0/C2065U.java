package r0;

import O.C0068a;
import O.C0069b;
import android.os.Trace;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import k0.AbstractC1854a;
import r.C2041g;

/* renamed from: r0.U, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2065U {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f23622a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f23623b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f23624c;

    /* renamed from: d, reason: collision with root package name */
    public final List f23625d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f23626f;
    public C2064T g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f23627h;

    public C2065U(RecyclerView recyclerView) {
        this.f23627h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f23622a = arrayList;
        this.f23623b = null;
        this.f23624c = new ArrayList();
        this.f23625d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f23626f = 2;
    }

    public final void a(e0 e0Var, boolean z5) {
        C0069b c0069b;
        RecyclerView.o(e0Var);
        RecyclerView recyclerView = this.f23627h;
        g0 g0Var = recyclerView.f6472y0;
        View view = e0Var.f23681k;
        if (g0Var != null) {
            f0 f0Var = g0Var.f23709o;
            if (f0Var != null) {
                c0069b = (C0069b) f0Var.f23703o.remove(view);
            } else {
                c0069b = null;
            }
            O.S.p(view, c0069b);
        }
        if (z5) {
            ArrayList arrayList = recyclerView.f6471y;
            if (arrayList.size() <= 0) {
                AbstractC2049D abstractC2049D = recyclerView.f6467w;
                if (abstractC2049D != null) {
                    abstractC2049D.q(e0Var);
                }
                if (recyclerView.f6458r0 != null) {
                    recyclerView.f6455q.c0(e0Var);
                }
                if (RecyclerView.f6392L0) {
                    Objects.toString(e0Var);
                }
            } else {
                throw AbstractC1854a.l(0, arrayList);
            }
        }
        e0Var.f23680C = null;
        e0Var.f23679B = null;
        C2064T c6 = c();
        c6.getClass();
        int i6 = e0Var.f23686p;
        ArrayList arrayList2 = c6.b(i6).f23615a;
        if (((C2063S) c6.f23619a.get(i6)).f23616b <= arrayList2.size()) {
            e2.e.c(view);
        } else {
            if (RecyclerView.f6391K0 && arrayList2.contains(e0Var)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            e0Var.B();
            arrayList2.add(e0Var);
        }
    }

    public final int b(int i6) {
        RecyclerView recyclerView = this.f23627h;
        if (i6 >= 0 && i6 < recyclerView.f6458r0.b()) {
            if (!recyclerView.f6458r0.g) {
                return i6;
            }
            return recyclerView.f6451o.h(i6, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i6 + ". State item count is " + recyclerView.f6458r0.b() + recyclerView.G());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [r0.T, java.lang.Object] */
    public final C2064T c() {
        if (this.g == null) {
            ?? obj = new Object();
            obj.f23619a = new SparseArray();
            obj.f23620b = 0;
            obj.f23621c = Collections.newSetFromMap(new IdentityHashMap());
            this.g = obj;
            d();
        }
        return this.g;
    }

    public final void d() {
        RecyclerView recyclerView;
        AbstractC2049D abstractC2049D;
        C2064T c2064t = this.g;
        if (c2064t != null && (abstractC2049D = (recyclerView = this.f23627h).f6467w) != null && recyclerView.f6405C) {
            c2064t.f23621c.add(abstractC2049D);
        }
    }

    public final void e(AbstractC2049D abstractC2049D, boolean z5) {
        C2064T c2064t = this.g;
        if (c2064t != null) {
            Set set = c2064t.f23621c;
            set.remove(abstractC2049D);
            if (set.size() == 0 && !z5) {
                int i6 = 0;
                while (true) {
                    SparseArray sparseArray = c2064t.f23619a;
                    if (i6 < sparseArray.size()) {
                        ArrayList arrayList = ((C2063S) sparseArray.get(sparseArray.keyAt(i6))).f23615a;
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            e2.e.c(((e0) arrayList.get(i7)).f23681k);
                        }
                        i6++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.f23624c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        if (RecyclerView.f6397Q0) {
            C2041g c2041g = this.f23627h.f6456q0;
            int[] iArr = c2041g.f23565c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            c2041g.f23566d = 0;
        }
    }

    public final void g(int i6) {
        boolean z5 = RecyclerView.f6391K0;
        ArrayList arrayList = this.f23624c;
        e0 e0Var = (e0) arrayList.get(i6);
        if (RecyclerView.f6392L0) {
            Objects.toString(e0Var);
        }
        a(e0Var, true);
        arrayList.remove(i6);
    }

    public final void h(View view) {
        e0 S5 = RecyclerView.S(view);
        boolean y5 = S5.y();
        RecyclerView recyclerView = this.f23627h;
        if (y5) {
            recyclerView.removeDetachedView(view, false);
        }
        if (S5.x()) {
            S5.f23694x.l(S5);
        } else if (S5.E()) {
            S5.f23690t &= -33;
        }
        i(S5);
        if (recyclerView.f6433W != null && !S5.v()) {
            recyclerView.f6433W.d(S5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00cb, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(e0 e0Var) {
        boolean z5;
        AbstractC2049D abstractC2049D;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean x2 = e0Var.x();
        boolean z9 = false;
        boolean z10 = true;
        RecyclerView recyclerView = this.f23627h;
        View view = e0Var.f23681k;
        if (!x2 && view.getParent() == null) {
            if (!e0Var.y()) {
                if (!e0Var.D()) {
                    if ((e0Var.f23690t & 16) == 0) {
                        WeakHashMap weakHashMap = O.S.f2213a;
                        if (view.hasTransientState()) {
                            z5 = true;
                            abstractC2049D = recyclerView.f6467w;
                            if (abstractC2049D == null && z5 && abstractC2049D.n(e0Var)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z7 = RecyclerView.f6391K0;
                            ArrayList arrayList = this.f23624c;
                            if (!z7 && arrayList.contains(e0Var)) {
                                StringBuilder sb = new StringBuilder("cached view received recycle internal? ");
                                sb.append(e0Var);
                                throw new IllegalArgumentException(Up.l(recyclerView, sb));
                            }
                            if (z6 && !e0Var.v()) {
                                if (RecyclerView.f6392L0) {
                                    recyclerView.G();
                                }
                            } else {
                                if (this.f23626f <= 0 && (e0Var.f23690t & 526) == 0) {
                                    int size = arrayList.size();
                                    if (size >= this.f23626f && size > 0) {
                                        g(0);
                                        size--;
                                    }
                                    if (RecyclerView.f6397Q0 && size > 0) {
                                        C2041g c2041g = recyclerView.f6456q0;
                                        int i6 = e0Var.f23683m;
                                        if (c2041g.f23565c != null) {
                                            int i7 = c2041g.f23566d * 2;
                                            for (int i8 = 0; i8 < i7; i8 += 2) {
                                                if (c2041g.f23565c[i8] == i6) {
                                                    break;
                                                }
                                            }
                                        }
                                        int i9 = size - 1;
                                        loop1: while (i9 >= 0) {
                                            int i10 = ((e0) arrayList.get(i9)).f23683m;
                                            C2041g c2041g2 = recyclerView.f6456q0;
                                            if (c2041g2.f23565c == null) {
                                                break;
                                            }
                                            int i11 = c2041g2.f23566d * 2;
                                            for (int i12 = 0; i12 < i11; i12 += 2) {
                                                if (c2041g2.f23565c[i12] == i10) {
                                                    break;
                                                }
                                            }
                                            break loop1;
                                        }
                                        size = i9 + 1;
                                    }
                                    arrayList.add(size, e0Var);
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    a(e0Var, true);
                                    z9 = z8;
                                    recyclerView.f6455q.c0(e0Var);
                                    if (z9 && !z10 && z5) {
                                        e2.e.c(view);
                                        e0Var.f23680C = null;
                                        e0Var.f23679B = null;
                                        return;
                                    }
                                    return;
                                }
                                z9 = z8;
                            }
                            z10 = false;
                            recyclerView.f6455q.c0(e0Var);
                            if (z9) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                    z5 = false;
                    abstractC2049D = recyclerView.f6467w;
                    if (abstractC2049D == null) {
                    }
                    z6 = false;
                    z7 = RecyclerView.f6391K0;
                    ArrayList arrayList2 = this.f23624c;
                    if (!z7) {
                    }
                    if (z6) {
                    }
                    if (this.f23626f <= 0) {
                    }
                    z8 = false;
                    if (z8) {
                    }
                } else {
                    throw new IllegalArgumentException(Up.l(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
                }
            } else {
                StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb2.append(e0Var);
                throw new IllegalArgumentException(Up.l(recyclerView, sb2));
            }
        } else {
            StringBuilder sb3 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb3.append(e0Var.x());
            sb3.append(" isAttached:");
            if (view.getParent() != null) {
                z9 = true;
            }
            sb3.append(z9);
            sb3.append(recyclerView.G());
            throw new IllegalArgumentException(sb3.toString());
        }
    }

    public final void j(View view) {
        boolean z5;
        AbstractC2054I abstractC2054I;
        e0 S5 = RecyclerView.S(view);
        if ((S5.f23690t & 12) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        RecyclerView recyclerView = this.f23627h;
        if (!z5 && S5.z() && (abstractC2054I = recyclerView.f6433W) != null) {
            C2073h c2073h = (C2073h) abstractC2054I;
            if (S5.r().isEmpty() && c2073h.g && !S5.u()) {
                if (this.f23623b == null) {
                    this.f23623b = new ArrayList();
                }
                S5.f23694x = this;
                S5.f23695y = true;
                this.f23623b.add(S5);
                return;
            }
        }
        if (S5.u() && !S5.w() && !recyclerView.f6467w.f23587l) {
            throw new IllegalArgumentException(Up.l(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        S5.f23694x = this;
        S5.f23695y = false;
        this.f23622a.add(S5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x0440, code lost:
    
        if (r11.u() == false) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x048b, code lost:
    
        if ((r12 + r9) >= r31) goto L254;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0082  */
    /* JADX WARN: Type inference failed for: r2v48, types: [O.p, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e0 k(int i6, long j6) {
        boolean z5;
        e0 e0Var;
        long j7;
        long j8;
        boolean z6;
        boolean z7;
        long j9;
        boolean z8;
        boolean z9;
        boolean z10;
        C0069b c0069b;
        boolean z11;
        ViewGroup.LayoutParams layoutParams;
        C2058M c2058m;
        boolean z12;
        boolean z13;
        RecyclerView L5;
        boolean z14;
        e0 e0Var2;
        View view;
        int h6;
        boolean z15;
        int size;
        int h7;
        RecyclerView recyclerView = this.f23627h;
        if (i6 >= 0 && i6 < recyclerView.f6458r0.b()) {
            a0 a0Var = recyclerView.f6458r0;
            if (a0Var.g) {
                ArrayList arrayList = this.f23623b;
                if (arrayList != null && (size = arrayList.size()) != 0) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            e0Var = (e0) this.f23623b.get(i7);
                            if (!e0Var.E() && e0Var.j() == i6) {
                                e0Var.e(32);
                                break;
                            }
                            i7++;
                        } else if (recyclerView.f6467w.f23587l && (h7 = recyclerView.f6451o.h(i6, 0)) > 0 && h7 < recyclerView.f6467w.c()) {
                            long d6 = recyclerView.f6467w.d(h7);
                            for (int i8 = 0; i8 < size; i8++) {
                                e0 e0Var3 = (e0) this.f23623b.get(i8);
                                if (!e0Var3.E() && e0Var3.f23685o == d6) {
                                    e0Var3.e(32);
                                    e0Var = e0Var3;
                                    break;
                                }
                            }
                        }
                    }
                    if (e0Var == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
                e0Var = null;
                if (e0Var == null) {
                }
            } else {
                z5 = false;
                e0Var = null;
            }
            ArrayList arrayList2 = this.f23624c;
            ArrayList arrayList3 = this.f23622a;
            if (e0Var == null) {
                int size2 = arrayList3.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    e0 e0Var4 = (e0) arrayList3.get(i9);
                    if (!e0Var4.E() && e0Var4.j() == i6 && !e0Var4.u() && (a0Var.g || !e0Var4.w())) {
                        e0Var4.e(32);
                        e0Var = e0Var4;
                        break;
                    }
                }
                ArrayList arrayList4 = (ArrayList) recyclerView.f6453p.e;
                int size3 = arrayList4.size();
                int i10 = 0;
                while (true) {
                    if (i10 < size3) {
                        view = (View) arrayList4.get(i10);
                        e0 S5 = RecyclerView.S(view);
                        if (S5.j() == i6 && !S5.u() && !S5.w()) {
                            break;
                        }
                        i10++;
                    } else {
                        view = null;
                        break;
                    }
                }
                if (view != null) {
                    e0 S6 = RecyclerView.S(view);
                    com.google.android.gms.ads.internal.util.p pVar = recyclerView.f6453p;
                    int indexOfChild = ((RecyclerView) ((androidx.media.j) pVar.f7057c).f6352l).indexOfChild(view);
                    if (indexOfChild >= 0) {
                        A1.e eVar = (A1.e) pVar.f7058d;
                        if (eVar.m(indexOfChild)) {
                            eVar.g(indexOfChild);
                            pVar.r(view);
                            com.google.android.gms.ads.internal.util.p pVar2 = recyclerView.f6453p;
                            int indexOfChild2 = ((RecyclerView) ((androidx.media.j) pVar2.f7057c).f6352l).indexOfChild(view);
                            if (indexOfChild2 != -1) {
                                A1.e eVar2 = (A1.e) pVar2.f7058d;
                                if (!eVar2.m(indexOfChild2)) {
                                    h6 = indexOfChild2 - eVar2.h(indexOfChild2);
                                    if (h6 == -1) {
                                        recyclerView.f6453p.e(h6);
                                        j(view);
                                        S6.e(8224);
                                        e0Var = S6;
                                    } else {
                                        StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                        sb.append(S6);
                                        throw new IllegalStateException(Up.l(recyclerView, sb));
                                    }
                                }
                            }
                            h6 = -1;
                            if (h6 == -1) {
                            }
                        } else {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                        }
                    } else {
                        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                    }
                } else {
                    int size4 = arrayList2.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 < size4) {
                            e0 e0Var5 = (e0) arrayList2.get(i11);
                            if (!e0Var5.u() && e0Var5.j() == i6 && !e0Var5.s()) {
                                arrayList2.remove(i11);
                                if (RecyclerView.f6392L0) {
                                    e0Var5.toString();
                                }
                                e0Var = e0Var5;
                            } else {
                                i11++;
                            }
                        } else {
                            e0Var = null;
                            break;
                        }
                    }
                }
                if (e0Var != null) {
                    if (e0Var.w()) {
                        if (RecyclerView.f6391K0 && !a0Var.g) {
                            throw new IllegalStateException(Up.l(recyclerView, new StringBuilder("should not receive a removed view unless it is pre layout")));
                        }
                        z15 = a0Var.g;
                    } else {
                        int i12 = e0Var.f23683m;
                        if (i12 >= 0 && i12 < recyclerView.f6467w.c()) {
                            if (a0Var.g || recyclerView.f6467w.e(e0Var.f23683m) == e0Var.f23686p) {
                                AbstractC2049D abstractC2049D = recyclerView.f6467w;
                                if (!abstractC2049D.f23587l || e0Var.f23685o == abstractC2049D.d(e0Var.f23683m)) {
                                    z15 = true;
                                }
                            }
                            z15 = false;
                        } else {
                            StringBuilder sb2 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                            sb2.append(e0Var);
                            throw new IndexOutOfBoundsException(Up.l(recyclerView, sb2));
                        }
                    }
                    if (!z15) {
                        e0Var.e(4);
                        if (e0Var.x()) {
                            recyclerView.removeDetachedView(e0Var.f23681k, false);
                            e0Var.f23694x.l(e0Var);
                        } else if (e0Var.E()) {
                            e0Var.f23690t &= -33;
                        }
                        i(e0Var);
                        e0Var = null;
                    } else {
                        z5 = true;
                    }
                }
            }
            if (e0Var == null) {
                int h8 = recyclerView.f6451o.h(i6, 0);
                if (h8 >= 0 && h8 < recyclerView.f6467w.c()) {
                    int e = recyclerView.f6467w.e(h8);
                    j7 = 3;
                    AbstractC2049D abstractC2049D2 = recyclerView.f6467w;
                    if (abstractC2049D2.f23587l) {
                        long d7 = abstractC2049D2.d(h8);
                        int size5 = arrayList3.size() - 1;
                        while (true) {
                            if (size5 >= 0) {
                                j8 = 4;
                                e0 e0Var6 = (e0) arrayList3.get(size5);
                                if (e0Var6.f23685o == d7 && !e0Var6.E()) {
                                    if (e == e0Var6.f23686p) {
                                        e0Var6.e(32);
                                        if (e0Var6.w() && !a0Var.g) {
                                            e0Var6.f23690t = (e0Var6.f23690t & (-15)) | 2;
                                        }
                                        e0Var = e0Var6;
                                    } else {
                                        arrayList3.remove(size5);
                                        View view2 = e0Var6.f23681k;
                                        recyclerView.removeDetachedView(view2, false);
                                        e0 S7 = RecyclerView.S(view2);
                                        S7.f23694x = null;
                                        S7.f23695y = false;
                                        S7.f23690t &= -33;
                                        i(S7);
                                    }
                                }
                                size5--;
                            } else {
                                j8 = 4;
                                int size6 = arrayList2.size() - 1;
                                while (true) {
                                    if (size6 < 0) {
                                        break;
                                    }
                                    e0 e0Var7 = (e0) arrayList2.get(size6);
                                    if (e0Var7.f23685o != d7 || e0Var7.s()) {
                                        size6--;
                                    } else if (e == e0Var7.f23686p) {
                                        arrayList2.remove(size6);
                                        e0Var = e0Var7;
                                    } else {
                                        g(size6);
                                    }
                                }
                                e0Var = null;
                            }
                        }
                        if (e0Var != null) {
                            e0Var.f23683m = h8;
                            z5 = true;
                        }
                    } else {
                        j8 = 4;
                    }
                    if (e0Var == null) {
                        boolean z16 = RecyclerView.f6391K0;
                        C2063S c2063s = (C2063S) c().f23619a.get(e);
                        if (c2063s != null) {
                            ArrayList arrayList5 = c2063s.f23615a;
                            if (!arrayList5.isEmpty()) {
                                for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                                    if (!((e0) arrayList5.get(size7)).s()) {
                                        e0Var2 = (e0) arrayList5.remove(size7);
                                        break;
                                    }
                                }
                            }
                        }
                        e0Var2 = null;
                        if (e0Var2 != null) {
                            e0Var2.B();
                            boolean z17 = RecyclerView.f6391K0;
                        }
                        e0Var = e0Var2;
                    }
                    if (e0Var == null) {
                        long nanoTime = recyclerView.getNanoTime();
                        if (j6 != Long.MAX_VALUE) {
                            long j10 = this.g.b(e).f23617c;
                            if (j10 != 0 && j10 + nanoTime >= j6) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (!z14) {
                                return null;
                            }
                        }
                        AbstractC2049D abstractC2049D3 = recyclerView.f6467w;
                        abstractC2049D3.getClass();
                        try {
                            int i13 = K.i.f1809a;
                            Trace.beginSection("RV CreateView");
                            e0Var = abstractC2049D3.l(recyclerView, e);
                            if (e0Var.f23681k.getParent() == null) {
                                e0Var.f23686p = e;
                                Trace.endSection();
                                if (RecyclerView.f6397Q0 && (L5 = RecyclerView.L(e0Var.f23681k)) != null) {
                                    e0Var.f23682l = new WeakReference(L5);
                                }
                                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                                C2063S b2 = this.g.b(e);
                                long j11 = b2.f23617c;
                                if (j11 != 0) {
                                    nanoTime2 = (nanoTime2 / j8) + ((j11 / j8) * 3);
                                }
                                b2.f23617c = nanoTime2;
                            } else {
                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                            }
                        } finally {
                            int i14 = K.i.f1809a;
                            Trace.endSection();
                        }
                    }
                } else {
                    StringBuilder r5 = Up.r("Inconsistency detected. Invalid item position ", i6, "(offset:", h8, ").state:");
                    r5.append(a0Var.b());
                    r5.append(recyclerView.G());
                    throw new IndexOutOfBoundsException(r5.toString());
                }
            } else {
                j7 = 3;
                j8 = 4;
            }
            if (z5 && !a0Var.g) {
                int i15 = e0Var.f23690t;
                if ((i15 & 8192) != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    e0Var.f23690t = i15 & (-8193);
                    if (a0Var.f23646j) {
                        AbstractC2054I.b(e0Var);
                        AbstractC2054I abstractC2054I = recyclerView.f6433W;
                        e0Var.r();
                        abstractC2054I.getClass();
                        ?? obj = new Object();
                        obj.a(e0Var);
                        recyclerView.h0(e0Var, obj);
                    }
                }
            }
            boolean z18 = a0Var.g;
            View view3 = e0Var.f23681k;
            if (z18 && e0Var.t()) {
                e0Var.f23687q = i6;
            } else {
                if (e0Var.t()) {
                    if ((e0Var.f23690t & 2) != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                    }
                }
                if (RecyclerView.f6391K0 && e0Var.w()) {
                    StringBuilder sb3 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                    sb3.append(e0Var);
                    throw new IllegalStateException(Up.l(recyclerView, sb3));
                }
                int h9 = recyclerView.f6451o.h(i6, 0);
                e0Var.f23680C = null;
                e0Var.f23679B = recyclerView;
                int i16 = e0Var.f23686p;
                long nanoTime3 = recyclerView.getNanoTime();
                if (j6 != Long.MAX_VALUE) {
                    long j12 = this.g.b(i16).f23618d;
                    if (j12 != 0) {
                    }
                }
                if (e0Var.y()) {
                    recyclerView.attachViewToParent(view3, recyclerView.getChildCount(), view3.getLayoutParams());
                    z6 = true;
                } else {
                    z6 = false;
                }
                AbstractC2049D abstractC2049D4 = recyclerView.f6467w;
                abstractC2049D4.getClass();
                if (e0Var.f23680C == null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    e0Var.f23683m = h9;
                    j9 = nanoTime3;
                    if (abstractC2049D4.f23587l) {
                        e0Var.f23685o = abstractC2049D4.d(h9);
                    }
                    e0Var.f23690t = (e0Var.f23690t & (-520)) | 1;
                    int i17 = K.i.f1809a;
                    Trace.beginSection("RV OnBindView");
                } else {
                    j9 = nanoTime3;
                }
                e0Var.f23680C = abstractC2049D4;
                if (RecyclerView.f6391K0) {
                    if (view3.getParent() == null) {
                        WeakHashMap weakHashMap = O.S.f2213a;
                        if (view3.isAttachedToWindow() != e0Var.y()) {
                            throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + e0Var.y() + ", attached to window: " + view3.isAttachedToWindow() + ", holder: " + e0Var);
                        }
                    }
                    if (view3.getParent() == null) {
                        WeakHashMap weakHashMap2 = O.S.f2213a;
                        if (view3.isAttachedToWindow()) {
                            throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + e0Var);
                        }
                    }
                }
                abstractC2049D4.k(e0Var, h9, e0Var.r());
                if (z7) {
                    ArrayList arrayList6 = e0Var.f23691u;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    e0Var.f23690t &= -1025;
                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                    if (layoutParams2 instanceof C2058M) {
                        ((C2058M) layoutParams2).f23613c = true;
                    }
                }
                if (z6) {
                    recyclerView.detachViewFromParent(view3);
                }
                long nanoTime4 = recyclerView.getNanoTime() - j9;
                C2063S b6 = this.g.b(e0Var.f23686p);
                long j13 = b6.f23618d;
                if (j13 != 0) {
                    nanoTime4 = (nanoTime4 / j8) + ((j13 / j8) * j7);
                }
                b6.f23618d = nanoTime4;
                AccessibilityManager accessibilityManager = recyclerView.f6422L;
                if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    WeakHashMap weakHashMap3 = O.S.f2213a;
                    if (view3.getImportantForAccessibility() == 0) {
                        view3.setImportantForAccessibility(1);
                    }
                    g0 g0Var = recyclerView.f6472y0;
                    if (g0Var != null) {
                        f0 f0Var = g0Var.f23709o;
                        if (f0Var != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            f0Var.getClass();
                            View.AccessibilityDelegate d8 = O.S.d(view3);
                            if (d8 == null) {
                                c0069b = null;
                            } else if (d8 instanceof C0068a) {
                                c0069b = ((C0068a) d8).f2232a;
                            } else {
                                c0069b = new C0069b(d8);
                            }
                            if (c0069b != null && c0069b != f0Var) {
                                f0Var.f23703o.put(view3, c0069b);
                            }
                        }
                        O.S.p(view3, f0Var);
                    }
                }
                if (a0Var.g) {
                    e0Var.f23687q = i6;
                }
                z9 = true;
                layoutParams = view3.getLayoutParams();
                if (layoutParams != null) {
                    c2058m = (C2058M) recyclerView.generateDefaultLayoutParams();
                    view3.setLayoutParams(c2058m);
                } else if (!recyclerView.checkLayoutParams(layoutParams)) {
                    c2058m = (C2058M) recyclerView.generateLayoutParams(layoutParams);
                    view3.setLayoutParams(c2058m);
                } else {
                    c2058m = (C2058M) layoutParams;
                }
                c2058m.f23611a = e0Var;
                if (!z5 && z9) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c2058m.f23614d = z12;
                return e0Var;
            }
            z9 = false;
            layoutParams = view3.getLayoutParams();
            if (layoutParams != null) {
            }
            c2058m.f23611a = e0Var;
            if (!z5) {
            }
            z12 = false;
            c2058m.f23614d = z12;
            return e0Var;
        }
        StringBuilder r6 = Up.r("Invalid item position ", i6, "(", i6, "). Item count:");
        r6.append(recyclerView.f6458r0.b());
        r6.append(recyclerView.G());
        throw new IndexOutOfBoundsException(r6.toString());
    }

    public final void l(e0 e0Var) {
        if (e0Var.f23695y) {
            this.f23623b.remove(e0Var);
        } else {
            this.f23622a.remove(e0Var);
        }
        e0Var.f23694x = null;
        e0Var.f23695y = false;
        e0Var.f23690t &= -33;
    }

    public final void m() {
        int i6;
        AbstractC2057L abstractC2057L = this.f23627h.f6469x;
        if (abstractC2057L != null) {
            i6 = abstractC2057L.f23605j;
        } else {
            i6 = 0;
        }
        this.f23626f = this.e + i6;
        ArrayList arrayList = this.f23624c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f23626f; size--) {
            g(size);
        }
    }
}
