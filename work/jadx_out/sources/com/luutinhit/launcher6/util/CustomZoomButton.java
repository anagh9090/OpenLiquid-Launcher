package com.luutinhit.launcher6.util;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.util.CustomZoomButton;
import l3.C1893f;
import l3.SharedPreferencesOnSharedPreferenceChangeListenerC1888a;
import m.P;
import m3.o;
import m3.p;
import w3.m0;

/* loaded from: classes.dex */
public class CustomZoomButton extends LiquidGlassView {

    /* renamed from: P0, reason: collision with root package name */
    public final P f19231P0;

    /* renamed from: Q0, reason: collision with root package name */
    public SharedPreferencesOnSharedPreferenceChangeListenerC1888a f19232Q0;

    /* renamed from: R0, reason: collision with root package name */
    public GradientDrawable f19233R0;

    /* renamed from: S0, reason: collision with root package name */
    public final RectF f19234S0;

    /* renamed from: T0, reason: collision with root package name */
    public final int[] f19235T0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomZoomButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float f6;
        int i6;
        boolean z5;
        boolean z6 = false;
        CharSequence charSequence = null;
        this.f19232Q0 = null;
        this.f19233R0 = null;
        this.f19234S0 = new RectF();
        this.f19235T0 = new int[2];
        setScaleX(0.0f);
        setScaleY(0.0f);
        setCornerRadiusFraction(1.0f);
        setHighlightBlendMode(o.f22912l);
        setHighlightStyle(p.f22916k);
        P p5 = new P(context, null);
        this.f19231P0 = p5;
        p5.setGravity(17);
        p5.setClickable(false);
        p5.setFocusable(false);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.text, R.attr.textSize, R.attr.textStyle});
            try {
                charSequence = obtainStyledAttributes.getText(0);
                f6 = obtainStyledAttributes.getDimension(1, 0.0f);
                i6 = obtainStyledAttributes.getInt(2, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            f6 = 0.0f;
            i6 = 0;
        }
        if (charSequence != null) {
            p5.setText(charSequence);
        }
        if (f6 > 0.0f) {
            p5.setTextSize(0, f6);
        } else {
            p5.setTextSize(2, 13.0f);
        }
        if (i6 == 1) {
            p5.setTypeface(m0.a(context, "fonts/TextSemiBold.ttf"), 1);
        } else {
            p5.setTypeface(m0.a(context, "fonts/TextSemiBold.ttf"));
        }
        addView(p5, new FrameLayout.LayoutParams(-2, -2, 17));
        setClickable(true);
        setFocusable(true);
        try {
            if (context instanceof Launcher) {
                z6 = ((Launcher) context).isDarkMode;
                z5 = Launcher.isUseLiquidGlass;
            } else {
                z5 = false;
            }
            k0(z6, z5);
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void i0(CustomZoomButton customZoomButton) {
        super.setVisibility(0);
        if (customZoomButton.B()) {
            customZoomButton.b0();
        }
    }

    public CharSequence getText() {
        P p5 = this.f19231P0;
        if (p5 != null) {
            return p5.getText();
        }
        return "";
    }

    public P getTextView() {
        return this.f19231P0;
    }

    public final void k0(boolean z5, boolean z6) {
        int i6;
        int i7;
        P p5 = this.f19231P0;
        int i8 = -1;
        if (z6) {
            setFollowGlobalGlassStyleWhenIgnored(true);
            setGlassEnabled(true);
            setBackground(null);
            if (p5 != null) {
                p5.setTextColor(-1);
            }
            Context context = getContext();
            if (context instanceof Launcher) {
                Launcher launcher = (Launcher) context;
                if (launcher.getLiquidGlassBackdropManager() != null) {
                    setBackdropManager(launcher.getLiquidGlassBackdropManager());
                }
            }
            L();
            invalidate();
            return;
        }
        setGlassEnabled(false);
        if (p5 != null) {
            if (!z5) {
                i8 = -16777216;
            }
            p5.setTextColor(i8);
        }
        Context context2 = getContext();
        if (context2 instanceof Launcher) {
            Launcher launcher2 = (Launcher) context2;
            if (this.f19232Q0 == null && launcher2.getBlurWallpaperProvider() != null) {
                float dimensionPixelSize = getResources().getDimensionPixelSize(com.google.android.renderscript.R.dimen.icon_round_corner);
                C1893f blurWallpaperProvider = launcher2.getBlurWallpaperProvider();
                blurWallpaperProvider.getClass();
                this.f19232Q0 = new SharedPreferencesOnSharedPreferenceChangeListenerC1888a(blurWallpaperProvider, dimensionPixelSize, 4);
            }
            SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = this.f19232Q0;
            if (sharedPreferencesOnSharedPreferenceChangeListenerC1888a != null) {
                sharedPreferencesOnSharedPreferenceChangeListenerC1888a.onSharedPreferenceChanged(null, "dark_mode");
                setBackground(this.f19232Q0);
                invalidate();
                return;
            }
        }
        if (this.f19233R0 == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.f19233R0 = gradientDrawable;
            gradientDrawable.setShape(0);
            this.f19233R0.setCornerRadius(999.0f);
        }
        if (z5) {
            i6 = 1713512994;
        } else {
            i6 = -857348630;
        }
        if (z5) {
            i7 = 872415231;
        } else {
            i7 = 436207616;
        }
        this.f19233R0.setColor(i6);
        this.f19233R0.setStroke(Math.max(1, Math.round(getResources().getDisplayMetrics().density * 0.8f)), i7);
        setBackground(this.f19233R0);
        invalidate();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C1555b0 c1555b0;
        try {
            super.onAttachedToWindow();
        } catch (Throwable unused) {
        }
        if (Launcher.isUseLiquidGlass && getBackdropManager() == null) {
            Context context = getContext();
            if (context instanceof Launcher) {
                Launcher launcher = (Launcher) context;
                if (launcher.getLiquidGlassBackdropManager() != null) {
                    setBackdropManager(launcher.getLiquidGlassBackdropManager());
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            Context context2 = getContext();
            if ((context2 instanceof Launcher) && (c1555b0 = ((Launcher) context2).mDeviceProfile) != null) {
                int i6 = c1555b0.f17776G;
                int i7 = c1555b0.f17773D;
                layoutParams.width = i6;
                layoutParams.height = i7;
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (B()) {
            b0();
            return;
        }
        if (z5 && this.f19232Q0 != null) {
            RectF rectF = this.f19234S0;
            rectF.set(0.0f, 0.0f, i8 - i6, i9 - i7);
            this.f19232Q0.c(rectF);
            getLocationInWindow(this.f19235T0);
            this.f19232Q0.e(r4[0]);
            this.f19232Q0.f(r4[1]);
            setBackground(this.f19232Q0);
        }
    }

    public void setText(CharSequence charSequence) {
        P p5 = this.f19231P0;
        if (p5 != null) {
            p5.setText(charSequence);
        }
    }

    public void setTextColor(int i6) {
        P p5 = this.f19231P0;
        if (p5 != null) {
            p5.setTextColor(i6);
        }
    }

    public void setTextSize(float f6) {
        P p5 = this.f19231P0;
        if (p5 != null) {
            p5.setTextSize(f6);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (getVisibility() != i6) {
            if (i6 == 0) {
                setEnabled(true);
                final int i7 = 1;
                animate().withLayer().scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new PathInterpolator(0.02f, 0.11f, 0.13f, 1.0f)).withStartAction(new Runnable(this) { // from class: w3.q

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ CustomZoomButton f24900l;

                    {
                        this.f24900l = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                super/*android.widget.FrameLayout*/.setVisibility(8);
                                return;
                            default:
                                CustomZoomButton.i0(this.f24900l);
                                return;
                        }
                    }
                }).setStartDelay(20L).start();
            } else if (i6 == 4 || i6 == 8) {
                final int i8 = 0;
                animate().withLayer().scaleX(0.0f).scaleY(0.0f).setDuration(300L).setInterpolator(new PathInterpolator(0.02f, 0.11f, 0.13f, 1.0f)).withEndAction(new Runnable(this) { // from class: w3.q

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ CustomZoomButton f24900l;

                    {
                        this.f24900l = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i8) {
                            case 0:
                                super/*android.widget.FrameLayout*/.setVisibility(8);
                                return;
                            default:
                                CustomZoomButton.i0(this.f24900l);
                                return;
                        }
                    }
                }).setStartDelay(20L).start();
            }
        }
    }

    public void setText(int i6) {
        P p5 = this.f19231P0;
        if (p5 != null) {
            p5.setText(i6);
        }
    }
}
