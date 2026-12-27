package com.luutinhit.launcher6.leftpage.widgets;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1613p extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f18930a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f18931b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f18932c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f18933d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f18934f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f18935h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f18936i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f18937j;

    /* renamed from: k, reason: collision with root package name */
    public int f18938k;

    /* renamed from: l, reason: collision with root package name */
    public int f18939l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ BatteryWidget f18940m;

    public C1613p(BatteryWidget batteryWidget, boolean z5, int i6, int i7) {
        this.f18940m = batteryWidget;
        Paint paint = new Paint(1);
        this.f18930a = paint;
        Paint paint2 = new Paint(1);
        this.f18931b = paint2;
        this.f18932c = new RectF();
        this.g = 5;
        this.f18935h = -1;
        this.f18936i = false;
        this.f18937j = false;
        this.f18938k = -1;
        this.f18939l = batteryWidget.f18525C1;
        this.f18933d = z5;
        this.e = i6;
        this.f18934f = i7;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(batteryWidget.f18550y1);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setStyle(style);
        paint2.setStrokeWidth(batteryWidget.f18550y1);
        paint2.setStrokeCap(cap);
    }

    public final void a(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
        if (this.g == i6 && this.f18935h == i7 && this.f18936i == z5 && this.f18937j == z6 && this.f18938k == i8 && this.f18939l == i9) {
            return;
        }
        this.g = i6;
        this.f18935h = i7;
        this.f18936i = z5;
        this.f18937j = z6;
        this.f18938k = i8;
        this.f18939l = i9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f6;
        float f7;
        Drawable drawable;
        int i6;
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float min = Math.min(bounds.width(), bounds.height());
            BatteryWidget batteryWidget = this.f18940m;
            int i7 = batteryWidget.f18549x1;
            if (i7 > 0) {
                float f8 = i7;
                if (f8 <= min) {
                    min = f8;
                }
            }
            if (min > 0.0f) {
                boolean z5 = this.f18933d;
                if (z5) {
                    f6 = bounds.exactCenterX();
                } else {
                    f6 = bounds.left + (min * 0.5f);
                }
                if (z5) {
                    f7 = bounds.exactCenterY();
                } else {
                    f7 = bounds.top + (min * 0.5f);
                }
                float f9 = (min * 0.5f) - (batteryWidget.f18550y1 * 0.5f);
                RectF rectF = this.f18932c;
                rectF.set(f6 - f9, f7 - f9, f6 + f9, f7 + f9);
                Paint paint = this.f18930a;
                paint.setColor(this.f18939l);
                canvas.drawArc(rectF, 0.0f, 360.0f, false, paint);
                int i8 = this.f18935h;
                if (i8 >= 0) {
                    if (i8 >= this.f18934f) {
                        i6 = batteryWidget.f18551z1;
                    } else if (i8 >= this.e) {
                        i6 = batteryWidget.f18523A1;
                    } else {
                        i6 = batteryWidget.f18524B1;
                    }
                    Paint paint2 = this.f18931b;
                    paint2.setColor(i6);
                    canvas.drawArc(rectF, 270.0f, this.f18935h * 3.6f, false, paint2);
                }
                int a6 = u.f.a(this.g);
                if (a6 != 0) {
                    if (a6 != 1) {
                        if (a6 != 2) {
                            if (a6 != 3) {
                                if (a6 == 4) {
                                    drawable = batteryWidget.f18548v1;
                                } else {
                                    throw new IncompatibleClassChangeError();
                                }
                            } else {
                                drawable = batteryWidget.f18547u1;
                            }
                        } else {
                            drawable = batteryWidget.f18546t1;
                        }
                    } else {
                        drawable = batteryWidget.f18545s1;
                    }
                } else {
                    drawable = batteryWidget.f18544r1;
                }
                if (drawable != null) {
                    if (z5) {
                        int round = Math.round(0.42f * min);
                        float f10 = round * 0.5f;
                        int round2 = Math.round(f6 - f10);
                        int round3 = Math.round(f7 - f10);
                        drawable.setBounds(round2, round3, round2 + round, round + round3);
                        int i9 = 255;
                        if (this.g == 1) {
                            drawable.setTintList(null);
                            if (!this.f18937j) {
                                i9 = 96;
                            }
                            drawable.setAlpha(i9);
                        } else {
                            drawable.setTint(this.f18938k);
                            if (!this.f18937j) {
                                i9 = 90;
                            }
                            drawable.setAlpha(i9);
                        }
                    } else {
                        int i10 = (int) (min - (((int) (batteryWidget.f18550y1 * 3.2f)) * 2));
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int intrinsicHeight = drawable.getIntrinsicHeight();
                        if (intrinsicWidth > 0 && intrinsicHeight > 0 && i10 > 0 && i10 > 0) {
                            float f11 = i10;
                            float f12 = intrinsicWidth;
                            float f13 = intrinsicHeight;
                            float min2 = Math.min(f11 / f12, f11 / f13);
                            int round4 = Math.round(f12 * min2);
                            int round5 = Math.round(f13 * min2);
                            int round6 = Math.round(f6 - (round4 * 0.5f));
                            int round7 = Math.round(f7 - (round5 * 0.5f));
                            drawable.setBounds(round6, round7, round4 + round6, round5 + round7);
                        } else {
                            float f14 = i10 * 0.5f;
                            int round8 = Math.round(f6 - f14);
                            int round9 = Math.round(f7 - f14);
                            drawable.setBounds(round8, round9, round8 + i10, i10 + round9);
                        }
                    }
                    drawable.draw(canvas);
                }
                if (this.f18936i && batteryWidget.w1 != null) {
                    int round10 = Math.round(min * 0.28f);
                    float f15 = round10 * 0.5f;
                    int round11 = Math.round(((0.45f * f9) + f6) - f15);
                    int round12 = Math.round((f7 - (f9 * 0.72f)) - f15);
                    batteryWidget.w1.setBounds(round11, round12, round11 + round10, round10 + round12);
                    batteryWidget.w1.setTint(batteryWidget.f18551z1);
                    batteryWidget.w1.draw(canvas);
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i6 = this.f18940m.f18549x1;
        if (i6 > 0) {
            return i6;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i6 = this.f18940m.f18549x1;
        if (i6 > 0) {
            return i6;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        Drawable drawable;
        this.f18930a.setAlpha(i6);
        this.f18931b.setAlpha(i6);
        if (!this.f18933d && (drawable = this.f18940m.f18544r1) != null) {
            drawable.setAlpha(i6);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable;
        this.f18930a.setColorFilter(colorFilter);
        this.f18931b.setColorFilter(colorFilter);
        if (!this.f18933d && (drawable = this.f18940m.f18544r1) != null) {
            drawable.setColorFilter(colorFilter);
        }
        invalidateSelf();
    }
}
