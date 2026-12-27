package r0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import d1.C1708b;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import q0.AbstractC2021a;
import r.C2041g;
import r.C2044j;

/* renamed from: r0.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2057L {

    /* renamed from: a, reason: collision with root package name */
    public com.google.android.gms.ads.internal.util.p f23598a;

    /* renamed from: b, reason: collision with root package name */
    public RecyclerView f23599b;

    /* renamed from: c, reason: collision with root package name */
    public final g2.g f23600c;

    /* renamed from: d, reason: collision with root package name */
    public final g2.g f23601d;
    public C2089x e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f23602f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f23603h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f23604i;

    /* renamed from: j, reason: collision with root package name */
    public int f23605j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f23606k;

    /* renamed from: l, reason: collision with root package name */
    public int f23607l;

    /* renamed from: m, reason: collision with root package name */
    public int f23608m;

    /* renamed from: n, reason: collision with root package name */
    public int f23609n;

    /* renamed from: o, reason: collision with root package name */
    public int f23610o;

    public AbstractC2057L() {
        androidx.media.j jVar = new androidx.media.j(19, this);
        C1708b c1708b = new C1708b(16, this);
        this.f23600c = new g2.g(jVar);
        this.f23601d = new g2.g(c1708b);
        this.f23602f = false;
        this.g = false;
        this.f23603h = true;
        this.f23604i = true;
    }

    public static int A(View view) {
        Rect rect = ((C2058M) view.getLayoutParams()).f23612b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public static int B(View view) {
        return view.getRight() + ((C2058M) view.getLayoutParams()).f23612b.right;
    }

    public static int C(View view) {
        return view.getTop() - ((C2058M) view.getLayoutParams()).f23612b.top;
    }

    public static int I(View view) {
        return ((C2058M) view.getLayoutParams()).f23611a.j();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, r0.K] */
    public static C2056K J(Context context, AttributeSet attributeSet, int i6, int i7) {
        ?? obj = new Object();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2021a.f23470a, i6, i7);
        obj.f23594a = obtainStyledAttributes.getInt(0, 1);
        obj.f23595b = obtainStyledAttributes.getInt(10, 1);
        obj.f23596c = obtainStyledAttributes.getBoolean(9, false);
        obj.f23597d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return obj;
    }

    public static boolean N(int i6, int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (i8 > 0 && i6 != i8) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != i6) {
                return false;
            }
            return true;
        }
        if (size < i6) {
            return false;
        }
        return true;
    }

    public static void O(View view, int i6, int i7, int i8, int i9) {
        C2058M c2058m = (C2058M) view.getLayoutParams();
        Rect rect = c2058m.f23612b;
        view.layout(i6 + rect.left + ((ViewGroup.MarginLayoutParams) c2058m).leftMargin, i7 + rect.top + ((ViewGroup.MarginLayoutParams) c2058m).topMargin, (i8 - rect.right) - ((ViewGroup.MarginLayoutParams) c2058m).rightMargin, (i9 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c2058m).bottomMargin);
    }

    public static int g(int i6, int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 1073741824) {
                return Math.max(i7, i8);
            }
            return size;
        }
        return Math.min(size, Math.max(i7, i8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        if (r6 == 1073741824) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int w(boolean z5, int i6, int i7, int i8, int i9) {
        int max = Math.max(0, i6 - i8);
        if (z5) {
            if (i9 < 0) {
                if (i9 == -1) {
                    if (i7 != Integer.MIN_VALUE) {
                        if (i7 != 0) {
                        }
                    }
                    i9 = max;
                }
                i7 = 0;
                i9 = 0;
            }
            i7 = 1073741824;
        } else {
            if (i9 < 0) {
                if (i9 != -1) {
                    if (i9 == -2) {
                        if (i7 != Integer.MIN_VALUE && i7 != 1073741824) {
                            i9 = max;
                            i7 = 0;
                        } else {
                            i9 = max;
                            i7 = Integer.MIN_VALUE;
                        }
                    }
                    i7 = 0;
                    i9 = 0;
                }
                i9 = max;
            }
            i7 = 1073741824;
        }
        return View.MeasureSpec.makeMeasureSpec(i9, i7);
    }

    public static int y(View view) {
        return view.getBottom() + ((C2058M) view.getLayoutParams()).f23612b.bottom;
    }

    public static int z(View view) {
        return view.getLeft() - ((C2058M) view.getLayoutParams()).f23612b.left;
    }

    public abstract void A0(RecyclerView recyclerView, int i6);

    public final void B0(C2089x c2089x) {
        C2089x c2089x2 = this.e;
        if (c2089x2 != null && c2089x != c2089x2 && c2089x2.e) {
            c2089x2.g();
        }
        this.e = c2089x;
        RecyclerView recyclerView = this.f23599b;
        d0 d0Var = recyclerView.f6452o0;
        d0Var.f23671q.removeCallbacks(d0Var);
        d0Var.f23667m.abortAnimation();
        c2089x.f23867b = recyclerView;
        c2089x.f23868c = this;
        int i6 = c2089x.f23866a;
        if (i6 != -1) {
            recyclerView.f6458r0.f23639a = i6;
            c2089x.e = true;
            c2089x.f23869d = true;
            c2089x.f23870f = recyclerView.f6469x.q(i6);
            c2089x.f23867b.f6452o0.b();
            return;
        }
        throw new IllegalArgumentException("Invalid target position");
    }

    public abstract boolean C0();

    public final int D() {
        RecyclerView recyclerView = this.f23599b;
        WeakHashMap weakHashMap = O.S.f2213a;
        return recyclerView.getLayoutDirection();
    }

    public final int E() {
        RecyclerView recyclerView = this.f23599b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int F() {
        RecyclerView recyclerView = this.f23599b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int G() {
        RecyclerView recyclerView = this.f23599b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int H() {
        RecyclerView recyclerView = this.f23599b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int K(C2065U c2065u, a0 a0Var) {
        return -1;
    }

    public final void L(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((C2058M) view.getLayoutParams()).f23612b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f23599b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f23599b.f6465v;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean M();

    public void P(int i6) {
        RecyclerView recyclerView = this.f23599b;
        if (recyclerView != null) {
            int g = recyclerView.f6453p.g();
            for (int i7 = 0; i7 < g; i7++) {
                recyclerView.f6453p.f(i7).offsetLeftAndRight(i6);
            }
        }
    }

    public void Q(int i6) {
        RecyclerView recyclerView = this.f23599b;
        if (recyclerView != null) {
            int g = recyclerView.f6453p.g();
            for (int i7 = 0; i7 < g; i7++) {
                recyclerView.f6453p.f(i7).offsetTopAndBottom(i6);
            }
        }
    }

    public abstract void S(RecyclerView recyclerView);

    public abstract View T(View view, int i6, C2065U c2065u, a0 a0Var);

    public void U(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f23599b;
        C2065U c2065u = recyclerView.f6447m;
        if (accessibilityEvent != null) {
            boolean z5 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f23599b.canScrollVertically(-1) && !this.f23599b.canScrollHorizontally(-1) && !this.f23599b.canScrollHorizontally(1)) {
                z5 = false;
            }
            accessibilityEvent.setScrollable(z5);
            AbstractC2049D abstractC2049D = this.f23599b.f6467w;
            if (abstractC2049D != null) {
                accessibilityEvent.setItemCount(abstractC2049D.c());
            }
        }
    }

    public void V(C2065U c2065u, a0 a0Var, P.g gVar) {
        boolean canScrollVertically = this.f23599b.canScrollVertically(-1);
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
        if (canScrollVertically || this.f23599b.canScrollHorizontally(-1)) {
            gVar.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.f23599b.canScrollVertically(1) || this.f23599b.canScrollHorizontally(1)) {
            gVar.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) I0.j.i(K(c2065u, a0Var), x(c2065u, a0Var), 0).f1536l);
    }

    public final void W(View view, P.g gVar) {
        e0 S5 = RecyclerView.S(view);
        if (S5 != null && !S5.w() && !((ArrayList) this.f23598a.e).contains(S5.f23681k)) {
            RecyclerView recyclerView = this.f23599b;
            X(recyclerView.f6447m, recyclerView.f6458r0, view, gVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i6, View view, boolean z5) {
        int h6;
        e0 S5 = RecyclerView.S(view);
        if (!z5 && !S5.w()) {
            this.f23599b.f6455q.b0(S5);
        } else {
            C2044j c2044j = (C2044j) this.f23599b.f6455q.f22687l;
            n0 n0Var = (n0) c2044j.get(S5);
            if (n0Var == null) {
                n0Var = n0.a();
                c2044j.put(S5, n0Var);
            }
            n0Var.f23789a |= 1;
        }
        C2058M c2058m = (C2058M) view.getLayoutParams();
        if (!S5.E() && !S5.x()) {
            int i7 = -1;
            if (view.getParent() == this.f23599b) {
                com.google.android.gms.ads.internal.util.p pVar = this.f23598a;
                int indexOfChild = ((RecyclerView) ((androidx.media.j) pVar.f7057c).f6352l).indexOfChild(view);
                if (indexOfChild != -1) {
                    A1.e eVar = (A1.e) pVar.f7058d;
                    if (!eVar.m(indexOfChild)) {
                        h6 = indexOfChild - eVar.h(indexOfChild);
                        if (i6 == -1) {
                            i6 = this.f23598a.g();
                        }
                        if (h6 == -1) {
                            if (h6 != i6) {
                                AbstractC2057L abstractC2057L = this.f23599b.f6469x;
                                View u4 = abstractC2057L.u(h6);
                                if (u4 != null) {
                                    abstractC2057L.u(h6);
                                    abstractC2057L.f23598a.e(h6);
                                    C2058M c2058m2 = (C2058M) u4.getLayoutParams();
                                    e0 S6 = RecyclerView.S(u4);
                                    if (S6.w()) {
                                        C2044j c2044j2 = (C2044j) abstractC2057L.f23599b.f6455q.f22687l;
                                        n0 n0Var2 = (n0) c2044j2.get(S6);
                                        if (n0Var2 == null) {
                                            n0Var2 = n0.a();
                                            c2044j2.put(S6, n0Var2);
                                        }
                                        n0Var2.f23789a = 1 | n0Var2.f23789a;
                                    } else {
                                        abstractC2057L.f23599b.f6455q.b0(S6);
                                    }
                                    abstractC2057L.f23598a.c(u4, i6, c2058m2, S6.w());
                                } else {
                                    throw new IllegalArgumentException("Cannot move a child from non-existing index:" + h6 + abstractC2057L.f23599b.toString());
                                }
                            }
                        } else {
                            StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                            sb.append(this.f23599b.indexOfChild(view));
                            throw new IllegalStateException(Up.l(this.f23599b, sb));
                        }
                    }
                }
                h6 = -1;
                if (i6 == -1) {
                }
                if (h6 == -1) {
                }
            } else {
                this.f23598a.b(i6, view, false);
                c2058m.f23613c = true;
                C2089x c2089x = this.e;
                if (c2089x != null && c2089x.e) {
                    c2089x.f23867b.getClass();
                    e0 S7 = RecyclerView.S(view);
                    if (S7 != null) {
                        i7 = S7.j();
                    }
                    if (i7 == c2089x.f23866a) {
                        c2089x.f23870f = view;
                    }
                }
            }
        } else {
            if (S5.x()) {
                S5.f23694x.l(S5);
            } else {
                S5.f23690t &= -33;
            }
            this.f23598a.c(view, i6, view.getLayoutParams(), false);
        }
        if (c2058m.f23614d) {
            if (RecyclerView.f6392L0) {
                Objects.toString(c2058m.f23611a);
            }
            S5.f23681k.invalidate();
            c2058m.f23614d = false;
        }
    }

    public abstract void c(String str);

    public abstract boolean d();

    public abstract void d0(C2065U c2065u, a0 a0Var);

    public abstract boolean e();

    public abstract void e0(a0 a0Var);

    public boolean f(C2058M c2058m) {
        if (c2058m != null) {
            return true;
        }
        return false;
    }

    public abstract void f0(Parcelable parcelable);

    public abstract Parcelable g0();

    public abstract void h(int i6, int i7, a0 a0Var, C2041g c2041g);

    /* JADX WARN: Removed duplicated region for block: B:15:0x008b A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean i0(C2065U c2065u, a0 a0Var, int i6, Bundle bundle) {
        int i7;
        int F4;
        if (this.f23599b != null) {
            int i8 = this.f23610o;
            int i9 = this.f23609n;
            Rect rect = new Rect();
            if (this.f23599b.getMatrix().isIdentity() && this.f23599b.getGlobalVisibleRect(rect)) {
                i8 = rect.height();
                i9 = rect.width();
            }
            if (i6 != 4096) {
                if (i6 != 8192) {
                    i7 = 0;
                } else {
                    if (this.f23599b.canScrollVertically(-1)) {
                        i7 = -((i8 - H()) - E());
                    } else {
                        i7 = 0;
                    }
                    if (this.f23599b.canScrollHorizontally(-1)) {
                        F4 = -((i9 - F()) - G());
                        if (i7 == 0 || F4 != 0) {
                            this.f23599b.r0(F4, i7, true);
                            return true;
                        }
                    }
                }
                F4 = 0;
                if (i7 == 0) {
                }
                this.f23599b.r0(F4, i7, true);
                return true;
            }
            if (this.f23599b.canScrollVertically(1)) {
                i7 = (i8 - H()) - E();
            } else {
                i7 = 0;
            }
            if (this.f23599b.canScrollHorizontally(1)) {
                F4 = (i9 - F()) - G();
                if (i7 == 0) {
                }
                this.f23599b.r0(F4, i7, true);
                return true;
            }
            F4 = 0;
            if (i7 == 0) {
            }
            this.f23599b.r0(F4, i7, true);
            return true;
        }
        return false;
    }

    public abstract int j(a0 a0Var);

    public final void j0(C2065U c2065u) {
        for (int v5 = v() - 1; v5 >= 0; v5--) {
            if (!RecyclerView.S(u(v5)).D()) {
                View u4 = u(v5);
                m0(v5);
                c2065u.h(u4);
            }
        }
    }

    public abstract int k(a0 a0Var);

    public final void k0(C2065U c2065u) {
        ArrayList arrayList;
        int size = c2065u.f23622a.size();
        int i6 = size - 1;
        while (true) {
            arrayList = c2065u.f23622a;
            if (i6 < 0) {
                break;
            }
            View view = ((e0) arrayList.get(i6)).f23681k;
            e0 S5 = RecyclerView.S(view);
            if (!S5.D()) {
                S5.C(false);
                if (S5.y()) {
                    this.f23599b.removeDetachedView(view, false);
                }
                AbstractC2054I abstractC2054I = this.f23599b.f6433W;
                if (abstractC2054I != null) {
                    abstractC2054I.d(S5);
                }
                S5.C(true);
                e0 S6 = RecyclerView.S(view);
                S6.f23694x = null;
                S6.f23695y = false;
                S6.f23690t &= -33;
                c2065u.i(S6);
            }
            i6--;
        }
        arrayList.clear();
        ArrayList arrayList2 = c2065u.f23623b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f23599b.invalidate();
        }
    }

    public abstract int l(a0 a0Var);

    public final void l0(View view, C2065U c2065u) {
        com.google.android.gms.ads.internal.util.p pVar = this.f23598a;
        androidx.media.j jVar = (androidx.media.j) pVar.f7057c;
        int i6 = pVar.f7056b;
        if (i6 != 1) {
            if (i6 != 2) {
                try {
                    pVar.f7056b = 1;
                    pVar.f7059f = view;
                    int indexOfChild = ((RecyclerView) jVar.f6352l).indexOfChild(view);
                    if (indexOfChild >= 0) {
                        if (((A1.e) pVar.f7058d).o(indexOfChild)) {
                            pVar.r(view);
                        }
                        jVar.r(indexOfChild);
                    }
                    pVar.f7056b = 0;
                    pVar.f7059f = null;
                    c2065u.h(view);
                    return;
                } catch (Throwable th) {
                    pVar.f7056b = 0;
                    pVar.f7059f = null;
                    throw th;
                }
            }
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
    }

    public abstract int m(a0 a0Var);

    public final void m0(int i6) {
        if (u(i6) != null) {
            com.google.android.gms.ads.internal.util.p pVar = this.f23598a;
            androidx.media.j jVar = (androidx.media.j) pVar.f7057c;
            int i7 = pVar.f7056b;
            if (i7 != 1) {
                if (i7 != 2) {
                    try {
                        int h6 = pVar.h(i6);
                        View childAt = ((RecyclerView) jVar.f6352l).getChildAt(h6);
                        if (childAt != null) {
                            pVar.f7056b = 1;
                            pVar.f7059f = childAt;
                            if (((A1.e) pVar.f7058d).o(h6)) {
                                pVar.r(childAt);
                            }
                            jVar.r(h6);
                        }
                        pVar.f7056b = 0;
                        pVar.f7059f = null;
                        return;
                    } catch (Throwable th) {
                        pVar.f7056b = 0;
                        pVar.f7059f = null;
                        throw th;
                    }
                }
                throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
            }
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
    }

    public abstract int n(a0 a0Var);

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        if ((r5.bottom - r10) > r2) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean n0(RecyclerView recyclerView, View view, Rect rect, boolean z5, boolean z6) {
        int F4 = F();
        int H5 = H();
        int G4 = this.f23609n - G();
        int E5 = this.f23610o - E();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i6 = left - F4;
        int min = Math.min(0, i6);
        int i7 = top - H5;
        int min2 = Math.min(0, i7);
        int i8 = width - G4;
        int max = Math.max(0, i8);
        int max2 = Math.max(0, height - E5);
        if (D() == 1) {
            if (max == 0) {
                max = Math.max(min, i8);
            }
        } else {
            if (min == 0) {
                min = Math.min(i6, max);
            }
            max = min;
        }
        if (min2 == 0) {
            min2 = Math.min(i7, max2);
        }
        int[] iArr = {max, min2};
        int i9 = iArr[0];
        int i10 = iArr[1];
        if (z6) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int F5 = F();
                int H6 = H();
                int G5 = this.f23609n - G();
                int E6 = this.f23610o - E();
                Rect rect2 = this.f23599b.f6461t;
                RecyclerView.T(focusedChild, rect2);
                if (rect2.left - i9 < G5) {
                    if (rect2.right - i9 > F5) {
                        if (rect2.top - i10 < E6) {
                        }
                    }
                }
            }
            return false;
        }
        if (i9 != 0 || i10 != 0) {
            if (z5) {
                recyclerView.scrollBy(i9, i10);
                return true;
            }
            recyclerView.r0(i9, i10, false);
            return true;
        }
        return false;
    }

    public abstract int o(a0 a0Var);

    public final void o0() {
        RecyclerView recyclerView = this.f23599b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public final void p(C2065U c2065u) {
        for (int v5 = v() - 1; v5 >= 0; v5--) {
            View u4 = u(v5);
            e0 S5 = RecyclerView.S(u4);
            if (S5.D()) {
                if (RecyclerView.f6392L0) {
                    S5.toString();
                }
            } else if (S5.u() && !S5.w() && !this.f23599b.f6467w.f23587l) {
                m0(v5);
                c2065u.i(S5);
            } else {
                u(v5);
                this.f23598a.e(v5);
                c2065u.j(u4);
                this.f23599b.f6455q.b0(S5);
            }
        }
    }

    public abstract int p0(int i6, C2065U c2065u, a0 a0Var);

    public View q(int i6) {
        int v5 = v();
        for (int i7 = 0; i7 < v5; i7++) {
            View u4 = u(i7);
            e0 S5 = RecyclerView.S(u4);
            if (S5 != null && S5.j() == i6 && !S5.D() && (this.f23599b.f6458r0.g || !S5.w())) {
                return u4;
            }
        }
        return null;
    }

    public abstract void q0(int i6);

    public abstract C2058M r();

    public abstract int r0(int i6, C2065U c2065u, a0 a0Var);

    public C2058M s(Context context, AttributeSet attributeSet) {
        return new C2058M(context, attributeSet);
    }

    public final void s0(RecyclerView recyclerView) {
        t0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public C2058M t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C2058M) {
            return new C2058M((C2058M) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C2058M((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C2058M(layoutParams);
    }

    public final void t0(int i6, int i7) {
        this.f23609n = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        this.f23607l = mode;
        if (mode == 0 && !RecyclerView.f6395O0) {
            this.f23609n = 0;
        }
        this.f23610o = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i7);
        this.f23608m = mode2;
        if (mode2 == 0 && !RecyclerView.f6395O0) {
            this.f23610o = 0;
        }
    }

    public final View u(int i6) {
        com.google.android.gms.ads.internal.util.p pVar = this.f23598a;
        if (pVar != null) {
            return pVar.f(i6);
        }
        return null;
    }

    public void u0(int i6, int i7, Rect rect) {
        int G4 = G() + F() + rect.width();
        int E5 = E() + H() + rect.height();
        RecyclerView recyclerView = this.f23599b;
        WeakHashMap weakHashMap = O.S.f2213a;
        this.f23599b.setMeasuredDimension(g(i6, G4, recyclerView.getMinimumWidth()), g(i7, E5, this.f23599b.getMinimumHeight()));
    }

    public final int v() {
        com.google.android.gms.ads.internal.util.p pVar = this.f23598a;
        if (pVar != null) {
            return pVar.g();
        }
        return 0;
    }

    public final void v0(int i6, int i7) {
        int v5 = v();
        if (v5 == 0) {
            this.f23599b.t(i6, i7);
            return;
        }
        int i8 = Integer.MIN_VALUE;
        int i9 = Integer.MIN_VALUE;
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MAX_VALUE;
        for (int i12 = 0; i12 < v5; i12++) {
            View u4 = u(i12);
            Rect rect = this.f23599b.f6461t;
            RecyclerView.T(u4, rect);
            int i13 = rect.left;
            if (i13 < i10) {
                i10 = i13;
            }
            int i14 = rect.right;
            if (i14 > i8) {
                i8 = i14;
            }
            int i15 = rect.top;
            if (i15 < i11) {
                i11 = i15;
            }
            int i16 = rect.bottom;
            if (i16 > i9) {
                i9 = i16;
            }
        }
        this.f23599b.f6461t.set(i10, i11, i8, i9);
        u0(i6, i7, this.f23599b.f6461t);
    }

    public final void w0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f23599b = null;
            this.f23598a = null;
            this.f23609n = 0;
            this.f23610o = 0;
        } else {
            this.f23599b = recyclerView;
            this.f23598a = recyclerView.f6453p;
            this.f23609n = recyclerView.getWidth();
            this.f23610o = recyclerView.getHeight();
        }
        this.f23607l = 1073741824;
        this.f23608m = 1073741824;
    }

    public int x(C2065U c2065u, a0 a0Var) {
        return -1;
    }

    public final boolean x0(View view, int i6, int i7, C2058M c2058m) {
        if (!view.isLayoutRequested() && this.f23603h && N(view.getWidth(), i6, ((ViewGroup.MarginLayoutParams) c2058m).width) && N(view.getHeight(), i7, ((ViewGroup.MarginLayoutParams) c2058m).height)) {
            return false;
        }
        return true;
    }

    public boolean y0() {
        return false;
    }

    public final boolean z0(View view, int i6, int i7, C2058M c2058m) {
        if (this.f23603h && N(view.getMeasuredWidth(), i6, ((ViewGroup.MarginLayoutParams) c2058m).width) && N(view.getMeasuredHeight(), i7, ((ViewGroup.MarginLayoutParams) c2058m).height)) {
            return false;
        }
        return true;
    }

    public void R() {
    }

    public void Z() {
    }

    public void h0(int i6) {
    }

    public void Y(int i6, int i7) {
    }

    public void a0(int i6, int i7) {
    }

    public void b0(int i6, int i7) {
    }

    public void c0(int i6, int i7) {
    }

    public void i(int i6, C2041g c2041g) {
    }

    public void X(C2065U c2065u, a0 a0Var, View view, P.g gVar) {
    }
}
