package com.luutinhit.launcher6.editscreen;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcherios.customui.ColorSeekBar;

/* loaded from: classes.dex */
public class CustomizeGlassCardView extends LiquidGlassView {

    /* renamed from: P0, reason: collision with root package name */
    public final int f18063P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final int f18064Q0;

    /* renamed from: R0, reason: collision with root package name */
    public final int f18065R0;

    /* renamed from: S0, reason: collision with root package name */
    public final int f18066S0;

    /* renamed from: T0, reason: collision with root package name */
    public final int f18067T0;
    public final int U0;

    /* renamed from: V0, reason: collision with root package name */
    public int f18068V0;

    /* renamed from: W0, reason: collision with root package name */
    public int f18069W0;

    /* renamed from: X0, reason: collision with root package name */
    public int f18070X0;

    /* renamed from: Y0, reason: collision with root package name */
    public View f18071Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public CustomizeOptionTileView f18072Z0;

    /* renamed from: a1, reason: collision with root package name */
    public CustomizeOptionTileView f18073a1;

    /* renamed from: b1, reason: collision with root package name */
    public CustomizeOptionTileView f18074b1;

    /* renamed from: c1, reason: collision with root package name */
    public CustomizeOptionTileView f18075c1;

    /* renamed from: d1, reason: collision with root package name */
    public CustomizeDarkModeSwitchView f18076d1;

    /* renamed from: e1, reason: collision with root package name */
    public ColorSeekBar f18077e1;

    /* renamed from: f1, reason: collision with root package name */
    public final CustomizeOptionTileView[] f18078f1;

    /* renamed from: g1, reason: collision with root package name */
    public GradientDrawable f18079g1;
    public int h1;

    /* renamed from: i1, reason: collision with root package name */
    public int f18080i1;
    public int j1;

    /* renamed from: k1, reason: collision with root package name */
    public int f18081k1;

    public CustomizeGlassCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f18069W0 = 0;
        this.f18078f1 = new CustomizeOptionTileView[4];
        this.h1 = -1;
        this.f18080i1 = -1;
        this.j1 = -1;
        this.f18081k1 = -1;
        this.f18063P0 = getResources().getDimensionPixelSize(R.dimen.customize_sheet_padding);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.customize_sheet_switch_margin_top);
        this.f18064Q0 = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.customize_sheet_switch_height);
        this.f18065R0 = dimensionPixelSize2;
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.customize_sheet_seekbar_margin_top);
        this.f18066S0 = dimensionPixelSize3;
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.customize_sheet_seekbar_height);
        this.f18067T0 = dimensionPixelSize4;
        int max = Math.max(dimensionPixelSize + dimensionPixelSize2, dimensionPixelSize3 + dimensionPixelSize4);
        this.U0 = max;
        this.f18070X0 = max;
        this.f18068V0 = getResources().getDimensionPixelSize(R.dimen.margin_icon);
        setClipChildren(false);
        setClipToPadding(false);
        setSnowflakesEnabled(false);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final boolean E() {
        return false;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void d0() {
        super.d0();
        if (!B() && this.f18079g1 != null) {
            setWillNotDraw(false);
            l0();
        }
    }

    public int getCurrentTopOffsetPx() {
        return this.f18070X0;
    }

    public int getExtraRevealHeightPx() {
        return this.f18069W0;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        return Math.max(0, (getHeight() - this.f18068V0) - this.f18070X0);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        return this.f18068V0;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        return this.f18070X0;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        return Math.max(0, getWidth() - (this.f18068V0 * 2));
    }

    public int getSeekBarTargetRevealHeightPx() {
        return this.f18066S0 + this.f18067T0;
    }

    public int getSwitchTargetRevealHeightPx() {
        return this.f18064Q0 + this.f18065R0;
    }

    public final void i0() {
        float f6 = this.f18070X0;
        View view = this.f18071Y0;
        if (view != null) {
            view.setTranslationY(f6);
        }
        CustomizeOptionTileView customizeOptionTileView = this.f18072Z0;
        if (customizeOptionTileView != null) {
            customizeOptionTileView.setTranslationY(f6);
        }
        CustomizeOptionTileView customizeOptionTileView2 = this.f18073a1;
        if (customizeOptionTileView2 != null) {
            customizeOptionTileView2.setTranslationY(f6);
        }
        CustomizeOptionTileView customizeOptionTileView3 = this.f18074b1;
        if (customizeOptionTileView3 != null) {
            customizeOptionTileView3.setTranslationY(f6);
        }
        CustomizeOptionTileView customizeOptionTileView4 = this.f18075c1;
        if (customizeOptionTileView4 != null) {
            customizeOptionTileView4.setTranslationY(f6);
        }
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView = this.f18076d1;
        if (customizeDarkModeSwitchView != null) {
            customizeDarkModeSwitchView.setTranslationY(f6);
        }
        ColorSeekBar colorSeekBar = this.f18077e1;
        if (colorSeekBar != null) {
            colorSeekBar.setTranslationY(f6);
        }
    }

    public final int j0() {
        CustomizeOptionTileView customizeOptionTileView = this.f18072Z0;
        CustomizeOptionTileView[] customizeOptionTileViewArr = this.f18078f1;
        int i6 = 0;
        if (customizeOptionTileView != null && customizeOptionTileView.getVisibility() != 8) {
            customizeOptionTileViewArr[0] = this.f18072Z0;
            i6 = 1;
        }
        CustomizeOptionTileView customizeOptionTileView2 = this.f18073a1;
        if (customizeOptionTileView2 != null && customizeOptionTileView2.getVisibility() != 8) {
            customizeOptionTileViewArr[i6] = this.f18073a1;
            i6++;
        }
        CustomizeOptionTileView customizeOptionTileView3 = this.f18074b1;
        if (customizeOptionTileView3 != null && customizeOptionTileView3.getVisibility() != 8) {
            customizeOptionTileViewArr[i6] = this.f18074b1;
            i6++;
        }
        CustomizeOptionTileView customizeOptionTileView4 = this.f18075c1;
        if (customizeOptionTileView4 != null && customizeOptionTileView4.getVisibility() != 8) {
            int i7 = i6 + 1;
            customizeOptionTileViewArr[i6] = this.f18075c1;
            return i7;
        }
        return i6;
    }

    public final boolean k0(float f6, float f7) {
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            if (f6 >= this.f18068V0 && f6 <= width - r3 && f7 >= this.f18070X0 && f7 <= height - r3) {
                return true;
            }
        }
        return false;
    }

    public final void l0() {
        if (this.f18079g1 != null && getWidth() > 0 && getHeight() > 0) {
            int i6 = this.f18068V0;
            int max = Math.max(i6, getWidth() - this.f18068V0);
            int max2 = Math.max(0, this.f18070X0);
            this.f18079g1.setBounds(i6, max2, max, Math.max(max2, getHeight() - this.f18068V0));
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (B()) {
            super.onDraw(canvas);
            return;
        }
        GradientDrawable gradientDrawable = this.f18079g1;
        if (gradientDrawable != null) {
            gradientDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f18071Y0 = findViewById(R.id.title_customize_color_icon);
        this.f18072Z0 = (CustomizeOptionTileView) findViewById(R.id.customize_option_default);
        this.f18073a1 = (CustomizeOptionTileView) findViewById(R.id.customize_option_dark);
        this.f18074b1 = (CustomizeOptionTileView) findViewById(R.id.customize_option_glass);
        this.f18075c1 = (CustomizeOptionTileView) findViewById(R.id.customize_option_tinted);
        this.f18076d1 = (CustomizeDarkModeSwitchView) findViewById(R.id.dark_mode_schedule_switch);
        this.f18077e1 = (ColorSeekBar) findViewById(R.id.color_seekbar_tinted_app);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12 = (i8 - i6) - (this.f18068V0 * 2);
        int max = Math.max(0, i12);
        int i13 = this.f18063P0;
        int max2 = Math.max(0, max - (i13 * 2));
        int i14 = this.f18068V0 + i13;
        View view = this.f18071Y0;
        if (view != null && view.getVisibility() != 8) {
            int measuredWidth = this.f18071Y0.getMeasuredWidth();
            int measuredHeight = this.f18071Y0.getMeasuredHeight();
            int i15 = ((max2 - measuredWidth) / 2) + i14;
            this.f18071Y0.layout(i15, i13, measuredWidth + i15, i13 + measuredHeight);
            i13 += measuredHeight + i13;
        }
        int j02 = j0();
        if (j02 > 0) {
            i10 = max2 / j02;
        } else {
            i10 = 0;
        }
        if (j02 > 0) {
            i11 = (max2 - (i10 * j02)) / 2;
        } else {
            i11 = 0;
        }
        int i16 = i11 + i14;
        int i17 = 0;
        for (int i18 = 0; i18 < j02; i18++) {
            CustomizeOptionTileView customizeOptionTileView = this.f18078f1[i18];
            int measuredHeight2 = customizeOptionTileView.getMeasuredHeight();
            int i19 = (i10 * i18) + i16;
            customizeOptionTileView.layout(i19, i13, i19 + i10, i13 + measuredHeight2);
            i17 = Math.max(i17, measuredHeight2);
        }
        int i20 = i13 + i17;
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView = this.f18076d1;
        if (customizeDarkModeSwitchView != null && customizeDarkModeSwitchView.getVisibility() != 8) {
            int i21 = this.f18064Q0 + i20;
            CustomizeDarkModeSwitchView customizeDarkModeSwitchView2 = this.f18076d1;
            customizeDarkModeSwitchView2.layout(i14, i21, customizeDarkModeSwitchView2.getMeasuredWidth() + i14, this.f18076d1.getMeasuredHeight() + i21);
        }
        ColorSeekBar colorSeekBar = this.f18077e1;
        if (colorSeekBar != null && colorSeekBar.getVisibility() != 8) {
            int i22 = i20 + this.f18066S0;
            ColorSeekBar colorSeekBar2 = this.f18077e1;
            colorSeekBar2.layout(i14, i22, colorSeekBar2.getMeasuredWidth() + i14, this.f18077e1.getMeasuredHeight() + i22);
        }
        i0();
        l0();
        int glassWidth = getGlassWidth();
        int glassHeight = getGlassHeight();
        int i23 = this.f18070X0;
        if (!z5 && glassWidth == this.h1 && glassHeight == this.f18080i1 && i23 == this.j1 && this.f18068V0 == this.f18081k1) {
            if (B()) {
                b0();
            }
        } else {
            this.h1 = glassWidth;
            this.f18080i1 = glassHeight;
            this.j1 = i23;
            this.f18081k1 = this.f18068V0;
            G();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int size = View.MeasureSpec.getSize(i6);
        int max = Math.max(0, size - (this.f18068V0 * 2));
        int i10 = this.f18063P0;
        int max2 = Math.max(0, max - (i10 * 2));
        View view = this.f18071Y0;
        if (view != null && view.getVisibility() != 8) {
            this.f18071Y0.measure(View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            i8 = this.f18071Y0.getMeasuredHeight();
        } else {
            i8 = 0;
        }
        int j02 = j0();
        if (j02 > 0) {
            i9 = max2 / j02;
        } else {
            i9 = 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int i11 = 0;
        for (int i12 = 0; i12 < j02; i12++) {
            CustomizeOptionTileView customizeOptionTileView = this.f18078f1[i12];
            customizeOptionTileView.measure(makeMeasureSpec, makeMeasureSpec2);
            i11 = Math.max(i11, customizeOptionTileView.getMeasuredHeight());
        }
        CustomizeDarkModeSwitchView customizeDarkModeSwitchView = this.f18076d1;
        if (customizeDarkModeSwitchView != null && customizeDarkModeSwitchView.getVisibility() != 8) {
            this.f18076d1.measure(View.MeasureSpec.makeMeasureSpec(max2, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f18065R0, 1073741824));
        }
        ColorSeekBar colorSeekBar = this.f18077e1;
        if (colorSeekBar != null && colorSeekBar.getVisibility() != 8) {
            this.f18077e1.measure(View.MeasureSpec.makeMeasureSpec(max2, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f18067T0, 1073741824));
        }
        setMeasuredDimension(size, i8 + i10 + i10 + i11 + this.U0 + i10 + this.f18068V0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && !k0(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCardInsetPx(int i6) {
        int max = Math.max(0, i6);
        if (this.f18068V0 == max) {
            return;
        }
        this.f18068V0 = max;
        requestLayout();
    }

    public void setExtraRevealHeightPx(int i6) {
        int i7 = this.U0;
        int max = Math.max(0, Math.min(i7, i6));
        int i8 = i7 - max;
        if (this.f18069W0 != max || this.f18070X0 != i8) {
            this.f18069W0 = max;
            this.f18070X0 = i8;
            i0();
            l0();
            if (getWidth() > 0 && getHeight() > 0) {
                G();
                invalidate();
            }
        }
    }

    public void setFallbackBackground(GradientDrawable gradientDrawable) {
        boolean z5;
        this.f18079g1 = gradientDrawable;
        if (!B()) {
            if (this.f18079g1 == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            setWillNotDraw(z5);
            l0();
            invalidate();
        }
    }
}
