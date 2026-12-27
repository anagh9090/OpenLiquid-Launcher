package com.luutinhit.launcherios.wallpaper;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;

/* loaded from: classes.dex */
public class LiquidGlassCircleButton extends LiquidGlassView {

    /* renamed from: f1, reason: collision with root package name */
    public static final float[] f20694f1 = {0.0f, 0.2f, 0.5f, 0.72f, 1.0f};

    /* renamed from: g1, reason: collision with root package name */
    public static final int[] f20695g1 = {-855638017, 654311423, -2130706433, 587202559, -855638017};

    /* renamed from: P0, reason: collision with root package name */
    public final Paint f20696P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final Paint f20697Q0;

    /* renamed from: R0, reason: collision with root package name */
    public final Paint f20698R0;

    /* renamed from: S0, reason: collision with root package name */
    public final RectF f20699S0;

    /* renamed from: T0, reason: collision with root package name */
    public final Paint.FontMetrics f20700T0;
    public Drawable U0;

    /* renamed from: V0, reason: collision with root package name */
    public String f20701V0;

    /* renamed from: W0, reason: collision with root package name */
    public int f20702W0;

    /* renamed from: X0, reason: collision with root package name */
    public final float f20703X0;

    /* renamed from: Y0, reason: collision with root package name */
    public float f20704Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public float f20705Z0;

    /* renamed from: a1, reason: collision with root package name */
    public float f20706a1;

    /* renamed from: b1, reason: collision with root package name */
    public float f20707b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f20708c1;

    /* renamed from: d1, reason: collision with root package name */
    public int f20709d1;

    /* renamed from: e1, reason: collision with root package name */
    public int f20710e1;

    public LiquidGlassCircleButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.f20696P0 = paint;
        Paint paint2 = new Paint(1);
        this.f20697Q0 = paint2;
        Paint paint3 = new Paint(1);
        this.f20698R0 = paint3;
        this.f20699S0 = new RectF();
        this.f20700T0 = new Paint.FontMetrics();
        this.f20702W0 = -1;
        this.f20709d1 = -1;
        this.f20710e1 = -1;
        setClickable(true);
        setFocusable(true);
        setWillNotDraw(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f20703X0 = context.getResources().getDimension(R.dimen.wallpaper_preview_button_icon_size);
        setIgnoreGlobalToggle(true);
        setFollowGlobalGlassStyleWhenIgnored(false);
        setGlassEnabled(true);
        setSnowflakesEnabled(false);
        setApplyThemeOverlay(false);
        setCornerRadiusFraction(1.0f);
        setRefractionHeightFraction(0.36f);
        setRefractionAmountFraction(0.26f);
        setDepthEffect(1.0f);
        setChromaticAberration(0.42f);
        setStrokeWidthPx(Math.max(1.5f, f6));
        setExplicitOverlayColor(i.l(context, R.color.wallpaper_preview_glass_tint));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i.l(context, R.color.wallpaper_preview_glass_fallback_fill));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(Math.max(1.2f, f6));
        int l2 = i.l(context, R.color.wallpaper_preview_button_content);
        this.f20702W0 = l2;
        paint3.setColor(l2);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTextSize(context.getResources().getDimension(R.dimen.wallpaper_preview_button_text_size));
        paint3.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        paint3.setShadowLayer(4.0f * f6, 0.0f, f6, i.l(context, R.color.wallpaper_preview_text_shadow));
    }

    public final void i0(boolean z5) {
        float f6;
        long j6;
        if (this.f20708c1 == z5) {
            return;
        }
        this.f20708c1 = z5;
        if (z5) {
            f6 = 0.9f;
        } else {
            f6 = 1.0f;
        }
        animate().cancel();
        ViewPropertyAnimator scaleY = animate().scaleX(f6).scaleY(f6);
        if (z5) {
            j6 = 90;
        } else {
            j6 = 140;
        }
        scaleY.setDuration(j6).start();
    }

    public final void j0() {
        if (this.U0 != null && getWidth() > 0 && getHeight() > 0) {
            int round = Math.round(Math.min(this.f20703X0, Math.min(getWidth(), getHeight()) * 0.52f) * 0.5f);
            int round2 = Math.round(this.f20705Z0);
            int round3 = Math.round(this.f20706a1);
            this.U0.setBounds(round2 - round, round3 - round, round2 + round, round3 + round);
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            if (B() && getBackdropBitmap() != null && !getBackdropBitmap().isRecycled()) {
                super.onDraw(canvas);
            } else {
                int abs = Math.abs(width - height);
                Paint paint = this.f20697Q0;
                Paint paint2 = this.f20696P0;
                if (abs <= 2) {
                    canvas.drawCircle(this.f20705Z0, this.f20706a1, this.f20707b1, paint2);
                    canvas.drawCircle(this.f20705Z0, this.f20706a1, this.f20707b1, paint);
                } else {
                    RectF rectF = this.f20699S0;
                    float f6 = this.f20707b1;
                    canvas.drawRoundRect(rectF, f6, f6, paint2);
                    float f7 = this.f20707b1;
                    canvas.drawRoundRect(rectF, f7, f7, paint);
                }
            }
            Drawable drawable = this.U0;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            String str = this.f20701V0;
            if (str != null && !str.isEmpty()) {
                canvas.drawText(this.f20701V0, this.f20705Z0, this.f20704Y0, this.f20698R0);
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 > 0 && i7 > 0) {
            float f6 = i6;
            this.f20705Z0 = f6 * 0.5f;
            float f7 = i7;
            this.f20706a1 = f7 * 0.5f;
            Paint paint = this.f20697Q0;
            float strokeWidth = paint.getStrokeWidth() * 0.5f;
            RectF rectF = this.f20699S0;
            rectF.set(strokeWidth, strokeWidth, f6 - strokeWidth, f7 - strokeWidth);
            this.f20707b1 = Math.min(rectF.width(), rectF.height()) * 0.5f;
            if (this.f20709d1 != i6 || this.f20710e1 != i7) {
                this.f20709d1 = i6;
                this.f20710e1 = i7;
                paint.setShader(new SweepGradient(this.f20705Z0, this.f20706a1, f20695g1, f20694f1));
            }
            j0();
            Paint paint2 = this.f20698R0;
            Paint.FontMetrics fontMetrics = this.f20700T0;
            paint2.getFontMetrics(fontMetrics);
            this.f20704Y0 = this.f20706a1 - ((fontMetrics.ascent + fontMetrics.descent) * 0.5f);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            i0(true);
        } else if (actionMasked == 1 || actionMasked == 3) {
            i0(false);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setButtonLabel(CharSequence charSequence) {
        String str;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        this.f20701V0 = str;
        this.U0 = null;
        Paint paint = this.f20698R0;
        Paint.FontMetrics fontMetrics = this.f20700T0;
        paint.getFontMetrics(fontMetrics);
        this.f20704Y0 = this.f20706a1 - ((fontMetrics.ascent + fontMetrics.descent) * 0.5f);
        invalidate();
    }

    public void setContentColor(int i6) {
        if (this.f20702W0 != i6) {
            this.f20702W0 = i6;
            this.f20698R0.setColor(i6);
            Drawable drawable = this.U0;
            if (drawable != null) {
                drawable.setTint(i6);
            }
            invalidate();
        }
    }

    public void setGlassTintColor(int i6) {
        setExplicitOverlayColor(i6);
        this.f20696P0.setColor(i6);
        invalidate();
    }

    public void setIconResource(int i6) {
        Drawable drawable = getContext().getDrawable(i6);
        if (drawable != null) {
            Drawable R5 = i.R(drawable.mutate());
            this.U0 = R5;
            R5.setTint(this.f20702W0);
            j0();
        } else {
            this.U0 = null;
        }
        this.f20701V0 = null;
        invalidate();
    }
}
