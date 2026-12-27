package com.luutinhit.launcherios.themestudio.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import m3.w;

/* loaded from: classes.dex */
public class SmoothClipFrameLayout extends FrameLayout {

    /* renamed from: k, reason: collision with root package name */
    public final Path f20662k;

    /* renamed from: l, reason: collision with root package name */
    public final Path f20663l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f20664m;

    /* renamed from: n, reason: collision with root package name */
    public float f20665n;

    /* renamed from: o, reason: collision with root package name */
    public float f20666o;

    /* renamed from: p, reason: collision with root package name */
    public int f20667p;

    public SmoothClipFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f20662k = new Path();
        this.f20663l = new Path();
        Paint paint = new Paint(1);
        this.f20664m = paint;
        this.f20666o = 0.0f;
        this.f20667p = 0;
        this.f20665n = context.getResources().getDisplayMetrics().density * 12.0f;
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(int i6, int i7) {
        Path path = this.f20662k;
        Path path2 = this.f20663l;
        if (i6 > 0 && i7 > 0) {
            float min = Math.min(this.f20665n, Math.min(i6, i7) * 0.5f);
            float f6 = i6;
            float f7 = i7;
            w.b(path, 0.0f, 0.0f, f6, f7, min, min);
            if (this.f20666o > 0.0f && Color.alpha(this.f20667p) > 0) {
                float f8 = this.f20666o * 0.5f;
                float max = Math.max(0.0f, min - f8);
                w.b(path2, f8, f8, f6 - f8, f7 - f8, max, max);
                return;
            }
            path2.reset();
            return;
        }
        path.reset();
        path2.reset();
    }

    public final void b(int i6, float f6) {
        float max = Math.max(0.0f, f6);
        if (Math.abs(this.f20666o - max) <= 0.1f && this.f20667p == i6) {
            return;
        }
        this.f20666o = max;
        this.f20667p = i6;
        Paint paint = this.f20664m;
        paint.setStrokeWidth(max);
        paint.setColor(i6);
        a(getWidth(), getHeight());
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (getWidth() > 0 && getHeight() > 0) {
            int save = canvas.save();
            canvas.clipPath(this.f20662k);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
            if (this.f20666o > 0.0f && Color.alpha(this.f20667p) > 0) {
                canvas.drawPath(this.f20663l, this.f20664m);
                return;
            }
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        a(i6, i7);
    }

    public void setCornerRadiusDp(float f6) {
        setCornerRadiusPx(f6 * getResources().getDisplayMetrics().density);
    }

    public void setCornerRadiusPx(float f6) {
        float max = Math.max(0.0f, f6);
        if (Math.abs(this.f20665n - max) > 0.25f) {
            this.f20665n = max;
            a(getWidth(), getHeight());
            invalidate();
        }
    }
}
