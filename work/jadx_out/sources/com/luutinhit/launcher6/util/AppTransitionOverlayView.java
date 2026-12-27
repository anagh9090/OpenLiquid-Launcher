package com.luutinhit.launcher6.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Keep;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.FastBitmapDrawable;
import com.luutinhit.launcher6.FolderIcon;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.S1;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.ioslauncher.j;
import w3.AbstractC2180b;
import w3.C2186h;
import w3.C2187i;
import w3.M;
import w3.P;

@Keep
/* loaded from: classes.dex */
public class AppTransitionOverlayView extends FrameLayout {
    private static final int CARD_BASE_SIZE_PX = 256;
    private boolean mAppliedCardHwLayer;
    private float mAppliedHighlightAngle;
    private boolean mAppliedIconHwLayer;
    private int mAppliedOpticalVersion;
    private int mAppliedShapeVersion;
    private final GradientDrawable mCardDrawable;
    private final C2186h mCardHost;
    private final float mCardStrokePx;
    private int mIconH;
    private final C2187i mIconHost;
    private int mIconW;

    public AppTransitionOverlayView(Context context) {
        this(context, null);
    }

    private boolean bindFallbackBitmapStyled(Bitmap bitmap, int i6, boolean z5) {
        boolean z6;
        Bitmap A5;
        Bitmap e;
        SparseArray sparseArray = BubbleTextView.f16569x1;
        if (AbstractC2180b.q() && AbstractC2180b.p(bitmap)) {
            z6 = true;
        } else {
            z6 = false;
        }
        int identityHashCode = System.identityHashCode(bitmap);
        if (i6 == 3 && z6) {
            Bitmap v5 = M.v(bitmap, z5);
            if (v5 != null && !v5.isRecycled()) {
                this.mIconHost.i0(v5, null, 0, identityHashCode);
                return true;
            }
        } else if (i6 == 2 && z6 && (A5 = M.A(bitmap)) != null && !A5.isRecycled()) {
            this.mIconHost.i0(A5, M.D(bitmap), M.G(M.f24667u), identityHashCode);
            return true;
        }
        Bitmap t5 = M.t(bitmap);
        if (t5 == null || t5.isRecycled()) {
            t5 = bitmap;
        }
        if (Launcher.isUseLiquidGlass && (e = FastBitmapDrawable.e(t5)) != null && !e.isRecycled()) {
            t5 = e;
        }
        this.mIconHost.i0(t5, M.p(bitmap), 0, identityHashCode);
        return false;
    }

    private static float clamp01(float f6) {
        if (f6 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(1.0f, f6);
    }

    private void configureCardAppearance(int i6, boolean z5, boolean z6) {
        boolean z7;
        int i7;
        int i8;
        int i9;
        int i10;
        if (z6) {
            if (i6 == 2) {
                int G4 = M.G(M.f24667u);
                i10 = (G4 & 16777215) | (Math.max(100, Color.alpha(G4)) << 24);
            } else if (z5) {
                i10 = -1978395110;
            } else {
                i10 = 1728053247;
            }
            if (z5) {
                i9 = 1392508927;
            } else {
                i9 = 2063597567;
            }
        } else {
            if (!z5 && i6 != 0) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (z7) {
                i7 = -669245916;
            } else {
                i7 = -655166216;
            }
            if (z7) {
                i8 = 687865855;
            } else {
                i8 = 436207616;
            }
            int i11 = i7;
            i9 = i8;
            i10 = i11;
        }
        this.mCardDrawable.setColor(i10);
        this.mCardDrawable.setStroke(Math.max(1, Math.round(this.mCardStrokePx)), i9);
        this.mCardDrawable.setCornerRadius(Math.max(16.0f, j.f18400c * 256.0f * 0.5f));
    }

    private void configureIconHostGlass(Launcher launcher, boolean z5, int i6, int i7) {
        if (z5) {
            SparseArray sparseArray = BubbleTextView.f16569x1;
            if (AbstractC2180b.q()) {
                C2187i c2187i = this.mIconHost;
                boolean z6 = c2187i.f17900G0;
                if (!z6) {
                    c2187i.setIgnoreGlobalToggle(true);
                    this.mIconHost.setFollowGlobalGlassStyleWhenIgnored(true);
                    if (this.mIconHost.getBackdropManager() == null) {
                        this.mIconHost.setBackdropManager(launcher.getLiquidGlassBackdropManager());
                    }
                    this.mIconHost.setMotionLodEnabled(false);
                }
                int i8 = j.e;
                int i9 = P.f24692b.f24676a;
                float f6 = P.f24693c;
                if (this.mAppliedShapeVersion == i8 && this.mAppliedOpticalVersion == i9) {
                    if (f6 != this.mAppliedHighlightAngle) {
                        this.mIconHost.setHighlightAngle(f6);
                        this.mAppliedHighlightAngle = f6;
                    }
                } else {
                    BubbleTextView.n0(this.mIconHost);
                    this.mAppliedShapeVersion = i8;
                    this.mAppliedOpticalVersion = i9;
                    this.mAppliedHighlightAngle = f6;
                }
                if (!z6) {
                    this.mIconHost.setGlassEnabled(true);
                }
                this.mIconHost.S(i6, i7);
                return;
            }
        }
        C2187i c2187i2 = this.mIconHost;
        if (c2187i2.f17900G0) {
            c2187i2.q();
            this.mIconHost.setGlassEnabled(false);
            this.mIconHost.setFollowGlobalGlassStyleWhenIgnored(false);
            this.mIconHost.setIgnoreGlobalToggle(false);
        }
    }

    private void ensureIconHostSize(int i6, int i7) {
        if (this.mIconW == i6 && this.mIconH == i7 && this.mIconHost.getWidth() == i6 && this.mIconHost.getHeight() == i7) {
            return;
        }
        this.mIconW = i6;
        this.mIconH = i7;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mIconHost.getLayoutParams();
        layoutParams.width = i6;
        layoutParams.height = i7;
        this.mIconHost.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
        this.mIconHost.layout(0, 0, i6, i7);
        this.mIconHost.setPivotX(i6 * 0.5f);
        this.mIconHost.setPivotY(i7 * 0.5f);
    }

    private void releaseFlightHardwareLayers() {
        if (this.mAppliedIconHwLayer) {
            S1.e(0, this.mIconHost);
            this.mAppliedIconHwLayer = false;
        }
        if (this.mAppliedCardHwLayer) {
            S1.e(0, this.mCardHost);
            this.mAppliedCardHwLayer = false;
        }
    }

    private static Drawable resolveBubbleIconDrawable(BubbleTextView bubbleTextView, View view) {
        Drawable icon = bubbleTextView.getIcon();
        if (icon != null) {
            return icon;
        }
        Drawable background = view.getBackground();
        if (background != null) {
            return background;
        }
        if (view instanceof ImageView) {
            return ((ImageView) view).getDrawable();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0119 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean bindTransitionVisual(Launcher launcher, View view, Bitmap bitmap, boolean z5, int i6, int i7, int i8, int i9) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        ViewParent parent;
        ViewParent parent2;
        Drawable drawable;
        ColorFilter colorFilter;
        Drawable drawable2;
        boolean z12;
        int i10;
        boolean z13 = false;
        if (i6 <= 0 || i7 <= 0) {
            return false;
        }
        releaseFlightHardwareLayers();
        ensureIconHostSize(i6, i7);
        int u4 = M.u();
        if ((launcher.getResources().getConfiguration().uiMode & 48) == 32) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!launcher.isDarkMode && !z6) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (u4 == 3 || u4 == 2) {
            SparseArray sparseArray = BubbleTextView.f16569x1;
            if (AbstractC2180b.q()) {
                z8 = true;
                if (z5 && view != null) {
                    parent2 = view.getParent();
                    if (!(parent2 instanceof BubbleTextView)) {
                        BubbleTextView bubbleTextView = (BubbleTextView) parent2;
                        Drawable resolveBubbleIconDrawable = resolveBubbleIconDrawable(bubbleTextView, view);
                        if (resolveBubbleIconDrawable != null) {
                            z9 = bubbleTextView.B();
                            this.mIconHost.j0(resolveBubbleIconDrawable, null, 0);
                            z10 = true;
                        }
                    } else if (view instanceof LiquidGlassView) {
                        LiquidGlassView liquidGlassView = (LiquidGlassView) view;
                        boolean B5 = liquidGlassView.B();
                        if (liquidGlassView.getChildCount() > 0) {
                            View childAt = liquidGlassView.getChildAt(0);
                            if (childAt instanceof ImageView) {
                                ImageView imageView = (ImageView) childAt;
                                if (imageView.getDrawable() != null) {
                                    drawable2 = imageView.getDrawable();
                                } else {
                                    drawable2 = imageView.getBackground();
                                }
                                colorFilter = imageView.getColorFilter();
                                if (drawable2 == null) {
                                    if (B5 && u4 == 2) {
                                        i10 = M.G(M.f24667u);
                                    } else {
                                        i10 = 0;
                                    }
                                    this.mIconHost.j0(drawable2, colorFilter, i10);
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                z10 = z12;
                                z9 = B5;
                            }
                        }
                        colorFilter = null;
                        drawable2 = null;
                        if (drawable2 == null) {
                        }
                        z10 = z12;
                        z9 = B5;
                    } else if (view instanceof ImageView) {
                        ImageView imageView2 = (ImageView) view;
                        if (imageView2.getBackground() != null) {
                            drawable = imageView2.getBackground();
                        } else {
                            drawable = imageView2.getDrawable();
                        }
                        if (drawable != null) {
                            this.mIconHost.j0(drawable, imageView2.getColorFilter(), 0);
                            z9 = false;
                            z10 = true;
                        }
                    }
                    if (!z10 && bitmap != null && !bitmap.isRecycled()) {
                        z9 = bindFallbackBitmapStyled(bitmap, u4, launcher.isDarkMode);
                        z10 = true;
                    }
                    if (!z10 && view != null) {
                        parent = view.getParent();
                        if (parent instanceof FolderIcon) {
                            z9 = ((FolderIcon) parent).B();
                            C2187i c2187i = this.mIconHost;
                            c2187i.f24776S0 = null;
                            c2187i.f24777T0 = null;
                            c2187i.U0 = null;
                            c2187i.f24778V0 = view;
                            c2187i.f24779W0 = 0;
                            c2187i.f24780X0 = 0;
                            c2187i.invalidate();
                            z11 = true;
                            z10 = true;
                            if (!z10) {
                                return false;
                            }
                            this.mIconHost.f24781Y0 = z11;
                            configureIconHostGlass(launcher, z9, i8, i9);
                            if (z9 || z8) {
                                z13 = true;
                            }
                            configureCardAppearance(u4, z7, z13);
                            if (isAttachedToWindow() && this.mIconW > 0 && this.mIconH > 0) {
                                S1.e(2, this.mIconHost);
                                S1.d(this.mIconHost);
                                this.mAppliedIconHwLayer = true;
                                S1.e(2, this.mCardHost);
                                S1.d(this.mCardHost);
                                this.mAppliedCardHwLayer = true;
                            }
                            return true;
                        }
                    }
                    z11 = false;
                    if (!z10) {
                    }
                }
                z9 = false;
                z10 = false;
                if (!z10) {
                    z9 = bindFallbackBitmapStyled(bitmap, u4, launcher.isDarkMode);
                    z10 = true;
                }
                if (!z10) {
                    parent = view.getParent();
                    if (parent instanceof FolderIcon) {
                    }
                }
                z11 = false;
                if (!z10) {
                }
            }
        }
        z8 = false;
        if (z5) {
            parent2 = view.getParent();
            if (!(parent2 instanceof BubbleTextView)) {
            }
            if (!z10) {
            }
            if (!z10) {
            }
            z11 = false;
            if (!z10) {
            }
        }
        z9 = false;
        z10 = false;
        if (!z10) {
        }
        if (!z10) {
        }
        z11 = false;
        if (!z10) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        releaseFlightHardwareLayers();
        super.onDetachedFromWindow();
    }

    public void resetAndHide() {
        releaseFlightHardwareLayers();
        this.mCardHost.setVisibility(4);
        this.mCardHost.setAlpha(0.0f);
        this.mCardHost.setTranslationX(0.0f);
        this.mCardHost.setTranslationY(0.0f);
        this.mCardHost.setScaleX(1.0f);
        this.mCardHost.setScaleY(1.0f);
        C2187i c2187i = this.mIconHost;
        c2187i.f24776S0 = null;
        c2187i.f24777T0 = null;
        c2187i.U0 = null;
        c2187i.f24778V0 = null;
        c2187i.f24779W0 = 0;
        c2187i.f24780X0 = 0;
        c2187i.setTranslationX(0.0f);
        this.mIconHost.setTranslationY(0.0f);
        this.mIconHost.setScaleX(1.0f);
        this.mIconHost.setScaleY(1.0f);
        if (this.mIconHost.getAlpha() != 1.0f) {
            this.mIconHost.setAlpha(1.0f);
        }
        setVisibility(4);
    }

    public void trimMemory() {
        if (getVisibility() != 0) {
            releaseFlightHardwareLayers();
            this.mAppliedShapeVersion = -1;
            this.mAppliedOpticalVersion = -1;
            this.mAppliedHighlightAngle = Float.NaN;
            C2187i c2187i = this.mIconHost;
            c2187i.f24776S0 = null;
            c2187i.f24777T0 = null;
            c2187i.U0 = null;
            c2187i.f24778V0 = null;
            c2187i.f24779W0 = 0;
            c2187i.f24780X0 = 0;
            if (c2187i.B()) {
                this.mIconHost.setGlassEnabled(false);
            }
        }
    }

    public void updateFrame(float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = (f6 + f8) * 0.5f;
        float f13 = (f7 + f9) * 0.5f;
        float f14 = f8 - f6;
        float f15 = f9 - f7;
        float clamp01 = clamp01(f10);
        if (clamp01 > 0.01f && f14 > 1.0f && f15 > 1.0f) {
            if (this.mCardHost.getVisibility() != 0) {
                this.mCardHost.setVisibility(0);
            }
            this.mCardHost.setTranslationX(f12 - 128.0f);
            this.mCardHost.setTranslationY(f13 - 128.0f);
            this.mCardHost.setScaleX(f14 / 256.0f);
            this.mCardHost.setScaleY(f15 / 256.0f);
            this.mCardHost.setAlpha(clamp01);
        } else if (this.mCardHost.getVisibility() != 4) {
            this.mCardHost.setVisibility(4);
            this.mCardHost.setAlpha(0.0f);
        }
        this.mIconHost.setTranslationX(f12 - (this.mIconW * 0.5f));
        this.mIconHost.setTranslationY(f13 - (this.mIconH * 0.5f));
        this.mIconHost.setScaleX(f11);
        this.mIconHost.setScaleY(f11);
    }

    public AppTransitionOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [w3.h, android.view.View] */
    public AppTransitionOverlayView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.mIconW = 0;
        this.mIconH = 0;
        this.mAppliedShapeVersion = -1;
        this.mAppliedOpticalVersion = -1;
        this.mAppliedHighlightAngle = Float.NaN;
        this.mAppliedIconHwLayer = false;
        this.mAppliedCardHwLayer = false;
        setWillNotDraw(true);
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        setFocusable(false);
        this.mCardStrokePx = Math.max(1.2f, context.getResources().getDisplayMetrics().density);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.mCardDrawable = gradientDrawable;
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(56.32f);
        ?? view = new View(context);
        view.setClickable(false);
        view.setFocusable(false);
        view.setVisibility(4);
        this.mCardHost = view;
        view.setBackground(gradientDrawable);
        addView((View) view, new FrameLayout.LayoutParams(CARD_BASE_SIZE_PX, CARD_BASE_SIZE_PX));
        view.measure(View.MeasureSpec.makeMeasureSpec(CARD_BASE_SIZE_PX, 1073741824), View.MeasureSpec.makeMeasureSpec(CARD_BASE_SIZE_PX, 1073741824));
        view.layout(0, 0, CARD_BASE_SIZE_PX, CARD_BASE_SIZE_PX);
        view.setPivotX(128.0f);
        view.setPivotY(128.0f);
        C2187i c2187i = new C2187i(context);
        this.mIconHost = c2187i;
        addView(c2187i, new FrameLayout.LayoutParams(1, 1));
    }
}
