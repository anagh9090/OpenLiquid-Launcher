package com.google.android.material.tabs;

import E0.a;
import E0.b;
import E0.g;
import I2.C;
import N.c;
import O.I;
import O.S;
import S2.d;
import S2.h;
import S2.i;
import S2.k;
import S2.l;
import T1.j;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import f.AbstractC1735a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import s2.AbstractC2111a;
import t2.AbstractC2127a;

@b
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: e0, reason: collision with root package name */
    public static final c f16299e0 = new c(16);

    /* renamed from: A, reason: collision with root package name */
    public final int f16300A;

    /* renamed from: B, reason: collision with root package name */
    public int f16301B;

    /* renamed from: C, reason: collision with root package name */
    public final int f16302C;

    /* renamed from: D, reason: collision with root package name */
    public final int f16303D;

    /* renamed from: E, reason: collision with root package name */
    public final int f16304E;

    /* renamed from: F, reason: collision with root package name */
    public final int f16305F;

    /* renamed from: G, reason: collision with root package name */
    public int f16306G;

    /* renamed from: H, reason: collision with root package name */
    public final int f16307H;

    /* renamed from: I, reason: collision with root package name */
    public int f16308I;

    /* renamed from: J, reason: collision with root package name */
    public int f16309J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f16310K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f16311L;

    /* renamed from: M, reason: collision with root package name */
    public int f16312M;

    /* renamed from: N, reason: collision with root package name */
    public int f16313N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f16314O;

    /* renamed from: P, reason: collision with root package name */
    public j f16315P;

    /* renamed from: Q, reason: collision with root package name */
    public S2.c f16316Q;

    /* renamed from: R, reason: collision with root package name */
    public final ArrayList f16317R;

    /* renamed from: S, reason: collision with root package name */
    public l f16318S;

    /* renamed from: T, reason: collision with root package name */
    public ValueAnimator f16319T;

    /* renamed from: U, reason: collision with root package name */
    public ViewPager f16320U;

    /* renamed from: V, reason: collision with root package name */
    public a f16321V;

    /* renamed from: W, reason: collision with root package name */
    public g f16322W;

    /* renamed from: a0, reason: collision with root package name */
    public i f16323a0;

    /* renamed from: b0, reason: collision with root package name */
    public S2.b f16324b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f16325c0;

    /* renamed from: d0, reason: collision with root package name */
    public final N.b f16326d0;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f16327k;

    /* renamed from: l, reason: collision with root package name */
    public h f16328l;

    /* renamed from: m, reason: collision with root package name */
    public final S2.g f16329m;

    /* renamed from: n, reason: collision with root package name */
    public final int f16330n;

    /* renamed from: o, reason: collision with root package name */
    public final int f16331o;

    /* renamed from: p, reason: collision with root package name */
    public final int f16332p;

    /* renamed from: q, reason: collision with root package name */
    public final int f16333q;

    /* renamed from: r, reason: collision with root package name */
    public final int f16334r;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f16335s;

    /* renamed from: t, reason: collision with root package name */
    public ColorStateList f16336t;

    /* renamed from: u, reason: collision with root package name */
    public ColorStateList f16337u;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f16338v;

    /* renamed from: w, reason: collision with root package name */
    public int f16339w;

    /* renamed from: x, reason: collision with root package name */
    public final PorterDuff.Mode f16340x;

    /* renamed from: y, reason: collision with root package name */
    public final float f16341y;

    /* renamed from: z, reason: collision with root package name */
    public final float f16342z;

    public TabLayout(Context context, AttributeSet attributeSet) {
        super(U2.a.a(context, attributeSet, R.attr.tabStyle, R.style.Widget_Design_TabLayout), attributeSet, R.attr.tabStyle);
        this.f16327k = new ArrayList();
        this.f16338v = new GradientDrawable();
        this.f16339w = 0;
        this.f16301B = Integer.MAX_VALUE;
        this.f16312M = -1;
        this.f16317R = new ArrayList();
        this.f16326d0 = new N.b(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        S2.g gVar = new S2.g(this, context2);
        this.f16329m = gVar;
        super.addView(gVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray g = C.g(context2, attributeSet, AbstractC2111a.f24001E, R.attr.tabStyle, R.style.Widget_Design_TabLayout, 23);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            P2.g gVar2 = new P2.g();
            gVar2.k(ColorStateList.valueOf(colorDrawable.getColor()));
            gVar2.i(context2);
            WeakHashMap weakHashMap = S.f2213a;
            gVar2.j(I.e(this));
            setBackground(gVar2);
        }
        setSelectedTabIndicator(e5.b.z(context2, g, 5));
        setSelectedTabIndicatorColor(g.getColor(8, 0));
        gVar.b(g.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(g.getInt(10, 0));
        setTabIndicatorAnimationMode(g.getInt(7, 0));
        setTabIndicatorFullWidth(g.getBoolean(9, true));
        int dimensionPixelSize = g.getDimensionPixelSize(16, 0);
        this.f16333q = dimensionPixelSize;
        this.f16332p = dimensionPixelSize;
        this.f16331o = dimensionPixelSize;
        this.f16330n = dimensionPixelSize;
        this.f16330n = g.getDimensionPixelSize(19, dimensionPixelSize);
        this.f16331o = g.getDimensionPixelSize(20, dimensionPixelSize);
        this.f16332p = g.getDimensionPixelSize(18, dimensionPixelSize);
        this.f16333q = g.getDimensionPixelSize(17, dimensionPixelSize);
        int resourceId = g.getResourceId(23, R.style.TextAppearance_Design_Tab);
        this.f16334r = resourceId;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId, AbstractC1735a.f21350y);
        try {
            this.f16341y = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f16335s = e5.b.v(context2, obtainStyledAttributes, 3);
            obtainStyledAttributes.recycle();
            if (g.hasValue(24)) {
                this.f16335s = e5.b.v(context2, g, 24);
            }
            if (g.hasValue(22)) {
                this.f16335s = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{g.getColor(22, 0), this.f16335s.getDefaultColor()});
            }
            this.f16336t = e5.b.v(context2, g, 3);
            this.f16340x = C.h(g.getInt(4, -1), null);
            this.f16337u = e5.b.v(context2, g, 21);
            this.f16307H = g.getInt(6, Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT);
            this.f16302C = g.getDimensionPixelSize(14, -1);
            this.f16303D = g.getDimensionPixelSize(13, -1);
            this.f16300A = g.getResourceId(0, 0);
            this.f16305F = g.getDimensionPixelSize(1, 0);
            this.f16309J = g.getInt(15, 1);
            this.f16306G = g.getInt(2, 0);
            this.f16310K = g.getBoolean(12, false);
            this.f16314O = g.getBoolean(25, false);
            g.recycle();
            Resources resources = getResources();
            this.f16342z = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.f16304E = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            d();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.f16327k;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = (h) arrayList.get(i6);
            if (hVar != null && hVar.f3063a != null && !TextUtils.isEmpty(hVar.f3064b)) {
                if (!this.f16310K) {
                    return 72;
                }
                return 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i6 = this.f16302C;
        if (i6 != -1) {
            return i6;
        }
        int i7 = this.f16309J;
        if (i7 != 0 && i7 != 2) {
            return 0;
        }
        return this.f16304E;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f16329m.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i6) {
        boolean z5;
        S2.g gVar = this.f16329m;
        int childCount = gVar.getChildCount();
        if (i6 < childCount) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = gVar.getChildAt(i7);
                boolean z6 = true;
                if (i7 == i6) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                childAt.setSelected(z5);
                if (i7 != i6) {
                    z6 = false;
                }
                childAt.setActivated(z6);
            }
        }
    }

    public final void a(h hVar, boolean z5) {
        ArrayList arrayList = this.f16327k;
        int size = arrayList.size();
        if (hVar.f3067f == this) {
            hVar.f3066d = size;
            arrayList.add(size, hVar);
            int size2 = arrayList.size();
            for (int i6 = size + 1; i6 < size2; i6++) {
                ((h) arrayList.get(i6)).f3066d = i6;
            }
            k kVar = hVar.g;
            kVar.setSelected(false);
            kVar.setActivated(false);
            int i7 = hVar.f3066d;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            if (this.f16309J == 1 && this.f16306G == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            this.f16329m.addView(kVar, i7, layoutParams);
            if (z5) {
                hVar.a();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        b(view);
    }

    public final void b(View view) {
        if (view instanceof TabItem) {
            TabItem tabItem = (TabItem) view;
            h h6 = h();
            CharSequence charSequence = tabItem.f16296k;
            if (charSequence != null) {
                if (TextUtils.isEmpty(h6.f3065c) && !TextUtils.isEmpty(charSequence)) {
                    h6.g.setContentDescription(charSequence);
                }
                h6.f3064b = charSequence;
                k kVar = h6.g;
                if (kVar != null) {
                    kVar.e();
                }
            }
            Drawable drawable = tabItem.f16297l;
            if (drawable != null) {
                h6.f3063a = drawable;
                TabLayout tabLayout = h6.f3067f;
                if (tabLayout.f16306G == 1 || tabLayout.f16309J == 2) {
                    tabLayout.n(true);
                }
                k kVar2 = h6.g;
                if (kVar2 != null) {
                    kVar2.e();
                }
            }
            int i6 = tabItem.f16298m;
            if (i6 != 0) {
                h6.e = LayoutInflater.from(h6.g.getContext()).inflate(i6, (ViewGroup) h6.g, false);
                k kVar3 = h6.g;
                if (kVar3 != null) {
                    kVar3.e();
                }
            }
            if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
                h6.f3065c = tabItem.getContentDescription();
                k kVar4 = h6.g;
                if (kVar4 != null) {
                    kVar4.e();
                }
            }
            a(h6, this.f16327k.isEmpty());
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void c(int i6) {
        if (i6 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = S.f2213a;
            if (isLaidOut()) {
                S2.g gVar = this.f16329m;
                int childCount = gVar.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    if (gVar.getChildAt(i7).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int e = e(i6, 0.0f);
                if (scrollX != e) {
                    f();
                    this.f16319T.setIntValues(scrollX, e);
                    this.f16319T.start();
                }
                ValueAnimator valueAnimator = gVar.f3058k;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    gVar.f3058k.cancel();
                }
                gVar.d(i6, this.f16307H, true);
                return;
            }
        }
        l(i6, 0.0f, true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r0 != 2) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        int max;
        int i6 = this.f16309J;
        if (i6 != 0 && i6 != 2) {
            max = 0;
        } else {
            max = Math.max(0, this.f16305F - this.f16330n);
        }
        WeakHashMap weakHashMap = S.f2213a;
        S2.g gVar = this.f16329m;
        gVar.setPaddingRelative(max, 0, 0, 0);
        int i7 = this.f16309J;
        if (i7 != 0) {
            if (i7 == 1 || i7 == 2) {
                gVar.setGravity(1);
            }
        } else {
            int i8 = this.f16306G;
            if (i8 != 0) {
                if (i8 == 1) {
                    gVar.setGravity(1);
                }
            }
            gVar.setGravity(8388611);
        }
        n(true);
    }

    public final int e(int i6, float f6) {
        S2.g gVar;
        View childAt;
        View view;
        int i7 = this.f16309J;
        int i8 = 0;
        if ((i7 != 0 && i7 != 2) || (childAt = (gVar = this.f16329m).getChildAt(i6)) == null) {
            return 0;
        }
        int i9 = i6 + 1;
        if (i9 < gVar.getChildCount()) {
            view = gVar.getChildAt(i9);
        } else {
            view = null;
        }
        int width = childAt.getWidth();
        if (view != null) {
            i8 = view.getWidth();
        }
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i10 = (int) ((width + i8) * 0.5f * f6);
        WeakHashMap weakHashMap = S.f2213a;
        if (getLayoutDirection() == 0) {
            return left + i10;
        }
        return left - i10;
    }

    public final void f() {
        if (this.f16319T == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f16319T = valueAnimator;
            valueAnimator.setInterpolator(AbstractC2127a.f24108b);
            this.f16319T.setDuration(this.f16307H);
            this.f16319T.addUpdateListener(new I3.a(1, this));
        }
    }

    public final h g(int i6) {
        if (i6 >= 0 && i6 < getTabCount()) {
            return (h) this.f16327k.get(i6);
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        h hVar = this.f16328l;
        if (hVar != null) {
            return hVar.f3066d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f16327k.size();
    }

    public int getTabGravity() {
        return this.f16306G;
    }

    public ColorStateList getTabIconTint() {
        return this.f16336t;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f16313N;
    }

    public int getTabIndicatorGravity() {
        return this.f16308I;
    }

    public int getTabMaxWidth() {
        return this.f16301B;
    }

    public int getTabMode() {
        return this.f16309J;
    }

    public ColorStateList getTabRippleColor() {
        return this.f16337u;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f16338v;
    }

    public ColorStateList getTabTextColors() {
        return this.f16335s;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, S2.h] */
    public final h h() {
        k kVar;
        h hVar = (h) f16299e0.a();
        h hVar2 = hVar;
        if (hVar == null) {
            ?? obj = new Object();
            obj.f3066d = -1;
            hVar2 = obj;
        }
        hVar2.f3067f = this;
        N.b bVar = this.f16326d0;
        if (bVar != null) {
            kVar = (k) bVar.a();
        } else {
            kVar = null;
        }
        if (kVar == null) {
            kVar = new k(this, getContext());
        }
        kVar.setTab(hVar2);
        kVar.setFocusable(true);
        kVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(hVar2.f3065c)) {
            kVar.setContentDescription(hVar2.f3064b);
        } else {
            kVar.setContentDescription(hVar2.f3065c);
        }
        hVar2.g = kVar;
        return hVar2;
    }

    public final void i() {
        int currentItem;
        S2.g gVar = this.f16329m;
        for (int childCount = gVar.getChildCount() - 1; childCount >= 0; childCount--) {
            k kVar = (k) gVar.getChildAt(childCount);
            gVar.removeViewAt(childCount);
            if (kVar != null) {
                kVar.setTab(null);
                kVar.setSelected(false);
                this.f16326d0.c(kVar);
            }
            requestLayout();
        }
        Iterator it = this.f16327k.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            it.remove();
            hVar.f3067f = null;
            hVar.g = null;
            hVar.f3063a = null;
            hVar.f3064b = null;
            hVar.f3065c = null;
            hVar.f3066d = -1;
            hVar.e = null;
            f16299e0.c(hVar);
        }
        this.f16328l = null;
        a aVar = this.f16321V;
        if (aVar != null) {
            int c6 = aVar.c();
            for (int i6 = 0; i6 < c6; i6++) {
                h h6 = h();
                this.f16321V.getClass();
                if (TextUtils.isEmpty(h6.f3065c) && !TextUtils.isEmpty(null)) {
                    h6.g.setContentDescription(null);
                }
                h6.f3064b = null;
                k kVar2 = h6.g;
                if (kVar2 != null) {
                    kVar2.e();
                }
                a(h6, false);
            }
            ViewPager viewPager = this.f16320U;
            if (viewPager != null && c6 > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                j(g(currentItem), true);
            }
        }
    }

    public final void j(h hVar, boolean z5) {
        int i6;
        h hVar2 = this.f16328l;
        ArrayList arrayList = this.f16317R;
        if (hVar2 == hVar) {
            if (hVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((S2.c) arrayList.get(size)).a(hVar);
                }
                c(hVar.f3066d);
                return;
            }
            return;
        }
        if (hVar != null) {
            i6 = hVar.f3066d;
        } else {
            i6 = -1;
        }
        if (z5) {
            if ((hVar2 == null || hVar2.f3066d == -1) && i6 != -1) {
                l(i6, 0.0f, true, true);
            } else {
                c(i6);
            }
            if (i6 != -1) {
                setSelectedTabView(i6);
            }
        }
        this.f16328l = hVar;
        if (hVar2 != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((S2.c) arrayList.get(size2)).getClass();
            }
        }
        if (hVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((S2.c) arrayList.get(size3)).b(hVar);
            }
        }
    }

    public final void k(a aVar, boolean z5) {
        g gVar;
        a aVar2 = this.f16321V;
        if (aVar2 != null && (gVar = this.f16322W) != null) {
            aVar2.f1033a.unregisterObserver(gVar);
        }
        this.f16321V = aVar;
        if (z5 && aVar != null) {
            if (this.f16322W == null) {
                this.f16322W = new g(2, this);
            }
            aVar.f1033a.registerObserver(this.f16322W);
        }
        i();
    }

    public final void l(int i6, float f6, boolean z5, boolean z6) {
        int e;
        int round = Math.round(i6 + f6);
        if (round >= 0) {
            S2.g gVar = this.f16329m;
            if (round < gVar.getChildCount()) {
                if (z6) {
                    ValueAnimator valueAnimator = gVar.f3058k;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        gVar.f3058k.cancel();
                    }
                    gVar.f3059l = i6;
                    gVar.f3060m = f6;
                    gVar.c(gVar.getChildAt(i6), gVar.getChildAt(gVar.f3059l + 1), gVar.f3060m);
                }
                ValueAnimator valueAnimator2 = this.f16319T;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.f16319T.cancel();
                }
                if (i6 < 0) {
                    e = 0;
                } else {
                    e = e(i6, f6);
                }
                scrollTo(e, 0);
                if (z5) {
                    setSelectedTabView(round);
                }
            }
        }
    }

    public final void m(ViewPager viewPager, boolean z5) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.f16320U;
        if (viewPager2 != null) {
            i iVar = this.f16323a0;
            if (iVar != null && (arrayList2 = viewPager2.f6535d0) != null) {
                arrayList2.remove(iVar);
            }
            S2.b bVar = this.f16324b0;
            if (bVar != null && (arrayList = this.f16320U.f0) != null) {
                arrayList.remove(bVar);
            }
        }
        l lVar = this.f16318S;
        ArrayList arrayList3 = this.f16317R;
        if (lVar != null) {
            arrayList3.remove(lVar);
            this.f16318S = null;
        }
        if (viewPager != null) {
            this.f16320U = viewPager;
            if (this.f16323a0 == null) {
                this.f16323a0 = new i(this);
            }
            i iVar2 = this.f16323a0;
            iVar2.f3070m = 0;
            iVar2.f3069l = 0;
            if (viewPager.f6535d0 == null) {
                viewPager.f6535d0 = new ArrayList();
            }
            viewPager.f6535d0.add(iVar2);
            l lVar2 = new l(0, viewPager);
            this.f16318S = lVar2;
            if (!arrayList3.contains(lVar2)) {
                arrayList3.add(lVar2);
            }
            a adapter = viewPager.getAdapter();
            if (adapter != null) {
                k(adapter, true);
            }
            if (this.f16324b0 == null) {
                this.f16324b0 = new S2.b(this);
            }
            S2.b bVar2 = this.f16324b0;
            bVar2.f3050a = true;
            if (viewPager.f0 == null) {
                viewPager.f0 = new ArrayList();
            }
            viewPager.f0.add(bVar2);
            l(viewPager.getCurrentItem(), 0.0f, true, true);
        } else {
            this.f16320U = null;
            k(null, false);
        }
        this.f16325c0 = z5;
    }

    public final void n(boolean z5) {
        int i6 = 0;
        while (true) {
            S2.g gVar = this.f16329m;
            if (i6 < gVar.getChildCount()) {
                View childAt = gVar.getChildAt(i6);
                childAt.setMinimumWidth(getTabMinWidth());
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (this.f16309J == 1 && this.f16306G == 0) {
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                } else {
                    layoutParams.width = -2;
                    layoutParams.weight = 0.0f;
                }
                if (z5) {
                    childAt.requestLayout();
                }
                i6++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof P2.g) {
            e5.b.O(this, (P2.g) background);
        }
        if (this.f16320U == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f16325c0) {
            setupWithViewPager(null);
            this.f16325c0 = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        k kVar;
        Drawable drawable;
        int i6 = 0;
        while (true) {
            S2.g gVar = this.f16329m;
            if (i6 < gVar.getChildCount()) {
                View childAt = gVar.getChildAt(i6);
                if ((childAt instanceof k) && (drawable = (kVar = (k) childAt).f3082s) != null) {
                    drawable.setBounds(kVar.getLeft(), kVar.getTop(), kVar.getRight(), kVar.getBottom());
                    kVar.f3082s.draw(canvas);
                }
                i6++;
            } else {
                super.onDraw(canvas);
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) I0.j.i(1, getTabCount(), 1).f1536l);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if ((getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int round = Math.round(C.d(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i7);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i7 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + round, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i7) >= round) {
            getChildAt(0).setMinimumHeight(round);
        }
        int size = View.MeasureSpec.getSize(i6);
        if (View.MeasureSpec.getMode(i6) != 0) {
            int i8 = this.f16303D;
            if (i8 <= 0) {
                i8 = (int) (size - C.d(getContext(), 56));
            }
            this.f16301B = i8;
        }
        super.onMeasure(i6, i7);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i9 = this.f16309J;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        return;
                    }
                } else {
                    if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                        return;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i7, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
                }
            }
            if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i7, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 8 && getTabMode() != 0 && getTabMode() != 2) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        Drawable background = getBackground();
        if (background instanceof P2.g) {
            ((P2.g) background).j(f6);
        }
    }

    public void setInlineLabel(boolean z5) {
        if (this.f16310K != z5) {
            this.f16310K = z5;
            int i6 = 0;
            while (true) {
                S2.g gVar = this.f16329m;
                if (i6 < gVar.getChildCount()) {
                    View childAt = gVar.getChildAt(i6);
                    if (childAt instanceof k) {
                        k kVar = (k) childAt;
                        kVar.setOrientation(!kVar.f3084u.f16310K ? 1 : 0);
                        TextView textView = kVar.f3080q;
                        if (textView == null && kVar.f3081r == null) {
                            kVar.g(kVar.f3075l, kVar.f3076m);
                        } else {
                            kVar.g(textView, kVar.f3081r);
                        }
                    }
                    i6++;
                } else {
                    d();
                    return;
                }
            }
        }
    }

    public void setInlineLabelResource(int i6) {
        setInlineLabel(getResources().getBoolean(i6));
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((S2.c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        f();
        this.f16319T.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f16338v != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.f16338v = drawable;
            int i6 = this.f16312M;
            if (i6 == -1) {
                i6 = drawable.getIntrinsicHeight();
            }
            this.f16329m.b(i6);
        }
    }

    public void setSelectedTabIndicatorColor(int i6) {
        this.f16339w = i6;
        n(false);
    }

    public void setSelectedTabIndicatorGravity(int i6) {
        if (this.f16308I != i6) {
            this.f16308I = i6;
            WeakHashMap weakHashMap = S.f2213a;
            this.f16329m.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i6) {
        this.f16312M = i6;
        this.f16329m.b(i6);
    }

    public void setTabGravity(int i6) {
        if (this.f16306G != i6) {
            this.f16306G = i6;
            d();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f16336t != colorStateList) {
            this.f16336t = colorStateList;
            ArrayList arrayList = this.f16327k;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                k kVar = ((h) arrayList.get(i6)).g;
                if (kVar != null) {
                    kVar.e();
                }
            }
        }
    }

    public void setTabIconTintResource(int i6) {
        setTabIconTint(c2.a.p(getContext(), i6));
    }

    public void setTabIndicatorAnimationMode(int i6) {
        this.f16313N = i6;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    this.f16315P = new S2.a(1);
                    return;
                }
                throw new IllegalArgumentException(i6 + " is not a valid TabIndicatorAnimationMode");
            }
            this.f16315P = new S2.a(0);
            return;
        }
        this.f16315P = new j(10);
    }

    public void setTabIndicatorFullWidth(boolean z5) {
        this.f16311L = z5;
        int i6 = S2.g.f3057p;
        S2.g gVar = this.f16329m;
        gVar.a();
        WeakHashMap weakHashMap = S.f2213a;
        gVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i6) {
        if (i6 != this.f16309J) {
            this.f16309J = i6;
            d();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f16337u != colorStateList) {
            this.f16337u = colorStateList;
            int i6 = 0;
            while (true) {
                S2.g gVar = this.f16329m;
                if (i6 < gVar.getChildCount()) {
                    View childAt = gVar.getChildAt(i6);
                    if (childAt instanceof k) {
                        Context context = getContext();
                        int i7 = k.f3073v;
                        ((k) childAt).f(context);
                    }
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    public void setTabRippleColorResource(int i6) {
        setTabRippleColor(c2.a.p(getContext(), i6));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f16335s != colorStateList) {
            this.f16335s = colorStateList;
            ArrayList arrayList = this.f16327k;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                k kVar = ((h) arrayList.get(i6)).g;
                if (kVar != null) {
                    kVar.e();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(a aVar) {
        k(aVar, false);
    }

    public void setUnboundedRipple(boolean z5) {
        if (this.f16314O != z5) {
            this.f16314O = z5;
            int i6 = 0;
            while (true) {
                S2.g gVar = this.f16329m;
                if (i6 < gVar.getChildCount()) {
                    View childAt = gVar.getChildAt(i6);
                    if (childAt instanceof k) {
                        Context context = getContext();
                        int i7 = k.f3073v;
                        ((k) childAt).f(context);
                    }
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i6) {
        setUnboundedRipple(getResources().getBoolean(i6));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        if (getTabScrollRange() > 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i6) {
        b(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(S2.c cVar) {
        S2.c cVar2 = this.f16316Q;
        ArrayList arrayList = this.f16317R;
        if (cVar2 != null) {
            arrayList.remove(cVar2);
        }
        this.f16316Q = cVar;
        if (cVar == null || arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    public void setSelectedTabIndicator(int i6) {
        if (i6 != 0) {
            setSelectedTabIndicator(c2.a.q(getContext(), i6));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
