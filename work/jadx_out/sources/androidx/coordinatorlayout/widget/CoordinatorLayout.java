package androidx.coordinatorlayout.widget;

import A.a;
import B.b;
import B.d;
import B.e;
import B.f;
import B.g;
import B.i;
import B.j;
import B.k;
import N.c;
import O.C0083p;
import O.G;
import O.I;
import O.InterfaceC0081n;
import O.InterfaceC0082o;
import O.S;
import O.p0;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.renderscript.R;
import f5.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import r.C2044j;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0081n, InterfaceC0082o {

    /* renamed from: D, reason: collision with root package name */
    public static final String f5850D;

    /* renamed from: E, reason: collision with root package name */
    public static final Class[] f5851E;

    /* renamed from: F, reason: collision with root package name */
    public static final ThreadLocal f5852F;

    /* renamed from: G, reason: collision with root package name */
    public static final j f5853G;

    /* renamed from: H, reason: collision with root package name */
    public static final c f5854H;

    /* renamed from: A, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f5855A;

    /* renamed from: B, reason: collision with root package name */
    public h f5856B;

    /* renamed from: C, reason: collision with root package name */
    public final C0083p f5857C;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f5858k;

    /* renamed from: l, reason: collision with root package name */
    public final androidx.work.impl.constraints.trackers.h f5859l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f5860m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f5861n;

    /* renamed from: o, reason: collision with root package name */
    public final int[] f5862o;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f5863p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5864q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f5865r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f5866s;

    /* renamed from: t, reason: collision with root package name */
    public View f5867t;

    /* renamed from: u, reason: collision with root package name */
    public View f5868u;

    /* renamed from: v, reason: collision with root package name */
    public g f5869v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5870w;

    /* renamed from: x, reason: collision with root package name */
    public p0 f5871x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f5872y;

    /* renamed from: z, reason: collision with root package name */
    public Drawable f5873z;

    static {
        String str;
        int i6 = 0;
        Package r12 = CoordinatorLayout.class.getPackage();
        if (r12 != null) {
            str = r12.getName();
        } else {
            str = null;
        }
        f5850D = str;
        f5853G = new j(i6);
        f5851E = new Class[]{Context.class, AttributeSet.class};
        f5852F = new ThreadLocal();
        f5854H = new c(12);
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [O.p, java.lang.Object] */
    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f5858k = new ArrayList();
        this.f5859l = new androidx.work.impl.constraints.trackers.h(1);
        this.f5860m = new ArrayList();
        this.f5861n = new ArrayList();
        this.f5862o = new int[2];
        this.f5863p = new int[2];
        this.f5857C = new Object();
        int[] iArr = a.f0a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            B.a.q(this, context, iArr, attributeSet, obtainStyledAttributes);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f5866s = intArray;
            float f6 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i6 = 0; i6 < length; i6++) {
                this.f5866s[i6] = (int) (r2[i6] * f6);
            }
        }
        this.f5873z = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        p();
        super.setOnHierarchyChangeListener(new e(this));
        WeakHashMap weakHashMap = S.f2213a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect a() {
        Rect rect = (Rect) f5854H.a();
        if (rect == null) {
            return new Rect();
        }
        return rect;
    }

    public static void f(int i6, Rect rect, Rect rect2, f fVar, int i7, int i8) {
        int width;
        int height;
        int i9 = fVar.f177c;
        if (i9 == 0) {
            i9 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i9, i6);
        int i10 = fVar.f178d;
        if ((i10 & 7) == 0) {
            i10 |= 8388611;
        }
        if ((i10 & 112) == 0) {
            i10 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i10, i6);
        int i11 = absoluteGravity & 7;
        int i12 = absoluteGravity & 112;
        int i13 = absoluteGravity2 & 7;
        int i14 = absoluteGravity2 & 112;
        if (i13 != 1) {
            if (i13 != 5) {
                width = rect.left;
            } else {
                width = rect.right;
            }
        } else {
            width = rect.left + (rect.width() / 2);
        }
        if (i14 != 16) {
            if (i14 != 80) {
                height = rect.top;
            } else {
                height = rect.bottom;
            }
        } else {
            height = rect.top + (rect.height() / 2);
        }
        if (i11 != 1) {
            if (i11 != 5) {
                width -= i7;
            }
        } else {
            width -= i7 / 2;
        }
        if (i12 != 16) {
            if (i12 != 80) {
                height -= i8;
            }
        } else {
            height -= i8 / 2;
        }
        rect2.set(width, height, i7 + width, i8 + height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f g(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f176b) {
            if (view instanceof b) {
                B.c behavior = ((b) view).getBehavior();
                B.c cVar = fVar.f175a;
                if (cVar != behavior) {
                    if (cVar != null) {
                        cVar.e();
                    }
                    fVar.f175a = behavior;
                    fVar.f176b = true;
                    if (behavior != null) {
                        behavior.c(fVar);
                    }
                }
                fVar.f176b = true;
                return fVar;
            }
            d dVar = null;
            for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                dVar = (d) cls.getAnnotation(d.class);
                if (dVar != null) {
                    break;
                }
            }
            if (dVar != null) {
                try {
                    B.c cVar2 = (B.c) dVar.value().getDeclaredConstructor(null).newInstance(null);
                    B.c cVar3 = fVar.f175a;
                    if (cVar3 != cVar2) {
                        if (cVar3 != null) {
                            cVar3.e();
                        }
                        fVar.f175a = cVar2;
                        fVar.f176b = true;
                        if (cVar2 != null) {
                            cVar2.c(fVar);
                        }
                    }
                } catch (Exception unused) {
                    dVar.value().getClass();
                }
            }
            fVar.f176b = true;
        }
        return fVar;
    }

    public static void n(int i6, View view) {
        f fVar = (f) view.getLayoutParams();
        int i7 = fVar.f181i;
        if (i7 != i6) {
            S.i(i6 - i7, view);
            fVar.f181i = i6;
        }
    }

    public static void o(int i6, View view) {
        f fVar = (f) view.getLayoutParams();
        int i7 = fVar.f182j;
        if (i7 != i6) {
            S.j(i6 - i7, view);
            fVar.f182j = i6;
        }
    }

    public final void b(f fVar, Rect rect, int i6, int i7) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i6) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i7) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(max, max2, i6 + max, i7 + max2);
    }

    public final void c(View view, Rect rect, boolean z5) {
        if (!view.isLayoutRequested() && view.getVisibility() != 8) {
            if (z5) {
                e(view, rect);
                return;
            } else {
                rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                return;
            }
        }
        rect.setEmpty();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof f) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    public final ArrayList d(View view) {
        C2044j c2044j = (C2044j) this.f5859l.f6659l;
        int i6 = c2044j.f23575m;
        ArrayList arrayList = null;
        for (int i7 = 0; i7 < i6; i7++) {
            ArrayList arrayList2 = (ArrayList) c2044j.j(i7);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c2044j.f(i7));
            }
        }
        ArrayList arrayList3 = this.f5861n;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j6) {
        B.c cVar = ((f) view.getLayoutParams()).f175a;
        if (cVar != null) {
            cVar.getClass();
        }
        return super.drawChild(canvas, view, j6);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z5;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f5873z;
        if (drawable != null && drawable.isStateful()) {
            z5 = drawable.setState(drawableState);
        } else {
            z5 = false;
        }
        if (z5) {
            invalidate();
        }
    }

    public final void e(View view, Rect rect) {
        ThreadLocal threadLocal = k.f194a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = k.f194a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        k.a(this, view, matrix);
        ThreadLocal threadLocal3 = k.f195b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        l();
        return Collections.unmodifiableList(this.f5858k);
    }

    public final p0 getLastWindowInsets() {
        return this.f5871x;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0083p c0083p = this.f5857C;
        return c0083p.f2281b | c0083p.f2280a;
    }

    public Drawable getStatusBarBackground() {
        return this.f5873z;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final boolean h(View view, int i6, int i7) {
        c cVar = f5854H;
        Rect a6 = a();
        e(view, a6);
        try {
            return a6.contains(i6, i7);
        } finally {
            a6.setEmpty();
            cVar.c(a6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x028c A[EDGE_INSN: B:133:0x028c->B:105:0x028c BREAK  A[LOOP:2: B:110:0x02a4->B:121:0x02dd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x029d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(int i6) {
        Rect rect;
        int i7;
        Rect rect2;
        int i8;
        int i9;
        ArrayList arrayList;
        int i10;
        boolean z5;
        boolean z6;
        boolean z7;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList2;
        Rect rect3;
        Rect rect4;
        int i18;
        c cVar;
        int i19;
        boolean z8;
        B.c cVar2;
        WeakHashMap weakHashMap = S.f2213a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList3 = this.f5858k;
        int size = arrayList3.size();
        Rect a6 = a();
        Rect a7 = a();
        Rect a8 = a();
        int i20 = 0;
        while (true) {
            c cVar3 = f5854H;
            if (i20 < size) {
                View view = (View) arrayList3.get(i20);
                f fVar = (f) view.getLayoutParams();
                if (i6 == 0 && view.getVisibility() == 8) {
                    int i21 = size;
                    arrayList = arrayList3;
                    i9 = i21;
                    rect = a7;
                    rect2 = a8;
                    i7 = i20;
                } else {
                    int i22 = 0;
                    while (i22 < i20) {
                        if (fVar.f184l == ((View) arrayList3.get(i22))) {
                            f fVar2 = (f) view.getLayoutParams();
                            if (fVar2.f183k != null) {
                                rect3 = a7;
                                Rect a9 = a();
                                Rect a10 = a();
                                Rect rect5 = a8;
                                Rect a11 = a();
                                i17 = i22;
                                e(fVar2.f183k, a9);
                                c(view, a10, false);
                                i18 = i20;
                                int measuredWidth = view.getMeasuredWidth();
                                c cVar4 = cVar3;
                                int measuredHeight = view.getMeasuredHeight();
                                cVar = cVar4;
                                arrayList2 = arrayList3;
                                f(layoutDirection, a9, a11, fVar2, measuredWidth, measuredHeight);
                                i19 = size;
                                rect4 = rect5;
                                if (a11.left == a10.left && a11.top == a10.top) {
                                    z8 = false;
                                } else {
                                    z8 = true;
                                }
                                b(fVar2, a11, measuredWidth, measuredHeight);
                                int i23 = a11.left - a10.left;
                                int i24 = a11.top - a10.top;
                                if (i23 != 0) {
                                    S.i(i23, view);
                                }
                                if (i24 != 0) {
                                    S.j(i24, view);
                                }
                                if (z8 && (cVar2 = fVar2.f175a) != null) {
                                    cVar2.d(view, fVar2.f183k);
                                }
                                a9.setEmpty();
                                cVar.c(a9);
                                a10.setEmpty();
                                cVar.c(a10);
                                a11.setEmpty();
                                cVar.c(a11);
                                cVar3 = cVar;
                                i22 = i17 + 1;
                                a7 = rect3;
                                i20 = i18;
                                arrayList3 = arrayList2;
                                size = i19;
                                a8 = rect4;
                            }
                        }
                        i17 = i22;
                        arrayList2 = arrayList3;
                        rect3 = a7;
                        rect4 = a8;
                        i18 = i20;
                        cVar = cVar3;
                        i19 = size;
                        cVar3 = cVar;
                        i22 = i17 + 1;
                        a7 = rect3;
                        i20 = i18;
                        arrayList3 = arrayList2;
                        size = i19;
                        a8 = rect4;
                    }
                    ArrayList arrayList4 = arrayList3;
                    rect = a7;
                    Rect rect6 = a8;
                    i7 = i20;
                    N.b bVar = cVar3;
                    int i25 = size;
                    c(view, rect, true);
                    if (fVar.g != 0 && !rect.isEmpty()) {
                        int absoluteGravity = Gravity.getAbsoluteGravity(fVar.g, layoutDirection);
                        int i26 = absoluteGravity & 112;
                        if (i26 != 48) {
                            if (i26 == 80) {
                                a6.bottom = Math.max(a6.bottom, getHeight() - rect.top);
                            }
                        } else {
                            a6.top = Math.max(a6.top, rect.bottom);
                        }
                        int i27 = absoluteGravity & 7;
                        if (i27 != 3) {
                            if (i27 == 5) {
                                a6.right = Math.max(a6.right, getWidth() - rect.left);
                            }
                        } else {
                            a6.left = Math.max(a6.left, rect.right);
                        }
                    }
                    if (fVar.f180h != 0 && view.getVisibility() == 0) {
                        WeakHashMap weakHashMap2 = S.f2213a;
                        if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                            f fVar3 = (f) view.getLayoutParams();
                            B.c cVar5 = fVar3.f175a;
                            Rect a12 = a();
                            Rect a13 = a();
                            a13.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                            if (cVar5 != null && cVar5.a(view, a12)) {
                                if (!a13.contains(a12)) {
                                    throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + a12.toShortString() + " | Bounds:" + a13.toShortString());
                                }
                            } else {
                                a12.set(a13);
                            }
                            a13.setEmpty();
                            bVar.c(a13);
                            if (a12.isEmpty()) {
                                a12.setEmpty();
                                bVar.c(a12);
                            } else {
                                int absoluteGravity2 = Gravity.getAbsoluteGravity(fVar3.f180h, layoutDirection);
                                if ((absoluteGravity2 & 48) == 48 && (i15 = (a12.top - ((ViewGroup.MarginLayoutParams) fVar3).topMargin) - fVar3.f182j) < (i16 = a6.top)) {
                                    o(i16 - i15, view);
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - a12.bottom) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin) + fVar3.f182j) < (i14 = a6.bottom)) {
                                    o(height - i14, view);
                                    z6 = true;
                                }
                                if (!z6) {
                                    o(0, view);
                                }
                                if ((absoluteGravity2 & 3) == 3 && (i12 = (a12.left - ((ViewGroup.MarginLayoutParams) fVar3).leftMargin) - fVar3.f181i) < (i13 = a6.left)) {
                                    n(i13 - i12, view);
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - a12.right) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin) + fVar3.f181i) < (i11 = a6.right)) {
                                    n(width - i11, view);
                                    z7 = true;
                                }
                                if (!z7) {
                                    n(0, view);
                                }
                                a12.setEmpty();
                                bVar.c(a12);
                                if (i6 == 2) {
                                    rect2 = rect6;
                                    rect2.set(((f) view.getLayoutParams()).f188p);
                                    if (rect2.equals(rect)) {
                                        arrayList = arrayList4;
                                        i9 = i25;
                                    } else {
                                        ((f) view.getLayoutParams()).f188p.set(rect);
                                    }
                                } else {
                                    rect2 = rect6;
                                }
                                i8 = i7 + 1;
                                i9 = i25;
                                while (true) {
                                    arrayList = arrayList4;
                                    if (i8 < i9) {
                                        break;
                                    }
                                    View view2 = (View) arrayList.get(i8);
                                    f fVar4 = (f) view2.getLayoutParams();
                                    B.c cVar6 = fVar4.f175a;
                                    if (cVar6 != null && cVar6.b(view2, view)) {
                                        if (i6 == 0 && fVar4.f187o) {
                                            fVar4.f187o = false;
                                            i10 = 1;
                                        } else {
                                            if (i6 != 2) {
                                                z5 = cVar6.d(view2, view);
                                            } else {
                                                z5 = true;
                                            }
                                            i10 = 1;
                                            if (i6 == 1) {
                                                fVar4.f187o = z5;
                                            }
                                        }
                                    } else {
                                        i10 = 1;
                                    }
                                    i8 += i10;
                                    arrayList4 = arrayList;
                                }
                            }
                        }
                    }
                    if (i6 == 2) {
                    }
                    i8 = i7 + 1;
                    i9 = i25;
                    while (true) {
                        arrayList = arrayList4;
                        if (i8 < i9) {
                        }
                        i8 += i10;
                        arrayList4 = arrayList;
                    }
                }
                i20 = i7 + 1;
                ArrayList arrayList5 = arrayList;
                size = i9;
                arrayList3 = arrayList5;
                a8 = rect2;
                a7 = rect;
            } else {
                Rect rect7 = a7;
                Rect rect8 = a8;
                a6.setEmpty();
                cVar3.c(a6);
                rect7.setEmpty();
                cVar3.c(rect7);
                rect8.setEmpty();
                cVar3.c(rect8);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i6, View view) {
        Rect a6;
        Rect a7;
        int i7;
        f fVar = (f) view.getLayoutParams();
        View view2 = fVar.f183k;
        if (view2 == null && fVar.f179f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        c cVar = f5854H;
        if (view2 != null) {
            a6 = a();
            a7 = a();
            try {
                e(view2, a6);
                f fVar2 = (f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                f(i6, a6, a7, fVar2, measuredWidth, measuredHeight);
                b(fVar2, a7, measuredWidth, measuredHeight);
                view.layout(a7.left, a7.top, a7.right, a7.bottom);
                return;
            } finally {
                a6.setEmpty();
                cVar.c(a6);
                a7.setEmpty();
                cVar.c(a7);
            }
        }
        int i8 = fVar.e;
        if (i8 >= 0) {
            f fVar3 = (f) view.getLayoutParams();
            int i9 = fVar3.f177c;
            if (i9 == 0) {
                i9 = 8388661;
            }
            int absoluteGravity = Gravity.getAbsoluteGravity(i9, i6);
            int i10 = absoluteGravity & 7;
            int i11 = absoluteGravity & 112;
            int width = getWidth();
            int height = getHeight();
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight2 = view.getMeasuredHeight();
            if (i6 == 1) {
                i8 = width - i8;
            }
            int[] iArr = this.f5866s;
            int i12 = 0;
            if (iArr == null) {
                toString();
            } else {
                if (i8 >= 0 && i8 < iArr.length) {
                    i7 = iArr[i8];
                    int i13 = i7 - measuredWidth2;
                    if (i10 == 1) {
                        if (i10 == 5) {
                            i13 += measuredWidth2;
                        }
                    } else {
                        i13 += measuredWidth2 / 2;
                    }
                    if (i11 == 16) {
                        if (i11 == 80) {
                            i12 = measuredHeight2;
                        }
                    } else {
                        i12 = measuredHeight2 / 2;
                    }
                    int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, Math.min(i13, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin));
                    int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, Math.min(i12, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin));
                    view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
                    return;
                }
                toString();
            }
            i7 = 0;
            int i132 = i7 - measuredWidth2;
            if (i10 == 1) {
            }
            if (i11 == 16) {
            }
            int max3 = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, Math.min(i132, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin));
            int max22 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, Math.min(i12, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin));
            view.layout(max3, max22, measuredWidth2 + max3, measuredHeight2 + max22);
            return;
        }
        f fVar4 = (f) view.getLayoutParams();
        a6 = a();
        a6.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin);
        if (this.f5871x != null) {
            WeakHashMap weakHashMap = S.f2213a;
            if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                a6.left = this.f5871x.b() + a6.left;
                a6.top = this.f5871x.d() + a6.top;
                a6.right -= this.f5871x.c();
                a6.bottom -= this.f5871x.a();
            }
        }
        a7 = a();
        int i14 = fVar4.f177c;
        if ((i14 & 7) == 0) {
            i14 |= 8388611;
        }
        if ((i14 & 112) == 0) {
            i14 |= 48;
        }
        Gravity.apply(i14, view.getMeasuredWidth(), view.getMeasuredHeight(), a6, a7, i6);
        view.layout(a7.left, a7.top, a7.right, a7.bottom);
    }

    public final boolean k(MotionEvent motionEvent, int i6) {
        int i7;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f5860m;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            if (isChildrenDrawingOrderEnabled) {
                i7 = getChildDrawingOrder(childCount, i8);
            } else {
                i7 = i8;
            }
            arrayList.add(getChildAt(i7));
        }
        j jVar = f5853G;
        if (jVar != null) {
            Collections.sort(arrayList, jVar);
        }
        int size = arrayList.size();
        MotionEvent motionEvent2 = null;
        boolean z5 = false;
        for (int i9 = 0; i9 < size; i9++) {
            View view = (View) arrayList.get(i9);
            B.c cVar = ((f) view.getLayoutParams()).f175a;
            if (z5 && actionMasked != 0) {
                if (cVar != null) {
                    if (motionEvent2 == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i6 != 0) {
                        if (i6 == 1) {
                            cVar.r(view, motionEvent2);
                        }
                    } else {
                        cVar.f(this, view, motionEvent2);
                    }
                }
            } else if (!z5 && cVar != null) {
                if (i6 != 0) {
                    if (i6 == 1) {
                        z5 = cVar.r(view, motionEvent);
                    }
                } else {
                    z5 = cVar.f(this, view, motionEvent);
                }
                if (z5) {
                    this.f5867t = view;
                }
            }
        }
        arrayList.clear();
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f9, code lost:
    
        if ((android.view.Gravity.getAbsoluteGravity(r8.f180h, r12) & r13) == r13) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0146, code lost:
    
        throw new java.lang.IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        N.b bVar;
        ArrayList arrayList = this.f5858k;
        arrayList.clear();
        androidx.work.impl.constraints.trackers.h hVar = this.f5859l;
        C2044j c2044j = (C2044j) hVar.f6659l;
        int i6 = c2044j.f23575m;
        int i7 = 0;
        while (true) {
            bVar = (N.b) hVar.f6658k;
            if (i7 >= i6) {
                break;
            }
            ArrayList arrayList2 = (ArrayList) c2044j.j(i7);
            if (arrayList2 != null) {
                arrayList2.clear();
                bVar.c(arrayList2);
            }
            i7++;
        }
        c2044j.clear();
        int childCount = getChildCount();
        int i8 = 0;
        loop1: while (true) {
            C2044j c2044j2 = (C2044j) hVar.f6659l;
            if (i8 < childCount) {
                View childAt = getChildAt(i8);
                f g = g(childAt);
                int i9 = g.f179f;
                if (i9 == -1) {
                    g.f184l = null;
                    g.f183k = null;
                } else {
                    View view = g.f183k;
                    if (view != null && view.getId() == i9) {
                        View view2 = g.f183k;
                        for (ViewParent parent = view2.getParent(); parent != this; parent = parent.getParent()) {
                            if (parent != null && parent != childAt) {
                                if (parent instanceof View) {
                                    view2 = parent;
                                }
                            } else {
                                g.f184l = null;
                                g.f183k = null;
                            }
                        }
                        g.f184l = view2;
                    }
                    View findViewById = findViewById(i9);
                    g.f183k = findViewById;
                    if (findViewById != null) {
                        if (findViewById == this) {
                            if (isInEditMode()) {
                                g.f184l = null;
                                g.f183k = null;
                            } else {
                                throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                            }
                        } else {
                            for (ViewParent parent2 = findViewById.getParent(); parent2 != this && parent2 != null; parent2 = parent2.getParent()) {
                                if (parent2 == childAt) {
                                    if (isInEditMode()) {
                                        g.f184l = null;
                                        g.f183k = null;
                                    } else {
                                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                                    }
                                } else {
                                    if (parent2 instanceof View) {
                                        findViewById = parent2;
                                    }
                                }
                            }
                            g.f184l = findViewById;
                        }
                    } else if (isInEditMode()) {
                        g.f184l = null;
                        g.f183k = null;
                    } else {
                        throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + getResources().getResourceName(i9) + " to anchor view " + childAt);
                    }
                }
                if (!c2044j2.containsKey(childAt)) {
                    c2044j2.put(childAt, null);
                }
                for (int i10 = 0; i10 < childCount; i10++) {
                    if (i10 != i8) {
                        View childAt2 = getChildAt(i10);
                        if (childAt2 != g.f184l) {
                            WeakHashMap weakHashMap = S.f2213a;
                            int layoutDirection = getLayoutDirection();
                            int absoluteGravity = Gravity.getAbsoluteGravity(((f) childAt2.getLayoutParams()).g, layoutDirection);
                            if (absoluteGravity != 0) {
                            }
                            B.c cVar = g.f175a;
                            if (cVar == null) {
                                continue;
                            } else if (!cVar.b(childAt, childAt2)) {
                                continue;
                            }
                        }
                        if (!c2044j2.containsKey(childAt2) && !c2044j2.containsKey(childAt2)) {
                            c2044j2.put(childAt2, null);
                        }
                        if (!c2044j2.containsKey(childAt2) || !c2044j2.containsKey(childAt)) {
                            break loop1;
                        }
                        ArrayList arrayList3 = (ArrayList) c2044j2.get(childAt2);
                        if (arrayList3 == null) {
                            arrayList3 = (ArrayList) bVar.a();
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            c2044j2.put(childAt2, arrayList3);
                        }
                        arrayList3.add(childAt);
                    }
                }
                i8++;
            } else {
                ArrayList arrayList4 = (ArrayList) hVar.f6660m;
                arrayList4.clear();
                HashSet hashSet = (HashSet) hVar.f6661n;
                hashSet.clear();
                int i11 = c2044j2.f23575m;
                for (int i12 = 0; i12 < i11; i12++) {
                    hVar.i(c2044j2.f(i12), arrayList4, hashSet);
                }
                arrayList.addAll(arrayList4);
                Collections.reverse(arrayList);
                return;
            }
        }
    }

    public final void m(boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            B.c cVar = ((f) childAt.getLayoutParams()).f175a;
            if (cVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z5) {
                    cVar.f(this, childAt, obtain);
                } else {
                    cVar.r(childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            ((f) getChildAt(i7).getLayoutParams()).getClass();
        }
        this.f5867t = null;
        this.f5864q = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i6 = 0;
        m(false);
        if (this.f5870w) {
            if (this.f5869v == null) {
                this.f5869v = new g(i6, this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f5869v);
        }
        if (this.f5871x == null) {
            WeakHashMap weakHashMap = S.f2213a;
            if (getFitsSystemWindows()) {
                G.c(this);
            }
        }
        this.f5865r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m(false);
        if (this.f5870w && this.f5869v != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f5869v);
        }
        View view = this.f5868u;
        if (view != null) {
            onStopNestedScroll(view, 0);
        }
        this.f5865r = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i6;
        super.onDraw(canvas);
        if (this.f5872y && this.f5873z != null) {
            p0 p0Var = this.f5871x;
            if (p0Var != null) {
                i6 = p0Var.d();
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                this.f5873z.setBounds(0, 0, getWidth(), i6);
                this.f5873z.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m(true);
        }
        boolean k5 = k(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return k5;
        }
        m(true);
        return k5;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        B.c cVar;
        WeakHashMap weakHashMap = S.f2213a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f5858k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = (View) arrayList.get(i10);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).f175a) == null || !cVar.g(this, view, layoutDirection))) {
                j(layoutDirection, view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i6, int i7) {
        boolean z5;
        boolean z6;
        boolean z7;
        int i8;
        ArrayList arrayList;
        int i9;
        int i10;
        int i11;
        B.c cVar;
        int i12;
        View view;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int absoluteGravity;
        CoordinatorLayout coordinatorLayout = this;
        int i21 = 0;
        coordinatorLayout.l();
        int childCount = coordinatorLayout.getChildCount();
        int i22 = 0;
        loop0: while (true) {
            if (i22 < childCount) {
                View childAt = coordinatorLayout.getChildAt(i22);
                C2044j c2044j = (C2044j) coordinatorLayout.f5859l.f6659l;
                int i23 = c2044j.f23575m;
                for (int i24 = 0; i24 < i23; i24++) {
                    ArrayList arrayList2 = (ArrayList) c2044j.j(i24);
                    if (arrayList2 != null && arrayList2.contains(childAt)) {
                        z5 = true;
                        break loop0;
                    }
                }
                i22++;
            } else {
                z5 = false;
                break;
            }
        }
        if (z5 != coordinatorLayout.f5870w) {
            if (z5) {
                if (coordinatorLayout.f5865r) {
                    if (coordinatorLayout.f5869v == null) {
                        coordinatorLayout.f5869v = new g(i21, coordinatorLayout);
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.f5869v);
                }
                coordinatorLayout.f5870w = true;
            } else {
                if (coordinatorLayout.f5865r && coordinatorLayout.f5869v != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.f5869v);
                }
                coordinatorLayout.f5870w = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap weakHashMap = S.f2213a;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        if (layoutDirection == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        int i25 = paddingLeft + paddingRight;
        int i26 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        if (coordinatorLayout.f5871x != null && coordinatorLayout.getFitsSystemWindows()) {
            z7 = true;
        } else {
            z7 = false;
        }
        ArrayList arrayList3 = coordinatorLayout.f5858k;
        int size3 = arrayList3.size();
        int i27 = 0;
        int i28 = 0;
        while (i27 < size3) {
            View view2 = (View) arrayList3.get(i27);
            int i29 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i13 = size3;
                i18 = i27;
                i16 = paddingRight;
                suggestedMinimumWidth = i29;
                i14 = paddingLeft;
            } else {
                f fVar = (f) view2.getLayoutParams();
                int i30 = fVar.e;
                if (i30 >= 0 && mode != 0) {
                    i8 = suggestedMinimumHeight;
                    int[] iArr = coordinatorLayout.f5866s;
                    if (iArr == null) {
                        coordinatorLayout.toString();
                        arrayList = arrayList3;
                    } else {
                        arrayList = arrayList3;
                        if (i30 >= 0 && i30 < iArr.length) {
                            i19 = iArr[i30];
                            i20 = fVar.f177c;
                            if (i20 == 0) {
                                i20 = 8388661;
                            }
                            absoluteGravity = Gravity.getAbsoluteGravity(i20, layoutDirection) & 7;
                            if ((absoluteGravity != 3 && !z6) || (absoluteGravity == 5 && z6)) {
                                i9 = Math.max(0, (size - paddingRight) - i19);
                            } else if ((absoluteGravity == 5 && !z6) || (absoluteGravity == 3 && z6)) {
                                i9 = Math.max(0, i19 - paddingLeft);
                            }
                            if (!z7 && !view2.getFitsSystemWindows()) {
                                int c6 = coordinatorLayout.f5871x.c() + coordinatorLayout.f5871x.b();
                                int a6 = coordinatorLayout.f5871x.a() + coordinatorLayout.f5871x.d();
                                i10 = View.MeasureSpec.makeMeasureSpec(size - c6, mode);
                                i11 = View.MeasureSpec.makeMeasureSpec(size2 - a6, mode2);
                            } else {
                                i10 = i6;
                                i11 = i7;
                            }
                            cVar = fVar.f175a;
                            if (cVar == null) {
                                int i31 = i9;
                                int i32 = i10;
                                i13 = size3;
                                i14 = paddingLeft;
                                i15 = i29;
                                int i33 = i8;
                                i16 = paddingRight;
                                i17 = i33;
                                i18 = i27;
                                int i34 = i11;
                                boolean h6 = cVar.h(this, view2, i32, i31, i34);
                                view = view2;
                                i10 = i32;
                                i9 = i31;
                                i12 = i34;
                                if (h6) {
                                    coordinatorLayout = this;
                                    int max = Math.max(i15, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                                    int max2 = Math.max(i17, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                                    i28 = View.combineMeasuredStates(i28, view.getMeasuredState());
                                    suggestedMinimumWidth = max;
                                    suggestedMinimumHeight = max2;
                                }
                            } else {
                                int i35 = size3;
                                i12 = i11;
                                view = view2;
                                i13 = i35;
                                i14 = paddingLeft;
                                i15 = i29;
                                int i36 = i8;
                                i16 = paddingRight;
                                i17 = i36;
                                i18 = i27;
                            }
                            coordinatorLayout = this;
                            coordinatorLayout.measureChildWithMargins(view, i10, i9, i12, 0);
                            int max3 = Math.max(i15, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                            int max22 = Math.max(i17, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                            i28 = View.combineMeasuredStates(i28, view.getMeasuredState());
                            suggestedMinimumWidth = max3;
                            suggestedMinimumHeight = max22;
                        } else {
                            coordinatorLayout.toString();
                        }
                    }
                    i19 = 0;
                    i20 = fVar.f177c;
                    if (i20 == 0) {
                    }
                    absoluteGravity = Gravity.getAbsoluteGravity(i20, layoutDirection) & 7;
                    if (absoluteGravity != 3) {
                    }
                    if (absoluteGravity == 5) {
                        i9 = Math.max(0, i19 - paddingLeft);
                        if (!z7) {
                        }
                        i10 = i6;
                        i11 = i7;
                        cVar = fVar.f175a;
                        if (cVar == null) {
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.measureChildWithMargins(view, i10, i9, i12, 0);
                        int max32 = Math.max(i15, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int max222 = Math.max(i17, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        i28 = View.combineMeasuredStates(i28, view.getMeasuredState());
                        suggestedMinimumWidth = max32;
                        suggestedMinimumHeight = max222;
                    }
                    i9 = Math.max(0, i19 - paddingLeft);
                    if (!z7) {
                    }
                    i10 = i6;
                    i11 = i7;
                    cVar = fVar.f175a;
                    if (cVar == null) {
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, i10, i9, i12, 0);
                    int max322 = Math.max(i15, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int max2222 = Math.max(i17, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    i28 = View.combineMeasuredStates(i28, view.getMeasuredState());
                    suggestedMinimumWidth = max322;
                    suggestedMinimumHeight = max2222;
                } else {
                    i8 = suggestedMinimumHeight;
                    arrayList = arrayList3;
                }
                i9 = 0;
                if (!z7) {
                }
                i10 = i6;
                i11 = i7;
                cVar = fVar.f175a;
                if (cVar == null) {
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, i10, i9, i12, 0);
                int max3222 = Math.max(i15, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                int max22222 = Math.max(i17, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                i28 = View.combineMeasuredStates(i28, view.getMeasuredState());
                suggestedMinimumWidth = max3222;
                suggestedMinimumHeight = max22222;
            }
            i27 = i18 + 1;
            size3 = i13;
            paddingLeft = i14;
            paddingRight = i16;
            arrayList3 = arrayList;
        }
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i6, (-16777216) & i28), View.resolveSizeAndState(suggestedMinimumHeight, i7, i28 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    B.c cVar = fVar.f175a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f6, float f7) {
        B.c cVar;
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f175a) != null) {
                    z5 |= cVar.i(childAt, view, f7);
                }
            }
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        onNestedPreScroll(view, i6, i7, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        onNestedScroll(view, i6, i7, i8, i9, 0);
    }

    @Override // O.InterfaceC0081n
    public final void onNestedScrollAccepted(View view, View view2, int i6, int i7) {
        C0083p c0083p = this.f5857C;
        if (i7 == 1) {
            c0083p.f2281b = i6;
        } else {
            c0083p.f2280a = i6;
        }
        this.f5868u = view2;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            ((f) getChildAt(i8).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.f3533k);
        SparseArray sparseArray = iVar.f192m;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            B.c cVar = g(childAt).f175a;
            if (id != -1 && cVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                cVar.n(childAt, parcelable2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, U.b, B.i] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable o5;
        ?? bVar = new U.b(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            B.c cVar = ((f) childAt.getLayoutParams()).f175a;
            if (id != -1 && cVar != null && (o5 = cVar.o(childAt)) != null) {
                sparseArray.append(id, o5);
            }
        }
        bVar.f192m = sparseArray;
        return bVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        return onStartNestedScroll(view, view2, i6, 0);
    }

    @Override // O.InterfaceC0081n
    public final void onStopNestedScroll(View view, int i6) {
        C0083p c0083p = this.f5857C;
        if (i6 == 1) {
            c0083p.f2281b = 0;
        } else {
            c0083p.f2280a = 0;
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i6)) {
                B.c cVar = fVar.f175a;
                if (cVar != null) {
                    cVar.q(this, childAt, view, i6);
                }
                if (i6 == 0) {
                    fVar.f185m = false;
                } else if (i6 == 1) {
                    fVar.f186n = false;
                }
                fVar.f187o = false;
            }
        }
        this.f5868u = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean r5;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f5867t == null) {
            z5 = k(motionEvent, 1);
        } else {
            z5 = false;
        }
        B.c cVar = ((f) this.f5867t.getLayoutParams()).f175a;
        if (cVar != null) {
            r5 = cVar.r(this.f5867t, motionEvent);
            motionEvent2 = null;
            if (this.f5867t != null) {
                r5 |= super.onTouchEvent(motionEvent);
            } else if (z5) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return r5;
            }
            m(false);
            return r5;
        }
        r5 = false;
        motionEvent2 = null;
        if (this.f5867t != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked == 1) {
        }
        m(false);
        return r5;
    }

    public final void p() {
        WeakHashMap weakHashMap = S.f2213a;
        if (getFitsSystemWindows()) {
            if (this.f5856B == null) {
                this.f5856B = new h(1, this);
            }
            I.m(this, this.f5856B);
            setSystemUiVisibility(1280);
            return;
        }
        I.m(this, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        B.c cVar = ((f) view.getLayoutParams()).f175a;
        if (cVar != null) {
            cVar.m(this, view);
        }
        return super.requestChildRectangleOnScreen(view, rect, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        super.requestDisallowInterceptTouchEvent(z5);
        if (z5 && !this.f5864q) {
            m(false);
            this.f5864q = true;
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z5) {
        super.setFitsSystemWindows(z5);
        p();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f5855A = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        boolean z5;
        Drawable drawable2 = this.f5873z;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f5873z = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f5873z.setState(getDrawableState());
                }
                Drawable drawable4 = this.f5873z;
                WeakHashMap weakHashMap = S.f2213a;
                android.support.v4.media.session.i.J(drawable4, getLayoutDirection());
                Drawable drawable5 = this.f5873z;
                if (getVisibility() == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                drawable5.setVisible(z5, false);
                this.f5873z.setCallback(this);
            }
            WeakHashMap weakHashMap2 = S.f2213a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i6) {
        setStatusBarBackground(new ColorDrawable(i6));
    }

    public void setStatusBarBackgroundResource(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = getContext().getDrawable(i6);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        boolean z5;
        super.setVisibility(i6);
        if (i6 == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Drawable drawable = this.f5873z;
        if (drawable != null && drawable.isVisible() != z5) {
            this.f5873z.setVisible(z5, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f5873z) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new f((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new f(layoutParams);
    }

    @Override // O.InterfaceC0081n
    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8) {
        B.c cVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z5 = false;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i8) && (cVar = fVar.f175a) != null) {
                    int[] iArr2 = this.f5862o;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.j(this, childAt, view, i6, i7, iArr2, i8);
                    if (i6 > 0) {
                        min = Math.max(i9, iArr2[0]);
                    } else {
                        min = Math.min(i9, iArr2[0]);
                    }
                    i9 = min;
                    if (i7 > 0) {
                        min2 = Math.max(i10, iArr2[1]);
                    } else {
                        min2 = Math.min(i10, iArr2[1]);
                    }
                    i10 = min2;
                    z5 = true;
                }
            }
        }
        iArr[0] = i9;
        iArr[1] = i10;
        if (z5) {
            i(1);
        }
    }

    @Override // O.InterfaceC0081n
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10) {
        onNestedScroll(view, i6, i7, i8, i9, 0, this.f5863p);
    }

    @Override // O.InterfaceC0081n
    public final boolean onStartNestedScroll(View view, View view2, int i6, int i7) {
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                B.c cVar = fVar.f175a;
                if (cVar != null) {
                    boolean p5 = cVar.p(this, childAt, view, view2, i6, i7);
                    z5 |= p5;
                    if (i7 == 0) {
                        fVar.f185m = p5;
                    } else if (i7 == 1) {
                        fVar.f186n = p5;
                    }
                } else if (i7 == 0) {
                    fVar.f185m = false;
                } else if (i7 == 1) {
                    fVar.f186n = false;
                }
            }
        }
        return z5;
    }

    @Override // O.InterfaceC0082o
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        B.c cVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z5 = false;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i10) && (cVar = fVar.f175a) != null) {
                    int[] iArr2 = this.f5862o;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.l(this, childAt, view, i6, i7, i8, i9, i10, iArr2);
                    if (i8 > 0) {
                        min = Math.max(i11, iArr2[0]);
                    } else {
                        min = Math.min(i11, iArr2[0]);
                    }
                    i11 = min;
                    if (i9 > 0) {
                        min2 = Math.max(i12, iArr2[1]);
                    } else {
                        min2 = Math.min(i12, iArr2[1]);
                    }
                    i12 = min2;
                    z5 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i11;
        iArr[1] = iArr[1] + i12;
        if (z5) {
            i(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i6) {
        onNestedScrollAccepted(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }
}
