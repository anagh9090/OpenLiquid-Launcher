package androidx.appcompat.widget;

import B0.l;
import O.C0083p;
import O.G;
import O.I;
import O.InterfaceC0081n;
import O.InterfaceC0082o;
import O.S;
import O.a0;
import O.b0;
import O.c0;
import O.d0;
import O.e0;
import O.l0;
import O.p0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.app.C;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;
import k.j;
import l.MenuC1884k;
import l.v;
import m.C1910e;
import m.C1922k;
import m.I0;
import m.InterfaceC1908d;
import m.N0;
import m.RunnableC1906c;
import m.X;
import m.Y;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements X, InterfaceC0081n, InterfaceC0082o {

    /* renamed from: L, reason: collision with root package name */
    public static final int[] f5075L = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* renamed from: A, reason: collision with root package name */
    public p0 f5076A;

    /* renamed from: B, reason: collision with root package name */
    public p0 f5077B;

    /* renamed from: C, reason: collision with root package name */
    public p0 f5078C;

    /* renamed from: D, reason: collision with root package name */
    public p0 f5079D;

    /* renamed from: E, reason: collision with root package name */
    public InterfaceC1908d f5080E;

    /* renamed from: F, reason: collision with root package name */
    public OverScroller f5081F;

    /* renamed from: G, reason: collision with root package name */
    public ViewPropertyAnimator f5082G;

    /* renamed from: H, reason: collision with root package name */
    public final l f5083H;

    /* renamed from: I, reason: collision with root package name */
    public final RunnableC1906c f5084I;

    /* renamed from: J, reason: collision with root package name */
    public final RunnableC1906c f5085J;

    /* renamed from: K, reason: collision with root package name */
    public final C0083p f5086K;

    /* renamed from: k, reason: collision with root package name */
    public int f5087k;

    /* renamed from: l, reason: collision with root package name */
    public int f5088l;

    /* renamed from: m, reason: collision with root package name */
    public ContentFrameLayout f5089m;

    /* renamed from: n, reason: collision with root package name */
    public ActionBarContainer f5090n;

    /* renamed from: o, reason: collision with root package name */
    public Y f5091o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f5092p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5093q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f5094r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5095s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5096t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f5097u;

    /* renamed from: v, reason: collision with root package name */
    public int f5098v;

    /* renamed from: w, reason: collision with root package name */
    public int f5099w;

    /* renamed from: x, reason: collision with root package name */
    public final Rect f5100x;

    /* renamed from: y, reason: collision with root package name */
    public final Rect f5101y;

    /* renamed from: z, reason: collision with root package name */
    public final Rect f5102z;

    /* JADX WARN: Type inference failed for: r2v1, types: [O.p, java.lang.Object] */
    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5088l = 0;
        this.f5100x = new Rect();
        this.f5101y = new Rect();
        this.f5102z = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        p0 p0Var = p0.f2282b;
        this.f5076A = p0Var;
        this.f5077B = p0Var;
        this.f5078C = p0Var;
        this.f5079D = p0Var;
        this.f5083H = new l(15, this);
        this.f5084I = new RunnableC1906c(this, 0);
        this.f5085J = new RunnableC1906c(this, 1);
        c(context);
        this.f5086K = new Object();
    }

    public static boolean a(View view, Rect rect, boolean z5) {
        boolean z6;
        C1910e c1910e = (C1910e) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) c1910e).leftMargin;
        int i7 = rect.left;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) c1910e).leftMargin = i7;
            z6 = true;
        } else {
            z6 = false;
        }
        int i8 = ((ViewGroup.MarginLayoutParams) c1910e).topMargin;
        int i9 = rect.top;
        if (i8 != i9) {
            ((ViewGroup.MarginLayoutParams) c1910e).topMargin = i9;
            z6 = true;
        }
        int i10 = ((ViewGroup.MarginLayoutParams) c1910e).rightMargin;
        int i11 = rect.right;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) c1910e).rightMargin = i11;
            z6 = true;
        }
        if (z5) {
            int i12 = ((ViewGroup.MarginLayoutParams) c1910e).bottomMargin;
            int i13 = rect.bottom;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) c1910e).bottomMargin = i13;
                return true;
            }
        }
        return z6;
    }

    public final void b() {
        removeCallbacks(this.f5084I);
        removeCallbacks(this.f5085J);
        ViewPropertyAnimator viewPropertyAnimator = this.f5082G;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void c(Context context) {
        boolean z5;
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f5075L);
        boolean z6 = false;
        this.f5087k = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f5092p = drawable;
        if (drawable == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        setWillNotDraw(z5);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z6 = true;
        }
        this.f5093q = z6;
        this.f5081F = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1910e;
    }

    public final void d(int i6) {
        e();
        if (i6 != 2) {
            if (i6 != 5) {
                if (i6 != 109) {
                    return;
                }
                setOverlayMode(true);
                return;
            }
            this.f5091o.getClass();
            return;
        }
        this.f5091o.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        if (this.f5092p != null && !this.f5093q) {
            if (this.f5090n.getVisibility() == 0) {
                i6 = (int) (this.f5090n.getTranslationY() + this.f5090n.getBottom() + 0.5f);
            } else {
                i6 = 0;
            }
            this.f5092p.setBounds(0, i6, getWidth(), this.f5092p.getIntrinsicHeight() + i6);
            this.f5092p.draw(canvas);
        }
    }

    public final void e() {
        Y wrapper;
        if (this.f5089m == null) {
            this.f5089m = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f5090n = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof Y) {
                wrapper = (Y) findViewById;
            } else if (findViewById instanceof Toolbar) {
                wrapper = ((Toolbar) findViewById).getWrapper();
            } else {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
            }
            this.f5091o = wrapper;
        }
    }

    public final void f(MenuC1884k menuC1884k, v vVar) {
        e();
        N0 n02 = (N0) this.f5091o;
        C1922k c1922k = n02.f22426m;
        Toolbar toolbar = n02.f22416a;
        if (c1922k == null) {
            C1922k c1922k2 = new C1922k(toolbar.getContext());
            n02.f22426m = c1922k2;
            c1922k2.f22545s = R.id.action_menu_presenter;
        }
        C1922k c1922k3 = n02.f22426m;
        c1922k3.f22541o = vVar;
        if (menuC1884k != null || toolbar.f5272k != null) {
            toolbar.f();
            MenuC1884k menuC1884k2 = toolbar.f5272k.f5112z;
            if (menuC1884k2 == menuC1884k) {
                return;
            }
            if (menuC1884k2 != null) {
                menuC1884k2.r(toolbar.f5268U);
                menuC1884k2.r(toolbar.f5269V);
            }
            if (toolbar.f5269V == null) {
                toolbar.f5269V = new I0(toolbar);
            }
            c1922k3.f22529B = true;
            if (menuC1884k != null) {
                menuC1884k.b(c1922k3, toolbar.f5281t);
                menuC1884k.b(toolbar.f5269V, toolbar.f5281t);
            } else {
                c1922k3.i(toolbar.f5281t, null);
                toolbar.f5269V.i(toolbar.f5281t, null);
                c1922k3.d();
                toolbar.f5269V.d();
            }
            toolbar.f5272k.setPopupTheme(toolbar.f5282u);
            toolbar.f5272k.setPresenter(c1922k3);
            toolbar.f5268U = c1922k3;
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f5090n;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0083p c0083p = this.f5086K;
        return c0083p.f2281b | c0083p.f2280a;
    }

    public CharSequence getTitle() {
        e();
        return ((N0) this.f5091o).f22416a.getTitle();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        e();
        p0 h6 = p0.h(windowInsets, this);
        boolean a6 = a(this.f5090n, new Rect(h6.b(), h6.d(), h6.c(), h6.a()), false);
        WeakHashMap weakHashMap = S.f2213a;
        Rect rect = this.f5100x;
        I.b(this, h6, rect);
        int i6 = rect.left;
        int i7 = rect.top;
        int i8 = rect.right;
        int i9 = rect.bottom;
        l0 l0Var = h6.f2283a;
        p0 l2 = l0Var.l(i6, i7, i8, i9);
        this.f5076A = l2;
        boolean z5 = true;
        if (!this.f5077B.equals(l2)) {
            this.f5077B = this.f5076A;
            a6 = true;
        }
        Rect rect2 = this.f5101y;
        if (!rect2.equals(rect)) {
            rect2.set(rect);
        } else {
            z5 = a6;
        }
        if (z5) {
            requestLayout();
        }
        return l0Var.a().f2283a.c().f2283a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getContext());
        WeakHashMap weakHashMap = S.f2213a;
        G.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C1910e c1910e = (C1910e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = ((ViewGroup.MarginLayoutParams) c1910e).leftMargin + paddingLeft;
                int i12 = ((ViewGroup.MarginLayoutParams) c1910e).topMargin + paddingTop;
                childAt.layout(i11, i12, measuredWidth + i11, measuredHeight + i12);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        boolean z5;
        int measuredHeight;
        e0 a0Var;
        e();
        measureChildWithMargins(this.f5090n, i6, 0, i7, 0);
        C1910e c1910e = (C1910e) this.f5090n.getLayoutParams();
        int max = Math.max(0, this.f5090n.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1910e).leftMargin + ((ViewGroup.MarginLayoutParams) c1910e).rightMargin);
        int max2 = Math.max(0, this.f5090n.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1910e).topMargin + ((ViewGroup.MarginLayoutParams) c1910e).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f5090n.getMeasuredState());
        WeakHashMap weakHashMap = S.f2213a;
        if ((getWindowSystemUiVisibility() & 256) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            measuredHeight = this.f5087k;
            if (this.f5095s && this.f5090n.getTabContainer() != null) {
                measuredHeight += this.f5087k;
            }
        } else {
            measuredHeight = this.f5090n.getVisibility() != 8 ? this.f5090n.getMeasuredHeight() : 0;
        }
        Rect rect = this.f5100x;
        Rect rect2 = this.f5102z;
        rect2.set(rect);
        p0 p0Var = this.f5076A;
        this.f5078C = p0Var;
        if (!this.f5094r && !z5) {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.f5078C = p0Var.f2283a.l(0, measuredHeight, 0, 0);
        } else {
            H.b a6 = H.b.a(p0Var.b(), this.f5078C.d() + measuredHeight, this.f5078C.c(), this.f5078C.a());
            p0 p0Var2 = this.f5078C;
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 34) {
                a0Var = new d0(p0Var2);
            } else if (i8 >= 30) {
                a0Var = new c0(p0Var2);
            } else if (i8 >= 29) {
                a0Var = new b0(p0Var2);
            } else {
                a0Var = new a0(p0Var2);
            }
            a0Var.d(a6);
            this.f5078C = a0Var.b();
        }
        a(this.f5089m, rect2, true);
        if (!this.f5079D.equals(this.f5078C)) {
            p0 p0Var3 = this.f5078C;
            this.f5079D = p0Var3;
            S.b(this.f5089m, p0Var3);
        }
        measureChildWithMargins(this.f5089m, i6, 0, i7, 0);
        C1910e c1910e2 = (C1910e) this.f5089m.getLayoutParams();
        int max3 = Math.max(max, this.f5089m.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1910e2).leftMargin + ((ViewGroup.MarginLayoutParams) c1910e2).rightMargin);
        int max4 = Math.max(max2, this.f5089m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1910e2).topMargin + ((ViewGroup.MarginLayoutParams) c1910e2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f5089m.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i6, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i7, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        if (this.f5096t && z5) {
            this.f5081F.fling(0, 0, 0, (int) f7, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
            if (this.f5081F.getFinalY() > this.f5090n.getHeight()) {
                b();
                this.f5085J.run();
            } else {
                b();
                this.f5084I.run();
            }
            this.f5097u = true;
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f6, float f7) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
    }

    @Override // O.InterfaceC0082o
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        onNestedScroll(view, i6, i7, i8, i9, i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i6) {
        C c6;
        j jVar;
        this.f5086K.f2280a = i6;
        this.f5098v = getActionBarHideOffset();
        b();
        InterfaceC1908d interfaceC1908d = this.f5080E;
        if (interfaceC1908d == null || (jVar = (c6 = (C) interfaceC1908d).f4848A) == null) {
            return;
        }
        jVar.a();
        c6.f4848A = null;
    }

    @Override // O.InterfaceC0081n
    public final boolean onStartNestedScroll(View view, View view2, int i6, int i7) {
        return i7 == 0 && onStartNestedScroll(view, view2, i6);
    }

    @Override // O.InterfaceC0081n
    public final void onStopNestedScroll(View view, int i6) {
        if (i6 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i6) {
        boolean z5;
        boolean z6;
        super.onWindowSystemUiVisibilityChanged(i6);
        e();
        int i7 = this.f5099w ^ i6;
        this.f5099w = i6;
        if ((i6 & 4) == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((i6 & 256) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        InterfaceC1908d interfaceC1908d = this.f5080E;
        if (interfaceC1908d != null) {
            C c6 = (C) interfaceC1908d;
            c6.f4868w = !z6;
            if (!z5 && z6) {
                if (!c6.f4869x) {
                    c6.f4869x = true;
                    c6.u0(true);
                }
            } else if (c6.f4869x) {
                c6.f4869x = false;
                c6.u0(true);
            }
        }
        if ((i7 & 256) != 0 && this.f5080E != null) {
            WeakHashMap weakHashMap = S.f2213a;
            G.c(this);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        this.f5088l = i6;
        InterfaceC1908d interfaceC1908d = this.f5080E;
        if (interfaceC1908d != null) {
            ((C) interfaceC1908d).f4867v = i6;
        }
    }

    public void setActionBarHideOffset(int i6) {
        b();
        this.f5090n.setTranslationY(-Math.max(0, Math.min(i6, this.f5090n.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC1908d interfaceC1908d) {
        this.f5080E = interfaceC1908d;
        if (getWindowToken() != null) {
            ((C) this.f5080E).f4867v = this.f5088l;
            int i6 = this.f5099w;
            if (i6 != 0) {
                onWindowSystemUiVisibilityChanged(i6);
                WeakHashMap weakHashMap = S.f2213a;
                G.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z5) {
        this.f5095s = z5;
    }

    public void setHideOnContentScrollEnabled(boolean z5) {
        if (z5 != this.f5096t) {
            this.f5096t = z5;
            if (!z5) {
                b();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i6) {
        e();
        N0 n02 = (N0) this.f5091o;
        n02.f22419d = i6 != 0 ? c2.a.q(n02.f22416a.getContext(), i6) : null;
        n02.c();
    }

    public void setLogo(int i6) {
        Drawable drawable;
        e();
        N0 n02 = (N0) this.f5091o;
        if (i6 != 0) {
            drawable = c2.a.q(n02.f22416a.getContext(), i6);
        } else {
            drawable = null;
        }
        n02.e = drawable;
        n02.c();
    }

    public void setOverlayMode(boolean z5) {
        boolean z6;
        this.f5094r = z5;
        if (z5 && getContext().getApplicationInfo().targetSdkVersion < 19) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f5093q = z6;
    }

    public void setShowingForActionMode(boolean z5) {
    }

    public void setUiOptions(int i6) {
    }

    @Override // m.X
    public void setWindowCallback(Window.Callback callback) {
        e();
        ((N0) this.f5091o).f22424k = callback;
    }

    @Override // m.X
    public void setWindowTitle(CharSequence charSequence) {
        e();
        N0 n02 = (N0) this.f5091o;
        if (!n02.g) {
            n02.f22421h = charSequence;
            if ((n02.f22417b & 8) != 0) {
                Toolbar toolbar = n02.f22416a;
                toolbar.setTitle(charSequence);
                if (n02.g) {
                    S.q(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // O.InterfaceC0081n
    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8) {
    }

    @Override // O.InterfaceC0081n
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10) {
        if (i10 == 0) {
            onNestedScroll(view, i6, i7, i8, i9);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        if ((i6 & 2) == 0 || this.f5090n.getVisibility() != 0) {
            return false;
        }
        return this.f5096t;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f5096t || this.f5097u) {
            return;
        }
        if (this.f5098v <= this.f5090n.getHeight()) {
            b();
            postDelayed(this.f5084I, 600L);
        } else {
            b();
            postDelayed(this.f5085J, 600L);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        int i10 = this.f5098v + i7;
        this.f5098v = i10;
        setActionBarHideOffset(i10);
    }

    public void setIcon(Drawable drawable) {
        e();
        N0 n02 = (N0) this.f5091o;
        n02.f22419d = drawable;
        n02.c();
    }

    @Override // O.InterfaceC0081n
    public final void onNestedScrollAccepted(View view, View view2, int i6, int i7) {
        if (i7 == 0) {
            onNestedScrollAccepted(view, view2, i6);
        }
    }
}
