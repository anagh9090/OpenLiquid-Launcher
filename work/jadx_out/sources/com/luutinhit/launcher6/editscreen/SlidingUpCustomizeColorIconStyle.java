package com.luutinhit.launcher6.editscreen;

import A3.f;
import B3.q;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.PathInterpolator;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.FastBitmapDrawable;
import com.luutinhit.launcher6.InterfaceC1564d1;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.CustomizeDarkModeSwitchView;
import com.luutinhit.launcher6.editscreen.SlidingUpCustomizeColorIconStyle;
import com.luutinhit.launcher6.ioslauncher.j;
import com.luutinhit.launcher6.leftpage.widgets.r;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.customui.ColorSeekBar;
import e5.b;
import m3.C1963k;
import m3.InterfaceC1961i;
import n3.k;
import n3.m;
import n3.o;
import n3.p;
import w3.AbstractC2180b;
import w3.C2179a;
import w3.M;
import w3.P;

/* loaded from: classes.dex */
public class SlidingUpCustomizeColorIconStyle extends f implements InterfaceC1564d1, InterfaceC1961i {

    /* renamed from: H0, reason: collision with root package name */
    public static final PathInterpolator f18156H0 = new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f);

    /* renamed from: A0, reason: collision with root package name */
    public boolean f18157A0;

    /* renamed from: B0, reason: collision with root package name */
    public boolean f18158B0;

    /* renamed from: C0, reason: collision with root package name */
    public boolean f18159C0;

    /* renamed from: D0, reason: collision with root package name */
    public boolean f18160D0;

    /* renamed from: E0, reason: collision with root package name */
    public ValueAnimator f18161E0;

    /* renamed from: F0, reason: collision with root package name */
    public C1963k f18162F0;

    /* renamed from: G0, reason: collision with root package name */
    public final k f18163G0;

    /* renamed from: V, reason: collision with root package name */
    public final Launcher f18164V;

    /* renamed from: W, reason: collision with root package name */
    public final int[] f18165W;

    /* renamed from: a0, reason: collision with root package name */
    public final int[] f18166a0;

    /* renamed from: b0, reason: collision with root package name */
    public CustomizeGlassCardView f18167b0;

    /* renamed from: c0, reason: collision with root package name */
    public TextViewCustomFont f18168c0;

    /* renamed from: d0, reason: collision with root package name */
    public CustomizeOptionTileView f18169d0;

    /* renamed from: e0, reason: collision with root package name */
    public CustomizeOptionTileView f18170e0;
    public CustomizeOptionTileView f0;

    /* renamed from: g0, reason: collision with root package name */
    public CustomizeOptionTileView f18171g0;

    /* renamed from: h0, reason: collision with root package name */
    public CustomizeDarkModeSwitchView f18172h0;

    /* renamed from: i0, reason: collision with root package name */
    public ColorSeekBar f18173i0;

    /* renamed from: j0, reason: collision with root package name */
    public Bitmap f18174j0;

    /* renamed from: k0, reason: collision with root package name */
    public Bitmap f18175k0;

    /* renamed from: l0, reason: collision with root package name */
    public Bitmap f18176l0;

    /* renamed from: m0, reason: collision with root package name */
    public Bitmap f18177m0;

    /* renamed from: n0, reason: collision with root package name */
    public Bitmap f18178n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f18179o0;

    /* renamed from: p0, reason: collision with root package name */
    public Canvas f18180p0;

    /* renamed from: q0, reason: collision with root package name */
    public final Paint f18181q0;

    /* renamed from: r0, reason: collision with root package name */
    public final Rect f18182r0;

    /* renamed from: s0, reason: collision with root package name */
    public int f18183s0;

    /* renamed from: t0, reason: collision with root package name */
    public GradientDrawable f18184t0;

    /* renamed from: u0, reason: collision with root package name */
    public int f18185u0;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f18186v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f18187w0;

    /* renamed from: x0, reason: collision with root package name */
    public int f18188x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f18189y0;

    /* renamed from: z0, reason: collision with root package name */
    public boolean f18190z0;

    public SlidingUpCustomizeColorIconStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Launcher launcher;
        this.f18165W = new int[2];
        this.f18166a0 = new int[2];
        this.f18179o0 = false;
        this.f18181q0 = new Paint(3);
        this.f18182r0 = new Rect();
        this.f18183s0 = 0;
        this.f18185u0 = 1;
        this.f18186v0 = false;
        this.f18187w0 = -10508056;
        this.f18188x0 = 148;
        this.f18189y0 = 88;
        this.f18190z0 = false;
        this.f18157A0 = false;
        this.f18158B0 = false;
        this.f18159C0 = false;
        this.f18160D0 = false;
        this.f18163G0 = new k(this, 0);
        if (context instanceof Launcher) {
            launcher = (Launcher) context;
        } else {
            launcher = null;
        }
        this.f18164V = launcher;
    }

    private void setExtraPanelImmediate(int i6) {
        boolean z5;
        int i7;
        float f6;
        x();
        if (this.f18167b0 == null) {
            return;
        }
        int i8 = 0;
        boolean z6 = true;
        if (i6 == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i6 != 2) {
            z6 = false;
        }
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView = this.f18172h0;
        float f7 = 0.0f;
        int i9 = 4;
        if (customizeDarkModeSwitchView != null) {
            if (z5) {
                i7 = 0;
            } else {
                i7 = 4;
            }
            customizeDarkModeSwitchView.setVisibility(i7);
            this.f18172h0.setEnabled(z5);
            CustomizeDarkModeSwitchView customizeDarkModeSwitchView2 = this.f18172h0;
            if (z5) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            customizeDarkModeSwitchView2.setAlpha(f6);
        }
        ColorSeekBar colorSeekBar = this.f18173i0;
        if (colorSeekBar != null) {
            if (z6) {
                i9 = 0;
            }
            colorSeekBar.setVisibility(i9);
            this.f18173i0.setEnabled(z6);
            ColorSeekBar colorSeekBar2 = this.f18173i0;
            if (z6) {
                f7 = 1.0f;
            }
            colorSeekBar2.setAlpha(f7);
        }
        CustomizeGlassCardView customizeGlassCardView = this.f18167b0;
        if (customizeGlassCardView != null) {
            if (i6 == 2) {
                i8 = customizeGlassCardView.getSeekBarTargetRevealHeightPx();
            } else if (i6 == 0) {
                i8 = customizeGlassCardView.getSwitchTargetRevealHeightPx();
            }
        }
        customizeGlassCardView.setExtraRevealHeightPx(i8);
        H(getCurrentSlideOffset());
    }

    public final void A() {
        View[] viewArr;
        if (this.f18158B0) {
            this.f18158B0 = false;
        } else {
            Launcher launcher = this.f18164V;
            if (launcher != null) {
                M.l(launcher);
                this.f18190z0 = this.f18164V.isDarkMode;
            }
            E();
            G();
            v();
            w(false);
            setExtraPanelImmediate(this.f18185u0);
            I(false);
        }
        H(getCurrentSlideOffset());
        if (this.f18164V != null && M.u() != 0) {
            this.f18164V.prewarmVisibleScreenDarkIconsAsync();
        }
        if (this.f18164V != null && Launcher.isUseLiquidGlass && this.f18167b0 != null) {
            if (P.f()) {
                this.f18167b0.setBackdropManager(null);
                Bitmap blurGlassWallpaper = this.f18164V.getBlurGlassWallpaper();
                if (this.f18164V.getEditMenu() != null) {
                    viewArr = new View[]{this, this.f18164V.getEditMenu()};
                } else {
                    viewArr = new View[]{this};
                }
                C1963k c1963k = this.f18162F0;
                if (c1963k == null) {
                    this.f18162F0 = new C1963k(this.f18167b0, this.f18164V.getDragLayer(), blurGlassWallpaper, viewArr);
                } else {
                    c1963k.f22881i = blurGlassWallpaper;
                }
                this.f18162F0.c();
                return;
            }
            C1963k c1963k2 = this.f18162F0;
            if (c1963k2 != null) {
                c1963k2.a();
                this.f18162F0 = null;
            }
            if (this.f18164V.getLiquidGlassBackdropManager() != null) {
                this.f18167b0.setBackdropManager(this.f18164V.getLiquidGlassBackdropManager());
            }
        }
    }

    public final void B() {
        Bitmap bitmap = this.f18174j0;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f18174j0.recycle();
        }
        this.f18174j0 = null;
        Bitmap bitmap2 = this.f18175k0;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f18175k0.recycle();
        }
        this.f18175k0 = null;
        Bitmap bitmap3 = this.f18176l0;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            this.f18176l0.recycle();
        }
        this.f18176l0 = null;
        Bitmap bitmap4 = this.f18177m0;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            this.f18177m0.recycle();
        }
        this.f18177m0 = null;
        this.f18180p0 = null;
        Bitmap bitmap5 = this.f18178n0;
        if (bitmap5 != null && !bitmap5.isRecycled()) {
            this.f18178n0.recycle();
        }
        this.f18178n0 = null;
    }

    public final Bitmap C(int i6, int i7) {
        if (i7 > 0) {
            try {
                Drawable drawable = getContext().getDrawable(i6);
                if (drawable != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float f6 = i7;
                    Path e = j.e(f6, f6);
                    if (e != null) {
                        canvas.clipPath(e);
                    }
                    int round = Math.round(getResources().getDisplayMetrics().density * 3.0f);
                    int i8 = -round;
                    int i9 = i7 + round;
                    drawable.setBounds(i8, i8, i9, i9);
                    drawable.draw(canvas);
                    canvas.setBitmap(null);
                    return createBitmap;
                }
            } catch (Throwable th) {
                th.getMessage();
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(int i6) {
        boolean z5;
        int i7;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        CustomizeGlassCardView customizeGlassCardView;
        Launcher launcher;
        boolean z10;
        boolean z11;
        final int switchTargetRevealHeightPx;
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView;
        final float f6;
        final float f7;
        final float f8;
        ColorSeekBar colorSeekBar;
        float f9;
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView2;
        ColorSeekBar colorSeekBar2;
        final SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this;
        if (slidingUpCustomizeColorIconStyle.f18185u0 != i6) {
            z5 = true;
        } else {
            z5 = false;
        }
        int u4 = M.u();
        slidingUpCustomizeColorIconStyle.f18185u0 = i6;
        if (i6 == 2) {
            ColorSeekBar colorSeekBar3 = slidingUpCustomizeColorIconStyle.f18173i0;
            if (colorSeekBar3 != null) {
                slidingUpCustomizeColorIconStyle.f18187w0 = colorSeekBar3.getColorWhite();
                slidingUpCustomizeColorIconStyle.f18188x0 = slidingUpCustomizeColorIconStyle.f18173i0.getColorBarPosition();
                slidingUpCustomizeColorIconStyle.f18189y0 = slidingUpCustomizeColorIconStyle.f18173i0.getAlphaBarPosition();
            }
        } else if (i6 == 0 && slidingUpCustomizeColorIconStyle.f18186v0) {
            M.Q(slidingUpCustomizeColorIconStyle.f18164V);
        }
        CustomizeGlassCardView customizeGlassCardView2 = slidingUpCustomizeColorIconStyle.f18167b0;
        if (customizeGlassCardView2 != null) {
            if (i6 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (i6 == 2) {
                z11 = true;
            } else {
                z11 = false;
            }
            final int extraRevealHeightPx = customizeGlassCardView2.getExtraRevealHeightPx();
            CustomizeGlassCardView customizeGlassCardView3 = slidingUpCustomizeColorIconStyle.f18167b0;
            if (customizeGlassCardView3 != null) {
                if (i6 == 2) {
                    switchTargetRevealHeightPx = customizeGlassCardView3.getSeekBarTargetRevealHeightPx();
                } else if (i6 == 0) {
                    switchTargetRevealHeightPx = customizeGlassCardView3.getSwitchTargetRevealHeightPx();
                }
                customizeDarkModeSwitchView = slidingUpCustomizeColorIconStyle.f18172h0;
                f6 = 0.0f;
                if (customizeDarkModeSwitchView == null && customizeDarkModeSwitchView.getVisibility() == 0) {
                    f7 = slidingUpCustomizeColorIconStyle.f18172h0.getAlpha();
                } else {
                    f7 = 0.0f;
                }
                if (z10) {
                    f6 = 1.0f;
                }
                f8 = 0.0f;
                colorSeekBar = slidingUpCustomizeColorIconStyle.f18173i0;
                if (colorSeekBar == null && colorSeekBar.getVisibility() == 0) {
                    f9 = slidingUpCustomizeColorIconStyle.f18173i0.getAlpha();
                } else {
                    f9 = 0.0f;
                }
                if (z11) {
                    f8 = 1.0f;
                }
                if (extraRevealHeightPx != switchTargetRevealHeightPx && Math.abs(f7 - f6) < 0.001f && Math.abs(f9 - f8) < 0.001f && slidingUpCustomizeColorIconStyle.f18161E0 == null) {
                    setExtraPanelImmediate(i6);
                } else {
                    slidingUpCustomizeColorIconStyle.x();
                    customizeDarkModeSwitchView2 = slidingUpCustomizeColorIconStyle.f18172h0;
                    if (customizeDarkModeSwitchView2 != null) {
                        if (z10 || f7 > 0.01f) {
                            customizeDarkModeSwitchView2.setVisibility(0);
                        }
                        slidingUpCustomizeColorIconStyle.f18172h0.setEnabled(z10);
                    }
                    colorSeekBar2 = slidingUpCustomizeColorIconStyle.f18173i0;
                    if (colorSeekBar2 != null) {
                        if (z11 || f9 > 0.01f) {
                            colorSeekBar2.setVisibility(0);
                        }
                        slidingUpCustomizeColorIconStyle.f18173i0.setEnabled(z11);
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.setDuration(369L);
                    ofFloat.setInterpolator(f18156H0);
                    final float f10 = f9;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n3.n
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            PathInterpolator pathInterpolator = SlidingUpCustomizeColorIconStyle.f18156H0;
                            SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle2 = SlidingUpCustomizeColorIconStyle.this;
                            slidingUpCustomizeColorIconStyle2.getClass();
                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            slidingUpCustomizeColorIconStyle2.f18167b0.setExtraRevealHeightPx(Math.round(((switchTargetRevealHeightPx - r1) * floatValue) + extraRevealHeightPx));
                            slidingUpCustomizeColorIconStyle2.H(slidingUpCustomizeColorIconStyle2.getCurrentSlideOffset());
                            CustomizeDarkModeSwitchView customizeDarkModeSwitchView3 = slidingUpCustomizeColorIconStyle2.f18172h0;
                            if (customizeDarkModeSwitchView3 != null && customizeDarkModeSwitchView3.getVisibility() == 0) {
                                CustomizeDarkModeSwitchView customizeDarkModeSwitchView4 = slidingUpCustomizeColorIconStyle2.f18172h0;
                                float f11 = f6;
                                float f12 = f7;
                                customizeDarkModeSwitchView4.setAlpha(((f11 - f12) * floatValue) + f12);
                            }
                            ColorSeekBar colorSeekBar4 = slidingUpCustomizeColorIconStyle2.f18173i0;
                            if (colorSeekBar4 != null && colorSeekBar4.getVisibility() == 0) {
                                ColorSeekBar colorSeekBar5 = slidingUpCustomizeColorIconStyle2.f18173i0;
                                float f13 = f8;
                                float f14 = f10;
                                colorSeekBar5.setAlpha(((f13 - f14) * floatValue) + f14);
                            }
                        }
                    });
                    slidingUpCustomizeColorIconStyle = this;
                    ofFloat.addListener(new p(slidingUpCustomizeColorIconStyle, z10, f6, z11, f8));
                    slidingUpCustomizeColorIconStyle.f18161E0 = ofFloat;
                    ofFloat.start();
                }
            }
            switchTargetRevealHeightPx = 0;
            customizeDarkModeSwitchView = slidingUpCustomizeColorIconStyle.f18172h0;
            f6 = 0.0f;
            if (customizeDarkModeSwitchView == null) {
            }
            f7 = 0.0f;
            if (z10) {
            }
            f8 = 0.0f;
            colorSeekBar = slidingUpCustomizeColorIconStyle.f18173i0;
            if (colorSeekBar == null) {
            }
            f9 = 0.0f;
            if (z11) {
            }
            if (extraRevealHeightPx != switchTargetRevealHeightPx) {
            }
            slidingUpCustomizeColorIconStyle.x();
            customizeDarkModeSwitchView2 = slidingUpCustomizeColorIconStyle.f18172h0;
            if (customizeDarkModeSwitchView2 != null) {
            }
            colorSeekBar2 = slidingUpCustomizeColorIconStyle.f18173i0;
            if (colorSeekBar2 != null) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.setDuration(369L);
            ofFloat2.setInterpolator(f18156H0);
            final float f102 = f9;
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n3.n
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PathInterpolator pathInterpolator = SlidingUpCustomizeColorIconStyle.f18156H0;
                    SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle2 = SlidingUpCustomizeColorIconStyle.this;
                    slidingUpCustomizeColorIconStyle2.getClass();
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    slidingUpCustomizeColorIconStyle2.f18167b0.setExtraRevealHeightPx(Math.round(((switchTargetRevealHeightPx - r1) * floatValue) + extraRevealHeightPx));
                    slidingUpCustomizeColorIconStyle2.H(slidingUpCustomizeColorIconStyle2.getCurrentSlideOffset());
                    CustomizeDarkModeSwitchView customizeDarkModeSwitchView3 = slidingUpCustomizeColorIconStyle2.f18172h0;
                    if (customizeDarkModeSwitchView3 != null && customizeDarkModeSwitchView3.getVisibility() == 0) {
                        CustomizeDarkModeSwitchView customizeDarkModeSwitchView4 = slidingUpCustomizeColorIconStyle2.f18172h0;
                        float f11 = f6;
                        float f12 = f7;
                        customizeDarkModeSwitchView4.setAlpha(((f11 - f12) * floatValue) + f12);
                    }
                    ColorSeekBar colorSeekBar4 = slidingUpCustomizeColorIconStyle2.f18173i0;
                    if (colorSeekBar4 != null && colorSeekBar4.getVisibility() == 0) {
                        ColorSeekBar colorSeekBar5 = slidingUpCustomizeColorIconStyle2.f18173i0;
                        float f13 = f8;
                        float f14 = f102;
                        colorSeekBar5.setAlpha(((f13 - f14) * floatValue) + f14);
                    }
                }
            });
            slidingUpCustomizeColorIconStyle = this;
            ofFloat2.addListener(new p(slidingUpCustomizeColorIconStyle, z10, f6, z11, f8));
            slidingUpCustomizeColorIconStyle.f18161E0 = ofFloat2;
            ofFloat2.start();
        }
        if (z5) {
            M.O(slidingUpCustomizeColorIconStyle.f18164V, slidingUpCustomizeColorIconStyle.f18185u0, slidingUpCustomizeColorIconStyle.f18187w0, slidingUpCustomizeColorIconStyle.f18188x0, slidingUpCustomizeColorIconStyle.f18189y0);
            slidingUpCustomizeColorIconStyle.f18157A0 = false;
        }
        if (i6 != 3 || slidingUpCustomizeColorIconStyle.f18164V == null || (Launcher.isUseLiquidGlass && P.f24692b.f24683j == 0 && r.f18955j && !z5)) {
            i7 = 1;
            z6 = false;
        } else {
            i7 = 1;
            b.x(slidingUpCustomizeColorIconStyle.f18164V).edit().putBoolean("preference_liquid_glass", true).putBoolean("preference_weather_widget_liquid_glass", true).putBoolean("preference_blur_dock", true).putBoolean("preference_blur_folder", true).putBoolean("preference_blur_widget", true).putBoolean("preference_blur_search", true).putInt("preference_glass_style", 0).apply();
            Launcher.isUseLiquidGlass = true;
            r.j(true);
            P.i(slidingUpCustomizeColorIconStyle.f18164V);
            slidingUpCustomizeColorIconStyle.f18164V.syncAllSurfacesLiquidGlassState();
            z6 = true;
        }
        if (i6 == 0 || i6 == i7) {
            if (i6 == 0 && M.T()) {
                z7 = true;
            } else {
                z7 = false;
            }
            Launcher launcher2 = slidingUpCustomizeColorIconStyle.f18164V;
            if (launcher2 != null && launcher2.isDarkMode != z7) {
                slidingUpCustomizeColorIconStyle.f18190z0 = z7;
                slidingUpCustomizeColorIconStyle.w(false);
                z8 = true;
                slidingUpCustomizeColorIconStyle.f18164V.applyDarkModeSmooth(z7, true);
                slidingUpCustomizeColorIconStyle.I(z8);
                slidingUpCustomizeColorIconStyle.J();
                if (u4 == M.u()) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z6 && ((z5 || z9) && (launcher = slidingUpCustomizeColorIconStyle.f18164V) != null)) {
                    launcher.applyIconStyleToVisibleScreen();
                    slidingUpCustomizeColorIconStyle.f18164V.applyIconStyleToAllSurfacesSmooth();
                }
                if (slidingUpCustomizeColorIconStyle.f18162F0 == null && (customizeGlassCardView = slidingUpCustomizeColorIconStyle.f18167b0) != null && customizeGlassCardView.B()) {
                    slidingUpCustomizeColorIconStyle.f18162F0.c();
                    return;
                }
                return;
            }
        }
        z8 = true;
        slidingUpCustomizeColorIconStyle.I(z8);
        slidingUpCustomizeColorIconStyle.J();
        if (u4 == M.u()) {
        }
        if (!z6) {
            launcher.applyIconStyleToVisibleScreen();
            slidingUpCustomizeColorIconStyle.f18164V.applyIconStyleToAllSurfacesSmooth();
        }
        if (slidingUpCustomizeColorIconStyle.f18162F0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E() {
        int dimensionPixelSize;
        Drawable drawable;
        Bitmap bitmap;
        Bitmap createBitmap;
        Bitmap bitmap2;
        Launcher launcher = this.f18164V;
        if (launcher != null && launcher.getDeviceProfile() != null && launcher.getDeviceProfile().f17776G > 0) {
            dimensionPixelSize = launcher.getDeviceProfile().f17776G;
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.app_icon_size);
        }
        if (dimensionPixelSize <= 0) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.app_icon_size);
        }
        if (this.f18183s0 == dimensionPixelSize && (bitmap2 = this.f18174j0) != null && !bitmap2.isRecycled()) {
            return;
        }
        this.f18183s0 = dimensionPixelSize;
        CustomizeOptionTileView customizeOptionTileView = this.f18169d0;
        if (customizeOptionTileView != null) {
            customizeOptionTileView.setIconSizePx(dimensionPixelSize);
        }
        CustomizeOptionTileView customizeOptionTileView2 = this.f18170e0;
        if (customizeOptionTileView2 != null) {
            customizeOptionTileView2.setIconSizePx(dimensionPixelSize);
        }
        CustomizeOptionTileView customizeOptionTileView3 = this.f0;
        if (customizeOptionTileView3 != null) {
            customizeOptionTileView3.setIconSizePx(dimensionPixelSize);
        }
        CustomizeOptionTileView customizeOptionTileView4 = this.f18171g0;
        if (customizeOptionTileView4 != null) {
            customizeOptionTileView4.setIconSizePx(dimensionPixelSize);
        }
        y();
        B();
        this.f18174j0 = C(R.drawable.new_weather_icon, dimensionPixelSize);
        this.f18175k0 = C(R.drawable.new_weather_icon_dark, dimensionPixelSize);
        SparseArray sparseArray = BubbleTextView.f16569x1;
        if (AbstractC2180b.q()) {
            if (dimensionPixelSize > 0) {
                try {
                    drawable = getContext().getDrawable(R.drawable.new_weather_icon);
                } catch (Throwable th) {
                    th.getMessage();
                }
                if (drawable != null) {
                    getContext();
                    C2179a h6 = AbstractC2180b.h(drawable, null, dimensionPixelSize);
                    if (h6 != null && (bitmap = h6.f24720b) != null && !bitmap.isRecycled()) {
                        this.f18179o0 = h6.b();
                        this.f18178n0 = bitmap;
                        if (dimensionPixelSize > 0) {
                            try {
                                createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(createBitmap);
                                M.j(canvas, dimensionPixelSize, this.f18190z0);
                                Bitmap bitmap3 = this.f18178n0;
                                if (bitmap3 != null && !bitmap3.isRecycled()) {
                                    canvas.drawBitmap(this.f18178n0, 0.0f, 0.0f, new Paint(3));
                                } else {
                                    Drawable drawable2 = getContext().getDrawable(R.drawable.new_weather_icon);
                                    if (drawable2 != null) {
                                        int round = Math.round(getResources().getDisplayMetrics().density * 3.0f);
                                        int i6 = -round;
                                        int i7 = round + dimensionPixelSize;
                                        drawable2.setBounds(i6, i6, i7, i7);
                                        drawable2.setAlpha(205);
                                        drawable2.draw(canvas);
                                        drawable2.setAlpha(255);
                                    }
                                }
                                canvas.setBitmap(null);
                            } catch (Throwable th2) {
                                th2.getMessage();
                            }
                            this.f18176l0 = createBitmap;
                            this.f18177m0 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                            this.f18180p0 = new Canvas(this.f18177m0);
                            this.f18182r0.set(0, 0, dimensionPixelSize, dimensionPixelSize);
                        }
                        createBitmap = null;
                        this.f18176l0 = createBitmap;
                        this.f18177m0 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                        this.f18180p0 = new Canvas(this.f18177m0);
                        this.f18182r0.set(0, 0, dimensionPixelSize, dimensionPixelSize);
                    }
                    this.f18179o0 = false;
                }
            }
            bitmap = null;
            this.f18178n0 = bitmap;
            if (dimensionPixelSize > 0) {
            }
            createBitmap = null;
            this.f18176l0 = createBitmap;
            this.f18177m0 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            this.f18180p0 = new Canvas(this.f18177m0);
            this.f18182r0.set(0, 0, dimensionPixelSize, dimensionPixelSize);
        } else {
            this.f18177m0 = C(R.drawable.new_weather_icon_dark, dimensionPixelSize);
            this.f18180p0 = null;
        }
        CustomizeOptionTileView customizeOptionTileView5 = this.f18169d0;
        if (customizeOptionTileView5 != null) {
            customizeOptionTileView5.setDemoBitmap(this.f18174j0);
            this.f18169d0.setIconColorFilter(null);
        }
        CustomizeOptionTileView customizeOptionTileView6 = this.f18170e0;
        if (customizeOptionTileView6 != null) {
            customizeOptionTileView6.setDemoBitmap(this.f18175k0);
            this.f18170e0.setIconColorFilter(null);
        }
        CustomizeOptionTileView customizeOptionTileView7 = this.f0;
        if (customizeOptionTileView7 != null) {
            customizeOptionTileView7.setDemoBitmap(this.f18176l0);
            this.f0.setIconColorFilter(null);
        }
        CustomizeOptionTileView customizeOptionTileView8 = this.f18171g0;
        if (customizeOptionTileView8 != null) {
            customizeOptionTileView8.setDemoBitmap(this.f18177m0);
            if (AbstractC2180b.q()) {
                this.f18171g0.setIconColorFilter(null);
            }
        }
        J();
    }

    public final void G() {
        this.f18185u0 = M.f24655o;
        this.f18186v0 = M.f24657p;
        this.f18187w0 = M.f24661r;
        this.f18188x0 = M.f24668v;
        this.f18189y0 = M.f24669w;
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView = this.f18172h0;
        if (customizeDarkModeSwitchView != null) {
            customizeDarkModeSwitchView.d(this.f18186v0, false);
        }
        ColorSeekBar colorSeekBar = this.f18173i0;
        if (colorSeekBar != null) {
            colorSeekBar.j(this.f18188x0, this.f18189y0);
        }
        J();
    }

    public final void H(float f6) {
        if (this.f18167b0 != null) {
            float max = (1.0f - Math.max(0.0f, Math.min(1.0f, f6))) * (-this.f18167b0.getCurrentTopOffsetPx());
            if (Math.abs(this.f18167b0.getTranslationY() - max) > 0.01f) {
                this.f18167b0.setTranslationY(max);
            }
        }
    }

    public final void I(boolean z5) {
        int i6;
        int i7;
        int l2;
        boolean z6;
        boolean z7;
        int i8;
        boolean z8;
        int i9;
        boolean z9;
        int i10;
        boolean z10;
        int i11;
        int i12;
        float max = Math.max(2.0f, getResources().getDimensionPixelSize(R.dimen.customize_sheet_ring_stroke));
        int l5 = i.l(getContext(), R.color.customize_sheet_ring);
        Context context = getContext();
        if (this.f18190z0) {
            i6 = R.color.customize_sheet_tile_bg_dark;
        } else {
            i6 = R.color.customize_sheet_tile_bg_light;
        }
        int l6 = i.l(context, i6);
        boolean z11 = Launcher.isUseLiquidGlass;
        int i13 = -1;
        if (z11) {
            l2 = -1;
        } else {
            Context context2 = getContext();
            if (this.f18190z0) {
                i7 = R.color.customize_sheet_label_dark;
            } else {
                i7 = R.color.customize_sheet_label_light;
            }
            l2 = i.l(context2, i7);
        }
        if (!z11) {
            Context context3 = getContext();
            if (this.f18190z0) {
                i12 = R.color.customize_sheet_label_selected_dark;
            } else {
                i12 = R.color.customize_sheet_label_selected_light;
            }
            i13 = i.l(context3, i12);
        }
        CustomizeOptionTileView customizeOptionTileView = this.f18169d0;
        if (customizeOptionTileView != null) {
            if (this.f18185u0 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i11 = i13;
            } else {
                i11 = l2;
            }
            z6 = z5;
            customizeOptionTileView.a(z10, l5, l6, max, i11, z6);
        } else {
            z6 = z5;
        }
        CustomizeOptionTileView customizeOptionTileView2 = this.f18170e0;
        if (customizeOptionTileView2 != null) {
            if (this.f18185u0 == 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9) {
                i10 = i13;
            } else {
                i10 = l2;
            }
            customizeOptionTileView2.a(z9, l5, l6, max, i10, z6);
        }
        CustomizeOptionTileView customizeOptionTileView3 = this.f0;
        if (customizeOptionTileView3 != null && customizeOptionTileView3.getVisibility() == 0) {
            if (this.f18185u0 == 3) {
                z8 = true;
            } else {
                z8 = false;
            }
            CustomizeOptionTileView customizeOptionTileView4 = this.f0;
            if (z8) {
                i9 = i13;
            } else {
                i9 = l2;
            }
            customizeOptionTileView4.a(z8, l5, l6, max, i9, z6);
        }
        CustomizeOptionTileView customizeOptionTileView5 = this.f18171g0;
        if (customizeOptionTileView5 != null) {
            if (this.f18185u0 == 2) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z7) {
                i8 = i13;
            } else {
                i8 = l2;
            }
            customizeOptionTileView5.a(z7, l5, l6, max, i8, z6);
        }
    }

    public final void J() {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this.f18171g0 != null && (bitmap = this.f18177m0) != null && !bitmap.isRecycled()) {
            SparseArray sparseArray = BubbleTextView.f16569x1;
            if (AbstractC2180b.q() && this.f18180p0 != null && (bitmap2 = this.f18178n0) != null && !bitmap2.isRecycled()) {
                int min = Math.min(this.f18177m0.getWidth(), this.f18177m0.getHeight());
                this.f18177m0.eraseColor(0);
                M.j(this.f18180p0, min, true);
                Canvas canvas = this.f18180p0;
                int G4 = M.G(this.f18187w0);
                Rect rect = this.f18182r0;
                M.k(canvas, rect, G4);
                Paint paint = this.f18181q0;
                paint.setColorFilter(M.C(this.f18187w0, this.f18179o0));
                this.f18180p0.drawBitmap(this.f18178n0, (Rect) null, rect, paint);
                this.f18171g0.setIconColorFilter(null);
                this.f18171g0.invalidate();
                return;
            }
            this.f18171g0.setIconColorFilter(M.q(this.f18177m0, this.f18187w0));
        }
    }

    @Override // A3.f, android.view.View
    public final void draw(Canvas canvas) {
        if (this.f18159C0) {
            return;
        }
        super.draw(canvas);
    }

    @Override // A3.f
    public final boolean j(View view, int i6, int i7) {
        CustomizeGlassCardView customizeGlassCardView = this.f18167b0;
        if (view == customizeGlassCardView && customizeGlassCardView != null) {
            customizeGlassCardView.getLocationOnScreen(this.f18165W);
            getLocationOnScreen(this.f18166a0);
            return this.f18167b0.k0((r0[0] + i6) - r4[0], (r0[1] + i7) - r4[1]);
        }
        return super.j(view, i6, i7);
    }

    @Override // A3.f, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (this.f18160D0) {
            removeCallbacks(this.f18163G0);
            this.f18160D0 = false;
        }
        x();
        C1963k c1963k = this.f18162F0;
        if (c1963k != null) {
            c1963k.a();
            this.f18162F0 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // A3.f, android.view.View
    public final void onFinishInflate() {
        final int i6 = 0;
        final int i7 = 1;
        super.onFinishInflate();
        this.f18167b0 = (CustomizeGlassCardView) findViewById(R.id.customize_glass_card);
        this.f18168c0 = (TextViewCustomFont) findViewById(R.id.title_customize_color_icon);
        this.f18169d0 = (CustomizeOptionTileView) findViewById(R.id.customize_option_default);
        this.f18170e0 = (CustomizeOptionTileView) findViewById(R.id.customize_option_dark);
        this.f0 = (CustomizeOptionTileView) findViewById(R.id.customize_option_glass);
        this.f18171g0 = (CustomizeOptionTileView) findViewById(R.id.customize_option_tinted);
        this.f18172h0 = (CustomizeDarkModeSwitchView) findViewById(R.id.dark_mode_schedule_switch);
        this.f18173i0 = (ColorSeekBar) findViewById(R.id.color_seekbar_tinted_app);
        CustomizeOptionTileView customizeOptionTileView = this.f18169d0;
        if (customizeOptionTileView != null) {
            customizeOptionTileView.setLabel(getContext().getString(R.string.customize_style_default));
        }
        CustomizeOptionTileView customizeOptionTileView2 = this.f18170e0;
        if (customizeOptionTileView2 != null) {
            customizeOptionTileView2.setLabel(getContext().getString(R.string.customize_style_dark));
        }
        if (this.f0 != null) {
            SparseArray sparseArray = BubbleTextView.f16569x1;
            if (AbstractC2180b.q()) {
                this.f0.setVisibility(0);
                this.f0.setLabel(getContext().getString(R.string.customize_style_glass));
            } else {
                this.f0.setVisibility(8);
            }
        }
        CustomizeOptionTileView customizeOptionTileView3 = this.f18171g0;
        if (customizeOptionTileView3 != null) {
            customizeOptionTileView3.setLabel(getContext().getString(R.string.customize_style_tinted));
        }
        Launcher launcher = this.f18164V;
        if (launcher != null) {
            M.l(launcher);
            this.f18190z0 = launcher.isDarkMode;
        }
        E();
        CustomizeOptionTileView customizeOptionTileView4 = this.f18169d0;
        if (customizeOptionTileView4 != null) {
            customizeOptionTileView4.setOnClickListener(new View.OnClickListener(this) { // from class: n3.l

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ SlidingUpCustomizeColorIconStyle f23209l;

                {
                    this.f23209l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.f23209l;
                    switch (i6) {
                        case 0:
                            PathInterpolator pathInterpolator = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(1);
                            return;
                        case 1:
                            PathInterpolator pathInterpolator2 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(0);
                            return;
                        case 2:
                            PathInterpolator pathInterpolator3 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(3);
                            return;
                        default:
                            PathInterpolator pathInterpolator4 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(2);
                            return;
                    }
                }
            });
        }
        CustomizeOptionTileView customizeOptionTileView5 = this.f18170e0;
        if (customizeOptionTileView5 != null) {
            customizeOptionTileView5.setOnClickListener(new View.OnClickListener(this) { // from class: n3.l

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ SlidingUpCustomizeColorIconStyle f23209l;

                {
                    this.f23209l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.f23209l;
                    switch (i7) {
                        case 0:
                            PathInterpolator pathInterpolator = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(1);
                            return;
                        case 1:
                            PathInterpolator pathInterpolator2 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(0);
                            return;
                        case 2:
                            PathInterpolator pathInterpolator3 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(3);
                            return;
                        default:
                            PathInterpolator pathInterpolator4 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(2);
                            return;
                    }
                }
            });
        }
        CustomizeOptionTileView customizeOptionTileView6 = this.f0;
        if (customizeOptionTileView6 != null) {
            final int i8 = 2;
            customizeOptionTileView6.setOnClickListener(new View.OnClickListener(this) { // from class: n3.l

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ SlidingUpCustomizeColorIconStyle f23209l;

                {
                    this.f23209l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.f23209l;
                    switch (i8) {
                        case 0:
                            PathInterpolator pathInterpolator = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(1);
                            return;
                        case 1:
                            PathInterpolator pathInterpolator2 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(0);
                            return;
                        case 2:
                            PathInterpolator pathInterpolator3 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(3);
                            return;
                        default:
                            PathInterpolator pathInterpolator4 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(2);
                            return;
                    }
                }
            });
        }
        CustomizeOptionTileView customizeOptionTileView7 = this.f18171g0;
        if (customizeOptionTileView7 != null) {
            final int i9 = 3;
            customizeOptionTileView7.setOnClickListener(new View.OnClickListener(this) { // from class: n3.l

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ SlidingUpCustomizeColorIconStyle f23209l;

                {
                    this.f23209l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = this.f23209l;
                    switch (i9) {
                        case 0:
                            PathInterpolator pathInterpolator = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(1);
                            return;
                        case 1:
                            PathInterpolator pathInterpolator2 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(0);
                            return;
                        case 2:
                            PathInterpolator pathInterpolator3 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(3);
                            return;
                        default:
                            PathInterpolator pathInterpolator4 = SlidingUpCustomizeColorIconStyle.f18156H0;
                            slidingUpCustomizeColorIconStyle.D(2);
                            return;
                    }
                }
            });
        }
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView = this.f18172h0;
        if (customizeDarkModeSwitchView != null) {
            customizeDarkModeSwitchView.setOnModeChangedListener(new m(this));
        }
        View findViewById = findViewById(R.id.out_side_customize_color_icon_style);
        if (findViewById != null) {
            findViewById.setOnTouchListener(new o(this, ViewConfiguration.get(getContext()).getScaledTouchSlop()));
        }
        ColorSeekBar colorSeekBar = this.f18173i0;
        if (colorSeekBar != null) {
            colorSeekBar.setOnColorChangeListener(new m(this));
            this.f18173i0.setOnSeekEndListener(new m(this));
        }
        a(new q(this, i7));
        G();
        v();
        w(true);
        setExtraPanelImmediate(this.f18185u0);
        I(false);
        this.f18158B0 = true;
    }

    public void setDarkMode(boolean z5) {
        CustomizeGlassCardView customizeGlassCardView;
        this.f18190z0 = z5;
        this.f18186v0 = M.f24657p;
        if (M.f24655o == 0 && this.f18186v0) {
            this.f18185u0 = 0;
        } else {
            int i6 = this.f18185u0;
            if (i6 != 2 && i6 != 3) {
                this.f18185u0 = !z5 ? 1 : 0;
            }
        }
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView = this.f18172h0;
        if (customizeDarkModeSwitchView != null) {
            customizeDarkModeSwitchView.d(this.f18186v0, false);
        }
        setExtraPanelImmediate(this.f18185u0);
        w(true);
        if (this.f18162F0 != null && (customizeGlassCardView = this.f18167b0) != null && customizeGlassCardView.B()) {
            this.f18162F0.c();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
        if (rect != null) {
            v();
        }
    }

    @Override // m3.InterfaceC1961i
    public void setSuppressDrawForCapture(boolean z5) {
        this.f18159C0 = z5;
    }

    public final void v() {
        C1555b0 deviceProfile;
        if (this.f18167b0 == null) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.margin_icon);
        Launcher launcher = this.f18164V;
        if (launcher != null && (deviceProfile = launcher.getDeviceProfile()) != null) {
            dimensionPixelSize = Math.max(0, deviceProfile.f17774E - deviceProfile.f17794Y);
        }
        this.f18167b0.setCardInsetPx(dimensionPixelSize);
    }

    public final void w(boolean z5) {
        int i6;
        int l2;
        int i7;
        int i8;
        Bitmap blurGlassWallpaper;
        int i9;
        int i10;
        Launcher launcher;
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.hotseat_background_corner);
        boolean z6 = Launcher.isUseLiquidGlass;
        CustomizeGlassCardView customizeGlassCardView = this.f18167b0;
        if (customizeGlassCardView != null) {
            customizeGlassCardView.setCornerRadius(dimensionPixelSize);
            if (z6) {
                this.f18167b0.setFallbackBackground(null);
                this.f18167b0.setGlassEnabled(true);
                this.f18167b0.setElevation(0.0f);
                if (!P.f() && (launcher = this.f18164V) != null && launcher.getLiquidGlassBackdropManager() != null) {
                    this.f18167b0.setBackdropManager(this.f18164V.getLiquidGlassBackdropManager());
                } else {
                    this.f18167b0.setBackdropManager(null);
                    Launcher launcher2 = this.f18164V;
                    if (launcher2 != null && (blurGlassWallpaper = launcher2.getBlurGlassWallpaper()) != null && !blurGlassWallpaper.isRecycled() && this.f18167b0.getBackdropBitmap() == null) {
                        if (this.f18164V.getBlurWallpaperProvider() != null) {
                            i9 = this.f18164V.getBlurWallpaperProvider().m();
                        } else {
                            i9 = 0;
                        }
                        if (this.f18164V.getBlurWallpaperProvider() != null) {
                            i10 = this.f18164V.getBlurWallpaperProvider().l();
                        } else {
                            i10 = 0;
                        }
                        this.f18167b0.R(blurGlassWallpaper, 0, 0, false, i9, i10);
                    }
                }
            } else {
                this.f18167b0.setGlassEnabled(false);
                if (this.f18184t0 == null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    this.f18184t0 = gradientDrawable;
                    gradientDrawable.setShape(0);
                }
                this.f18184t0.setCornerRadius(dimensionPixelSize);
                Context context = getContext();
                if (this.f18190z0) {
                    i7 = R.color.customize_sheet_bg_dark;
                } else {
                    i7 = R.color.customize_sheet_bg_light;
                }
                int l5 = i.l(context, i7);
                if (this.f18190z0) {
                    i8 = 620756991;
                } else {
                    i8 = 335544320;
                }
                this.f18184t0.setColor(l5);
                this.f18184t0.setStroke(Math.max(1, Math.round(getResources().getDisplayMetrics().density * 0.5f)), i8);
                this.f18167b0.setFallbackBackground(this.f18184t0);
                this.f18167b0.setElevation(getResources().getDisplayMetrics().density * 14.0f);
            }
        }
        if (z6) {
            l2 = -1;
        } else {
            Context context2 = getContext();
            if (this.f18190z0) {
                i6 = R.color.customize_sheet_title_dark;
            } else {
                i6 = R.color.customize_sheet_title_light;
            }
            l2 = i.l(context2, i6);
        }
        TextViewCustomFont textViewCustomFont = this.f18168c0;
        if (textViewCustomFont != null) {
            textViewCustomFont.setTextColor(l2);
        }
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView = this.f18172h0;
        if (customizeDarkModeSwitchView != null) {
            customizeDarkModeSwitchView.b(z6, this.f18190z0);
        }
        if (z5) {
            I(false);
        }
    }

    public final void x() {
        ValueAnimator valueAnimator = this.f18161E0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f18161E0.cancel();
            this.f18161E0 = null;
        }
    }

    public final void y() {
        CustomizeOptionTileView customizeOptionTileView = this.f18169d0;
        if (customizeOptionTileView != null) {
            customizeOptionTileView.setDemoBitmap(null);
        }
        CustomizeOptionTileView customizeOptionTileView2 = this.f18170e0;
        if (customizeOptionTileView2 != null) {
            customizeOptionTileView2.setDemoBitmap(null);
        }
        CustomizeOptionTileView customizeOptionTileView3 = this.f0;
        if (customizeOptionTileView3 != null) {
            customizeOptionTileView3.setDemoBitmap(null);
        }
        CustomizeOptionTileView customizeOptionTileView4 = this.f18171g0;
        if (customizeOptionTileView4 != null) {
            customizeOptionTileView4.setDemoBitmap(null);
        }
    }

    public final void z() {
        Launcher launcher;
        if (this.f18157A0 && (launcher = this.f18164V) != null) {
            M.O(launcher, this.f18185u0, this.f18187w0, this.f18188x0, this.f18189y0);
            this.f18157A0 = false;
            this.f18164V.applyIconStyleToAllSurfacesSmooth();
        } else {
            M.h();
            M.i();
            FastBitmapDrawable.c(M.u(), Launcher.isUseLiquidGlass);
        }
        C1963k c1963k = this.f18162F0;
        if (c1963k != null) {
            c1963k.a();
            this.f18162F0 = null;
        }
        CustomizeGlassCardView customizeGlassCardView = this.f18167b0;
        if (customizeGlassCardView != null) {
            customizeGlassCardView.setBackdropManager(null);
            this.f18167b0.setBackdropBitmap(null);
        }
        postOnAnimation(new k(this, 1));
    }
}
