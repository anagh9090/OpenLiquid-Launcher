package com.luutinhit.launcherios.customui;

import A3.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.luutinhit.launcherios.g;

/* loaded from: classes.dex */
public class SpinView extends View {

    /* renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ int f20269D = 0;

    /* renamed from: A, reason: collision with root package name */
    public final HandlerThread f20270A;

    /* renamed from: B, reason: collision with root package name */
    public final Handler f20271B;

    /* renamed from: C, reason: collision with root package name */
    public final RectF f20272C;

    /* renamed from: k, reason: collision with root package name */
    public int f20273k;

    /* renamed from: l, reason: collision with root package name */
    public float f20274l;

    /* renamed from: m, reason: collision with root package name */
    public float f20275m;

    /* renamed from: n, reason: collision with root package name */
    public float f20276n;

    /* renamed from: o, reason: collision with root package name */
    public float f20277o;

    /* renamed from: p, reason: collision with root package name */
    public float f20278p;

    /* renamed from: q, reason: collision with root package name */
    public int f20279q;

    /* renamed from: r, reason: collision with root package name */
    public int f20280r;

    /* renamed from: s, reason: collision with root package name */
    public int f20281s;

    /* renamed from: t, reason: collision with root package name */
    public int f20282t;

    /* renamed from: u, reason: collision with root package name */
    public int f20283u;

    /* renamed from: v, reason: collision with root package name */
    public float f20284v;

    /* renamed from: w, reason: collision with root package name */
    public float f20285w;

    /* renamed from: x, reason: collision with root package name */
    public final Paint f20286x;

    /* renamed from: y, reason: collision with root package name */
    public final Paint f20287y;

    /* renamed from: z, reason: collision with root package name */
    public int f20288z;

    public SpinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.f20297D, 0, 0);
        this.f20273k = obtainStyledAttributes.getInt(5, 12);
        this.f20274l = obtainStyledAttributes.getDimension(4, TypedValue.applyDimension(1, 12.0f, displayMetrics));
        this.f20275m = obtainStyledAttributes.getDimension(12, TypedValue.applyDimension(1, 4.0f, displayMetrics));
        this.f20276n = obtainStyledAttributes.getDimension(7, TypedValue.applyDimension(1, 10.0f, displayMetrics));
        this.f20277o = obtainStyledAttributes.getFloat(9, 1.0f);
        this.f20278p = obtainStyledAttributes.getFloat(1, 1.0f);
        this.f20279q = obtainStyledAttributes.getColor(0, -1);
        this.f20280r = obtainStyledAttributes.getColor(3, 0);
        this.f20281s = (int) (obtainStyledAttributes.getFloat(6, 0.25f) * 255.0f);
        this.f20282t = obtainStyledAttributes.getInt(8, 0);
        this.f20283u = obtainStyledAttributes.getInt(2, 1);
        this.f20284v = obtainStyledAttributes.getFloat(10, 1.0f);
        this.f20285w = obtainStyledAttributes.getInt(11, 60) / 100.0f;
        obtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f20286x = paint;
        paint.setColor(this.f20279q);
        Paint paint2 = new Paint(1);
        this.f20287y = paint2;
        paint2.setColor(this.f20280r);
        HandlerThread handlerThread = new HandlerThread("SpinView");
        this.f20270A = handlerThread;
        handlerThread.start();
        this.f20271B = new Handler(this.f20270A.getLooper());
        float f6 = this.f20276n;
        float f7 = this.f20277o;
        float f8 = this.f20275m;
        this.f20272C = new RectF(f6 * f7, ((-f8) / 2.0f) * f7, (f6 + this.f20274l) * f7, (f8 / 2.0f) * f7);
    }

    public int getColor() {
        return this.f20279q;
    }

    public float getCorners() {
        return this.f20278p;
    }

    public int getDirection() {
        return this.f20283u;
    }

    public int getFadeColor() {
        return this.f20280r;
    }

    public float getLength() {
        return this.f20274l;
    }

    public float getLineWidth() {
        return this.f20275m;
    }

    public int getLines() {
        return this.f20273k;
    }

    public int getOpacity() {
        return this.f20281s;
    }

    public float getRadius() {
        return this.f20276n;
    }

    public int getRotate() {
        return this.f20282t;
    }

    public float getScale() {
        return this.f20277o;
    }

    public float getSpeed() {
        return this.f20284v;
    }

    public float getTrail() {
        return this.f20285w;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f20271B.post(new h(8, this));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i6;
        super.onDraw(canvas);
        int i7 = 0;
        while (i7 < this.f20273k) {
            canvas.save();
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            canvas.rotate((float) Math.floor(((360.0f / this.f20273k) * i7) + this.f20282t));
            if (Color.alpha(this.f20280r) > 0) {
                RectF rectF = this.f20272C;
                float f6 = this.f20278p;
                float f7 = this.f20275m;
                float f8 = this.f20277o;
                canvas.drawRoundRect(rectF, f6 * f7 * f8, f6 * f7 * f8, this.f20287y);
            }
            Paint paint = this.f20286x;
            i7++;
            float f9 = this.f20283u;
            float f10 = (((this.f20288z / 50) * this.f20284v) % 1.0f) - ((i7 / this.f20273k) * f9);
            if (f10 < 0.0f || f10 > 1.0f) {
                f10 += f9;
            }
            float f11 = 1.0f - (f10 / this.f20285w);
            if (f11 < 0.0f) {
                i6 = this.f20281s;
            } else {
                i6 = this.f20281s + ((int) ((255 - r2) * f11));
            }
            paint.setAlpha(i6);
            RectF rectF2 = this.f20272C;
            float f12 = this.f20278p;
            float f13 = this.f20275m;
            float f14 = this.f20277o;
            canvas.drawRoundRect(rectF2, f12 * f13 * f14, f12 * f13 * f14, this.f20286x);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec((int) ((this.f20276n + this.f20274l) * 2.0f * this.f20277o), 1073741824), View.MeasureSpec.makeMeasureSpec((int) ((this.f20276n + this.f20274l) * 2.0f * this.f20277o), 1073741824));
    }

    public void setColor(int i6) {
        this.f20279q = i6;
    }

    public void setCorners(float f6) {
        this.f20278p = f6;
    }

    public void setDirection(int i6) {
        this.f20283u = i6;
    }

    public void setFadeColor(int i6) {
        this.f20280r = i6;
    }

    public void setLength(float f6) {
        this.f20274l = f6;
    }

    public void setLineWidth(float f6) {
        this.f20275m = f6;
    }

    public void setLines(int i6) {
        this.f20273k = i6;
    }

    public void setOpacity(int i6) {
        this.f20281s = i6;
    }

    public void setRadius(float f6) {
        this.f20276n = f6;
    }

    public void setRotate(int i6) {
        this.f20282t = i6;
    }

    public void setScale(float f6) {
        this.f20277o = f6;
    }

    public void setSpeed(float f6) {
        this.f20284v = f6;
    }

    public void setTrail(float f6) {
        this.f20285w = f6;
    }
}
