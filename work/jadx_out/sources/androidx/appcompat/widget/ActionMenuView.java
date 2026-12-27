package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.bumptech.glide.manager.d;
import d1.C1708b;
import l.InterfaceC1883j;
import l.MenuC1884k;
import l.m;
import l.y;
import m.C1912f;
import m.C1917h0;
import m.C1918i;
import m.C1922k;
import m.C1926m;
import m.InterfaceC1924l;
import m.InterfaceC1928n;
import m.T0;

/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements InterfaceC1883j, y {

    /* renamed from: A, reason: collision with root package name */
    public Context f5103A;

    /* renamed from: B, reason: collision with root package name */
    public int f5104B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f5105C;

    /* renamed from: D, reason: collision with root package name */
    public C1922k f5106D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f5107E;

    /* renamed from: F, reason: collision with root package name */
    public int f5108F;

    /* renamed from: G, reason: collision with root package name */
    public final int f5109G;

    /* renamed from: H, reason: collision with root package name */
    public final int f5110H;

    /* renamed from: I, reason: collision with root package name */
    public InterfaceC1928n f5111I;

    /* renamed from: z, reason: collision with root package name */
    public MenuC1884k f5112z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f5109G = (int) (56.0f * f6);
        this.f5110H = (int) (f6 * 4.0f);
        this.f5103A = context;
        this.f5104B = 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, m.m] */
    public static C1926m l() {
        ?? layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.f22581a = false;
        ((LinearLayout.LayoutParams) layoutParams).gravity = 16;
        return layoutParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.widget.LinearLayout$LayoutParams, m.m] */
    public static C1926m m(ViewGroup.LayoutParams layoutParams) {
        C1926m c1926m;
        if (layoutParams != null) {
            if (layoutParams instanceof C1926m) {
                C1926m c1926m2 = (C1926m) layoutParams;
                ?? layoutParams2 = new LinearLayout.LayoutParams((ViewGroup.LayoutParams) c1926m2);
                layoutParams2.f22581a = c1926m2.f22581a;
                c1926m = layoutParams2;
            } else {
                c1926m = new LinearLayout.LayoutParams(layoutParams);
            }
            if (((LinearLayout.LayoutParams) c1926m).gravity <= 0) {
                ((LinearLayout.LayoutParams) c1926m).gravity = 16;
            }
            return c1926m;
        }
        return l();
    }

    @Override // l.InterfaceC1883j
    public final boolean b(m mVar) {
        return this.f5112z.q(mVar, null, 0);
    }

    @Override // l.y
    public final void c(MenuC1884k menuC1884k) {
        this.f5112z = menuC1884k;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1926m;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return l();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public Menu getMenu() {
        if (this.f5112z == null) {
            Context context = getContext();
            MenuC1884k menuC1884k = new MenuC1884k(context);
            this.f5112z = menuC1884k;
            menuC1884k.f22193o = new C1708b(8, this);
            C1922k c1922k = new C1922k(context);
            this.f5106D = c1922k;
            c1922k.f22549w = true;
            c1922k.f22550x = true;
            c1922k.f22541o = new d(17);
            this.f5112z.b(c1922k, this.f5103A);
            C1922k c1922k2 = this.f5106D;
            c1922k2.f22544r = this;
            this.f5112z = c1922k2.f22539m;
        }
        return this.f5112z;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1922k c1922k = this.f5106D;
        C1918i c1918i = c1922k.f22546t;
        if (c1918i != null) {
            return c1918i.getDrawable();
        }
        if (c1922k.f22548v) {
            return c1922k.f22547u;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f5104B;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ C1917h0 generateDefaultLayoutParams() {
        return l();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, m.h0] */
    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: i */
    public final C1917h0 generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ C1917h0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public final boolean n(int i6) {
        boolean z5 = false;
        if (i6 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i6 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i6);
        if (i6 < getChildCount() && (childAt instanceof InterfaceC1924l)) {
            z5 = ((InterfaceC1924l) childAt).b();
        }
        if (i6 > 0 && (childAt2 instanceof InterfaceC1924l)) {
            return ((InterfaceC1924l) childAt2).f() | z5;
        }
        return z5;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1922k c1922k = this.f5106D;
        if (c1922k != null) {
            c1922k.d();
            if (this.f5106D.f()) {
                this.f5106D.c();
                this.f5106D.n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1922k c1922k = this.f5106D;
        if (c1922k != null) {
            c1922k.c();
            C1912f c1912f = c1922k.f22532E;
            if (c1912f != null && c1912f.b()) {
                c1912f.f22254i.dismiss();
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int width;
        int i11;
        if (!this.f5107E) {
            super.onLayout(z5, i6, i7, i8, i9);
            return;
        }
        int childCount = getChildCount();
        int i12 = (i9 - i7) / 2;
        int dividerWidth = getDividerWidth();
        int i13 = i8 - i6;
        int paddingRight = (i13 - getPaddingRight()) - getPaddingLeft();
        boolean a6 = T0.a(this);
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                C1926m c1926m = (C1926m) childAt.getLayoutParams();
                if (c1926m.f22581a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n(i16)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a6) {
                        i11 = getPaddingLeft() + ((LinearLayout.LayoutParams) c1926m).leftMargin;
                        width = i11 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c1926m).rightMargin;
                        i11 = width - measuredWidth;
                    }
                    int i17 = i12 - (measuredHeight / 2);
                    childAt.layout(i11, i17, width, measuredHeight + i17);
                    paddingRight -= measuredWidth;
                    i14 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1926m).leftMargin) + ((LinearLayout.LayoutParams) c1926m).rightMargin;
                    n(i16);
                    i15++;
                }
            }
        }
        if (childCount == 1 && i14 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i18 = (i13 / 2) - (measuredWidth2 / 2);
            int i19 = i12 - (measuredHeight2 / 2);
            childAt2.layout(i18, i19, measuredWidth2 + i18, measuredHeight2 + i19);
            return;
        }
        int i20 = i15 - (i14 ^ 1);
        if (i20 > 0) {
            i10 = paddingRight / i20;
        } else {
            i10 = 0;
        }
        int max = Math.max(0, i10);
        if (a6) {
            int width2 = getWidth() - getPaddingRight();
            for (int i21 = 0; i21 < childCount; i21++) {
                View childAt3 = getChildAt(i21);
                C1926m c1926m2 = (C1926m) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1926m2.f22581a) {
                    int i22 = width2 - ((LinearLayout.LayoutParams) c1926m2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i23 = i12 - (measuredHeight3 / 2);
                    childAt3.layout(i22 - measuredWidth3, i23, i22, measuredHeight3 + i23);
                    width2 = i22 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c1926m2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt4 = getChildAt(i24);
            C1926m c1926m3 = (C1926m) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1926m3.f22581a) {
                int i25 = paddingLeft + ((LinearLayout.LayoutParams) c1926m3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i26 = i12 - (measuredHeight4 / 2);
                childAt4.layout(i25, i26, i25 + measuredWidth4, measuredHeight4 + i26);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) c1926m3).rightMargin + max + i25;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i6, int i7) {
        boolean z5;
        int i8;
        boolean z6;
        int i9;
        boolean z7;
        int i10;
        int i11;
        ?? r11;
        boolean z8;
        int i12;
        int i13;
        ActionMenuItemView actionMenuItemView;
        boolean z9;
        int i14;
        boolean z10;
        MenuC1884k menuC1884k;
        boolean z11 = this.f5107E;
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f5107E = z5;
        if (z11 != z5) {
            this.f5108F = 0;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (this.f5107E && (menuC1884k = this.f5112z) != null && size != this.f5108F) {
            this.f5108F = size;
            menuC1884k.p(true);
        }
        int childCount = getChildCount();
        if (this.f5107E && childCount > 0) {
            int mode = View.MeasureSpec.getMode(i7);
            int size2 = View.MeasureSpec.getSize(i6);
            int size3 = View.MeasureSpec.getSize(i7);
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, paddingBottom, -2);
            int i15 = size2 - paddingRight;
            int i16 = this.f5109G;
            int i17 = i15 / i16;
            int i18 = i15 % i16;
            if (i17 == 0) {
                setMeasuredDimension(i15, 0);
                return;
            }
            int i19 = (i18 / i17) + i16;
            int childCount2 = getChildCount();
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            boolean z12 = false;
            int i24 = 0;
            long j6 = 0;
            while (true) {
                i8 = this.f5110H;
                if (i23 >= childCount2) {
                    break;
                }
                View childAt = getChildAt(i23);
                int i25 = size3;
                int i26 = paddingBottom;
                if (childAt.getVisibility() == 8) {
                    i13 = i19;
                } else {
                    boolean z13 = childAt instanceof ActionMenuItemView;
                    i21++;
                    if (z13) {
                        childAt.setPadding(i8, 0, i8, 0);
                    }
                    C1926m c1926m = (C1926m) childAt.getLayoutParams();
                    c1926m.f22585f = false;
                    c1926m.f22583c = 0;
                    c1926m.f22582b = 0;
                    c1926m.f22584d = false;
                    ((LinearLayout.LayoutParams) c1926m).leftMargin = 0;
                    ((LinearLayout.LayoutParams) c1926m).rightMargin = 0;
                    if (z13 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText())) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    c1926m.e = z8;
                    if (c1926m.f22581a) {
                        i12 = 1;
                    } else {
                        i12 = i17;
                    }
                    C1926m c1926m2 = (C1926m) childAt.getLayoutParams();
                    int i27 = i17;
                    i13 = i19;
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i26, View.MeasureSpec.getMode(childMeasureSpec));
                    if (z13) {
                        actionMenuItemView = (ActionMenuItemView) childAt;
                    } else {
                        actionMenuItemView = null;
                    }
                    if (actionMenuItemView != null && !TextUtils.isEmpty(actionMenuItemView.getText())) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z14 = z9;
                    if (i12 > 0 && (!z9 || i12 >= 2)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i13 * i12, Integer.MIN_VALUE), makeMeasureSpec);
                        int measuredWidth = childAt.getMeasuredWidth();
                        i14 = measuredWidth / i13;
                        if (measuredWidth % i13 != 0) {
                            i14++;
                        }
                        if (z14 && i14 < 2) {
                            i14 = 2;
                        }
                    } else {
                        i14 = 0;
                    }
                    if (!c1926m2.f22581a && z14) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    c1926m2.f22584d = z10;
                    c1926m2.f22582b = i14;
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i14 * i13, 1073741824), makeMeasureSpec);
                    i22 = Math.max(i22, i14);
                    if (c1926m.f22584d) {
                        i24++;
                    }
                    if (c1926m.f22581a) {
                        z12 = true;
                    }
                    i17 = i27 - i14;
                    i20 = Math.max(i20, childAt.getMeasuredHeight());
                    if (i14 == 1) {
                        j6 |= 1 << i23;
                    }
                }
                i23++;
                size3 = i25;
                paddingBottom = i26;
                i19 = i13;
            }
            int i28 = size3;
            int i29 = i17;
            int i30 = i19;
            if (z12 && i21 == 2) {
                z6 = true;
            } else {
                z6 = false;
            }
            int i31 = i29;
            boolean z15 = false;
            while (i24 > 0 && i31 > 0) {
                int i32 = Integer.MAX_VALUE;
                long j7 = 0;
                int i33 = 0;
                int i34 = 0;
                while (i34 < childCount2) {
                    boolean z16 = z6;
                    C1926m c1926m3 = (C1926m) getChildAt(i34).getLayoutParams();
                    int i35 = i20;
                    if (c1926m3.f22584d) {
                        int i36 = c1926m3.f22582b;
                        if (i36 < i32) {
                            j7 = 1 << i34;
                            i32 = i36;
                            i33 = 1;
                        } else if (i36 == i32) {
                            j7 |= 1 << i34;
                            i33++;
                        }
                    }
                    i34++;
                    i20 = i35;
                    z6 = z16;
                }
                boolean z17 = z6;
                i9 = i20;
                j6 |= j7;
                if (i33 > i31) {
                    break;
                }
                int i37 = i32 + 1;
                int i38 = 0;
                while (i38 < childCount2) {
                    View childAt2 = getChildAt(i38);
                    C1926m c1926m4 = (C1926m) childAt2.getLayoutParams();
                    boolean z18 = z12;
                    long j8 = 1 << i38;
                    if ((j7 & j8) == 0) {
                        if (c1926m4.f22582b == i37) {
                            j6 |= j8;
                        }
                    } else {
                        if (z17 && c1926m4.e) {
                            r11 = 1;
                            r11 = 1;
                            if (i31 == 1) {
                                childAt2.setPadding(i8 + i30, 0, i8, 0);
                            }
                        } else {
                            r11 = 1;
                        }
                        c1926m4.f22582b += r11;
                        c1926m4.f22585f = r11;
                        i31--;
                    }
                    i38++;
                    z12 = z18;
                }
                i20 = i9;
                z6 = z17;
                z15 = true;
            }
            i9 = i20;
            if (!z12 && i21 == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (i31 > 0 && j6 != 0 && (i31 < i21 - 1 || z7 || i22 > 1)) {
                float bitCount = Long.bitCount(j6);
                if (!z7) {
                    if ((j6 & 1) != 0 && !((C1926m) getChildAt(0).getLayoutParams()).e) {
                        bitCount -= 0.5f;
                    }
                    int i39 = childCount2 - 1;
                    if ((j6 & (1 << i39)) != 0 && !((C1926m) getChildAt(i39).getLayoutParams()).e) {
                        bitCount -= 0.5f;
                    }
                }
                if (bitCount > 0.0f) {
                    i11 = (int) ((i31 * i30) / bitCount);
                } else {
                    i11 = 0;
                }
                boolean z19 = z15;
                for (int i40 = 0; i40 < childCount2; i40++) {
                    if ((j6 & (1 << i40)) != 0) {
                        View childAt3 = getChildAt(i40);
                        C1926m c1926m5 = (C1926m) childAt3.getLayoutParams();
                        if (childAt3 instanceof ActionMenuItemView) {
                            c1926m5.f22583c = i11;
                            c1926m5.f22585f = true;
                            if (i40 == 0 && !c1926m5.e) {
                                ((LinearLayout.LayoutParams) c1926m5).leftMargin = (-i11) / 2;
                            }
                            z19 = true;
                        } else if (c1926m5.f22581a) {
                            c1926m5.f22583c = i11;
                            c1926m5.f22585f = true;
                            ((LinearLayout.LayoutParams) c1926m5).rightMargin = (-i11) / 2;
                            z19 = true;
                        } else {
                            if (i40 != 0) {
                                ((LinearLayout.LayoutParams) c1926m5).leftMargin = i11 / 2;
                            }
                            if (i40 != childCount2 - 1) {
                                ((LinearLayout.LayoutParams) c1926m5).rightMargin = i11 / 2;
                            }
                        }
                    }
                }
                z15 = z19;
            }
            if (z15) {
                for (int i41 = 0; i41 < childCount2; i41++) {
                    View childAt4 = getChildAt(i41);
                    C1926m c1926m6 = (C1926m) childAt4.getLayoutParams();
                    if (c1926m6.f22585f) {
                        childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1926m6.f22582b * i30) + c1926m6.f22583c, 1073741824), childMeasureSpec);
                    }
                }
            }
            if (mode != 1073741824) {
                i10 = i9;
            } else {
                i10 = i28;
            }
            setMeasuredDimension(i15, i10);
            return;
        }
        for (int i42 = 0; i42 < childCount; i42++) {
            C1926m c1926m7 = (C1926m) getChildAt(i42).getLayoutParams();
            ((LinearLayout.LayoutParams) c1926m7).rightMargin = 0;
            ((LinearLayout.LayoutParams) c1926m7).leftMargin = 0;
        }
        super.onMeasure(i6, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z5) {
        this.f5106D.f22529B = z5;
    }

    public void setOnMenuItemClickListener(InterfaceC1928n interfaceC1928n) {
        this.f5111I = interfaceC1928n;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C1922k c1922k = this.f5106D;
        C1918i c1918i = c1922k.f22546t;
        if (c1918i != null) {
            c1918i.setImageDrawable(drawable);
        } else {
            c1922k.f22548v = true;
            c1922k.f22547u = drawable;
        }
    }

    public void setOverflowReserved(boolean z5) {
        this.f5105C = z5;
    }

    public void setPopupTheme(int i6) {
        if (this.f5104B != i6) {
            this.f5104B = i6;
            if (i6 == 0) {
                this.f5103A = getContext();
            } else {
                this.f5103A = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setPresenter(C1922k c1922k) {
        this.f5106D = c1922k;
        c1922k.f22544r = this;
        this.f5112z = c1922k.f22539m;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }
}
