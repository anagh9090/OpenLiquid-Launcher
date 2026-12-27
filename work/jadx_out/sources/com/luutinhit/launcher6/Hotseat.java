package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import l3.C1893f;
import l3.SharedPreferencesOnSharedPreferenceChangeListenerC1888a;

/* loaded from: classes.dex */
public class Hotseat extends LiquidGlassView implements X2, InterfaceC1564d1 {

    /* renamed from: i1, reason: collision with root package name */
    public static final PathInterpolator f17031i1 = new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f);

    /* renamed from: P0, reason: collision with root package name */
    public final RectF f17032P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final Rect f17033Q0;

    /* renamed from: R0, reason: collision with root package name */
    public boolean f17034R0;

    /* renamed from: S0, reason: collision with root package name */
    public final C1555b0 f17035S0;

    /* renamed from: T0, reason: collision with root package name */
    public CellLayout f17036T0;
    public final Launcher U0;

    /* renamed from: V0, reason: collision with root package name */
    public boolean f17037V0;

    /* renamed from: W0, reason: collision with root package name */
    public boolean f17038W0;

    /* renamed from: X0, reason: collision with root package name */
    public boolean f17039X0;

    /* renamed from: Y0, reason: collision with root package name */
    public int f17040Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public SharedPreferencesOnSharedPreferenceChangeListenerC1888a f17041Z0;

    /* renamed from: a1, reason: collision with root package name */
    public final Rect f17042a1;

    /* renamed from: b1, reason: collision with root package name */
    public final int f17043b1;

    /* renamed from: c1, reason: collision with root package name */
    public final float f17044c1;

    /* renamed from: d1, reason: collision with root package name */
    public int f17045d1;

    /* renamed from: e1, reason: collision with root package name */
    public float f17046e1;

    /* renamed from: f1, reason: collision with root package name */
    public float f17047f1;

    /* renamed from: g1, reason: collision with root package name */
    public ValueAnimator f17048g1;
    public boolean h1;

    public Hotseat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f17032P0 = new RectF();
        this.f17033Q0 = new Rect();
        this.f17034R0 = false;
        this.f17039X0 = false;
        this.f17042a1 = new Rect();
        this.f17046e1 = -1.0f;
        this.f17047f1 = -1.0f;
        this.h1 = false;
        Launcher launcher = (Launcher) context;
        this.U0 = launcher;
        C1555b0 deviceProfile = launcher.getDeviceProfile();
        this.f17035S0 = deviceProfile;
        this.f17043b1 = deviceProfile.e();
        this.f17037V0 = launcher.getTinyDB().b("iphone_8_style");
        this.f17038W0 = w3.P.f24692b.f24680f;
        float dimension = getResources().getDimension(R.dimen.icon_glass_stroke_width);
        this.f17044c1 = dimension;
        float o02 = o0();
        if (this.f17038W0) {
            super.setVisibility(8);
            setGlassEnabled(false);
            return;
        }
        if (l0()) {
            if (this.f17037V0) {
                setCornerRadius(0.0f);
            } else {
                setCornerRadiusFraction(0.8f);
            }
            setRefractionHeightFraction(0.22f);
            setRefractionAmountFraction(0.24f);
            setStrokeWidthPx(dimension);
            setHighlightAngle(w3.P.f24693c);
            if (launcher.getLiquidGlassBackdropManager() != null) {
                setBackdropManager(launcher.getLiquidGlassBackdropManager());
                return;
            }
            return;
        }
        setGlassEnabled(false);
        if (launcher.getBlurWallpaperProvider() != null) {
            C1893f blurWallpaperProvider = launcher.getBlurWallpaperProvider();
            blurWallpaperProvider.getClass();
            this.f17041Z0 = new SharedPreferencesOnSharedPreferenceChangeListenerC1888a(blurWallpaperProvider, o02, 1);
        }
    }

    public static boolean l0() {
        if (Launcher.isUseLiquidGlass && w3.P.f24692b.f24683j == 0) {
            return true;
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.X2
    public final void D(View view, Bundle bundle) {
        bundle.putString("container", "hotseat");
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        RectF rectF = this.f17032P0;
        if (rectF.isEmpty()) {
            return getHeight();
        }
        return (int) rectF.height();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        RectF rectF = this.f17032P0;
        if (rectF.isEmpty()) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        RectF rectF = this.f17032P0;
        if (rectF.isEmpty()) {
            return 0.0f;
        }
        return rectF.top;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        RectF rectF = this.f17032P0;
        if (rectF.isEmpty()) {
            return getWidth();
        }
        return (int) rectF.width();
    }

    public int getInsetBottom() {
        return this.f17033Q0.bottom;
    }

    public CellLayout getLayout() {
        this.f17036T0.getShortcutsAndWidgets().getChildCount();
        return this.f17036T0;
    }

    public V2 getShortcutsAndWidgets() {
        return this.f17036T0.getShortcutsAndWidgets();
    }

    public final void i0() {
        View pageIndicator;
        boolean z5;
        C1555b0 c1555b0 = this.f17035S0;
        if (c1555b0 != null) {
            Rect rect = this.f17033Q0;
            int b2 = c1555b0.b(rect.bottom);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                int i6 = layoutParams2.leftMargin;
                int i7 = rect.left;
                if (i6 != i7 || layoutParams2.topMargin != rect.top || layoutParams2.rightMargin != rect.right || layoutParams2.bottomMargin != b2) {
                    layoutParams2.leftMargin = i7;
                    layoutParams2.topMargin = rect.top;
                    layoutParams2.rightMargin = rect.right;
                    layoutParams2.bottomMargin = b2;
                    this.f17034R0 = true;
                    setLayoutParams(layoutParams2);
                }
            }
            Launcher launcher = this.U0;
            if (launcher != null && c1555b0 != null && (pageIndicator = launcher.getPageIndicator()) != null) {
                ViewGroup.LayoutParams layoutParams3 = pageIndicator.getLayoutParams();
                if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                    if ((layoutParams4 instanceof C1552a1) && !((C1552a1) layoutParams4).f17549a) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        ((C1552a1) layoutParams4).f17549a = true;
                    }
                    int d6 = c1555b0.d(b2);
                    if (z5 || layoutParams4.bottomMargin != d6) {
                        layoutParams4.bottomMargin = d6;
                        pageIndicator.setLayoutParams(layoutParams4);
                    }
                }
            }
        }
    }

    public final float j0() {
        int i6;
        int i7;
        Object parent = getParent();
        if (parent instanceof View) {
            i6 = ((View) parent).getHeight();
        } else {
            i6 = 0;
        }
        if (i6 <= 0) {
            i6 = this.f17043b1;
        }
        if (getTop() > 0) {
            i7 = getTop();
        } else {
            i7 = this.f17045d1;
        }
        if (i7 > 0 && i6 > i7) {
            return i6 - i7;
        }
        int height = getHeight();
        if (height > 0) {
            return height;
        }
        if (this.f17035S0 != null) {
            return r0.f17793X * 2.0f;
        }
        return 400.0f;
    }

    public final void k0() {
        this.f17039X0 = false;
        if (this.h1) {
            S1.e(0, this);
            this.h1 = false;
        }
        if (getTranslationY() != 0.0f) {
            setTranslationY(0.0f);
        }
        if (getAlpha() != 1.0f) {
            setAlpha(1.0f);
        }
        n0();
    }

    public final void m0() {
        float j02;
        int i6 = 1;
        ValueAnimator valueAnimator = this.f17048g1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f17048g1 = null;
        }
        if (getTranslationY() != 0.0f) {
            j02 = getTranslationY();
        } else {
            j02 = j0();
        }
        n0();
        if (!Launcher.isUseLiquidGlass && !this.h1 && getLayerType() == 0 && isAttachedToWindow() && getWidth() > 0 && getHeight() > 0) {
            S1.e(2, this);
            S1.d(this);
            this.h1 = true;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setStartDelay(100L);
        ofFloat.setDuration(520L);
        ofFloat.setInterpolator(f17031i1);
        ofFloat.addUpdateListener(new r(this, j02, i6));
        ofFloat.addListener(new B0.l(9, this));
        this.f17048g1 = ofFloat;
        ofFloat.start();
    }

    public final void n0() {
        if (Launcher.isUseLiquidGlass) {
            b0();
        }
        CellLayout cellLayout = this.f17036T0;
        if (cellLayout != null && cellLayout.getShortcutsAndWidgets() != null) {
            this.f17036T0.getShortcutsAndWidgets().r(0.0f);
        }
    }

    public final float o0() {
        float width;
        float height;
        if (this.f17037V0) {
            return 0.0f;
        }
        RectF rectF = this.f17032P0;
        if (!rectF.isEmpty()) {
            width = rectF.width();
        } else {
            width = getWidth();
        }
        if (!rectF.isEmpty()) {
            height = rectF.height();
        } else {
            height = getHeight();
        }
        if (width > 0.0f && height > 0.0f) {
            return Math.min(width, height) * 0.5f * 0.8f;
        }
        return getResources().getDimensionPixelSize(R.dimen.hotseat_background_corner);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Launcher launcher;
        super.onAttachedToWindow();
        if (!this.f17038W0 && l0() && getBackdropManager() == null && (launcher = this.U0) != null) {
            setBackdropManager(launcher.getLiquidGlassBackdropManager());
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        Launcher launcher;
        super.onFinishInflate();
        C1555b0 c1555b0 = this.f17035S0;
        this.f17040Y0 = c1555b0.f17796a.f18286l;
        CellLayout cellLayout = (CellLayout) findViewById(R.id.layout);
        this.f17036T0 = cellLayout;
        cellLayout.H(c1555b0.f17796a.f18285k, 1);
        this.f17036T0.setIsHotseat(true);
        int i6 = c1555b0.f17775F;
        if (i6 <= 0) {
            i6 = c1555b0.f17774E;
        }
        this.f17036T0.setPadding(i6, 0, i6, 0);
        if (!this.f17038W0 && l0() && (launcher = this.U0) != null && launcher.getLiquidGlassBackdropManager() != null) {
            setBackdropManager(launcher.getLiquidGlassBackdropManager());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.U0.getWorkspace().A1();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        float f6;
        Launcher launcher;
        CellLayout cellLayout;
        super.onLayout(z5, i6, i7, i8, i9);
        int width = getWidth();
        int height = getHeight();
        if ((z5 || this.f17034R0 || (!this.f17037V0 && this.f17032P0.isEmpty())) && width > 0 && height > 0) {
            try {
                this.f17034R0 = false;
                this.f17045d1 = i7;
                q0(width, height);
                if (l0()) {
                    setClipBounds(null);
                    G();
                } else {
                    this.f17042a1.set(0, 0, width, height);
                    setClipBounds(this.f17042a1);
                    float o02 = o0();
                    if (this.f17041Z0 == null && (launcher = this.U0) != null && launcher.getBlurWallpaperProvider() != null) {
                        C1893f blurWallpaperProvider = this.U0.getBlurWallpaperProvider();
                        blurWallpaperProvider.getClass();
                        this.f17041Z0 = new SharedPreferencesOnSharedPreferenceChangeListenerC1888a(blurWallpaperProvider, o02, 1);
                    }
                    SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = this.f17041Z0;
                    if (sharedPreferencesOnSharedPreferenceChangeListenerC1888a != null) {
                        float max = Math.max(0.0f, o02);
                        if (Math.abs(sharedPreferencesOnSharedPreferenceChangeListenerC1888a.f22290q - max) > 0.25f) {
                            sharedPreferencesOnSharedPreferenceChangeListenerC1888a.f22290q = max;
                            sharedPreferencesOnSharedPreferenceChangeListenerC1888a.invalidateSelf();
                        }
                        if (this.f17032P0.isEmpty()) {
                            f6 = 0.0f;
                        } else {
                            f6 = this.f17032P0.left;
                        }
                        this.f17046e1 = f6;
                        float f7 = i7;
                        this.f17047f1 = f7;
                        this.f17041Z0.c(this.f17032P0);
                        this.f17041Z0.e(this.f17046e1);
                        this.f17041Z0.f(f7);
                        setBackground(this.f17041Z0);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        if ((Launcher.isUseLiquidGlass || w3.M.K()) && (cellLayout = this.f17036T0) != null && cellLayout.getShortcutsAndWidgets() != null) {
            this.f17036T0.getShortcutsAndWidgets().r(0.0f);
        }
    }

    public final void p0() {
        int i6;
        Launcher launcher;
        if (this.f17038W0) {
            return;
        }
        q0(getWidth(), getHeight());
        float f6 = 0.0f;
        if (l0()) {
            setBackground(null);
            setClipBounds(null);
            if (this.f17037V0) {
                setCornerRadius(0.0f);
            } else {
                setCornerRadiusFraction(0.8f);
            }
            setRefractionHeightFraction(0.22f);
            setRefractionAmountFraction(0.24f);
            setStrokeWidthPx(this.f17044c1);
            setHighlightAngle(w3.P.f24693c);
            setGlassEnabled(true);
            Launcher launcher2 = this.U0;
            if (launcher2 != null && launcher2.getLiquidGlassBackdropManager() != null) {
                setBackdropManager(this.U0.getLiquidGlassBackdropManager());
            }
            G();
        } else {
            setGlassEnabled(false);
            float o02 = o0();
            if (this.f17041Z0 == null && (launcher = this.U0) != null && launcher.getBlurWallpaperProvider() != null) {
                C1893f blurWallpaperProvider = this.U0.getBlurWallpaperProvider();
                blurWallpaperProvider.getClass();
                this.f17041Z0 = new SharedPreferencesOnSharedPreferenceChangeListenerC1888a(blurWallpaperProvider, o02, 1);
            }
            SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = this.f17041Z0;
            if (sharedPreferencesOnSharedPreferenceChangeListenerC1888a != null) {
                float max = Math.max(0.0f, o02);
                if (Math.abs(sharedPreferencesOnSharedPreferenceChangeListenerC1888a.f22290q - max) > 0.25f) {
                    sharedPreferencesOnSharedPreferenceChangeListenerC1888a.f22290q = max;
                    sharedPreferencesOnSharedPreferenceChangeListenerC1888a.invalidateSelf();
                }
                this.f17041Z0.c(this.f17032P0);
                if (!this.f17032P0.isEmpty()) {
                    f6 = this.f17032P0.left;
                }
                this.f17046e1 = f6;
                this.f17041Z0.e(f6);
                if (getTop() > 0) {
                    i6 = getTop();
                } else {
                    i6 = this.f17045d1;
                }
                if (i6 > 0) {
                    float f7 = i6;
                    this.f17047f1 = f7;
                    this.f17041Z0.f(f7);
                }
                setBackground(this.f17041Z0);
                this.f17041Z0.invalidateSelf();
            }
        }
        invalidate();
    }

    public final void q0(int i6, int i7) {
        boolean z5 = this.f17037V0;
        RectF rectF = this.f17032P0;
        if (z5) {
            rectF.setEmpty();
            return;
        }
        if (i6 > 0 && i7 > 0) {
            C1555b0 c1555b0 = this.f17035S0;
            int i8 = c1555b0.f17775F;
            if (i8 <= 0) {
                i8 = c1555b0.f17774E;
            }
            float max = Math.max(0.0f, i8 - c1555b0.f17794Y);
            rectF.set(max, 0.0f, Math.max(max, i6 - max), i7);
        }
    }

    public void setDockHidden(boolean z5) {
        if (this.f17038W0 == z5) {
            return;
        }
        this.f17038W0 = z5;
        if (z5) {
            super.setVisibility(8);
            setGlassEnabled(false);
            i0();
        } else {
            super.setVisibility(0);
            this.f17034R0 = true;
            i0();
            p0();
        }
        requestLayout();
        invalidate();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        Rect rect2 = this.f17033Q0;
        if (rect != null) {
            rect2.set(rect);
        } else {
            rect2.setEmpty();
        }
        i0();
    }

    public void setIphone8Style(boolean z5) {
        this.f17035S0.f17795Z = z5;
        if (this.f17037V0 == z5) {
            i0();
            return;
        }
        this.f17037V0 = z5;
        this.f17034R0 = true;
        q0(getWidth(), getHeight());
        i0();
        p0();
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17036T0.setOnLongClickListener(onLongClickListener);
    }

    @Override // android.view.View
    public void setTranslationX(float f6) {
        CellLayout cellLayout;
        super.setTranslationX(f6);
        SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = this.f17041Z0;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC1888a != null) {
            sharedPreferencesOnSharedPreferenceChangeListenerC1888a.e(this.f17046e1 + f6);
        }
        if (Launcher.isUseLiquidGlass) {
            b0();
        }
        if ((Launcher.isUseLiquidGlass || w3.M.K()) && (cellLayout = this.f17036T0) != null && cellLayout.getShortcutsAndWidgets() != null) {
            this.f17036T0.getShortcutsAndWidgets().r(f6);
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f6) {
        CellLayout cellLayout;
        super.setTranslationY(f6);
        SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = this.f17041Z0;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC1888a != null) {
            float f7 = this.f17047f1;
            if (f7 >= 0.0f) {
                sharedPreferencesOnSharedPreferenceChangeListenerC1888a.f(f7 + f6);
            }
        }
        if (!this.f17039X0) {
            if (Launcher.isUseLiquidGlass) {
                b0();
            }
            if ((Launcher.isUseLiquidGlass || w3.M.K()) && (cellLayout = this.f17036T0) != null && cellLayout.getShortcutsAndWidgets() != null) {
                this.f17036T0.getShortcutsAndWidgets().r(f6);
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (this.f17038W0) {
            i6 = 8;
        }
        super.setVisibility(i6);
    }
}
