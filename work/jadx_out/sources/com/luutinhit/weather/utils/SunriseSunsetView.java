package com.luutinhit.weather.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public class SunriseSunsetView extends View {

    /* renamed from: k, reason: collision with root package name */
    public final Paint f21013k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f21014l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f21015m;

    /* renamed from: n, reason: collision with root package name */
    public Paint f21016n;

    /* renamed from: o, reason: collision with root package name */
    public float f21017o;

    /* renamed from: p, reason: collision with root package name */
    public float f21018p;

    /* renamed from: q, reason: collision with root package name */
    public float f21019q;

    public SunriseSunsetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.f21013k = paint;
        Paint paint2 = new Paint(1);
        this.f21014l = paint2;
        Paint paint3 = new Paint(1);
        this.f21015m = paint3;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setColor(-1);
        paint2.setStrokeWidth(2.0f);
        paint3.setColor(-2130706433);
        paint3.setStrokeWidth(2.0f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f6;
        Paint paint = this.f21015m;
        super.onDraw(canvas);
        float f7 = this.f21018p;
        canvas.drawLine(0.0f, f7 / 2.0f, this.f21017o, f7 / 2.0f, this.f21014l);
        int i6 = 0;
        while (true) {
            float f8 = i6;
            f6 = this.f21017o;
            if (f8 >= f6) {
                break;
            }
            float f9 = this.f21018p;
            float sin = ((f9 / 3.6f) * ((float) Math.sin(((f8 - (f6 / 1.32f)) / f6) * 6.2f))) + (f9 / 2.0f);
            int i7 = i6 + 3;
            float f10 = i7;
            float f11 = this.f21018p;
            float f12 = this.f21017o;
            float sin2 = ((f11 / 3.6f) * ((float) Math.sin(((f10 - (f12 / 1.32f)) / f12) * 6.2f))) + (f11 / 2.0f);
            float f13 = this.f21018p;
            float f14 = f13 / 2.0f;
            Paint paint2 = this.f21013k;
            if (sin < f14 && sin2 < f13 / 2.0f) {
                paint2.setColor(-2130706433);
            } else {
                paint2.setColor(Integer.MIN_VALUE);
            }
            canvas.drawLine(f8, sin, f10, sin2, paint2);
            i6 = i7;
        }
        float f15 = ((this.f21019q * f6) / 2.0f) + (f6 / 4.0f);
        float f16 = this.f21018p;
        float sin3 = ((f16 / 3.6f) * ((float) Math.sin(((f15 - (f6 / 1.32f)) / f6) * 6.2f))) + (f16 / 2.0f);
        try {
            float f17 = this.f21019q;
            if (f17 >= 0.0f && f17 <= 1.0f) {
                if (this.f21016n == null) {
                    Paint paint3 = new Paint(1);
                    this.f21016n = paint3;
                    paint3.setColor(-1);
                    this.f21016n.setShadowLayer(this.f21018p / 11.0f, 0.0f, 0.0f, -1);
                }
                canvas.drawCircle(f15, sin3, this.f21018p / 11.0f, this.f21016n);
                return;
            }
            canvas.drawCircle(f15, sin3, this.f21018p / 11.0f, paint);
        } catch (Throwable unused) {
            canvas.drawCircle(f15, sin3, this.f21018p / 11.0f, paint);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        this.f21017o = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        this.f21018p = measuredHeight;
        this.f21013k.setStrokeWidth(measuredHeight / 18.0f);
        super.onMeasure(i6, i7);
    }

    public void setSunriseSunsetTime(float f6) {
        Paint.Style style;
        this.f21019q = f6;
        Paint paint = this.f21015m;
        if (f6 >= 0.0f && f6 <= 1.0f) {
            style = Paint.Style.FILL_AND_STROKE;
        } else {
            style = Paint.Style.STROKE;
        }
        paint.setStyle(style);
        invalidate();
    }
}
