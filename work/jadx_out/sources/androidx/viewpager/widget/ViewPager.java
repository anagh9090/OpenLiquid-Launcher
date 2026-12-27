package androidx.viewpager.widget;

import A3.g;
import A3.h;
import B.j;
import E0.a;
import E0.b;
import E0.c;
import E0.d;
import E0.f;
import O.I;
import O.S;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.bumptech.glide.manager.e;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: m0, reason: collision with root package name */
    public static final int[] f6505m0 = {R.attr.layout_gravity};

    /* renamed from: n0, reason: collision with root package name */
    public static final j f6506n0 = new j(1);

    /* renamed from: o0, reason: collision with root package name */
    public static final g f6507o0 = new g(1);

    /* renamed from: p0, reason: collision with root package name */
    public static final j f6508p0 = new j(2);

    /* renamed from: A, reason: collision with root package name */
    public float f6509A;

    /* renamed from: B, reason: collision with root package name */
    public int f6510B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f6511C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f6512D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f6513E;

    /* renamed from: F, reason: collision with root package name */
    public int f6514F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f6515G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f6516H;

    /* renamed from: I, reason: collision with root package name */
    public final int f6517I;

    /* renamed from: J, reason: collision with root package name */
    public int f6518J;

    /* renamed from: K, reason: collision with root package name */
    public final int f6519K;

    /* renamed from: L, reason: collision with root package name */
    public float f6520L;

    /* renamed from: M, reason: collision with root package name */
    public float f6521M;

    /* renamed from: N, reason: collision with root package name */
    public float f6522N;

    /* renamed from: O, reason: collision with root package name */
    public float f6523O;

    /* renamed from: P, reason: collision with root package name */
    public int f6524P;

    /* renamed from: Q, reason: collision with root package name */
    public VelocityTracker f6525Q;

    /* renamed from: R, reason: collision with root package name */
    public final int f6526R;

    /* renamed from: S, reason: collision with root package name */
    public final int f6527S;

    /* renamed from: T, reason: collision with root package name */
    public final int f6528T;

    /* renamed from: U, reason: collision with root package name */
    public final int f6529U;

    /* renamed from: V, reason: collision with root package name */
    public final EdgeEffect f6530V;

    /* renamed from: W, reason: collision with root package name */
    public final EdgeEffect f6531W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f6532a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f6533b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f6534c0;

    /* renamed from: d0, reason: collision with root package name */
    public ArrayList f6535d0;

    /* renamed from: e0, reason: collision with root package name */
    public f f6536e0;
    public ArrayList f0;

    /* renamed from: g0, reason: collision with root package name */
    public e f6537g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f6538h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f6539i0;

    /* renamed from: j0, reason: collision with root package name */
    public ArrayList f6540j0;

    /* renamed from: k, reason: collision with root package name */
    public int f6541k;

    /* renamed from: k0, reason: collision with root package name */
    public final h f6542k0;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f6543l;

    /* renamed from: l0, reason: collision with root package name */
    public int f6544l0;

    /* renamed from: m, reason: collision with root package name */
    public final c f6545m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f6546n;

    /* renamed from: o, reason: collision with root package name */
    public a f6547o;

    /* renamed from: p, reason: collision with root package name */
    public int f6548p;

    /* renamed from: q, reason: collision with root package name */
    public int f6549q;

    /* renamed from: r, reason: collision with root package name */
    public Parcelable f6550r;

    /* renamed from: s, reason: collision with root package name */
    public final Scroller f6551s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6552t;

    /* renamed from: u, reason: collision with root package name */
    public E0.g f6553u;

    /* renamed from: v, reason: collision with root package name */
    public int f6554v;

    /* renamed from: w, reason: collision with root package name */
    public Drawable f6555w;

    /* renamed from: x, reason: collision with root package name */
    public int f6556x;

    /* renamed from: y, reason: collision with root package name */
    public int f6557y;

    /* renamed from: z, reason: collision with root package name */
    public float f6558z;

    /* JADX WARN: Type inference failed for: r4v2, types: [E0.c, java.lang.Object] */
    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6543l = new ArrayList();
        this.f6545m = new Object();
        this.f6546n = new Rect();
        this.f6549q = -1;
        this.f6550r = null;
        this.f6558z = -3.4028235E38f;
        this.f6509A = Float.MAX_VALUE;
        this.f6514F = 1;
        this.f6524P = -1;
        this.f6532a0 = true;
        this.f6542k0 = new h(7, this);
        this.f6544l0 = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.f6551s = new Scroller(context2, f6507o0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f6 = context2.getResources().getDisplayMetrics().density;
        this.f6519K = viewConfiguration.getScaledPagingTouchSlop();
        this.f6526R = (int) (400.0f * f6);
        this.f6527S = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f6530V = new EdgeEffect(context2);
        this.f6531W = new EdgeEffect(context2);
        this.f6528T = (int) (25.0f * f6);
        this.f6529U = (int) (2.0f * f6);
        this.f6517I = (int) (f6 * 16.0f);
        S.p(this, new E0.e(0, this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        I.m(this, new g2.g(this));
    }

    public static boolean c(int i6, int i7, int i8, View view, boolean z5) {
        int i9;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i10 = i7 + scrollX;
                if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && (i9 = i8 + scrollY) >= childAt.getTop() && i9 < childAt.getBottom() && c(i6, i10 - childAt.getLeft(), i9 - childAt.getTop(), childAt, true)) {
                    break;
                }
            }
        }
        if (z5 && view.canScrollHorizontally(-i6)) {
            return true;
        }
        return false;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z5) {
        if (this.f6512D != z5) {
            this.f6512D = z5;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E0.c, java.lang.Object] */
    public final c a(int i6, int i7) {
        ?? obj = new Object();
        obj.f1035b = i6;
        obj.f1034a = this.f6547o.e(this, i6);
        this.f6547o.getClass();
        obj.f1037d = 1.0f;
        ArrayList arrayList = this.f6543l;
        if (i7 >= 0 && i7 < arrayList.size()) {
            arrayList.add(i7, obj);
            return obj;
        }
        arrayList.add(obj);
        return obj;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i6, int i7) {
        c h6;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && (h6 = h(childAt)) != null && h6.f1035b == this.f6548p) {
                    childAt.addFocusables(arrayList, i6, i7);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i7 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        c h6;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (h6 = h(childAt)) != null && h6.f1035b == this.f6548p) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        boolean z5;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        d dVar = (d) layoutParams;
        boolean z6 = dVar.f1038a;
        if (view.getClass().getAnnotation(b.class) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z7 = z6 | z5;
        dVar.f1038a = z7;
        if (this.f6511C) {
            if (!z7) {
                dVar.f1041d = true;
                addViewInLayout(view, i6, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i6, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(int i6) {
        View findNextFocus;
        boolean z5;
        int i7;
        boolean requestFocus;
        View findFocus = findFocus();
        if (findFocus != this) {
            if (findFocus != null) {
                for (ViewParent parent = findFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                    if (parent == this) {
                        break;
                    }
                }
                for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    parent2.getClass();
                }
            }
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i6);
            boolean z6 = true;
            z5 = false;
            if (findNextFocus == null && findNextFocus != findFocus) {
                Rect rect = this.f6546n;
                if (i6 == 17) {
                    int i8 = g(findNextFocus, rect).left;
                    int i9 = g(findFocus, rect).left;
                    if (findFocus != null && i8 >= i9) {
                        int i10 = this.f6548p;
                        if (i10 > 0) {
                            this.f6513E = false;
                            u(i10 - 1, 0, true, false);
                            z5 = z6;
                        }
                        z6 = false;
                        z5 = z6;
                    } else {
                        requestFocus = findNextFocus.requestFocus();
                    }
                } else if (i6 == 66) {
                    int i11 = g(findNextFocus, rect).left;
                    int i12 = g(findFocus, rect).left;
                    if (findFocus != null && i11 <= i12) {
                        requestFocus = m();
                    } else {
                        requestFocus = findNextFocus.requestFocus();
                    }
                }
                z5 = requestFocus;
            } else if (i6 == 17 && i6 != 1) {
                if (i6 == 66 || i6 == 2) {
                    z5 = m();
                }
            } else {
                i7 = this.f6548p;
                if (i7 > 0) {
                    this.f6513E = false;
                    u(i7 - 1, 0, true, false);
                    z5 = z6;
                }
                z6 = false;
                z5 = z6;
            }
            if (z5) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i6));
            }
            return z5;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i6);
        boolean z62 = true;
        z5 = false;
        if (findNextFocus == null) {
        }
        if (i6 == 17) {
        }
        i7 = this.f6548p;
        if (i7 > 0) {
        }
        z62 = false;
        z5 = z62;
        if (z5) {
        }
        return z5;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i6) {
        if (this.f6547o == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i6 < 0) {
            if (scrollX <= ((int) (clientWidth * this.f6558z))) {
                return false;
            }
            return true;
        }
        if (i6 <= 0 || scrollX >= ((int) (clientWidth * this.f6509A))) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof d) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.f6552t = true;
        Scroller scroller = this.f6551s;
        if (!scroller.isFinished() && scroller.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = scroller.getCurrX();
            int currY = scroller.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!n(currX)) {
                    scroller.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            WeakHashMap weakHashMap = S.f2213a;
            postInvalidateOnAnimation();
            return;
        }
        d(true);
    }

    public final void d(boolean z5) {
        boolean z6;
        Scroller scroller = this.f6551s;
        if (this.f6544l0 == 2) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            setScrollingCacheEnabled(false);
            if (!scroller.isFinished()) {
                scroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = scroller.getCurrX();
                int currY = scroller.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        n(currX);
                    }
                }
            }
        }
        this.f6513E = false;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f6543l;
            if (i6 >= arrayList.size()) {
                break;
            }
            c cVar = (c) arrayList.get(i6);
            if (cVar.f1036c) {
                cVar.f1036c = false;
                z6 = true;
            }
            i6++;
        }
        if (z6) {
            h hVar = this.f6542k0;
            if (z5) {
                WeakHashMap weakHashMap = S.f2213a;
                postOnAnimation(hVar);
            } else {
                hVar.run();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z5;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode == 61) {
                            if (keyEvent.hasNoModifiers()) {
                                z5 = b(2);
                            } else if (keyEvent.hasModifiers(1)) {
                                z5 = b(1);
                            }
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        z5 = m();
                    } else {
                        z5 = b(66);
                    }
                    if (!z5) {
                        return false;
                    }
                } else {
                    if (keyEvent.hasModifiers(2)) {
                        int i6 = this.f6548p;
                        if (i6 > 0) {
                            this.f6513E = false;
                            u(i6 - 1, 0, true, false);
                            z5 = true;
                        }
                    } else {
                        z5 = b(17);
                    }
                    if (!z5) {
                    }
                }
            }
            z5 = false;
            if (!z5) {
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        c h6;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (h6 = h(childAt)) != null && h6.f1035b == this.f6548p && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        a aVar;
        EdgeEffect edgeEffect = this.f6531W;
        EdgeEffect edgeEffect2 = this.f6530V;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z5 = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (aVar = this.f6547o) == null || aVar.c() <= 1)) {
            edgeEffect2.finish();
            edgeEffect.finish();
        } else {
            if (!edgeEffect2.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f6558z * width);
                edgeEffect2.setSize(height, width);
                z5 = edgeEffect2.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!edgeEffect.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f6509A + 1.0f)) * width2);
                edgeEffect.setSize(height2, width2);
                z5 |= edgeEffect.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z5) {
            WeakHashMap weakHashMap = S.f2213a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f6555w;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public final void e() {
        boolean z5;
        int c6 = this.f6547o.c();
        this.f6541k = c6;
        ArrayList arrayList = this.f6543l;
        if (arrayList.size() < (this.f6514F * 2) + 1 && arrayList.size() < c6) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i6 = this.f6548p;
        int i7 = 0;
        boolean z6 = false;
        while (i7 < arrayList.size()) {
            c cVar = (c) arrayList.get(i7);
            a aVar = this.f6547o;
            Object obj = cVar.f1034a;
            int d6 = aVar.d();
            if (d6 != -1) {
                if (d6 == -2) {
                    arrayList.remove(i7);
                    i7--;
                    if (!z6) {
                        this.f6547o.i(this);
                        z6 = true;
                    }
                    this.f6547o.a(this, cVar.f1034a);
                    int i8 = this.f6548p;
                    if (i8 == cVar.f1035b) {
                        i6 = Math.max(0, Math.min(i8, c6 - 1));
                    }
                } else {
                    int i9 = cVar.f1035b;
                    if (i9 != d6) {
                        if (i9 == this.f6548p) {
                            i6 = d6;
                        }
                        cVar.f1035b = d6;
                    }
                }
                z5 = true;
            }
            i7++;
        }
        if (z6) {
            this.f6547o.b();
        }
        Collections.sort(arrayList, f6506n0);
        if (z5) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                d dVar = (d) getChildAt(i10).getLayoutParams();
                if (!dVar.f1038a) {
                    dVar.f1040c = 0.0f;
                }
            }
            u(i6, 0, false, true);
            requestLayout();
        }
    }

    public final void f(int i6) {
        f fVar = this.f6536e0;
        if (fVar != null) {
            fVar.b(i6);
        }
        ArrayList arrayList = this.f6535d0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                f fVar2 = (f) this.f6535d0.get(i7);
                if (fVar2 != null) {
                    fVar2.b(i6);
                }
            }
        }
    }

    public final Rect g(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E0.d, android.view.ViewGroup$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ?? layoutParams = new ViewGroup.LayoutParams(-1, -1);
        layoutParams.f1040c = 0.0f;
        return layoutParams;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public a getAdapter() {
        return this.f6547o;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i6, int i7) {
        if (this.f6539i0 == 2) {
            i7 = (i6 - 1) - i7;
        }
        return ((d) ((View) this.f6540j0.get(i7)).getLayoutParams()).f1042f;
    }

    public int getCurrentItem() {
        return this.f6548p;
    }

    public int getOffscreenPageLimit() {
        return this.f6514F;
    }

    public int getPageMargin() {
        return this.f6554v;
    }

    public final c h(View view) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f6543l;
            if (i6 < arrayList.size()) {
                c cVar = (c) arrayList.get(i6);
                if (this.f6547o.f(view, cVar.f1034a)) {
                    return cVar;
                }
                i6++;
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c i() {
        float f6;
        float f7;
        c cVar;
        int i6;
        int clientWidth = getClientWidth();
        float f8 = 0.0f;
        if (clientWidth > 0) {
            f6 = getScrollX() / clientWidth;
        } else {
            f6 = 0.0f;
        }
        if (clientWidth > 0) {
            f7 = this.f6554v / clientWidth;
        } else {
            f7 = 0.0f;
        }
        c cVar2 = null;
        float f9 = 0.0f;
        int i7 = -1;
        int i8 = 0;
        boolean z5 = true;
        while (true) {
            ArrayList arrayList = this.f6543l;
            if (i8 >= arrayList.size()) {
                break;
            }
            c cVar3 = (c) arrayList.get(i8);
            if (!z5 && cVar3.f1035b != (i6 = i7 + 1)) {
                float f10 = f8 + f9 + f7;
                c cVar4 = this.f6545m;
                cVar4.e = f10;
                cVar4.f1035b = i6;
                this.f6547o.getClass();
                cVar4.f1037d = 1.0f;
                i8--;
                cVar = cVar4;
            } else {
                cVar = cVar3;
            }
            f8 = cVar.e;
            float f11 = cVar.f1037d + f8 + f7;
            if (!z5 && f6 < f8) {
                break;
            }
            if (f6 < f11 || i8 == arrayList.size() - 1) {
                break;
            }
            int i9 = cVar.f1035b;
            float f12 = cVar.f1037d;
            i8++;
            c cVar5 = cVar;
            i7 = i9;
            f9 = f12;
            cVar2 = cVar5;
            z5 = false;
        }
        return cVar;
    }

    public final c j(int i6) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f6543l;
            if (i7 < arrayList.size()) {
                c cVar = (c) arrayList.get(i7);
                if (cVar.f1035b == i6) {
                    return cVar;
                }
                i7++;
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k(int i6, float f6, int i7) {
        int max;
        int i8;
        int left;
        if (this.f6534c0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.f1038a) {
                    int i10 = dVar.f1039b & 7;
                    if (i10 != 1) {
                        if (i10 != 3) {
                            if (i10 != 5) {
                                i8 = paddingLeft;
                            } else {
                                max = (width - paddingRight) - childAt.getMeasuredWidth();
                                paddingRight += childAt.getMeasuredWidth();
                            }
                        } else {
                            i8 = childAt.getWidth() + paddingLeft;
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i8;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i11 = max;
                    i8 = paddingLeft;
                    paddingLeft = i11;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i8;
                }
            }
        }
        f fVar = this.f6536e0;
        if (fVar != null) {
            fVar.c(i6, f6);
        }
        ArrayList arrayList = this.f6535d0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                f fVar2 = (f) this.f6535d0.get(i12);
                if (fVar2 != null) {
                    fVar2.c(i6, f6);
                }
            }
        }
        if (this.f6537g0 != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i13 = 0; i13 < childCount2; i13++) {
                View childAt2 = getChildAt(i13);
                if (!((d) childAt2.getLayoutParams()).f1038a) {
                    float left2 = (childAt2.getLeft() - scrollX2) / getClientWidth();
                    this.f6537g0.getClass();
                    if (left2 < -1.0f) {
                        childAt2.setAlpha(0.0f);
                    } else if (left2 <= 1.0f) {
                        childAt2.setAlpha(1.0f - Math.abs(left2));
                    } else {
                        childAt2.setAlpha(0.0f);
                    }
                }
            }
        }
        this.f6533b0 = true;
    }

    public final void l(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6524P) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f6520L = motionEvent.getX(i6);
            this.f6524P = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f6525Q;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean m() {
        a aVar = this.f6547o;
        if (aVar == null || this.f6548p >= aVar.c() - 1) {
            return false;
        }
        int i6 = this.f6548p + 1;
        this.f6513E = false;
        u(i6, 0, true, false);
        return true;
    }

    public final boolean n(int i6) {
        if (this.f6543l.size() == 0) {
            if (!this.f6532a0) {
                this.f6533b0 = false;
                k(0, 0.0f, 0);
                if (!this.f6533b0) {
                    throw new IllegalStateException("onPageScrolled did not call superclass implementation");
                }
            }
            return false;
        }
        c i7 = i();
        int clientWidth = getClientWidth();
        int i8 = this.f6554v;
        int i9 = clientWidth + i8;
        float f6 = clientWidth;
        int i10 = i7.f1035b;
        float f7 = ((i6 / f6) - i7.e) / (i7.f1037d + (i8 / f6));
        this.f6533b0 = false;
        k(i10, f7, (int) (i9 * f7));
        if (this.f6533b0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final boolean o(float f6) {
        boolean z5;
        boolean z6;
        float f7 = this.f6520L - f6;
        this.f6520L = f6;
        float scrollX = getScrollX() + f7;
        float clientWidth = getClientWidth();
        float f8 = this.f6558z * clientWidth;
        float f9 = this.f6509A * clientWidth;
        ArrayList arrayList = this.f6543l;
        boolean z7 = false;
        c cVar = (c) arrayList.get(0);
        c cVar2 = (c) arrayList.get(arrayList.size() - 1);
        if (cVar.f1035b != 0) {
            f8 = cVar.e * clientWidth;
            z5 = false;
        } else {
            z5 = true;
        }
        if (cVar2.f1035b != this.f6547o.c() - 1) {
            f9 = cVar2.e * clientWidth;
            z6 = false;
        } else {
            z6 = true;
        }
        if (scrollX < f8) {
            if (z5) {
                this.f6530V.onPull(Math.abs(f8 - scrollX) / clientWidth);
                z7 = true;
            }
            scrollX = f8;
        } else if (scrollX > f9) {
            if (z6) {
                this.f6531W.onPull(Math.abs(scrollX - f9) / clientWidth);
                z7 = true;
            }
            scrollX = f9;
        }
        int i6 = (int) scrollX;
        this.f6520L = (scrollX - i6) + this.f6520L;
        scrollTo(i6, getScrollY());
        n(i6);
        return z7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6532a0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f6542k0);
        Scroller scroller = this.f6551s;
        if (scroller != null && !scroller.isFinished()) {
            this.f6551s.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i6;
        float f6;
        ArrayList arrayList;
        int i7;
        super.onDraw(canvas);
        if (this.f6554v > 0 && this.f6555w != null) {
            ArrayList arrayList2 = this.f6543l;
            if (arrayList2.size() > 0 && this.f6547o != null) {
                int scrollX = getScrollX();
                float width = getWidth();
                float f7 = this.f6554v / width;
                int i8 = 0;
                c cVar = (c) arrayList2.get(0);
                float f8 = cVar.e;
                int size = arrayList2.size();
                int i9 = cVar.f1035b;
                int i10 = ((c) arrayList2.get(size - 1)).f1035b;
                while (i9 < i10) {
                    while (true) {
                        i6 = cVar.f1035b;
                        if (i9 <= i6 || i8 >= size) {
                            break;
                        }
                        i8++;
                        cVar = (c) arrayList2.get(i8);
                    }
                    if (i9 == i6) {
                        float f9 = cVar.e;
                        float f10 = cVar.f1037d;
                        f6 = (f9 + f10) * width;
                        f8 = f9 + f10 + f7;
                    } else {
                        this.f6547o.getClass();
                        f6 = (f8 + 1.0f) * width;
                        f8 = 1.0f + f7 + f8;
                    }
                    if (this.f6554v + f6 > scrollX) {
                        arrayList = arrayList2;
                        i7 = scrollX;
                        this.f6555w.setBounds(Math.round(f6), this.f6556x, Math.round(this.f6554v + f6), this.f6557y);
                        this.f6555w.draw(canvas);
                    } else {
                        arrayList = arrayList2;
                        i7 = scrollX;
                    }
                    if (f6 <= i7 + r3) {
                        i9++;
                        arrayList2 = arrayList;
                        scrollX = i7;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f6;
        int i6 = this.f6519K;
        Scroller scroller = this.f6551s;
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.f6515G) {
                    return true;
                }
                if (this.f6516H) {
                    return false;
                }
            }
            if (action != 0) {
                if (action != 2) {
                    if (action == 6) {
                        l(motionEvent);
                    }
                } else {
                    int i7 = this.f6524P;
                    if (i7 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i7);
                        float x2 = motionEvent.getX(findPointerIndex);
                        float f7 = x2 - this.f6520L;
                        float abs = Math.abs(f7);
                        float y5 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y5 - this.f6523O);
                        if (f7 != 0.0f) {
                            float f8 = this.f6520L;
                            if ((f8 >= this.f6518J || f7 <= 0.0f) && ((f8 <= getWidth() - this.f6518J || f7 >= 0.0f) && c((int) f7, (int) x2, (int) y5, this, false))) {
                                this.f6520L = x2;
                                this.f6521M = y5;
                                this.f6516H = true;
                                return false;
                            }
                        }
                        float f9 = i6;
                        if (abs > f9 && abs * 0.5f > abs2) {
                            this.f6515G = true;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            setScrollState(1);
                            float f10 = this.f6522N;
                            float f11 = i6;
                            if (f7 > 0.0f) {
                                f6 = f10 + f11;
                            } else {
                                f6 = f10 - f11;
                            }
                            this.f6520L = f6;
                            this.f6521M = y5;
                            setScrollingCacheEnabled(true);
                        } else if (abs2 > f9) {
                            this.f6516H = true;
                        }
                        if (this.f6515G && o(x2)) {
                            WeakHashMap weakHashMap = S.f2213a;
                            postInvalidateOnAnimation();
                        }
                    }
                }
            } else {
                float x5 = motionEvent.getX();
                this.f6522N = x5;
                this.f6520L = x5;
                float y6 = motionEvent.getY();
                this.f6523O = y6;
                this.f6521M = y6;
                this.f6524P = motionEvent.getPointerId(0);
                this.f6516H = false;
                this.f6552t = true;
                scroller.computeScrollOffset();
                if (this.f6544l0 == 2 && Math.abs(scroller.getFinalX() - scroller.getCurrX()) > this.f6529U) {
                    scroller.abortAnimation();
                    this.f6513E = false;
                    p();
                    this.f6515G = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                } else {
                    d(false);
                    this.f6515G = false;
                }
            }
            if (this.f6525Q == null) {
                this.f6525Q = VelocityTracker.obtain();
            }
            this.f6525Q.addMovement(motionEvent);
            return this.f6515G;
        }
        s();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        boolean z6;
        c h6;
        int max;
        int i10;
        int max2;
        int i11;
        int childCount = getChildCount();
        int i12 = i8 - i6;
        int i13 = i9 - i7;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.f1038a) {
                    int i16 = dVar.f1039b;
                    int i17 = i16 & 7;
                    int i18 = i16 & 112;
                    if (i17 != 1) {
                        if (i17 != 3) {
                            if (i17 != 5) {
                                i10 = paddingLeft;
                            } else {
                                max = (i12 - paddingRight) - childAt.getMeasuredWidth();
                                paddingRight += childAt.getMeasuredWidth();
                            }
                        } else {
                            i10 = childAt.getMeasuredWidth() + paddingLeft;
                        }
                        if (i18 == 16) {
                            if (i18 != 48) {
                                if (i18 != 80) {
                                    i11 = paddingTop;
                                } else {
                                    max2 = (i13 - paddingBottom) - childAt.getMeasuredHeight();
                                    paddingBottom += childAt.getMeasuredHeight();
                                }
                            } else {
                                i11 = childAt.getMeasuredHeight() + paddingTop;
                            }
                            int i19 = paddingLeft + scrollX;
                            childAt.layout(i19, paddingTop, childAt.getMeasuredWidth() + i19, childAt.getMeasuredHeight() + paddingTop);
                            i14++;
                            paddingTop = i11;
                            paddingLeft = i10;
                        } else {
                            max2 = Math.max((i13 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i20 = max2;
                        i11 = paddingTop;
                        paddingTop = i20;
                        int i192 = paddingLeft + scrollX;
                        childAt.layout(i192, paddingTop, childAt.getMeasuredWidth() + i192, childAt.getMeasuredHeight() + paddingTop);
                        i14++;
                        paddingTop = i11;
                        paddingLeft = i10;
                    } else {
                        max = Math.max((i12 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i21 = max;
                    i10 = paddingLeft;
                    paddingLeft = i21;
                    if (i18 == 16) {
                    }
                    int i202 = max2;
                    i11 = paddingTop;
                    paddingTop = i202;
                    int i1922 = paddingLeft + scrollX;
                    childAt.layout(i1922, paddingTop, childAt.getMeasuredWidth() + i1922, childAt.getMeasuredHeight() + paddingTop);
                    i14++;
                    paddingTop = i11;
                    paddingLeft = i10;
                }
            }
        }
        int i22 = (i12 - paddingLeft) - paddingRight;
        for (int i23 = 0; i23 < childCount; i23++) {
            View childAt2 = getChildAt(i23);
            if (childAt2.getVisibility() != 8) {
                d dVar2 = (d) childAt2.getLayoutParams();
                if (!dVar2.f1038a && (h6 = h(childAt2)) != null) {
                    float f6 = i22;
                    int i24 = ((int) (h6.e * f6)) + paddingLeft;
                    if (dVar2.f1041d) {
                        dVar2.f1041d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f6 * dVar2.f1040c), 1073741824), View.MeasureSpec.makeMeasureSpec((i13 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i24, paddingTop, childAt2.getMeasuredWidth() + i24, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f6556x = paddingTop;
        this.f6557y = i13 - paddingBottom;
        this.f6534c0 = i14;
        if (this.f6532a0) {
            z6 = false;
            t(this.f6548p, 0, false, false);
        } else {
            z6 = false;
        }
        this.f6532a0 = z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i6, int i7) {
        d dVar;
        d dVar2;
        boolean z5;
        int i8;
        int i9;
        int i10;
        setMeasuredDimension(View.getDefaultSize(0, i6), View.getDefaultSize(0, i7));
        int measuredWidth = getMeasuredWidth();
        this.f6518J = Math.min(measuredWidth / 10, this.f6517I);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            boolean z6 = true;
            int i12 = 1073741824;
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && (dVar2 = (d) childAt.getLayoutParams()) != null && dVar2.f1038a) {
                int i13 = dVar2.f1039b;
                int i14 = i13 & 7;
                int i15 = i13 & 112;
                if (i15 != 48 && i15 != 80) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (i14 != 3 && i14 != 5) {
                    z6 = false;
                }
                int i16 = Integer.MIN_VALUE;
                if (z5) {
                    i16 = 1073741824;
                } else if (z6) {
                    i8 = 1073741824;
                    i9 = ((ViewGroup.LayoutParams) dVar2).width;
                    if (i9 == -2) {
                        if (i9 == -1) {
                            i9 = paddingLeft;
                        }
                        i16 = 1073741824;
                    } else {
                        i9 = paddingLeft;
                    }
                    i10 = ((ViewGroup.LayoutParams) dVar2).height;
                    if (i10 == -2) {
                        if (i10 == -1) {
                            i10 = measuredHeight;
                        }
                    } else {
                        i10 = measuredHeight;
                        i12 = i8;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i9, i16), View.MeasureSpec.makeMeasureSpec(i10, i12));
                    if (!z5) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z6) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i8 = Integer.MIN_VALUE;
                i9 = ((ViewGroup.LayoutParams) dVar2).width;
                if (i9 == -2) {
                }
                i10 = ((ViewGroup.LayoutParams) dVar2).height;
                if (i10 == -2) {
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i9, i16), View.MeasureSpec.makeMeasureSpec(i10, i12));
                if (!z5) {
                }
            }
            i11++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f6510B = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f6511C = true;
        p();
        this.f6511C = false;
        int childCount2 = getChildCount();
        for (int i17 = 0; i17 < childCount2; i17++) {
            View childAt2 = getChildAt(i17);
            if (childAt2.getVisibility() != 8 && ((dVar = (d) childAt2.getLayoutParams()) == null || !dVar.f1038a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * dVar.f1040c), 1073741824), this.f6510B);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        int i7;
        int i8;
        int i9;
        c h6;
        int childCount = getChildCount();
        if ((i6 & 2) != 0) {
            i8 = childCount;
            i7 = 0;
            i9 = 1;
        } else {
            i7 = childCount - 1;
            i8 = -1;
            i9 = -1;
        }
        while (i7 != i8) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 0 && (h6 = h(childAt)) != null && h6.f1035b == this.f6548p && childAt.requestFocus(i6, rect)) {
                return true;
            }
            i7 += i9;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof E0.h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        E0.h hVar = (E0.h) parcelable;
        super.onRestoreInstanceState(hVar.f3533k);
        if (this.f6547o != null) {
            u(hVar.f1047m, 0, false, true);
        } else {
            this.f6549q = hVar.f1047m;
            this.f6550r = hVar.f1048n;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, E0.h, U.b] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? bVar = new U.b(super.onSaveInstanceState());
        bVar.f1047m = this.f6548p;
        if (this.f6547o != null) {
            bVar.f1048n = null;
        }
        return bVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 != i8) {
            int i10 = this.f6554v;
            r(i6, i8, i10, i10);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        float f6;
        float f7;
        int i6 = this.f6519K;
        boolean z5 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f6547o) == null || aVar.c() == 0) {
            return false;
        }
        if (this.f6525Q == null) {
            this.f6525Q = VelocityTracker.obtain();
        }
        this.f6525Q.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                l(motionEvent);
                                this.f6520L = motionEvent.getX(motionEvent.findPointerIndex(this.f6524P));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.f6520L = motionEvent.getX(actionIndex);
                            this.f6524P = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (this.f6515G) {
                        t(this.f6548p, 0, true, false);
                        z5 = s();
                    }
                } else {
                    if (!this.f6515G) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f6524P);
                        if (findPointerIndex == -1) {
                            z5 = s();
                        } else {
                            float x2 = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x2 - this.f6520L);
                            float y5 = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y5 - this.f6521M);
                            if (abs > i6 && abs > abs2) {
                                this.f6515G = true;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                                float f8 = this.f6522N;
                                float f9 = i6;
                                if (x2 - f8 > 0.0f) {
                                    f7 = f8 + f9;
                                } else {
                                    f7 = f8 - f9;
                                }
                                this.f6520L = f7;
                                this.f6521M = y5;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.f6515G) {
                        z5 = o(motionEvent.getX(motionEvent.findPointerIndex(this.f6524P)));
                    }
                }
            } else if (this.f6515G) {
                VelocityTracker velocityTracker = this.f6525Q;
                velocityTracker.computeCurrentVelocity(1000, this.f6527S);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f6524P);
                this.f6513E = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                c i7 = i();
                float f10 = clientWidth;
                int i8 = i7.f1035b;
                float f11 = ((scrollX / f10) - i7.e) / (i7.f1037d + (this.f6554v / f10));
                if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.f6524P)) - this.f6522N)) > this.f6528T && Math.abs(xVelocity) > this.f6526R) {
                    if (xVelocity <= 0) {
                        i8++;
                    }
                } else {
                    if (i8 >= this.f6548p) {
                        f6 = 0.4f;
                    } else {
                        f6 = 0.6f;
                    }
                    i8 += (int) (f11 + f6);
                }
                ArrayList arrayList = this.f6543l;
                if (arrayList.size() > 0) {
                    i8 = Math.max(((c) arrayList.get(0)).f1035b, Math.min(i8, ((c) arrayList.get(arrayList.size() - 1)).f1035b));
                }
                u(i8, xVelocity, true, true);
                z5 = s();
            }
        } else {
            this.f6551s.abortAnimation();
            this.f6513E = false;
            p();
            float x5 = motionEvent.getX();
            this.f6522N = x5;
            this.f6520L = x5;
            float y6 = motionEvent.getY();
            this.f6523O = y6;
            this.f6521M = y6;
            this.f6524P = motionEvent.getPointerId(0);
        }
        if (z5) {
            WeakHashMap weakHashMap = S.f2213a;
            postInvalidateOnAnimation();
        }
        return true;
    }

    public final void p() {
        q(this.f6548p);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (r10 == r11) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        r9 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(int i6) {
        c cVar;
        String hexString;
        ArrayList arrayList;
        c cVar2;
        float f6;
        c cVar3;
        c h6;
        c cVar4;
        float paddingLeft;
        float f7;
        float f8;
        float f9;
        int i7;
        int i8;
        c cVar5;
        c cVar6;
        c cVar7;
        float paddingRight;
        c cVar8;
        int i9 = this.f6548p;
        if (i9 != i6) {
            cVar = j(i9);
            this.f6548p = i6;
        } else {
            cVar = null;
        }
        if (this.f6547o == null) {
            v();
            return;
        }
        if (this.f6513E) {
            v();
            return;
        }
        if (getWindowToken() != null) {
            this.f6547o.i(this);
            int i10 = this.f6514F;
            int max = Math.max(0, this.f6548p - i10);
            int c6 = this.f6547o.c();
            int min = Math.min(c6 - 1, this.f6548p + i10);
            if (c6 == this.f6541k) {
                int i11 = 0;
                while (true) {
                    arrayList = this.f6543l;
                    if (i11 >= arrayList.size()) {
                        break;
                    }
                    cVar2 = (c) arrayList.get(i11);
                    int i12 = cVar2.f1035b;
                    int i13 = this.f6548p;
                    if (i12 < i13) {
                        i11++;
                    }
                }
                if (cVar2 == null && c6 > 0) {
                    cVar2 = a(this.f6548p, i11);
                }
                if (cVar2 != null) {
                    int i14 = i11 - 1;
                    if (i14 >= 0) {
                        cVar4 = (c) arrayList.get(i14);
                    } else {
                        cVar4 = null;
                    }
                    int clientWidth = getClientWidth();
                    if (clientWidth <= 0) {
                        paddingLeft = 0.0f;
                    } else {
                        paddingLeft = (getPaddingLeft() / clientWidth) + (2.0f - cVar2.f1037d);
                    }
                    float f10 = 0.0f;
                    for (int i15 = this.f6548p - 1; i15 >= 0; i15--) {
                        if (f10 >= paddingLeft && i15 < max) {
                            if (cVar4 == null) {
                                break;
                            }
                            if (i15 == cVar4.f1035b && !cVar4.f1036c) {
                                arrayList.remove(i14);
                                this.f6547o.a(this, cVar4.f1034a);
                                i14--;
                                i11--;
                                if (i14 >= 0) {
                                    cVar8 = (c) arrayList.get(i14);
                                    cVar4 = cVar8;
                                }
                                cVar8 = null;
                                cVar4 = cVar8;
                            }
                        } else if (cVar4 != null && i15 == cVar4.f1035b) {
                            f10 += cVar4.f1037d;
                            i14--;
                            if (i14 >= 0) {
                                cVar8 = (c) arrayList.get(i14);
                                cVar4 = cVar8;
                            }
                            cVar8 = null;
                            cVar4 = cVar8;
                        } else {
                            f10 += a(i15, i14 + 1).f1037d;
                            i11++;
                            if (i14 >= 0) {
                                cVar8 = (c) arrayList.get(i14);
                                cVar4 = cVar8;
                            }
                            cVar8 = null;
                            cVar4 = cVar8;
                        }
                    }
                    f6 = 0.0f;
                    float f11 = cVar2.f1037d;
                    int i16 = i11 + 1;
                    if (f11 < 2.0f) {
                        if (i16 < arrayList.size()) {
                            cVar7 = (c) arrayList.get(i16);
                        } else {
                            cVar7 = null;
                        }
                        if (clientWidth <= 0) {
                            paddingRight = 0.0f;
                        } else {
                            paddingRight = (getPaddingRight() / clientWidth) + 2.0f;
                        }
                        int i17 = i16;
                        for (int i18 = this.f6548p + 1; i18 < c6; i18++) {
                            if (f11 >= paddingRight && i18 > min) {
                                if (cVar7 == null) {
                                    break;
                                }
                                if (i18 == cVar7.f1035b && !cVar7.f1036c) {
                                    arrayList.remove(i17);
                                    this.f6547o.a(this, cVar7.f1034a);
                                    if (i17 < arrayList.size()) {
                                        cVar7 = (c) arrayList.get(i17);
                                    }
                                    cVar7 = null;
                                }
                            } else if (cVar7 != null && i18 == cVar7.f1035b) {
                                f11 += cVar7.f1037d;
                                i17++;
                                if (i17 < arrayList.size()) {
                                    cVar7 = (c) arrayList.get(i17);
                                }
                                cVar7 = null;
                            } else {
                                c a6 = a(i18, i17);
                                i17++;
                                f11 += a6.f1037d;
                                if (i17 < arrayList.size()) {
                                    cVar7 = (c) arrayList.get(i17);
                                }
                                cVar7 = null;
                            }
                        }
                    }
                    int c7 = this.f6547o.c();
                    int clientWidth2 = getClientWidth();
                    if (clientWidth2 > 0) {
                        f7 = this.f6554v / clientWidth2;
                    } else {
                        f7 = 0.0f;
                    }
                    if (cVar != null) {
                        int i19 = cVar.f1035b;
                        int i20 = cVar2.f1035b;
                        if (i19 < i20) {
                            float f12 = cVar.e + cVar.f1037d + f7;
                            int i21 = i19 + 1;
                            int i22 = 0;
                            while (i21 <= cVar2.f1035b && i22 < arrayList.size()) {
                                Object obj = arrayList.get(i22);
                                while (true) {
                                    cVar6 = (c) obj;
                                    if (i21 <= cVar6.f1035b || i22 >= arrayList.size() - 1) {
                                        break;
                                    }
                                    i22++;
                                    obj = arrayList.get(i22);
                                }
                                while (i21 < cVar6.f1035b) {
                                    this.f6547o.getClass();
                                    f12 += 1.0f + f7;
                                    i21++;
                                }
                                cVar6.e = f12;
                                f12 += cVar6.f1037d + f7;
                                i21++;
                            }
                        } else if (i19 > i20) {
                            int size = arrayList.size() - 1;
                            float f13 = cVar.e;
                            while (true) {
                                i19--;
                                if (i19 < cVar2.f1035b || size < 0) {
                                    break;
                                }
                                Object obj2 = arrayList.get(size);
                                while (true) {
                                    cVar5 = (c) obj2;
                                    if (i19 >= cVar5.f1035b || size <= 0) {
                                        break;
                                    }
                                    size--;
                                    obj2 = arrayList.get(size);
                                }
                                while (i19 > cVar5.f1035b) {
                                    this.f6547o.getClass();
                                    f13 -= 1.0f + f7;
                                    i19--;
                                }
                                f13 -= cVar5.f1037d + f7;
                                cVar5.e = f13;
                            }
                        }
                    }
                    int size2 = arrayList.size();
                    float f14 = cVar2.e;
                    int i23 = cVar2.f1035b;
                    int i24 = i23 - 1;
                    if (i23 == 0) {
                        f8 = f14;
                    } else {
                        f8 = -3.4028235E38f;
                    }
                    this.f6558z = f8;
                    int i25 = c7 - 1;
                    if (i23 == i25) {
                        f9 = (cVar2.f1037d + f14) - 1.0f;
                    } else {
                        f9 = Float.MAX_VALUE;
                    }
                    this.f6509A = f9;
                    int i26 = i11 - 1;
                    while (i26 >= 0) {
                        c cVar9 = (c) arrayList.get(i26);
                        while (true) {
                            i8 = cVar9.f1035b;
                            if (i24 <= i8) {
                                break;
                            }
                            i24--;
                            this.f6547o.getClass();
                            f14 -= 1.0f + f7;
                        }
                        f14 -= cVar9.f1037d + f7;
                        cVar9.e = f14;
                        if (i8 == 0) {
                            this.f6558z = f14;
                        }
                        i26--;
                        i24--;
                    }
                    float f15 = cVar2.e + cVar2.f1037d + f7;
                    int i27 = cVar2.f1035b;
                    while (true) {
                        i27++;
                        if (i16 >= size2) {
                            break;
                        }
                        c cVar10 = (c) arrayList.get(i16);
                        while (true) {
                            i7 = cVar10.f1035b;
                            if (i27 >= i7) {
                                break;
                            }
                            i27++;
                            this.f6547o.getClass();
                            f15 += 1.0f + f7;
                        }
                        if (i7 == i25) {
                            this.f6509A = (cVar10.f1037d + f15) - 1.0f;
                        }
                        cVar10.e = f15;
                        f15 += cVar10.f1037d + f7;
                        i16++;
                    }
                    this.f6547o.g(cVar2.f1034a);
                } else {
                    f6 = 0.0f;
                }
                this.f6547o.b();
                int childCount = getChildCount();
                for (int i28 = 0; i28 < childCount; i28++) {
                    View childAt = getChildAt(i28);
                    d dVar = (d) childAt.getLayoutParams();
                    dVar.f1042f = i28;
                    if (!dVar.f1038a && dVar.f1040c == f6 && (h6 = h(childAt)) != null) {
                        dVar.f1040c = h6.f1037d;
                        dVar.e = h6.f1035b;
                    }
                }
                v();
                if (hasFocus()) {
                    View findFocus = findFocus();
                    if (findFocus != null) {
                        while (true) {
                            Object parent = findFocus.getParent();
                            if (parent != this) {
                                if (parent == null || !(parent instanceof View)) {
                                    break;
                                } else {
                                    findFocus = (View) parent;
                                }
                            } else {
                                cVar3 = h(findFocus);
                                break;
                            }
                        }
                    }
                    cVar3 = null;
                    if (cVar3 == null || cVar3.f1035b != this.f6548p) {
                        for (int i29 = 0; i29 < getChildCount(); i29++) {
                            View childAt2 = getChildAt(i29);
                            c h7 = h(childAt2);
                            if (h7 != null && h7.f1035b == this.f6548p && childAt2.requestFocus(2)) {
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f6541k + ", found: " + c6 + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f6547o.getClass());
        }
    }

    public final void r(int i6, int i7, int i8, int i9) {
        float f6;
        if (i7 > 0 && !this.f6543l.isEmpty()) {
            if (!this.f6551s.isFinished()) {
                this.f6551s.setFinalX(getCurrentItem() * getClientWidth());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i7 - getPaddingLeft()) - getPaddingRight()) + i9)) * (((i6 - getPaddingLeft()) - getPaddingRight()) + i8)), getScrollY());
            return;
        }
        c j6 = j(this.f6548p);
        if (j6 != null) {
            f6 = Math.min(j6.e, this.f6509A);
        } else {
            f6 = 0.0f;
        }
        int paddingLeft = (int) (f6 * ((i6 - getPaddingLeft()) - getPaddingRight()));
        if (paddingLeft != getScrollX()) {
            d(false);
            scrollTo(paddingLeft, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f6511C) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final boolean s() {
        this.f6524P = -1;
        this.f6515G = false;
        this.f6516H = false;
        VelocityTracker velocityTracker = this.f6525Q;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6525Q = null;
        }
        this.f6530V.onRelease();
        this.f6531W.onRelease();
        if (!this.f6530V.isFinished() && !this.f6531W.isFinished()) {
            return false;
        }
        return true;
    }

    public void setAdapter(a aVar) {
        ArrayList arrayList;
        a aVar2 = this.f6547o;
        if (aVar2 != null) {
            synchronized (aVar2) {
            }
            this.f6547o.i(this);
            int i6 = 0;
            while (true) {
                arrayList = this.f6543l;
                if (i6 >= arrayList.size()) {
                    break;
                }
                c cVar = (c) arrayList.get(i6);
                a aVar3 = this.f6547o;
                int i7 = cVar.f1035b;
                aVar3.a(this, cVar.f1034a);
                i6++;
            }
            this.f6547o.b();
            arrayList.clear();
            int i8 = 0;
            while (i8 < getChildCount()) {
                if (!((d) getChildAt(i8).getLayoutParams()).f1038a) {
                    removeViewAt(i8);
                    i8--;
                }
                i8++;
            }
            this.f6548p = 0;
            scrollTo(0, 0);
        }
        this.f6547o = aVar;
        this.f6541k = 0;
        if (aVar != null) {
            if (this.f6553u == null) {
                this.f6553u = new E0.g(0, this);
            }
            this.f6547o.h();
            this.f6513E = false;
            boolean z5 = this.f6532a0;
            this.f6532a0 = true;
            this.f6541k = this.f6547o.c();
            if (this.f6549q >= 0) {
                this.f6547o.getClass();
                u(this.f6549q, 0, false, true);
                this.f6549q = -1;
                this.f6550r = null;
            } else if (!z5) {
                p();
            } else {
                requestLayout();
            }
        }
        ArrayList arrayList2 = this.f0;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = this.f0.size();
            for (int i9 = 0; i9 < size; i9++) {
                S2.b bVar = (S2.b) this.f0.get(i9);
                TabLayout tabLayout = bVar.f3051b;
                if (tabLayout.f16320U == this) {
                    tabLayout.k(aVar, bVar.f3050a);
                }
            }
        }
    }

    public void setCurrentItem(int i6) {
        this.f6513E = false;
        u(i6, 0, !this.f6532a0, false);
    }

    public void setOffscreenPageLimit(int i6) {
        if (i6 < 1) {
            i6 = 1;
        }
        if (i6 != this.f6514F) {
            this.f6514F = i6;
            p();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(f fVar) {
        this.f6536e0 = fVar;
    }

    public void setPageMargin(int i6) {
        int i7 = this.f6554v;
        this.f6554v = i6;
        int width = getWidth();
        r(width, width, i6, i7);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f6555w = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i6) {
        boolean z5;
        int i7;
        if (this.f6544l0 != i6) {
            this.f6544l0 = i6;
            if (this.f6537g0 != null) {
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int childCount = getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    if (z5) {
                        i7 = this.f6538h0;
                    } else {
                        i7 = 0;
                    }
                    getChildAt(i8).setLayerType(i7, null);
                }
            }
            f fVar = this.f6536e0;
            if (fVar != null) {
                fVar.a(i6);
            }
            ArrayList arrayList = this.f6535d0;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    f fVar2 = (f) this.f6535d0.get(i9);
                    if (fVar2 != null) {
                        fVar2.a(i6);
                    }
                }
            }
        }
    }

    public final void t(int i6, int i7, boolean z5, boolean z6) {
        int i8;
        int scrollX;
        int abs;
        Scroller scroller = this.f6551s;
        c j6 = j(i6);
        if (j6 != null) {
            i8 = (int) (Math.max(this.f6558z, Math.min(j6.e, this.f6509A)) * getClientWidth());
        } else {
            i8 = 0;
        }
        if (z5) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                if (scroller != null && !scroller.isFinished()) {
                    if (this.f6552t) {
                        scrollX = scroller.getCurrX();
                    } else {
                        scrollX = scroller.getStartX();
                    }
                    scroller.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    scrollX = getScrollX();
                }
                int i9 = scrollX;
                int scrollY = getScrollY();
                int i10 = i8 - i9;
                int i11 = 0 - scrollY;
                if (i10 == 0 && i11 == 0) {
                    d(false);
                    p();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth = getClientWidth();
                    int i12 = clientWidth / 2;
                    float f6 = clientWidth;
                    float f7 = i12;
                    float sin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i10) * 1.0f) / f6) - 0.5f) * 0.47123894f)) * f7) + f7;
                    int abs2 = Math.abs(i7);
                    if (abs2 > 0) {
                        abs = Math.round(Math.abs(sin / abs2) * 1000.0f) * 4;
                    } else {
                        this.f6547o.getClass();
                        abs = (int) (((Math.abs(i10) / ((f6 * 1.0f) + this.f6554v)) + 1.0f) * 100.0f);
                    }
                    int min = Math.min(abs, 600);
                    this.f6552t = false;
                    this.f6551s.startScroll(i9, scrollY, i10, i11, min);
                    WeakHashMap weakHashMap = S.f2213a;
                    postInvalidateOnAnimation();
                }
            }
            if (z6) {
                f(i6);
                return;
            }
            return;
        }
        if (z6) {
            f(i6);
        }
        d(false);
        scrollTo(i8, 0);
        n(i8);
    }

    public final void u(int i6, int i7, boolean z5, boolean z6) {
        a aVar = this.f6547o;
        boolean z7 = false;
        if (aVar != null && aVar.c() > 0) {
            ArrayList arrayList = this.f6543l;
            if (!z6 && this.f6548p == i6 && arrayList.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i6 < 0) {
                i6 = 0;
            } else if (i6 >= this.f6547o.c()) {
                i6 = this.f6547o.c() - 1;
            }
            int i8 = this.f6514F;
            int i9 = this.f6548p;
            if (i6 > i9 + i8 || i6 < i9 - i8) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ((c) arrayList.get(i10)).f1036c = true;
                }
            }
            if (this.f6548p != i6) {
                z7 = true;
            }
            if (this.f6532a0) {
                this.f6548p = i6;
                if (z7) {
                    f(i6);
                }
                requestLayout();
                return;
            }
            q(i6);
            t(i6, i7, z5, z7);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public final void v() {
        if (this.f6539i0 != 0) {
            ArrayList arrayList = this.f6540j0;
            if (arrayList == null) {
                this.f6540j0 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                this.f6540j0.add(getChildAt(i6));
            }
            Collections.sort(this.f6540j0, f6508p0);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f6555w) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E0.d, android.view.ViewGroup$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? layoutParams = new ViewGroup.LayoutParams(context, attributeSet);
        layoutParams.f1040c = 0.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6505m0);
        layoutParams.f1039b = obtainStyledAttributes.getInteger(0, 48);
        obtainStyledAttributes.recycle();
        return layoutParams;
    }

    public void setPageMarginDrawable(int i6) {
        setPageMarginDrawable(getContext().getDrawable(i6));
    }
}
