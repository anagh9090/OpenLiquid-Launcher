package com.luutinhit.launcher6;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.gms.internal.ads.RunnableC0978n;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.util.BadgeTextView;
import com.luutinhit.launcher6.util.CustomIconView;
import com.luutinhit.launcher6.util.DeleteCircleView;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import m3.InterfaceC1961i;
import o4.RunnableC1991b;
import p4.C2018a;
import s3.C2117f;
import t4.AbstractC2142f;
import w3.AbstractC2180b;
import w3.C2192n;
import w3.C2194p;

/* loaded from: classes.dex */
public class BubbleTextView extends LiquidGlassView implements InterfaceC1631o, InterfaceC1961i {

    /* renamed from: P0, reason: collision with root package name */
    public final Launcher f16572P0;

    /* renamed from: Q0, reason: collision with root package name */
    public Drawable f16573Q0;

    /* renamed from: R0, reason: collision with root package name */
    public Bitmap f16574R0;

    /* renamed from: S0, reason: collision with root package name */
    public final V1.l f16575S0;

    /* renamed from: T0, reason: collision with root package name */
    public final Z2 f16576T0;
    public float U0;

    /* renamed from: V0, reason: collision with root package name */
    public final boolean f16577V0;

    /* renamed from: W0, reason: collision with root package name */
    public final int f16578W0;

    /* renamed from: X0, reason: collision with root package name */
    public final float f16579X0;

    /* renamed from: Y0, reason: collision with root package name */
    public final int f16580Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public int f16581Z0;

    /* renamed from: a1, reason: collision with root package name */
    public boolean f16582a1;

    /* renamed from: b1, reason: collision with root package name */
    public boolean f16583b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f16584c1;

    /* renamed from: d1, reason: collision with root package name */
    public boolean f16585d1;

    /* renamed from: e1, reason: collision with root package name */
    public int f16586e1;

    /* renamed from: f1, reason: collision with root package name */
    public int f16587f1;

    /* renamed from: g1, reason: collision with root package name */
    public final CustomIconView f16588g1;
    public final TextViewCustomFont h1;

    /* renamed from: i1, reason: collision with root package name */
    public final DeleteCircleView f16589i1;
    public final BadgeTextView j1;

    /* renamed from: k1, reason: collision with root package name */
    public String f16590k1;

    /* renamed from: l1, reason: collision with root package name */
    public P2 f16591l1;
    public int[] m1;

    /* renamed from: n1, reason: collision with root package name */
    public boolean f16592n1;

    /* renamed from: o1, reason: collision with root package name */
    public final ObjectAnimator f16593o1;

    /* renamed from: p1, reason: collision with root package name */
    public final ObjectAnimator f16594p1;

    /* renamed from: q1, reason: collision with root package name */
    public final PropertyValuesHolder f16595q1;

    /* renamed from: r1, reason: collision with root package name */
    public final PropertyValuesHolder f16596r1;

    /* renamed from: s1, reason: collision with root package name */
    public final RunnableC1562d f16597s1;

    /* renamed from: t1, reason: collision with root package name */
    public final LauncherApps f16598t1;

    /* renamed from: u1, reason: collision with root package name */
    public List f16599u1;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f16600v1;
    public boolean w1;

    /* renamed from: x1, reason: collision with root package name */
    public static final SparseArray f16569x1 = new SparseArray(2);

    /* renamed from: y1, reason: collision with root package name */
    public static boolean f16570y1 = false;

    /* renamed from: z1, reason: collision with root package name */
    public static float f16571z1 = 0.4f;

    /* renamed from: A1, reason: collision with root package name */
    public static float f16566A1 = 0.35f;

    /* renamed from: B1, reason: collision with root package name */
    public static float f16567B1 = 0.3f;

    /* renamed from: C1, reason: collision with root package name */
    public static float f16568C1 = 2.0f;

    public BubbleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Resources.Theme getPreloaderTheme() {
        int i6;
        Object tag = getTag();
        if ((tag instanceof W2) && ((W2) tag).f18359m >= 0) {
            i6 = R.style.PreloadIcon_Folder;
        } else {
            i6 = R.style.PreloadIcon;
        }
        SparseArray sparseArray = f16569x1;
        Resources.Theme theme = (Resources.Theme) sparseArray.get(i6);
        if (theme == null) {
            Resources.Theme newTheme = getResources().newTheme();
            newTheme.applyStyle(i6, true);
            sparseArray.put(i6, newTheme);
            return newTheme;
        }
        return theme;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean j0(Drawable drawable, boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        if (drawable instanceof FastBitmapDrawable) {
            FastBitmapDrawable fastBitmapDrawable = (FastBitmapDrawable) drawable;
            if (z5) {
                fastBitmapDrawable.getClass();
                if (AbstractC2180b.q() && !fastBitmapDrawable.f16806m && !fastBitmapDrawable.f16790A && AbstractC2180b.p(fastBitmapDrawable.f16797b)) {
                    z11 = true;
                    if (fastBitmapDrawable.f16791B == z11 || z6) {
                        fastBitmapDrawable.f16791B = z11;
                        fastBitmapDrawable.h();
                        return true;
                    }
                }
            }
            z11 = false;
            if (fastBitmapDrawable.f16791B == z11) {
            }
            fastBitmapDrawable.f16791B = z11;
            fastBitmapDrawable.h();
            return true;
        }
        if (drawable instanceof C2192n) {
            C2192n c2192n = (C2192n) drawable;
            if (z5) {
                c2192n.getClass();
                if (AbstractC2180b.q()) {
                    z9 = true;
                    if (c2192n.f24815I == z9) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10 || z6) {
                        c2192n.f24815I = z9;
                        boolean a6 = c2192n.a();
                        if (!z10 || a6) {
                            c2192n.invalidateSelf();
                            return true;
                        }
                    }
                }
            }
            z9 = false;
            if (c2192n.f24815I == z9) {
            }
            if (!z10) {
            }
            c2192n.f24815I = z9;
            boolean a62 = c2192n.a();
            if (!z10) {
            }
            c2192n.invalidateSelf();
            return true;
        }
        if (drawable instanceof C2194p) {
            C2194p c2194p = (C2194p) drawable;
            if (z5) {
                c2194p.getClass();
                if (AbstractC2180b.q()) {
                    z7 = true;
                    if (c2194p.f24862C == z7) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (!z8 || z6) {
                        c2194p.f24862C = z7;
                        if (z8) {
                            c2194p.f24892t = true;
                        }
                        boolean a7 = c2194p.a();
                        if (!z8 || a7) {
                            c2194p.invalidateSelf();
                            return true;
                        }
                    }
                }
            }
            z7 = false;
            if (c2194p.f24862C == z7) {
            }
            if (!z8) {
            }
            c2194p.f24862C = z7;
            if (z8) {
            }
            boolean a72 = c2194p.a();
            if (!z8) {
            }
            c2194p.invalidateSelf();
            return true;
        }
        return false;
    }

    public static void n0(LiquidGlassView liquidGlassView) {
        if (!AbstractC2180b.q()) {
            return;
        }
        Context context = liquidGlassView.getContext();
        if (!f16570y1 && context != null) {
            TypedValue typedValue = new TypedValue();
            try {
                context.getResources().getValue(R.dimen.icon_glass_refraction_height_fraction, typedValue, true);
                f16571z1 = typedValue.getFloat();
                context.getResources().getValue(R.dimen.icon_glass_refraction_amount_fraction, typedValue, true);
                f16566A1 = typedValue.getFloat();
                context.getResources().getValue(R.dimen.icon_glass_chromatic_aberration, typedValue, true);
                f16567B1 = typedValue.getFloat();
                f16568C1 = context.getResources().getDimension(R.dimen.icon_glass_stroke_width);
            } catch (Throwable unused) {
            }
            f16570y1 = true;
        }
        liquidGlassView.setCornerRadiusFraction(com.luutinhit.launcher6.ioslauncher.j.f18400c);
        liquidGlassView.setRefractionHeightFraction(f16571z1);
        liquidGlassView.setRefractionAmountFraction(f16566A1);
        liquidGlassView.setChromaticAberration(f16567B1);
        liquidGlassView.setHighlightAngle(w3.P.f24693c);
        liquidGlassView.setStrokeWidthPx(f16568C1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIconNameHardwareLayer(boolean z5) {
        int i6;
        TextViewCustomFont textViewCustomFont = this.h1;
        if (textViewCustomFont != null) {
            if (!z5 || textViewCustomFont.getVisibility() == 0) {
                if (z5) {
                    i6 = 2;
                } else {
                    i6 = 0;
                }
                if (textViewCustomFont.getLayerType() != i6) {
                    textViewCustomFont.setLayerType(i6, null);
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final boolean X() {
        CustomIconView customIconView;
        if (super.X() && (customIconView = this.f16588g1) != null && customIconView.getVisibility() == 0 && customIconView.getAlpha() > 0.01f) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.f16575S0.c();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.f16600v1) {
            return;
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j6) {
        if (this.w1 && view == this.h1) {
            return false;
        }
        return super.drawChild(canvas, view, j6);
    }

    public Bitmap getBitmapIcon() {
        return this.f16574R0;
    }

    public String getComponentName() {
        return this.f16590k1;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getCornerRadius() {
        if (getCornerRadiusFraction() >= 0.0f) {
            return super.getCornerRadius();
        }
        return this.f16579X0;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public boolean getDefaultGlassEnabled() {
        return false;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        CustomIconView customIconView = this.f16588g1;
        if (customIconView != null && customIconView.getHeight() > 0) {
            return customIconView.getHeight();
        }
        return this.f16578W0;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        int i6;
        CustomIconView customIconView = this.f16588g1;
        if (customIconView != null && customIconView.getWidth() > 0 && customIconView.getHeight() > 0) {
            return customIconView.getLeft();
        }
        int width = getWidth();
        int i7 = this.f16578W0;
        if (width > 0) {
            i6 = getWidth();
        } else {
            Launcher launcher = this.f16572P0;
            if (launcher != null) {
                i6 = launcher.mDeviceProfile.f17783N;
            } else {
                i6 = i7;
            }
        }
        return ((Math.max(0, (i6 - getPaddingLeft()) - getPaddingRight()) - i7) * 0.5f) + getPaddingLeft();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        int i6;
        CustomIconView customIconView = this.f16588g1;
        if (customIconView != null && customIconView.getWidth() > 0 && customIconView.getHeight() > 0) {
            return customIconView.getTop();
        }
        int height = getHeight();
        Launcher launcher = this.f16572P0;
        int i7 = this.f16578W0;
        if (height > 0) {
            i6 = getHeight();
        } else if (launcher != null) {
            i6 = launcher.mDeviceProfile.f17784O;
        } else {
            i6 = i7;
        }
        int i8 = 0;
        TextViewCustomFont textViewCustomFont = this.h1;
        if (textViewCustomFont != null && textViewCustomFont.getVisibility() != 8) {
            if (textViewCustomFont.getMeasuredHeight() > 0) {
                i8 = textViewCustomFont.getMeasuredHeight();
            } else if (launcher != null) {
                i8 = launcher.mDeviceProfile.f17778I;
            }
            return ((i6 - getPaddingBottom()) - i8) - i7;
        }
        int max = Math.max(0, (i6 - getPaddingTop()) - getPaddingBottom());
        return (Math.max(0, max - i7) * 0.5f) + getPaddingTop();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        CustomIconView customIconView = this.f16588g1;
        if (customIconView != null && customIconView.getWidth() > 0) {
            return customIconView.getWidth();
        }
        return this.f16578W0;
    }

    public Drawable getIcon() {
        return this.f16573Q0;
    }

    public int getIconSize() {
        return this.f16578W0;
    }

    public CustomIconView getIconView() {
        return this.f16588g1;
    }

    public int[] getLocationIcon() {
        int[] iArr = this.m1;
        if (iArr != null) {
            return iArr;
        }
        return getLocationIconViewOnScreen();
    }

    public int[] getLocationIconViewOnScreen() {
        int[] iArr = new int[2];
        getIconView().getLocationOnScreen(iArr);
        return iArr;
    }

    public TextView getName() {
        return this.h1;
    }

    public String getPackageName() {
        String str = this.f16590k1;
        if (str == null) {
            return null;
        }
        if (str.contains("/")) {
            ComponentName unflattenFromString = ComponentName.unflattenFromString(this.f16590k1);
            if (unflattenFromString == null) {
                return null;
            }
            return unflattenFromString.getPackageName();
        }
        return this.f16590k1;
    }

    public List<ShortcutInfo> getShortcutInfoList() {
        return this.f16599u1;
    }

    public void k0(C1558c c1558c) {
        if (c1558c != null) {
            ComponentName componentName = c1558c.f17842E;
            if (componentName != null) {
                this.f16590k1 = componentName.flattenToString();
            }
            FastBitmapDrawable createIconDrawable = this.f16572P0.createIconDrawable(c1558c.f17840C);
            if (c1558c.c()) {
                createIconDrawable.i(EnumC1655u0.DISABLED);
            }
            r0(createIconDrawable, this.f16578W0);
            setText(c1558c.f18371y);
            CharSequence charSequence = c1558c.f18372z;
            if (charSequence != null) {
                setContentDescription(charSequence);
            }
            super.setTag(c1558c);
            x0();
        }
    }

    public final void l0(C2117f c2117f) {
        this.f16590k1 = c2117f.f24058D;
        r0(this.f16572P0.createIconDrawable(c2117f.f24056B), this.f16578W0);
        setText(c2117f.f18371y);
        CharSequence charSequence = c2117f.f18372z;
        if (charSequence != null) {
            setContentDescription(charSequence);
        }
        super.setTag(c2117f);
        x0();
    }

    public final void m0(W2 w22, X0 x02, boolean z5) {
        if (w22 != null) {
            if (w22.g() != null) {
                this.f16590k1 = w22.g().flattenToString();
            }
            if (w22.f17433G == null) {
                w22.i(x02);
            }
            Bitmap bitmap = w22.f17433G;
            this.f16574R0 = bitmap;
            bitmap.getWidth();
            this.f16574R0.getHeight();
            FastBitmapDrawable createIconDrawable = this.f16572P0.createIconDrawable(this.f16574R0);
            if (w22.c()) {
                createIconDrawable.i(EnumC1655u0.DISABLED);
            }
            r0(createIconDrawable, this.f16578W0);
            CharSequence charSequence = w22.f18372z;
            if (charSequence != null) {
                setContentDescription(charSequence);
            }
            setText(w22.f18371y);
            setTag(w22);
            if (z5 || w22.h(3)) {
                o0(z5);
            }
        }
    }

    public final void o0(boolean z5) {
        W2 w22;
        int i6;
        String string;
        PreloadIconDrawable preloadIconDrawable;
        if ((getTag() instanceof W2) && (w22 = (W2) getTag()) != null) {
            if (w22.g() != null) {
                this.f16590k1 = w22.g().flattenToString();
            }
            if (w22.h(3)) {
                if (w22.h(4)) {
                    i6 = w22.f17436J;
                } else {
                    i6 = 0;
                }
            } else {
                i6 = 100;
            }
            if (i6 > 0) {
                string = getContext().getString(R.string.app_downloading_title, w22.f18371y, NumberFormat.getPercentInstance().format(i6 * 0.01d));
            } else {
                string = getContext().getString(R.string.app_waiting_download_title, w22.f18371y);
            }
            setContentDescription(string);
            Drawable drawable = this.f16573Q0;
            if (drawable != null) {
                if (drawable instanceof PreloadIconDrawable) {
                    preloadIconDrawable = (PreloadIconDrawable) drawable;
                } else {
                    preloadIconDrawable = new PreloadIconDrawable(this.f16573Q0, getPreloaderTheme());
                    r0(preloadIconDrawable, this.f16578W0);
                }
                preloadIconDrawable.setLevel(i6);
                if (z5 && preloadIconDrawable.f17300i <= -1.0f) {
                    ObjectAnimator objectAnimator = preloadIconDrawable.f17301j;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                    preloadIconDrawable.setAnimationProgress(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(preloadIconDrawable, "animationProgress", 0.0f, 1.0f);
                    preloadIconDrawable.f17301j = ofFloat;
                    ofFloat.start();
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
        } catch (Throwable unused) {
        }
        Drawable drawable = this.f16573Q0;
        if (drawable instanceof PreloadIconDrawable) {
            ((PreloadIconDrawable) drawable).a(getPreloaderTheme());
        }
        this.U0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        t0(false);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f16597s1);
        ObjectAnimator objectAnimator = this.f16593o1;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f16593o1.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f16594p1;
        if (objectAnimator2 != null && objectAnimator2.isRunning()) {
            this.f16594p1.cancel();
        }
        setIconNameHardwareLayer(false);
        this.f16592n1 = false;
        Drawable drawable = this.f16573Q0;
        boolean z5 = drawable instanceof C2194p;
        Launcher launcher = this.f16572P0;
        if (z5) {
            launcher.removeOnTinyDBChangeListener((C2194p) drawable);
        } else if (drawable instanceof C2192n) {
            launcher.removeOnTinyDBChangeListener((C2192n) drawable);
        }
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i6, KeyEvent keyEvent) {
        this.f16583b1 = true;
        boolean onKeyUp = super.onKeyUp(i6, keyEvent);
        this.f16583b1 = false;
        w0();
        return onKeyUp;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        boolean z6;
        C1555b0 c1555b0;
        float f6;
        int i12;
        int i13;
        float f7;
        int i14;
        int i15 = i8 - i6;
        int i16 = i9 - i7;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int max = Math.max(0, (i15 - paddingLeft) - paddingRight);
        int max2 = Math.max(0, (i16 - paddingTop) - paddingBottom);
        CustomIconView customIconView = this.f16588g1;
        int measuredWidth = customIconView.getMeasuredWidth();
        int i17 = this.f16578W0;
        if (measuredWidth > 0) {
            i10 = customIconView.getMeasuredWidth();
        } else {
            i10 = i17;
        }
        if (customIconView.getMeasuredHeight() > 0) {
            i17 = customIconView.getMeasuredHeight();
        }
        int i18 = ((max - i10) / 2) + paddingLeft;
        TextViewCustomFont textViewCustomFont = this.h1;
        if (textViewCustomFont.getVisibility() != 8) {
            int i19 = i16 - paddingBottom;
            int measuredHeight = i19 - textViewCustomFont.getMeasuredHeight();
            textViewCustomFont.layout(paddingLeft, measuredHeight, i15 - paddingRight, i19);
            i11 = measuredHeight - i17;
        } else {
            i11 = paddingTop + ((max2 - i17) / 2);
        }
        int i20 = i10 + i18;
        customIconView.layout(i18, i11, i20, i17 + i11);
        Launcher launcher = this.f16572P0;
        if (launcher != null && launcher.isRTL) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (launcher != null) {
            c1555b0 = launcher.mDeviceProfile;
        } else {
            c1555b0 = null;
        }
        DeleteCircleView deleteCircleView = this.f16589i1;
        if (deleteCircleView.getVisibility() != 8) {
            int measuredWidth2 = deleteCircleView.getMeasuredWidth();
            int measuredHeight2 = deleteCircleView.getMeasuredHeight();
            if (z6) {
                i14 = i20 - measuredWidth2;
            } else {
                i14 = i18;
            }
            deleteCircleView.layout(i14, i11, measuredWidth2 + i14, measuredHeight2 + i11);
        }
        BadgeTextView badgeTextView = this.j1;
        if (badgeTextView.getVisibility() != 8) {
            int measuredWidth3 = badgeTextView.getMeasuredWidth();
            int measuredHeight3 = badgeTextView.getMeasuredHeight();
            if (c1555b0 != null) {
                i12 = c1555b0.f17771B;
            } else {
                i12 = this.f16580Y0;
            }
            if (c1555b0 != null) {
                i13 = c1555b0.f17772C;
            } else {
                i13 = 0;
            }
            if (z6) {
                f7 = (i12 * 0.5f) + (i18 - i13);
            } else {
                f7 = (i20 + i13) - (i12 * 0.5f);
            }
            float f8 = (i12 * 0.5f) + (i11 - i13);
            int round = Math.round(f7 - (measuredWidth3 * 0.5f));
            int round2 = Math.round(f8 - (measuredHeight3 * 0.5f));
            badgeTextView.layout(round, round2, measuredWidth3 + round, measuredHeight3 + round2);
        }
        int measuredHeight4 = textViewCustomFont.getMeasuredHeight();
        if (c1555b0 != null) {
            if (measuredHeight4 > 0) {
                c1555b0.f17778I = measuredHeight4;
                c1555b0.f17785P = Math.max(0, (c1555b0.f17774E * 2) - Math.max(0, (c1555b0.f17784O - c1555b0.f17782M) - Math.max(0, measuredHeight4)));
            }
            int i21 = -c1555b0.f17772C;
            if (z6) {
                f6 = -i21;
            } else {
                f6 = i21;
            }
            deleteCircleView.setTranslationX(f6);
            deleteCircleView.setTranslationY(i21);
        }
        if (B()) {
            G();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        boolean z5;
        int i8;
        int i9;
        int makeMeasureSpec;
        int i10;
        C1555b0 c1555b0;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i11 = this.f16578W0;
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        this.f16588g1.measure(makeMeasureSpec2, makeMeasureSpec2);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        TextViewCustomFont textViewCustomFont = this.h1;
        int i12 = 0;
        if (textViewCustomFont.getVisibility() != 8) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mode == 1073741824) {
            int max = Math.max(0, (size - paddingLeft) - paddingRight);
            if (z5) {
                textViewCustomFont.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
        } else {
            if (z5) {
                if (mode == Integer.MIN_VALUE) {
                    i9 = Math.max(0, (size - paddingLeft) - paddingRight);
                } else {
                    i9 = 0;
                }
                if (mode == Integer.MIN_VALUE) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, Integer.MIN_VALUE);
                } else {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                }
                textViewCustomFont.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(0, 0));
                i8 = textViewCustomFont.getMeasuredWidth();
            } else {
                i8 = 0;
            }
            size = View.resolveSize(Math.max(i11, i8) + paddingLeft + paddingRight, i6);
            int max2 = Math.max(0, (size - paddingLeft) - paddingRight);
            if (z5 && textViewCustomFont.getMeasuredWidth() != max2) {
                textViewCustomFont.measure(View.MeasureSpec.makeMeasureSpec(max2, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
        }
        if (z5) {
            i12 = textViewCustomFont.getMeasuredHeight();
        }
        int resolveSize = View.resolveSize(paddingTop + paddingBottom + i11 + i12, i7);
        DeleteCircleView deleteCircleView = this.f16589i1;
        int visibility = deleteCircleView.getVisibility();
        Launcher launcher = this.f16572P0;
        if (visibility != 8) {
            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(launcher.mDeviceProfile.f17771B, 1073741824);
            deleteCircleView.measure(makeMeasureSpec3, makeMeasureSpec3);
        }
        BadgeTextView badgeTextView = this.j1;
        if (badgeTextView.getVisibility() != 8) {
            if (launcher != null && (c1555b0 = launcher.mDeviceProfile) != null) {
                i10 = Up.d(1, c1555b0.f17771B, 0.9f);
            } else {
                i10 = this.f16580Y0;
            }
            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
            badgeTextView.measure(makeMeasureSpec4, makeMeasureSpec4);
        }
        setMeasuredDimension(size, resolveSize);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (r2 != 3) goto L32;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        Z2 z22 = this.f16576T0;
        boolean a6 = z22.a(motionEvent);
        V1.l lVar = this.f16575S0;
        if (a6) {
            lVar.c();
            onTouchEvent = true;
        }
        int action = motionEvent.getAction();
        Launcher launcher = this.f16572P0;
        RunnableC1562d runnableC1562d = this.f16597s1;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!f3.C(this, motionEvent.getX(), motionEvent.getY(), this.U0)) {
                        removeCallbacks(runnableC1562d);
                        lVar.c();
                        if (!launcher.isOpeningFloatingMenu()) {
                            p0();
                            return onTouchEvent;
                        }
                    }
                }
            }
            removeCallbacks(runnableC1562d);
            setStayPressed(false);
            launcher.onTouchIcon(this, motionEvent);
            lVar.c();
            return onTouchEvent;
        }
        if (!this.f16583b1) {
            this.f16582a1 = true;
            w0();
        }
        if (!z22.f17541a) {
            lVar.e();
        }
        if (!launcher.isShaking() && !launcher.isWidgetsViewVisible()) {
            removeCallbacks(runnableC1562d);
            this.f16592n1 = false;
            this.m1 = getLocationIconViewOnScreen();
            postDelayed(runnableC1562d, ViewConfiguration.getTapTimeout() + 200);
        }
        return onTouchEvent;
    }

    public final void p0() {
        PropertyValuesHolder propertyValuesHolder = this.f16596r1;
        PropertyValuesHolder propertyValuesHolder2 = this.f16595q1;
        ObjectAnimator objectAnimator = this.f16594p1;
        removeCallbacks(this.f16597s1);
        ObjectAnimator objectAnimator2 = this.f16593o1;
        if (objectAnimator2 != null && objectAnimator2.isRunning()) {
            objectAnimator2.cancel();
        }
        boolean z5 = this.f16592n1;
        this.f16592n1 = false;
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        if (Math.abs(scaleX - 1.0f) < 0.001f && Math.abs(scaleY - 1.0f) < 0.001f) {
            if (z5) {
                setScaleX(1.0f);
                setScaleY(1.0f);
                return;
            }
            return;
        }
        if (objectAnimator != null && propertyValuesHolder2 != null && propertyValuesHolder != null) {
            if (objectAnimator.isRunning()) {
                objectAnimator.cancel();
            }
            propertyValuesHolder2.setFloatValues(scaleX, 1.0f);
            propertyValuesHolder.setFloatValues(scaleY, 1.0f);
            objectAnimator.start();
            return;
        }
        setScaleX(1.0f);
        setScaleY(1.0f);
    }

    public void q0() {
        t0(true);
    }

    public final void r0(Drawable drawable, int i6) {
        Drawable drawable2;
        CustomIconView customIconView = this.f16588g1;
        customIconView.getWidth();
        this.f16573Q0 = drawable;
        String str = this.f16590k1;
        if (str != null && ((str.contains("clock") || this.f16590k1.contains("ch.bitspin.timely") || (this.f16590k1.contains("organizer") && !this.f16590k1.contains("microsoft"))) && !this.f16590k1.contains("wearable"))) {
            customIconView.setClockView(true);
            float f6 = i6;
            this.f16573Q0 = new C2194p(getContext(), f6, f6);
        } else {
            String str2 = this.f16590k1;
            if (str2 != null && str2.contains("calendar")) {
                float f7 = i6;
                this.f16573Q0 = new C2192n(getContext(), f7, f7);
            }
        }
        if (i6 != -1 && (drawable2 = this.f16573Q0) != null) {
            drawable2.setBounds(0, 0, i6, i6);
        }
        customIconView.setBackgroundDrawable(this.f16573Q0);
        t0(false);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (!this.f16584c1) {
            super.requestLayout();
        }
    }

    public final void s0() {
        Pair pair;
        Object tag = getTag();
        if (tag instanceof C1558c) {
            C1558c c1558c = (C1558c) tag;
            pair = Pair.create(c1558c.f17842E, Integer.valueOf(c1558c.f17844G));
        } else {
            if (tag instanceof W2) {
                W2 w22 = (W2) tag;
                ComponentName g = w22.g();
                if (w22.f18358l == 0 && g != null) {
                    pair = Pair.create(g, Integer.valueOf(w22.f17437K));
                }
            }
            pair = null;
        }
        DeleteCircleView deleteCircleView = this.f16589i1;
        if (pair == null && (tag instanceof W2)) {
            if (((W2) tag).f18358l == 1) {
                deleteCircleView.b(0, true);
            }
        } else if (pair != null) {
            deleteCircleView.b(0, true);
        }
    }

    public void setGlassEligibleSurface(boolean z5) {
        if (this.f16585d1 == z5) {
            return;
        }
        this.f16585d1 = z5;
        t0(false);
    }

    public void setLongPressTimeout(int i6) {
        this.f16575S0.f3711c = i6;
    }

    public void setStayPressed(boolean z5) {
        this.f16582a1 = z5;
        w0();
    }

    @Override // m3.InterfaceC1961i
    public void setSuppressDrawForCapture(boolean z5) {
        this.f16600v1 = z5;
    }

    public void setSuppressNameDraw(boolean z5) {
        this.w1 = z5;
    }

    @Override // android.view.View
    public void setTag(final Object obj) {
        if (obj != null) {
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
            HandlerThread handlerThread = LauncherModel.f17119A;
            Objects.toString(abstractC1584i1);
            LauncherModel.A(new RunnableC0978n(abstractC1584i1.f18357k, abstractC1584i1, new Throwable().getStackTrace()));
            try {
                new C2018a(new Callable() { // from class: com.luutinhit.launcher6.E
                    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
                    
                        r7 = r6.getShortLabel();
                     */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object call() {
                        LauncherApps launcherApps;
                        boolean hasShortcutHostPermission;
                        String str;
                        String str2;
                        List shortcuts;
                        CharSequence shortLabel;
                        String id;
                        CharSequence shortLabel2;
                        String id2;
                        Object obj2 = obj;
                        SparseArray sparseArray = BubbleTextView.f16569x1;
                        BubbleTextView bubbleTextView = BubbleTextView.this;
                        try {
                            if (f3.e && (launcherApps = bubbleTextView.f16598t1) != null) {
                                hasShortcutHostPermission = launcherApps.hasShortcutHostPermission();
                                if (hasShortcutHostPermission && (str = bubbleTextView.f16590k1) != null) {
                                    if (str.contains("/")) {
                                        ComponentName unflattenFromString = ComponentName.unflattenFromString(bubbleTextView.f16590k1);
                                        if (unflattenFromString != null) {
                                            str2 = unflattenFromString.getPackageName();
                                        } else {
                                            str2 = null;
                                        }
                                    } else {
                                        str2 = bubbleTextView.f16590k1;
                                    }
                                    if (str2 != null) {
                                        Q.a.g();
                                        LauncherApps.ShortcutQuery a6 = Q.a.a();
                                        a6.setQueryFlags(9);
                                        a6.setPackage(str2);
                                        shortcuts = launcherApps.getShortcuts(a6, ((AbstractC1584i1) obj2).f18356A.f17880a);
                                        if (shortcuts != null && !shortcuts.isEmpty()) {
                                            ArrayList arrayList = new ArrayList(Math.min(shortcuts.size(), 4));
                                            for (int i6 = 0; i6 < shortcuts.size() && arrayList.size() < 4; i6++) {
                                                ShortcutInfo b2 = Q.a.b(shortcuts.get(i6));
                                                if (b2 != null && shortLabel != null && shortLabel.length() != 0) {
                                                    String charSequence = shortLabel.toString();
                                                    id = b2.getId();
                                                    int i7 = 0;
                                                    while (true) {
                                                        if (i7 < arrayList.size()) {
                                                            ShortcutInfo b6 = Q.a.b(arrayList.get(i7));
                                                            shortLabel2 = b6.getShortLabel();
                                                            id2 = b6.getId();
                                                            if (!id.equals(id2) && (shortLabel2 == null || !charSequence.contentEquals(shortLabel2))) {
                                                                i7++;
                                                            }
                                                        } else {
                                                            arrayList.add(b2);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            bubbleTextView.f16599u1 = arrayList;
                                        } else {
                                            bubbleTextView.f16599u1 = shortcuts;
                                        }
                                        Objects.toString(bubbleTextView.f16599u1);
                                        return Boolean.TRUE;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        return Boolean.FALSE;
                    }
                }).P(AbstractC2142f.f24195b).N(new RunnableC1991b(new com.bumptech.glide.manager.d(3), g4.b.a(), 1));
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                throw Up.h(th, "subscribeActual failed", th);
            }
        }
        super.setTag(obj);
    }

    public void setText(CharSequence charSequence) {
        this.h1.setText(charSequence);
    }

    public void setTextColor(int i6) {
        this.f16581Z0 = i6;
        this.h1.setTextColor(i6);
    }

    public void setTextVisibility(boolean z5) {
        int i6;
        TextViewCustomFont textViewCustomFont = this.h1;
        if (textViewCustomFont != null) {
            if (z5) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            if (textViewCustomFont.getVisibility() != i6) {
                textViewCustomFont.setVisibility(i6);
                requestLayout();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if (w3.AbstractC2180b.p(r0.f16797b) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
    
        if (r4.isRecycled() == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b7, code lost:
    
        if (isAttachedToWindow() != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x005d, code lost:
    
        if ((r0 instanceof w3.C2194p) == false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0(boolean z5) {
        boolean z6;
        boolean j02;
        CustomIconView customIconView;
        CustomIconView customIconView2;
        if (!AbstractC2180b.q()) {
            if (z5 && (customIconView2 = this.f16588g1) != null) {
                CustomIconView.e(customIconView2.getBackground());
                CustomIconView.e(customIconView2.getDrawable());
                return;
            }
            return;
        }
        boolean z7 = true;
        if (this.f16585d1 && w3.M.K() && this.f16572P0 != null) {
            Object tag = getTag();
            if (!(tag instanceof AbstractC1584i1) || !((AbstractC1584i1) tag).c()) {
                Drawable drawable = this.f16573Q0;
                if (drawable instanceof FastBitmapDrawable) {
                    FastBitmapDrawable fastBitmapDrawable = (FastBitmapDrawable) drawable;
                    if (!fastBitmapDrawable.f16790A) {
                        if (fastBitmapDrawable.f16799d != EnumC1655u0.DISABLED) {
                        }
                    }
                } else {
                    if (!(drawable instanceof C2192n)) {
                    }
                    z6 = true;
                }
                boolean z8 = this.f17900G0;
                if (!z6) {
                    setIgnoreGlobalToggle(true);
                    setFollowGlobalGlassStyleWhenIgnored(true);
                    int i6 = com.luutinhit.launcher6.ioslauncher.j.e;
                    int i7 = w3.P.f24692b.f24676a;
                    if ((this.f16586e1 != i6 || this.f16587f1 != i7) && AbstractC2180b.q()) {
                        n0(this);
                        this.f16586e1 = i6;
                        this.f16587f1 = i7;
                    }
                    if (getBackdropManager() == null) {
                        setBackdropManager(this.f16572P0.getLiquidGlassBackdropManager());
                    }
                    j02 = j0(this.f16573Q0, true, z5);
                    Drawable drawable2 = this.f16573Q0;
                    if (drawable2 instanceof FastBitmapDrawable) {
                        FastBitmapDrawable fastBitmapDrawable2 = (FastBitmapDrawable) drawable2;
                        if (fastBitmapDrawable2.f16791B) {
                            Bitmap bitmap = fastBitmapDrawable2.f16795F;
                            if (bitmap != null) {
                            }
                        }
                        z7 = false;
                        setGlassEnabled(z7);
                        if (z7) {
                            b0();
                        }
                    }
                } else {
                    j02 = j0(this.f16573Q0, false, z5);
                    setGlassEnabled(false);
                    setFollowGlobalGlassStyleWhenIgnored(false);
                    setIgnoreGlobalToggle(false);
                }
                customIconView = this.f16588g1;
                if (customIconView == null) {
                    if (z5 && !j02) {
                        CustomIconView.e(customIconView.getBackground());
                        CustomIconView.e(customIconView.getDrawable());
                        return;
                    } else {
                        if (z5 || z8 != this.f17900G0) {
                            customIconView.invalidate();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
        z6 = false;
        boolean z82 = this.f17900G0;
        if (!z6) {
        }
        customIconView = this.f16588g1;
        if (customIconView == null) {
        }
    }

    public void u0() {
        if (AbstractC2180b.q() && AbstractC2180b.q() && B()) {
            setMotionLodEnabled(true);
            b0();
        }
    }

    public void v0() {
        if (AbstractC2180b.q() && B()) {
            setMotionLodEnabled(false);
            b0();
        }
    }

    public final void w0() {
        Drawable drawable = this.f16573Q0;
        if (drawable instanceof FastBitmapDrawable) {
            FastBitmapDrawable fastBitmapDrawable = (FastBitmapDrawable) drawable;
            if ((getTag() instanceof AbstractC1584i1) && ((AbstractC1584i1) getTag()).c()) {
                fastBitmapDrawable.a(EnumC1655u0.DISABLED);
            } else if (this.f16582a1) {
                fastBitmapDrawable.a(EnumC1655u0.PRESSED);
            } else {
                fastBitmapDrawable.a(EnumC1655u0.NORMAL);
            }
        }
    }

    public final void x0() {
        P2 p22 = this.f16591l1;
        if (p22 != null) {
            ((Handler) p22.f17277m).removeCallbacks((B3.g) p22.f17276l);
            this.f16591l1 = null;
        }
        if (getTag() instanceof C1558c) {
            C1558c c1558c = (C1558c) getTag();
            if (c1558c.f17841D) {
                X0 x02 = T1.b().f17366b;
                x02.getClass();
                B3.g gVar = new B3.g(x02, c1558c, this, 14);
                Handler handler = x02.f17516d;
                handler.post(gVar);
                this.f16591l1 = new P2(3, gVar, handler);
                return;
            }
            return;
        }
        if (getTag() instanceof W2) {
            W2 w22 = (W2) getTag();
            if (w22.f17431E) {
                X0 x03 = T1.b().f17366b;
                x03.getClass();
                B3.g gVar2 = new B3.g(x03, w22, this, 14);
                Handler handler2 = x03.f17516d;
                handler2.post(gVar2);
                this.f16591l1 = new P2(3, gVar2, handler2);
                return;
            }
            return;
        }
        if (getTag() instanceof C2117f) {
            C2117f c2117f = (C2117f) getTag();
            if (c2117f.f24057C) {
                X0 x04 = T1.b().f17366b;
                x04.getClass();
                B3.g gVar3 = new B3.g(x04, c2117f, this, 14);
                Handler handler3 = x04.f17516d;
                handler3.post(gVar3);
                this.f16591l1 = new P2(3, gVar3, handler3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BubbleTextView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, 0);
        int i7 = 0;
        this.f16581Z0 = -1;
        this.f16583b1 = false;
        this.f16584c1 = false;
        int i8 = 1;
        this.f16585d1 = true;
        this.f16586e1 = -1;
        this.f16587f1 = -1;
        this.f16590k1 = "";
        this.f16592n1 = false;
        this.f16597s1 = new RunnableC1562d(2, this);
        this.f16598t1 = null;
        this.f16599u1 = null;
        this.f16600v1 = false;
        this.w1 = false;
        LayoutInflater.from(context).inflate(R.layout.bubble_icon_layout, (ViewGroup) this, true);
        this.f16588g1 = (CustomIconView) findViewById(R.id.icon_app);
        TextViewCustomFont textViewCustomFont = (TextViewCustomFont) findViewById(R.id.icon_name);
        this.h1 = textViewCustomFont;
        this.f16589i1 = (DeleteCircleView) findViewById(R.id.icon_delete);
        this.j1 = (BadgeTextView) findViewById(R.id.icon_badge);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20308f, 0, 0);
        this.f16577V0 = obtainStyledAttributes.getBoolean(4, false);
        textViewCustomFont.setVisibility(obtainStyledAttributes.getBoolean(1, false) ? 8 : 0);
        obtainStyledAttributes.recycle();
        Launcher launcher = (Launcher) context;
        this.f16572P0 = launcher;
        if (f3.e) {
            this.f16598t1 = (LauncherApps) context.getSystemService("launcherapps");
        }
        this.f16578W0 = launcher.getDeviceProfile().f17776G;
        this.f16579X0 = getResources().getDimensionPixelSize(R.dimen.icon_round_corner);
        this.f16580Y0 = getResources().getDimensionPixelSize(R.dimen.icon_badge_size);
        setClipChildren(false);
        setClipToPadding(false);
        textViewCustomFont.setTextSize(0, r7.f17777H);
        setTextColor(this.f16581Z0);
        textViewCustomFont.measure(0, 0);
        ObjectAnimator c6 = S1.c(this, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.96f, 1.1f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.96f, 1.1f));
        c6.addListener(new F(this, i7));
        c6.setDuration(368L);
        this.f16593o1 = c6;
        this.f16595q1 = PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.0f);
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.0f);
        this.f16596r1 = ofFloat;
        ObjectAnimator c7 = S1.c(this, this.f16595q1, ofFloat);
        c7.addListener(new F(this, i8));
        c7.setDuration(268L);
        this.f16594p1 = c7;
        this.f16575S0 = new V1.l(this);
        this.f16576T0 = new Z2(this);
        setAccessibilityDelegate(T1.b().f17369f);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f16581Z0 = colorStateList.getDefaultColor();
        this.h1.setTextColor(colorStateList);
    }
}
