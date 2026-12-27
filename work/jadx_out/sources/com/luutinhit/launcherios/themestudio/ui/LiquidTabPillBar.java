package com.luutinhit.launcherios.themestudio.ui;

import D3.g;
import H.a;
import R3.c;
import R3.d;
import X.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import m3.o;
import m3.p;

/* loaded from: classes.dex */
public class LiquidTabPillBar extends LiquidGlassView {

    /* renamed from: e1, reason: collision with root package name */
    public static final c f20578e1 = new Object();

    /* renamed from: P0, reason: collision with root package name */
    public final Paint f20579P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final Paint f20580Q0;

    /* renamed from: R0, reason: collision with root package name */
    public final RectF f20581R0;

    /* renamed from: S0, reason: collision with root package name */
    public final RectF f20582S0;

    /* renamed from: T0, reason: collision with root package name */
    public final RectF f20583T0;
    public final LinearLayout U0;

    /* renamed from: V0, reason: collision with root package name */
    public final ImageView[] f20584V0;

    /* renamed from: W0, reason: collision with root package name */
    public final TextView[] f20585W0;

    /* renamed from: X0, reason: collision with root package name */
    public final int f20586X0;

    /* renamed from: Y0, reason: collision with root package name */
    public final int f20587Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public final float f20588Z0;

    /* renamed from: a1, reason: collision with root package name */
    public float f20589a1;

    /* renamed from: b1, reason: collision with root package name */
    public int f20590b1;

    /* renamed from: c1, reason: collision with root package name */
    public e f20591c1;

    /* renamed from: d1, reason: collision with root package name */
    public d f20592d1;

    public LiquidTabPillBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        Paint paint2 = new Paint(1);
        this.f20579P0 = paint2;
        Paint paint3 = new Paint(1);
        this.f20580Q0 = paint3;
        this.f20581R0 = new RectF();
        this.f20582S0 = new RectF();
        this.f20583T0 = new RectF();
        this.f20584V0 = new ImageView[4];
        this.f20585W0 = new TextView[4];
        this.f20589a1 = 0.0f;
        this.f20590b1 = 0;
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f20588Z0 = f6;
        float f7 = 4.0f * f6;
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setIgnoreGlobalToggle(true);
        setApplyThemeOverlay(false);
        setGlassEnabled(true);
        setCornerRadiusFraction(1.0f);
        setRefractionHeightFraction(0.24f);
        setRefractionAmountFraction(0.2f);
        setDepthEffect(0.85f);
        setChromaticAberration(0.26f);
        setHighlightAngle(45.0f);
        setStrokeWidthPx(f6 * 0.8f);
        setHighlightBlendMode(o.f22912l);
        setHighlightStyle(p.f22916k);
        this.f20586X0 = i.l(context, R.color.ts_text_active_dark);
        this.f20587Y0 = Color.argb(238, 255, 255, 255);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(0);
        paint2.setStyle(style);
        paint2.setColor(i.l(context, R.color.ts_tab_active_pill));
        paint3.setStyle(style);
        paint3.setColor(671088640);
        int round = Math.round(f7);
        setPadding(round, round, round, round);
        LinearLayout linearLayout = new LinearLayout(context);
        this.U0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        i0(0, R.drawable.ic_customize_palette, R.string.theme_studio_tab_style);
        i0(1, R.drawable.ic_ts_tab_icons, R.string.theme_studio_tab_icons);
        i0(2, R.drawable.ic_edit_theme_studio, R.string.theme_studio_tab_effects);
        i0(3, R.drawable.ic_ts_tab_layout, R.string.theme_studio_tab_layout);
        j0();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void M() {
        e eVar = this.f20591c1;
        if (eVar != null) {
            eVar.b();
            this.f20591c1 = null;
        }
        this.f20592d1 = null;
        super.M();
    }

    public int getSelectedTab() {
        return this.f20590b1;
    }

    public final void i0(int i6, int i7, int i8) {
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setOnClickListener(new g(i6, 2, this));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(i7);
        float f6 = this.f20588Z0;
        int round = Math.round(16.0f * f6);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(round, round);
        layoutParams.rightMargin = Math.round(f6 * 4.0f);
        linearLayout.addView(imageView, layoutParams);
        TextView textView = new TextView(context);
        textView.setText(i8);
        textView.setSingleLine(true);
        textView.setTextSize(2, 12.0f);
        textView.setIncludeFontPadding(false);
        textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        this.U0.addView(linearLayout, new LinearLayout.LayoutParams(0, -1, 1.0f));
        this.f20584V0[i6] = imageView;
        this.f20585W0[i6] = textView;
    }

    public final void j0() {
        for (int i6 = 0; i6 < 4; i6++) {
            int c6 = a.c(this.f20587Y0, 1.0f - Math.min(1.0f, Math.abs(this.f20589a1 - i6)), this.f20586X0);
            TextView textView = this.f20585W0[i6];
            ImageView imageView = this.f20584V0[i6];
            if (textView != null) {
                textView.setTextColor(c6);
            }
            if (imageView != null) {
                i.H(imageView, ColorStateList.valueOf(c6));
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            super.onDraw(canvas);
            int paddingLeft = (width - getPaddingLeft()) - getPaddingRight();
            int paddingTop = (height - getPaddingTop()) - getPaddingBottom();
            if (paddingLeft > 0 && paddingTop > 0) {
                float f6 = paddingLeft / 4.0f;
                float paddingLeft2 = (this.f20589a1 * f6) + getPaddingLeft();
                float paddingTop2 = getPaddingTop();
                float f7 = f6 + paddingLeft2;
                float f8 = paddingTop;
                float f9 = paddingTop2 + f8;
                float f10 = f8 * 0.5f;
                RectF rectF = this.f20583T0;
                float f11 = this.f20588Z0;
                rectF.set(paddingLeft2, paddingTop2 + f11, f7, (f11 * 1.4f) + f9);
                canvas.drawRoundRect(rectF, f10, f10, this.f20580Q0);
                RectF rectF2 = this.f20582S0;
                rectF2.set(paddingLeft2, paddingTop2, f7, f9);
                canvas.drawRoundRect(rectF2, f10, f10, this.f20579P0);
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f20581R0.set(0.0f, 0.0f, i6, i7);
    }

    public void setOnTabSelectedListener(d dVar) {
        this.f20592d1 = dVar;
    }
}
