package com.luutinhit.launcher6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import l3.C1893f;
import l3.SharedPreferencesOnSharedPreferenceChangeListenerC1888a;

/* loaded from: classes.dex */
public class PageIndicatorSpotlight extends LiquidGlassView {

    /* renamed from: e1, reason: collision with root package name */
    public static final /* synthetic */ int f17278e1 = 0;

    /* renamed from: P0, reason: collision with root package name */
    public DotsView f17279P0;

    /* renamed from: Q0, reason: collision with root package name */
    public TextViewCustomFont f17280Q0;

    /* renamed from: R0, reason: collision with root package name */
    public int f17281R0;

    /* renamed from: S0, reason: collision with root package name */
    public int f17282S0;

    /* renamed from: T0, reason: collision with root package name */
    public int f17283T0;
    public int U0;

    /* renamed from: V0, reason: collision with root package name */
    public int f17284V0;

    /* renamed from: W0, reason: collision with root package name */
    public boolean f17285W0;

    /* renamed from: X0, reason: collision with root package name */
    public SharedPreferencesOnSharedPreferenceChangeListenerC1888a f17286X0;

    /* renamed from: Y0, reason: collision with root package name */
    public final RectF f17287Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public final Rect f17288Z0;

    /* renamed from: a1, reason: collision with root package name */
    public float f17289a1;

    /* renamed from: b1, reason: collision with root package name */
    public float f17290b1;

    /* renamed from: c1, reason: collision with root package name */
    public final Launcher f17291c1;

    /* renamed from: d1, reason: collision with root package name */
    public final RunnableC1668x1 f17292d1;

    public PageIndicatorSpotlight(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Launcher launcher;
        this.f17286X0 = null;
        this.f17287Y0 = new RectF();
        this.f17288Z0 = new Rect();
        this.f17289a1 = -1.0f;
        this.f17292d1 = new RunnableC1668x1(7, this);
        if (context instanceof Launcher) {
            launcher = (Launcher) context;
        } else {
            launcher = null;
        }
        this.f17291c1 = launcher;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20319r, 0, 0);
        this.f17285W0 = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (this.f17285W0) {
            this.f17290b1 = getResources().getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_round_corner);
            setCornerRadiusFraction(1.0f);
            setRefractionHeightFraction(0.5f);
            setRefractionAmountFraction(0.5f);
            if (B()) {
                if (launcher != null && launcher.getLiquidGlassBackdropManager() != null) {
                    setBackdropManager(launcher.getLiquidGlassBackdropManager());
                }
            } else if (launcher != null && launcher.getBlurWallpaperProvider() != null) {
                C1893f blurWallpaperProvider = launcher.getBlurWallpaperProvider();
                float f6 = this.f17290b1;
                blurWallpaperProvider.getClass();
                SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = new SharedPreferencesOnSharedPreferenceChangeListenerC1888a(blurWallpaperProvider, f6, 4);
                this.f17286X0 = sharedPreferencesOnSharedPreferenceChangeListenerC1888a;
                setBackground(sharedPreferencesOnSharedPreferenceChangeListenerC1888a);
            }
        } else {
            setGlassEnabled(false);
            if (getRenderer() != null) {
                M();
            }
            setBackground(null);
        }
        setLayoutTransition(null);
    }

    public static int j0(int i6, int i7) {
        if (i6 < 0) {
            return 0;
        }
        return Math.min(i6, i7);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void d0() {
        if (!this.f17285W0) {
            super.d0();
            return;
        }
        boolean B5 = B();
        Launcher launcher = this.f17291c1;
        if (B5) {
            setBackground(null);
            setClipBounds(null);
            setCornerRadiusFraction(1.0f);
            if (getBackdropManager() == null && getBackdropBitmap() == null && launcher != null && launcher.getLiquidGlassBackdropManager() != null) {
                setBackdropManager(launcher.getLiquidGlassBackdropManager());
            }
            super.d0();
            return;
        }
        super.d0();
        if (this.f17286X0 == null && launcher != null && launcher.getBlurWallpaperProvider() != null) {
            if (this.f17290b1 <= 0.0f) {
                this.f17290b1 = getResources().getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_round_corner);
            }
            C1893f blurWallpaperProvider = launcher.getBlurWallpaperProvider();
            float f6 = this.f17290b1;
            blurWallpaperProvider.getClass();
            this.f17286X0 = new SharedPreferencesOnSharedPreferenceChangeListenerC1888a(blurWallpaperProvider, f6, 4);
        }
        if (this.f17286X0 != null) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                Rect rect = this.f17288Z0;
                rect.set(0, 0, width, height);
                setClipBounds(rect);
                this.f17289a1 = getLeft();
                RectF rectF = this.f17287Y0;
                rectF.set(0.0f, 0.0f, width, height);
                this.f17286X0.c(rectF);
                this.f17286X0.e(getTranslationX() + getLeft());
                this.f17286X0.f(getTranslationY() + getTop());
            }
            setBackground(this.f17286X0);
            this.f17286X0.invalidateSelf();
        }
    }

    public int getNoOfPages() {
        return this.f17281R0;
    }

    public int getVisibleDotCounts() {
        return 5;
    }

    public final int i0(int i6) {
        int i7 = this.f17281R0;
        if (i7 > 5) {
            int i8 = i7 - 5;
            if (i6 <= 2) {
                return 0;
            }
            if (i6 >= i7 - 3) {
                return i8;
            }
            return j0(i6 - 2, i8);
        }
        return 0;
    }

    public final void k0() {
        removeCallbacks(this.f17292d1);
        this.f17284V0++;
        TextViewCustomFont textViewCustomFont = this.f17280Q0;
        if (textViewCustomFont != null) {
            textViewCustomFont.animate().cancel();
            this.f17280Q0.setAlpha(0.0f);
            this.f17280Q0.setVisibility(8);
        }
        DotsView dotsView = this.f17279P0;
        if (dotsView != null) {
            ViewPropertyAnimator animate = dotsView.animate();
            animate.cancel();
            animate.alpha(1.0f).setDuration(180L).start();
        }
    }

    public final void l0(boolean z5) {
        int min;
        int i6;
        int min2;
        int i7;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        float[] fArr6;
        float[] fArr7;
        float[] fArr8;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        float f6;
        int i11;
        int i12;
        int i13;
        DotsView dotsView = this.f17279P0;
        if (dotsView != null) {
            int i14 = this.f17281R0;
            int i15 = this.f17282S0;
            int i16 = this.f17283T0;
            int max = Math.max(0, i14);
            if (max == 0) {
                i6 = 0;
            } else {
                int i17 = max - 1;
                if (i15 < 0) {
                    min = 0;
                } else {
                    min = Math.min(i15, i17);
                }
                i6 = min;
            }
            if (max <= 5) {
                i7 = 0;
            } else {
                int i18 = max - 5;
                if (i16 < 0) {
                    min2 = 0;
                } else {
                    min2 = Math.min(i16, i18);
                }
                i7 = min2;
            }
            int i19 = dotsView.f16724w;
            if (max != i19 || i6 != dotsView.f16725x || i7 != dotsView.f16726y) {
                if (z5 && max == i19 && max > 0 && i6 != dotsView.f16725x && dotsView.getWidth() > 0) {
                    float a6 = dotsView.a(System.nanoTime());
                    int i20 = 0;
                    while (true) {
                        int i21 = dotsView.f16727z;
                        fArr = dotsView.f16722u;
                        fArr2 = dotsView.f16716o;
                        fArr3 = dotsView.f16720s;
                        fArr4 = dotsView.f16718q;
                        fArr5 = dotsView.f16723v;
                        fArr6 = dotsView.f16721t;
                        fArr7 = dotsView.f16719r;
                        fArr8 = dotsView.f16717p;
                        if (i20 >= i21) {
                            break;
                        }
                        fArr2[i20] = DotsView.b(fArr2[i20], fArr8[i20], a6);
                        fArr4[i20] = DotsView.b(fArr4[i20], fArr7[i20], a6);
                        fArr3[i20] = DotsView.b(fArr3[i20], fArr6[i20], a6);
                        fArr[i20] = DotsView.b(fArr[i20], fArr5[i20], a6);
                        i20++;
                    }
                    dotsView.f16703A = false;
                    dotsView.f16704B = 0L;
                    int i22 = 0;
                    int i23 = 0;
                    while (true) {
                        int i24 = dotsView.f16727z;
                        iArr = dotsView.f16715n;
                        if (i22 >= i24) {
                            break;
                        }
                        if (fArr[i22] > 1.0E-4f) {
                            if (i23 != i22) {
                                iArr[i23] = iArr[i22];
                                fArr2[i23] = fArr2[i22];
                                fArr8[i23] = fArr8[i22];
                                fArr4[i23] = fArr4[i22];
                                fArr7[i23] = fArr7[i22];
                                fArr3[i23] = fArr3[i22];
                                fArr6[i23] = fArr6[i22];
                                fArr[i23] = fArr[i22];
                                fArr5[i23] = fArr5[i22];
                            }
                            i23++;
                        }
                        i22++;
                    }
                    dotsView.f16727z = i23;
                    int i25 = dotsView.f16724w;
                    int i26 = dotsView.f16726y;
                    int g = DotsView.g(i26, i25);
                    int g5 = DotsView.g(i7, max);
                    dotsView.f16724w = max;
                    dotsView.f16725x = i6;
                    dotsView.f16726y = i7;
                    int i27 = 0;
                    while (true) {
                        float f7 = 0.5019608f;
                        if (i27 >= dotsView.f16727z) {
                            break;
                        }
                        int i28 = i27;
                        int i29 = iArr[i28];
                        int i30 = g;
                        int i31 = i29 - i7;
                        if (i31 >= 0 && i31 < g5) {
                            fArr8[i28] = dotsView.h(i31, g5);
                            i11 = i28;
                            i12 = i30;
                            fArr7[i11] = dotsView.d(i29, i31, i7, i6, g5);
                            if (i29 == i6) {
                                f7 = 1.0f;
                            }
                            fArr6[i11] = f7;
                            fArr5[i11] = 1.0f;
                        } else {
                            i11 = i28;
                            i12 = i30;
                            if (i29 < i7) {
                                i13 = -1;
                            } else {
                                i13 = g5;
                            }
                            fArr8[i11] = dotsView.h(i13, g5);
                            fArr7[i11] = fArr4[i11];
                            fArr6[i11] = fArr3[i11];
                            fArr5[i11] = 0.0f;
                        }
                        i27 = i11 + 1;
                        g = i12;
                    }
                    int i32 = g;
                    int i33 = 0;
                    while (i33 < g5) {
                        int i34 = i7 + i33;
                        int i35 = i7;
                        float[] fArr9 = fArr8;
                        int i36 = 0;
                        while (true) {
                            i8 = dotsView.f16727z;
                            if (i36 < i8) {
                                int i37 = i36;
                                if (iArr[i37] == i34) {
                                    i9 = i37;
                                    break;
                                }
                                i36 = i37 + 1;
                            } else {
                                i9 = -1;
                                break;
                            }
                        }
                        if (i9 >= 0) {
                            i7 = i35;
                        } else {
                            if (i8 >= 8) {
                                dotsView.c();
                                dotsView.invalidate();
                                return;
                            }
                            dotsView.f16727z = i8 + 1;
                            if (i34 < i26) {
                                i10 = -1;
                            } else {
                                i10 = i32;
                            }
                            if (i34 == i6) {
                                f6 = 1.0f;
                            } else {
                                f6 = 0.5019608f;
                            }
                            iArr[i8] = i34;
                            fArr2[i8] = dotsView.h(i10, i32);
                            fArr9[i8] = dotsView.h(i33, g5);
                            fArr4[i8] = 0.0f;
                            i7 = i35;
                            fArr7[i8] = dotsView.d(i34, i33, i7, i6, g5);
                            fArr6[i8] = f6;
                            fArr3[i8] = f6;
                            fArr[i8] = 0.0f;
                            fArr5[i8] = 1.0f;
                        }
                        i33++;
                        fArr8 = fArr9;
                    }
                    if (i32 != g5) {
                        dotsView.requestLayout();
                    }
                    dotsView.f16704B = System.nanoTime();
                    dotsView.f16703A = true;
                    dotsView.postInvalidateOnAnimation();
                    return;
                }
                int g6 = DotsView.g(dotsView.f16726y, dotsView.f16724w);
                dotsView.f16724w = max;
                dotsView.f16725x = i6;
                dotsView.f16726y = i7;
                dotsView.c();
                if (g6 != DotsView.g(dotsView.f16726y, dotsView.f16724w)) {
                    dotsView.requestLayout();
                }
                dotsView.invalidate();
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Launcher launcher;
        if (this.f17285W0 && B() && getBackdropManager() == null && getBackdropBitmap() == null && (launcher = this.f17291c1) != null && launcher.getLiquidGlassBackdropManager() != null) {
            setBackdropManager(launcher.getLiquidGlassBackdropManager());
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        boolean z5;
        Launcher launcher;
        float f6;
        super.onFinishInflate();
        this.f17279P0 = (DotsView) findViewById(R.id.page_indicator_dots);
        TextViewCustomFont textViewCustomFont = (TextViewCustomFont) findViewById(R.id.tv_search_spotlight);
        this.f17280Q0 = textViewCustomFont;
        if (textViewCustomFont != null && textViewCustomFont.getVisibility() == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        DotsView dotsView = this.f17279P0;
        float f7 = 1.0f;
        if (dotsView != null) {
            if (z5) {
                f6 = 0.0f;
            } else {
                f6 = 1.0f;
            }
            dotsView.setAlpha(f6);
        }
        TextViewCustomFont textViewCustomFont2 = this.f17280Q0;
        if (textViewCustomFont2 != null) {
            if (!z5) {
                f7 = 0.0f;
            }
            textViewCustomFont2.setAlpha(f7);
        }
        l0(false);
        if (this.f17285W0 && B() && getBackdropManager() == null && getBackdropBitmap() == null && (launcher = this.f17291c1) != null && launcher.getLiquidGlassBackdropManager() != null) {
            setBackdropManager(launcher.getLiquidGlassBackdropManager());
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        Rect rect = this.f17288Z0;
        super.onLayout(z5, i6, i7, i8, i9);
        if (this.f17285W0) {
            try {
                int width = getWidth();
                int height = getHeight();
                if (z5 && width > 0 && height > 0) {
                    if (B()) {
                        setClipBounds(null);
                    } else {
                        rect.set(0, 0, width, height);
                        setClipBounds(rect);
                    }
                    float f6 = i6;
                    this.f17289a1 = f6;
                    if (!B() && this.f17286X0 != null) {
                        RectF rectF = this.f17287Y0;
                        rectF.set(0.0f, 0.0f, width, height);
                        this.f17286X0.c(rectF);
                        this.f17286X0.e(f6);
                        this.f17286X0.f(i7);
                        setBackground(this.f17286X0);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public void setActiveMarker(int i6) {
        int i7;
        int j02;
        int i8 = this.f17281R0;
        boolean z5 = false;
        if (i8 == 0) {
            this.U0 = 0;
            this.f17282S0 = 0;
            l0(false);
            return;
        }
        int j03 = j0(i6, i8 - 1);
        this.U0 = j03;
        if (j03 >= 0 && j03 < (i7 = this.f17281R0)) {
            this.U0 = j03;
            int i9 = this.f17282S0;
            if (j03 != i9) {
                this.f17282S0 = j03;
                int i10 = this.f17283T0;
                if (i7 <= 5) {
                    j02 = 0;
                } else {
                    int i11 = i7 - 5;
                    int j04 = j0(i10, i11);
                    if (Math.abs(j03 - i9) > 1) {
                        j02 = j0(j03 - 2, i11);
                    } else {
                        int i12 = i9 - j04;
                        if (j03 > i9 && i12 >= 3) {
                            j04++;
                        } else if (j03 < i9 && i12 <= 1) {
                            j04--;
                        }
                        j02 = j0(j04, i11);
                    }
                }
                this.f17283T0 = j02;
                TextViewCustomFont textViewCustomFont = this.f17280Q0;
                if (textViewCustomFont == null || textViewCustomFont.getVisibility() != 0) {
                    z5 = true;
                }
                l0(z5);
            }
        }
    }

    public void setHasBackground(boolean z5) {
        this.f17285W0 = z5;
        if (z5 && this.f17290b1 <= 0.0f) {
            this.f17290b1 = getResources().getDimensionPixelSize(R.dimen.dynamic_grid_page_indicator_round_corner);
            setCornerRadiusFraction(1.0f);
            setRefractionHeightFraction(0.5f);
            setRefractionAmountFraction(0.5f);
        }
        setGlassEnabled(z5);
        if (!z5) {
            if (getRenderer() != null) {
                M();
            }
            setBackground(null);
        }
    }

    public void setMarkerScale(float f6) {
        DotsView dotsView = this.f17279P0;
        if (dotsView != null) {
            dotsView.animate().cancel();
            this.f17279P0.setScaleX(f6);
            this.f17279P0.setScaleY(f6);
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f6) {
        super.setTranslationX(f6);
        if (this.f17285W0) {
            if (B()) {
                b0();
                return;
            }
            SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = this.f17286X0;
            if (sharedPreferencesOnSharedPreferenceChangeListenerC1888a != null) {
                sharedPreferencesOnSharedPreferenceChangeListenerC1888a.e(f6 + this.f17289a1);
            }
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f6) {
        super.setTranslationY(f6);
        if (this.f17285W0) {
            if (B()) {
                b0();
                return;
            }
            SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = this.f17286X0;
            if (sharedPreferencesOnSharedPreferenceChangeListenerC1888a != null) {
                sharedPreferencesOnSharedPreferenceChangeListenerC1888a.f(f6);
            }
        }
    }
}
