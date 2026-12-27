package com.luutinhit.launcherios.themestudio.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import m3.o;
import m3.p;
import m3.w;

/* loaded from: classes.dex */
public class GlassSurfaceView extends LiquidGlassView {

    /* renamed from: P0, reason: collision with root package name */
    public final Paint f20567P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final Paint f20568Q0;

    /* renamed from: R0, reason: collision with root package name */
    public final Path f20569R0;

    /* renamed from: S0, reason: collision with root package name */
    public final Path f20570S0;

    /* renamed from: T0, reason: collision with root package name */
    public final RectF f20571T0;
    public final RectF U0;

    /* renamed from: V0, reason: collision with root package name */
    public final float f20572V0;

    /* renamed from: W0, reason: collision with root package name */
    public float f20573W0;

    /* renamed from: X0, reason: collision with root package name */
    public boolean f20574X0;

    /* renamed from: Y0, reason: collision with root package name */
    public boolean f20575Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public boolean f20576Z0;

    /* renamed from: a1, reason: collision with root package name */
    public boolean f20577a1;

    public GlassSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.f20567P0 = paint;
        Paint paint2 = new Paint(1);
        this.f20568Q0 = paint2;
        this.f20569R0 = new Path();
        this.f20570S0 = new Path();
        this.f20571T0 = new RectF();
        this.U0 = new RectF();
        this.f20574X0 = false;
        this.f20575Y0 = false;
        this.f20576Z0 = false;
        this.f20577a1 = false;
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f20572V0 = f6;
        this.f20573W0 = context.getResources().getDimension(R.dimen.ts_card_radius);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setIgnoreGlobalToggle(true);
        setApplyThemeOverlay(false);
        setGlassEnabled(true);
        setCornerRadius(this.f20573W0);
        setRefractionHeightFraction(0.24f);
        setRefractionAmountFraction(0.2f);
        setDepthEffect(0.85f);
        setChromaticAberration(0.26f);
        setHighlightAngle(45.0f);
        setStrokeWidthPx(0.8f * f6);
        setHighlightBlendMode(o.f22912l);
        setHighlightStyle(p.f22916k);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(-167772161);
        paint2.setStrokeWidth(f6 * 1.8f);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void M() {
        animate().cancel();
        super.M();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f20577a1 && isEnabled()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                animate().cancel();
                animate().scaleX(0.96f).scaleY(0.96f).setDuration(90L).start();
            } else if (actionMasked == 1 || actionMasked == 3) {
                animate().cancel();
                animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void i0(int i6, int i7) {
        Path path = this.f20570S0;
        Path path2 = this.f20569R0;
        if (i6 > 0 && i7 > 0) {
            float f6 = i6;
            float f7 = i7;
            this.f20571T0.set(0.0f, 0.0f, f6, f7);
            float min = Math.min(i6, i7) * 0.5f;
            if (!this.f20574X0 && !this.f20575Y0) {
                min = Math.min(this.f20573W0, min);
            }
            float f8 = min;
            boolean z5 = this.f20574X0;
            Paint paint = this.f20568Q0;
            if (!z5 && !this.f20575Y0) {
                w.b(path2, 0.0f, 0.0f, f6, f7, f8, f8);
                float strokeWidth = paint.getStrokeWidth() * 0.5f;
                float max = Math.max(0.0f, f8 - strokeWidth);
                w.b(path, strokeWidth, strokeWidth, f6 - strokeWidth, f7 - strokeWidth, max, max);
                return;
            }
            float strokeWidth2 = paint.getStrokeWidth() * 0.5f;
            this.U0.set(strokeWidth2, strokeWidth2, f6 - strokeWidth2, f7 - strokeWidth2);
            return;
        }
        path2.reset();
        path.reset();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z5;
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            super.onDraw(canvas);
            Paint paint = this.f20567P0;
            if ((paint.getColor() >>> 24) > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z6 = this.f20574X0;
            Paint paint2 = this.f20568Q0;
            if (z6) {
                float min = Math.min(width, height) * 0.5f;
                float f6 = width * 0.5f;
                float f7 = height * 0.5f;
                if (z5) {
                    canvas.drawCircle(f6, f7, min, paint);
                }
                if (this.f20576Z0) {
                    canvas.drawCircle(f6, f7, Math.max(0.0f, min - (paint2.getStrokeWidth() * 0.5f)), paint2);
                    return;
                }
                return;
            }
            if (this.f20575Y0) {
                float min2 = Math.min(width, height) * 0.5f;
                if (z5) {
                    canvas.drawRoundRect(this.f20571T0, min2, min2, paint);
                }
                if (this.f20576Z0) {
                    float max = Math.max(0.0f, min2 - (paint2.getStrokeWidth() * 0.5f));
                    canvas.drawRoundRect(this.U0, max, max, paint2);
                    return;
                }
                return;
            }
            if (z5) {
                canvas.drawPath(this.f20569R0, paint);
            }
            if (this.f20576Z0) {
                canvas.drawPath(this.f20570S0, paint2);
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        i0(i6, i7);
    }

    public void setCircleMode(boolean z5) {
        if (this.f20574X0 != z5) {
            this.f20574X0 = z5;
            if (z5) {
                this.f20575Y0 = false;
                setCornerRadiusFraction(1.0f);
            } else {
                setCornerRadius(this.f20573W0);
            }
            i0(getWidth(), getHeight());
            invalidate();
        }
    }

    public void setCornerRadiusDp(float f6) {
        setCornerRadiusPx(f6 * this.f20572V0);
    }

    public void setCornerRadiusPx(float f6) {
        this.f20574X0 = false;
        this.f20575Y0 = false;
        float max = Math.max(0.0f, f6);
        this.f20573W0 = max;
        setCornerRadius(max);
        i0(getWidth(), getHeight());
        invalidate();
    }

    public void setPillMode(boolean z5) {
        if (this.f20575Y0 != z5) {
            this.f20575Y0 = z5;
            if (z5) {
                this.f20574X0 = false;
                setCornerRadiusFraction(1.0f);
            } else {
                setCornerRadius(this.f20573W0);
            }
            i0(getWidth(), getHeight());
            invalidate();
        }
    }

    public void setSelectedHighlight(boolean z5) {
        int i6;
        if (this.f20576Z0 != z5) {
            this.f20576Z0 = z5;
            Paint paint = this.f20567P0;
            if (z5) {
                i6 = 956301311;
            } else {
                i6 = 0;
            }
            paint.setColor(i6);
            invalidate();
        }
    }

    public void setStrokeWidthDp(float f6) {
        float f7 = this.f20572V0;
        float max = Math.max(0.5f, f6 * f7);
        setStrokeWidthPx(max);
        this.f20568Q0.setStrokeWidth(Math.max(max, f7 * 1.8f));
        i0(getWidth(), getHeight());
        invalidate();
    }

    public void setTactilePressEnabled(boolean z5) {
        this.f20577a1 = z5;
    }
}
