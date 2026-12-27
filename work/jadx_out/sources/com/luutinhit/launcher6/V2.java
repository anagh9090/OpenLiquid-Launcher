package com.luutinhit.launcher6;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import com.luutinhit.launcher6.leftpage.widgets.ClockWidget_2x2;
import com.luutinhit.launcher6.util.CustomIconView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import o3.ViewOnClickListenerC1988d;
import w3.AbstractC2180b;
import w3.C2194p;
import w3.C2203z;

/* loaded from: classes.dex */
public final class V2 extends ViewGroup {

    /* renamed from: M, reason: collision with root package name */
    public static final LinearInterpolator f17387M = new LinearInterpolator();

    /* renamed from: N, reason: collision with root package name */
    public static final PathInterpolator f17388N = new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f);

    /* renamed from: A, reason: collision with root package name */
    public ValueAnimator f17389A;

    /* renamed from: B, reason: collision with root package name */
    public View[] f17390B;

    /* renamed from: C, reason: collision with root package name */
    public float[] f17391C;

    /* renamed from: D, reason: collision with root package name */
    public float[] f17392D;

    /* renamed from: E, reason: collision with root package name */
    public float[] f17393E;

    /* renamed from: F, reason: collision with root package name */
    public float[] f17394F;

    /* renamed from: G, reason: collision with root package name */
    public boolean[] f17395G;

    /* renamed from: H, reason: collision with root package name */
    public int f17396H;

    /* renamed from: I, reason: collision with root package name */
    public int[] f17397I;

    /* renamed from: J, reason: collision with root package name */
    public int f17398J;

    /* renamed from: K, reason: collision with root package name */
    public int f17399K;

    /* renamed from: L, reason: collision with root package name */
    public int f17400L;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f17401k;

    /* renamed from: l, reason: collision with root package name */
    public final WallpaperManager f17402l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f17403m;

    /* renamed from: n, reason: collision with root package name */
    public int f17404n;

    /* renamed from: o, reason: collision with root package name */
    public int f17405o;

    /* renamed from: p, reason: collision with root package name */
    public int f17406p;

    /* renamed from: q, reason: collision with root package name */
    public int f17407q;

    /* renamed from: r, reason: collision with root package name */
    public int f17408r;

    /* renamed from: s, reason: collision with root package name */
    public int f17409s;

    /* renamed from: t, reason: collision with root package name */
    public final Launcher f17410t;

    /* renamed from: u, reason: collision with root package name */
    public final C1555b0 f17411u;

    /* renamed from: v, reason: collision with root package name */
    public Boolean f17412v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f17413w;

    /* renamed from: x, reason: collision with root package name */
    public final HashMap f17414x;

    /* renamed from: y, reason: collision with root package name */
    public final HashMap f17415y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f17416z;

    public V2(Context context) {
        super(context);
        this.f17401k = new int[2];
        this.f17412v = Boolean.FALSE;
        this.f17413w = false;
        this.f17414x = new HashMap();
        this.f17415y = new HashMap();
        this.f17416z = false;
        this.f17390B = new View[0];
        this.f17391C = new float[0];
        this.f17392D = new float[0];
        this.f17393E = new float[0];
        this.f17394F = new float[0];
        this.f17395G = new boolean[0];
        this.f17396H = 0;
        this.f17397I = new int[2];
        this.f17398J = 0;
        this.f17399K = 0;
        this.f17400L = 0;
        setClipChildren(false);
        setClipToPadding(false);
        Launcher launcher = (Launcher) context;
        this.f17410t = launcher;
        this.f17411u = launcher.getDeviceProfile();
        this.f17402l = WallpaperManager.getInstance(context);
    }

    public static void c(View view, ArrayList arrayList) {
        if (view != null) {
            if (view instanceof AppSuggestionsWidget) {
                ((AppSuggestionsWidget) view).L0(arrayList);
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    c(viewGroup.getChildAt(i6), arrayList);
                }
            }
        }
    }

    public static void n(View view) {
        if (view != null) {
            if (view instanceof AppSuggestionsWidget) {
                ((AppSuggestionsWidget) view).U0();
                return;
            }
            if (view instanceof ClockWidget_2x2) {
                C2194p c2194p = ((ClockWidget_2x2) view).f18595q;
                if (c2194p != null && c2194p.a()) {
                    c2194p.invalidateSelf();
                    return;
                }
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    n(viewGroup.getChildAt(i6));
                }
            }
        }
    }

    public static void s(View view, float f6) {
        if (view != null) {
            if (view instanceof AppSuggestionsWidget) {
                ((AppSuggestionsWidget) view).E0(f6);
                return;
            }
            if (view instanceof LiquidGlassView) {
                LiquidGlassView liquidGlassView = (LiquidGlassView) view;
                if (liquidGlassView.B()) {
                    liquidGlassView.b0();
                    return;
                }
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    s(viewGroup.getChildAt(i6), f6);
                }
            }
        }
    }

    private void setPivotsForZoom(View view) {
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight() / 2.0f);
    }

    public final void a() {
        this.f17412v = Boolean.FALSE;
        T2 t22 = new T2(this, 2);
        if (getMeasuredWidth() == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new U2(this, t22, 1));
        } else {
            t22.run();
        }
    }

    public final void b(ArrayList arrayList) {
        Bitmap bitmap;
        Bitmap bitmap2;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt instanceof BubbleTextView) {
                BubbleTextView bubbleTextView = (BubbleTextView) childAt;
                if (bubbleTextView.getIconView() != null) {
                    CustomIconView iconView = bubbleTextView.getIconView();
                    Drawable background = iconView.getBackground();
                    int i7 = CustomIconView.f19215C;
                    if ((background instanceof FastBitmapDrawable) && (bitmap2 = ((FastBitmapDrawable) background).f16797b) != null && !bitmap2.isRecycled()) {
                        arrayList.add(bitmap2);
                    }
                    Drawable drawable = iconView.getDrawable();
                    if ((drawable instanceof FastBitmapDrawable) && (bitmap = ((FastBitmapDrawable) drawable).f16797b) != null && !bitmap.isRecycled()) {
                        arrayList.add(bitmap);
                    }
                }
            } else if (childAt instanceof FolderIcon) {
                FolderIcon folderIcon = (FolderIcon) childAt;
                if (folderIcon.getFolder() != null) {
                    folderIcon.getFolder().L(arrayList);
                }
            } else if (childAt instanceof C1553a2) {
                c(childAt, arrayList);
            }
        }
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            getChildAt(i6).cancelLongPress();
        }
    }

    public final void d() {
        this.f17413w = false;
        for (int i6 = 0; i6 < this.f17396H; i6++) {
            View view = this.f17390B[i6];
            if (view != null) {
                if (this.f17395G[i6]) {
                    S1.e(0, view);
                    this.f17395G[i6] = false;
                }
                if (view.getTranslationX() != 0.0f) {
                    view.setTranslationX(0.0f);
                }
                if (view.getTranslationY() != 0.0f) {
                    view.setTranslationY(0.0f);
                }
                if (view.getScaleX() != 1.0f) {
                    view.setScaleX(1.0f);
                }
                if (view.getScaleY() != 1.0f) {
                    view.setScaleY(1.0f);
                }
                if (view.getAlpha() != 1.0f) {
                    view.setAlpha(1.0f);
                }
                this.f17390B[i6] = null;
            }
        }
        this.f17396H = 0;
        r(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f17406p == 0 && this.f17407q == 0) {
            int measuredWidth = getMeasuredWidth();
            C1555b0 c1555b0 = this.f17411u;
            this.f17406p = measuredWidth / c1555b0.f17796a.f18280d;
            this.f17407q = getMeasuredHeight() / c1555b0.f17796a.f18279c;
        }
    }

    public final View e(int i6, int i7) {
        int i8;
        try {
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                L l2 = (L) childAt.getLayoutParams();
                int i10 = l2.f17099a;
                if (i10 <= i6 && i6 < i10 + l2.f17103f && (i8 = l2.f17100b) <= i7 && i7 < i8 + l2.g) {
                    return childAt;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final boolean f() {
        if (this.f17416z && f3.z(getResources())) {
            return true;
        }
        return false;
    }

    public final void g(View view) {
        int i6 = this.f17404n;
        int i7 = this.f17405o;
        L l2 = (L) view.getLayoutParams();
        if (!l2.f17105i) {
            boolean z5 = view instanceof C1553a2;
            C1555b0 c1555b0 = this.f17411u;
            if (z5 && i7 > 0) {
                ((ViewGroup.MarginLayoutParams) l2).topMargin = Math.max(0, (i7 - c1555b0.f17776G) - c1555b0.f17778I);
            }
            l2.a(i6, i7, this.f17408r, f());
            if (!z5) {
                int i8 = (int) (c1555b0.f17827v / 2.0f);
                view.setPadding(i8, 0, i8, 0);
            }
        } else {
            l2.f17107k = 0;
            l2.f17108l = 0;
            ((ViewGroup.MarginLayoutParams) l2).width = getMeasuredWidth();
            ((ViewGroup.MarginLayoutParams) l2).height = getMeasuredHeight();
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) l2).width, 1073741824), View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) l2).height, 1073741824));
    }

    public int getCellContentHeight() {
        int i6;
        int measuredHeight = getMeasuredHeight();
        boolean z5 = this.f17403m;
        C1555b0 c1555b0 = this.f17411u;
        if (z5) {
            i6 = c1555b0.f17789T;
        } else {
            i6 = c1555b0.f17781L;
        }
        return Math.min(measuredHeight, i6);
    }

    public int getCellContentWidth() {
        int i6;
        int measuredHeight = getMeasuredHeight();
        boolean z5 = this.f17403m;
        C1555b0 c1555b0 = this.f17411u;
        if (z5) {
            i6 = c1555b0.f17788S;
        } else {
            i6 = c1555b0.f17780K;
        }
        return Math.min(measuredHeight, i6);
    }

    public final void h(View view) {
        BubbleTextView bubbleTextView;
        if ((Launcher.isUseLiquidGlass || w3.M.K() || com.luutinhit.launcher6.leftpage.widgets.r.f18955j) && view.isShown()) {
            if (!this.f17403m) {
                ViewParent parent = getParent();
                if (parent instanceof CellLayout) {
                    CellLayout cellLayout = (CellLayout) parent;
                    ViewParent parent2 = cellLayout.getParent();
                    if (parent2 instanceof Workspace) {
                        Workspace workspace = (Workspace) parent2;
                        int left = cellLayout.getLeft() - workspace.getScrollX();
                        if (cellLayout.getWidth() + left <= 0 || left >= workspace.getWidth()) {
                            return;
                        }
                    }
                }
            }
            if (view instanceof BubbleTextView) {
                ((BubbleTextView) view).a0();
                return;
            }
            if (view instanceof FolderIcon) {
                FolderIcon folderIcon = (FolderIcon) view;
                if (folderIcon.isShown()) {
                    if (Launcher.isUseLiquidGlass) {
                        folderIcon.a0();
                    } else if (folderIcon.f16900e1 && (bubbleTextView = folderIcon.f16892W0) != null) {
                        CustomIconView iconView = bubbleTextView.getIconView();
                        if (iconView.f19222r != null) {
                            iconView.c();
                        }
                    }
                    if (w3.M.K()) {
                        SparseArray sparseArray = BubbleTextView.f16569x1;
                        if (AbstractC2180b.q()) {
                            if (AbstractC2180b.q() || Math.abs(folderIcon.getRotation()) <= 0.001f) {
                                folderIcon.invalidate();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (view instanceof C1553a2) {
                C1553a2 c1553a2 = (C1553a2) view;
                if (c1553a2.isShown()) {
                    if (!c1553a2.f17559J) {
                        c1553a2.f17558I = C1553a2.b(c1553a2);
                        c1553a2.f17559J = true;
                    }
                    LiquidGlassView liquidGlassView = c1553a2.f17558I;
                    if (liquidGlassView instanceof D3.y) {
                        ((D3.y) liquidGlassView).k0();
                    } else if (liquidGlassView != null && liquidGlassView.B()) {
                        c1553a2.f17558I.a0();
                    }
                }
            }
        }
    }

    public final void i() {
        int i6 = 1;
        ValueAnimator valueAnimator = this.f17389A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f17389A = null;
        }
        if (this.f17396H <= 0) {
            d();
            return;
        }
        r(0.0f);
        for (int i7 = 0; i7 < this.f17396H; i7++) {
            View view = this.f17390B[i7];
            if (!this.f17395G[i7] && view != null && view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0 && view.getLayerType() == 0 && (!(view instanceof LiquidGlassView) || !((LiquidGlassView) view).B())) {
                S1.e(2, view);
                S1.d(view);
                this.f17395G[i7] = true;
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(620L);
        ofFloat.setInterpolator(f17387M);
        ofFloat.addUpdateListener(new C2(i6, this));
        ofFloat.addListener(new B0.l(13, this));
        this.f17389A = ofFloat;
        ofFloat.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if ((r2 instanceof com.luutinhit.launcher6.appslibrary.n) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        int i6;
        int i7;
        float f6;
        float f7;
        float f8;
        int i8;
        int i9;
        int i10;
        float f9;
        float f10;
        float f11;
        ValueAnimator valueAnimator = this.f17389A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f17389A = null;
        }
        int childCount = getChildCount();
        if (!this.f17403m && childCount != 0) {
            if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                if (!(childAt instanceof ViewOnClickListenerC1988d)) {
                }
            }
            if (this.f17390B.length < childCount) {
                this.f17390B = new View[childCount];
                this.f17391C = new float[childCount];
                this.f17392D = new float[childCount];
                this.f17393E = new float[childCount];
                this.f17394F = new float[childCount];
                this.f17395G = new boolean[childCount];
            }
            int i11 = 1;
            this.f17413w = true;
            int i12 = this.f17408r;
            C1555b0 c1555b0 = this.f17411u;
            if (i12 <= 0) {
                i12 = c1555b0.f17796a.f18280d;
            }
            int max = Math.max(1, i12);
            int i13 = this.f17409s;
            if (i13 <= 0) {
                i13 = c1555b0.f17796a.f18279c;
            }
            int max2 = Math.max(1, i13);
            if (getWidth() > 0) {
                i6 = getWidth();
            } else {
                int i14 = this.f17404n;
                if (i14 > 0) {
                    i6 = i14 * max;
                } else {
                    i6 = c1555b0.f17819n;
                }
            }
            float f12 = i6;
            if (getHeight() > 0) {
                f6 = getHeight();
            } else {
                int i15 = this.f17405o;
                if (i15 > 0) {
                    i7 = i15 * max2;
                } else {
                    i7 = c1555b0.f17820o;
                }
                f6 = i7;
            }
            float f13 = 0.5f;
            float max3 = Math.max(1.0f, f12 * 0.5f);
            float max4 = Math.max(1.0f, f6 * 0.5f);
            float f14 = f12 / max;
            float f15 = f6 / max2;
            int i16 = 0;
            int i17 = 0;
            while (i16 < childCount) {
                View childAt2 = getChildAt(i16);
                if ((!(childAt2 instanceof BubbleTextView) && !(childAt2 instanceof FolderIcon) && !(childAt2 instanceof C1553a2)) || childAt2.getVisibility() != 0) {
                    f9 = max4;
                } else {
                    if (childAt2.getWidth() > 0 && childAt2.getHeight() > 0) {
                        f7 = (childAt2.getWidth() * f13) + childAt2.getLeft();
                        f8 = (childAt2.getHeight() * f13) + childAt2.getTop();
                    } else {
                        ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                        if (layoutParams instanceof L) {
                            L l2 = (L) layoutParams;
                            int i18 = ((ViewGroup.MarginLayoutParams) l2).width;
                            if (i18 > 0 && (i8 = ((ViewGroup.MarginLayoutParams) l2).height) > 0) {
                                f7 = (i18 * 0.5f) + l2.f17107k;
                                f8 = (i8 * 0.5f) + l2.f17108l;
                            } else {
                                f7 = ((l2.f17103f * 0.5f) + l2.f17099a) * f14;
                                f8 = ((l2.g * 0.5f) + l2.f17100b) * f15;
                            }
                        } else {
                            f7 = max3;
                            f8 = max4;
                        }
                    }
                    ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                    if (layoutParams2 instanceof L) {
                        L l5 = (L) layoutParams2;
                        i10 = Math.max(i11, l5.f17103f);
                        i9 = Math.max(i11, l5.g);
                    } else {
                        Object tag = childAt2.getTag();
                        if (tag instanceof AbstractC1584i1) {
                            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) tag;
                            i10 = Math.max(i11, abstractC1584i1.f18363q);
                            i9 = Math.max(i11, abstractC1584i1.f18364r);
                        } else {
                            i9 = 1;
                            i10 = 1;
                        }
                    }
                    float f16 = f8 - max4;
                    f9 = max4;
                    float max5 = Math.max(0.0f, Math.min(1.0f, (((float) Math.hypot(r14 / max3, f16 / max4)) - 0.18f) / 0.92f));
                    float f17 = (1.3f * max5) + 1.05f;
                    float f18 = (f7 - max3) * f17;
                    float f19 = ((0.15f * max5) + f17) * f16;
                    if (i10 < 3 && i9 < 2) {
                        f10 = 1.47f * max5;
                        f11 = 1.18f;
                    } else {
                        f10 = 0.72f * max5;
                        f11 = 1.16f;
                    }
                    float f20 = f10 + f11;
                    this.f17390B[i17] = childAt2;
                    this.f17391C[i17] = f18;
                    this.f17392D[i17] = f19;
                    this.f17393E[i17] = f20;
                    this.f17394F[i17] = (max5 * 150.0f) / 620.0f;
                    this.f17395G[i17] = false;
                    i17++;
                    childAt2.setTranslationX(f18);
                    childAt2.setTranslationY(f19);
                    childAt2.setScaleX(f20);
                    childAt2.setScaleY(f20);
                    childAt2.setAlpha(0.0f);
                }
                i16++;
                max4 = f9;
                i11 = 1;
                f13 = 0.5f;
            }
            this.f17396H = i17;
            if (i17 == 0) {
                this.f17413w = false;
                return;
            }
            return;
        }
        this.f17413w = false;
        this.f17396H = 0;
    }

    public final float k(View view) {
        float f6;
        double random;
        if (view instanceof C1553a2) {
            f6 = view.getWidth();
            random = Math.random();
        } else {
            int i6 = this.f17406p;
            if (i6 == 0) {
                i6 = this.f17411u.f17780K;
            }
            f6 = i6;
            random = Math.random();
        }
        return ((((float) random) * 0.38f) + 0.3f) * f6;
    }

    public final float l(View view) {
        float f6;
        float random;
        float f7;
        if (view instanceof C1553a2) {
            f6 = view.getHeight();
            random = ((float) Math.random()) * 0.38f;
            f7 = 0.3f;
        } else {
            int i6 = this.f17407q;
            if (i6 == 0) {
                i6 = this.f17411u.f17781L;
            }
            f6 = i6;
            random = ((float) Math.random()) * 0.38f;
            f7 = 0.36f;
        }
        return (random + f7) * f6;
    }

    public final void m() {
        m3.u uVar;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt instanceof BubbleTextView) {
                ((BubbleTextView) childAt).q0();
            } else if (childAt instanceof FolderIcon) {
                FolderIcon folderIcon = (FolderIcon) childAt;
                if (folderIcon.getFolder() != null) {
                    folderIcon.getFolder().W();
                }
                if (!w3.M.K() && (uVar = folderIcon.f16904k1) != null) {
                    uVar.c();
                    folderIcon.f16904k1 = null;
                }
                folderIcon.postInvalidateOnAnimation();
            } else if (childAt instanceof C1553a2) {
                n(childAt);
            }
        }
    }

    public final void o(int i6, int i7, int i8, int i9) {
        this.f17404n = i6;
        this.f17405o = i7;
        this.f17408r = i8;
        this.f17409s = i9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        getMeasuredHeight();
        int[] iArr = this.f17401k;
        getLocationOnScreen(iArr);
        int[] iArr2 = this.f17397I;
        if (iArr2[0] != 0 && iArr2[1] != 0) {
            this.f17397I = iArr;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                L l2 = (L) childAt.getLayoutParams();
                int i11 = l2.f17107k;
                int i12 = l2.f17108l;
                childAt.layout(i11, i12, ((ViewGroup.MarginLayoutParams) l2).width + i11, ((ViewGroup.MarginLayoutParams) l2).height + i12);
                if (l2.f17109m) {
                    l2.f17109m = false;
                    this.f17402l.sendWallpaperCommand(getWindowToken(), "android.home.drop", (((ViewGroup.MarginLayoutParams) l2).width / 2) + iArr[0] + i11, (((ViewGroup.MarginLayoutParams) l2).height / 2) + iArr[1] + i12, 0, null);
                }
            }
        }
        int measuredWidth = getMeasuredWidth();
        C1555b0 c1555b0 = this.f17411u;
        this.f17406p = measuredWidth / c1555b0.f17796a.f18280d;
        this.f17407q = getMeasuredHeight() / c1555b0.f17796a.f18279c;
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        try {
            int childCount = getChildCount();
            setMeasuredDimension(View.MeasureSpec.getSize(i6), View.MeasureSpec.getSize(i7));
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() != 8) {
                    g(childAt);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0023, code lost:
    
        if (w3.AbstractC2180b.q() != false) goto L11;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onViewAdded(final View view) {
        float f6;
        float f7;
        final int i6 = 0;
        super.onViewAdded(view);
        boolean z5 = view instanceof FolderIcon;
        if (z5) {
            this.f17399K++;
        } else if (view instanceof LiquidGlassView) {
            if (view instanceof BubbleTextView) {
                SparseArray sparseArray = BubbleTextView.f16569x1;
            }
            this.f17400L++;
        }
        boolean z6 = view instanceof BubbleTextView;
        if (!z6 && !z5 && !(view instanceof C1553a2)) {
            return;
        }
        boolean z7 = view instanceof C1553a2;
        if (z7) {
            this.f17398J++;
        }
        if (Launcher.isUseLiquidGlass && !this.f17410t.isRuntimeRenderSupport && z5 && this.f17403m) {
            FolderIcon folderIcon = (FolderIcon) view;
            folderIcon.getClass();
            if (!Launcher.isUseLiquidGlass) {
                folderIcon.getIconView().setBackground(new C2203z());
            }
        }
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("pivotX", k(view), k(view));
        PropertyValuesHolder ofFloat2 = PropertyValuesHolder.ofFloat("pivotY", l(view), l(view));
        double random = Math.random();
        float f8 = 0.1f;
        if (z7) {
            f6 = 0.1f;
        } else {
            f6 = 0.6f;
        }
        float f9 = (float) (random * f6);
        float f10 = 6.0f;
        if (z7) {
            f7 = 6.0f;
        } else {
            f7 = 2.0f;
        }
        float f11 = ((3.1415927f / f7) * (-1.0f)) + f9;
        double random2 = Math.random();
        if (!z7) {
            f8 = 0.6f;
        }
        float f12 = (float) (f8 * random2);
        if (!z7) {
            f10 = 2.0f;
        }
        ObjectAnimator c6 = S1.c(view, ofFloat, ofFloat2, PropertyValuesHolder.ofFloat("rotation", f11, (3.1415927f / f10) + f12));
        c6.setDuration((long) ((Math.random() * 36.0d) + 113.0d));
        c6.setRepeatCount(-1);
        c6.setRepeatMode(2);
        c6.setInterpolator(new AccelerateDecelerateInterpolator());
        c6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.luutinhit.launcher6.S2

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ V2 f17338l;

            {
                this.f17338l = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i6) {
                    case 0:
                        this.f17338l.h(view);
                        return;
                    default:
                        this.f17338l.h(view);
                        return;
                }
            }
        });
        this.f17414x.put(view, c6);
        if (this.f17412v.booleanValue()) {
            c6.start();
            if (z6) {
                ((BubbleTextView) view).s0();
            }
            if (z7) {
                ((C1553a2) view).f();
            }
        }
        HashMap hashMap = this.f17415y;
        final int i7 = 1;
        ObjectAnimator c7 = S1.c(view, PropertyValuesHolder.ofFloat("pivotX", this.f17406p / 2.0f), PropertyValuesHolder.ofFloat("pivotY", this.f17407q / 2.0f), PropertyValuesHolder.ofFloat("rotation", 0.0f));
        c7.setDuration(100L);
        c7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.luutinhit.launcher6.S2

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ V2 f17338l;

            {
                this.f17338l = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i7) {
                    case 0:
                        this.f17338l.h(view);
                        return;
                    default:
                        this.f17338l.h(view);
                        return;
                }
            }
        });
        c7.addListener(new B0.k(5, this, view));
        hashMap.put(view, c7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x001f, code lost:
    
        if (w3.AbstractC2180b.q() != false) goto L13;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onViewRemoved(View view) {
        int i6;
        int i7;
        int i8 = 0;
        super.onViewRemoved(view);
        boolean z5 = view instanceof FolderIcon;
        if (z5 && (i7 = this.f17399K) > 0) {
            this.f17399K = i7 - 1;
        } else if (view instanceof LiquidGlassView) {
            if (view instanceof BubbleTextView) {
                SparseArray sparseArray = BubbleTextView.f16569x1;
            }
            int i9 = this.f17400L;
            if (i9 > 0) {
                this.f17400L = i9 - 1;
            }
        }
        if ((view instanceof BubbleTextView) || z5 || (view instanceof C1553a2)) {
            if ((view instanceof C1553a2) && (i6 = this.f17398J) > 0) {
                this.f17398J = i6 - 1;
            }
            boolean booleanValue = this.f17412v.booleanValue();
            HashMap hashMap = this.f17415y;
            HashMap hashMap2 = this.f17414x;
            if (booleanValue) {
                ValueAnimator valueAnimator = (ValueAnimator) hashMap2.get(view);
                if (valueAnimator != null) {
                    valueAnimator.end();
                }
                ValueAnimator valueAnimator2 = (ValueAnimator) hashMap.get(view);
                if (valueAnimator2 != null) {
                    valueAnimator2.start();
                }
            }
            hashMap2.remove(view);
            hashMap.remove(view);
            int i10 = 0;
            while (true) {
                if (i10 >= this.f17396H) {
                    break;
                }
                if (this.f17390B[i10] == view) {
                    if (this.f17395G[i10]) {
                        S1.e(0, view);
                        this.f17395G[i10] = false;
                    }
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setAlpha(1.0f);
                    this.f17390B[i10] = null;
                } else {
                    i10++;
                }
            }
        }
        postOnAnimationDelayed(new T2(this, i8), 168L);
    }

    public final void p() {
        this.f17412v = Boolean.TRUE;
        T2 t22 = new T2(this, 1);
        if (getMeasuredWidth() == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new U2(this, t22, 0));
        } else {
            t22.run();
        }
    }

    public final void q(View view) {
        if (view instanceof BubbleTextView) {
            ((BubbleTextView) view).s0();
        } else if (view instanceof C1553a2) {
            ((C1553a2) view).f();
        }
        HashMap hashMap = this.f17414x;
        if (hashMap.get(view) != null && !((ValueAnimator) hashMap.get(view)).isRunning()) {
            ((ValueAnimator) hashMap.get(view)).start();
        }
    }

    public final void r(float f6) {
        boolean z5;
        boolean z6 = Launcher.isUseLiquidGlass;
        boolean K5 = w3.M.K();
        boolean z7 = true;
        if (this.f17398J > 0 && (z6 || K5 || com.luutinhit.launcher6.leftpage.widgets.r.f18955j)) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f17400L <= 0 || (!z6 && !K5)) {
            z7 = false;
        }
        if (this.f17399K != 0 || z5 || z7) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt instanceof FolderIcon) {
                    ((FolderIcon) childAt).q0(f6);
                } else if (z5 && (childAt instanceof C1553a2)) {
                    s((C1553a2) childAt, f6);
                } else if (z7 && (childAt instanceof LiquidGlassView)) {
                    LiquidGlassView liquidGlassView = (LiquidGlassView) childAt;
                    if (liquidGlassView instanceof BubbleTextView) {
                        BubbleTextView bubbleTextView = (BubbleTextView) liquidGlassView;
                        if (f6 == 0.0f) {
                            bubbleTextView.v0();
                        } else {
                            bubbleTextView.u0();
                        }
                    } else if (liquidGlassView.B()) {
                        liquidGlassView.b0();
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (view != null && !isInTouchMode()) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            requestRectangleOnScreen(rect);
        }
    }

    @Override // android.view.ViewGroup
    public void setChildrenDrawingCacheEnabled(boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            childAt.setDrawingCacheEnabled(z5);
            if (!childAt.isHardwareAccelerated() && z5) {
                childAt.buildDrawingCache(true);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void setChildrenDrawnWithCacheEnabled(boolean z5) {
        super.setChildrenDrawnWithCacheEnabled(z5);
    }

    public void setIconTextColor(int i6) {
        try {
            for (View view : this.f17414x.keySet()) {
                Objects.toString(view);
                if (view instanceof BubbleTextView) {
                    ((BubbleTextView) view).setTextColor(i6);
                } else if (view instanceof FolderIcon) {
                    FolderIcon folderIcon = (FolderIcon) view;
                    folderIcon.setTextColor(i6);
                    Folder folder = folderIcon.f16888R0;
                    if (folder != null && folder.f16875u != null) {
                        for (int i7 = 0; i7 < folder.f16875u.getChildCount(); i7++) {
                            ((CellLayout) folder.f16875u.getChildAt(i7)).getShortcutsAndWidgets().setIconTextColor(i6);
                        }
                    }
                } else if (view instanceof C1553a2) {
                    ((C1553a2) view).setTextColor(i6);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void setInvertIfRtl(boolean z5) {
        this.f17416z = z5;
    }

    public void setIsHotseat(boolean z5) {
        this.f17403m = z5;
    }

    public void setIsShaking(boolean z5) {
        this.f17412v = Boolean.valueOf(z5);
    }

    public void setupLp(L l2) {
        l2.a(this.f17404n, this.f17405o, this.f17408r, f());
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
