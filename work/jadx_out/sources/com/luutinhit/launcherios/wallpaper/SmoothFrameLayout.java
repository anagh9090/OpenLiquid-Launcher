package com.luutinhit.launcherios.wallpaper;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.luutinhit.launcherios.g;
import m3.w;

/* loaded from: classes.dex */
public class SmoothFrameLayout extends FrameLayout {

    /* renamed from: k, reason: collision with root package name */
    public final Path f20711k;

    /* renamed from: l, reason: collision with root package name */
    public final Path f20712l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f20713m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f20714n;

    /* renamed from: o, reason: collision with root package name */
    public float f20715o;

    /* renamed from: p, reason: collision with root package name */
    public float f20716p;

    /* renamed from: q, reason: collision with root package name */
    public int f20717q;

    /* renamed from: r, reason: collision with root package name */
    public int f20718r;

    /* renamed from: s, reason: collision with root package name */
    public final float f20719s;

    /* renamed from: t, reason: collision with root package name */
    public final float f20720t;

    public SmoothFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f20711k = new Path();
        this.f20712l = new Path();
        Paint paint = new Paint(1);
        this.f20713m = paint;
        Paint paint2 = new Paint(1);
        this.f20714n = paint2;
        this.f20717q = 0;
        this.f20718r = 0;
        this.f20715o = context.getResources().getDisplayMetrics().density * 14.0f;
        this.f20716p = 0.0f;
        this.f20719s = 0.0f;
        this.f20720t = 0.0f;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20296C);
            try {
                this.f20715o = obtainStyledAttributes.getDimension(0, this.f20715o);
                this.f20716p = obtainStyledAttributes.getDimension(5, 0.0f);
                this.f20717q = obtainStyledAttributes.getColor(4, 0);
                this.f20718r = obtainStyledAttributes.getColor(3, 0);
                this.f20719s = obtainStyledAttributes.getDimension(2, 0.0f);
                this.f20720t = obtainStyledAttributes.getDimension(1, 0.0f);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f20718r);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeWidth(this.f20716p);
        paint2.setColor(this.f20717q);
        if (this.f20719s > 0.0f && this.f20720t > 0.0f) {
            paint2.setPathEffect(new DashPathEffect(new float[]{this.f20719s, this.f20720t}, 0.0f));
        } else {
            paint2.setPathEffect(null);
        }
    }

    public final void a(int i6, int i7) {
        Path path = this.f20711k;
        Path path2 = this.f20712l;
        if (i6 > 0 && i7 > 0) {
            float min = Math.min(this.f20715o, Math.min(i6, i7) * 0.5f);
            float f6 = i6;
            float f7 = i7;
            w.b(path, 0.0f, 0.0f, f6, f7, min, min);
            if (this.f20716p > 0.0f && Color.alpha(this.f20717q) > 0) {
                float f8 = this.f20716p * 0.5f;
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

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (getWidth() > 0 && getHeight() > 0) {
            int save = canvas.save();
            Path path = this.f20711k;
            canvas.clipPath(path);
            if (Color.alpha(this.f20718r) > 0) {
                canvas.drawPath(path, this.f20713m);
            }
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
            if (this.f20716p > 0.0f && Color.alpha(this.f20717q) > 0) {
                canvas.drawPath(this.f20712l, this.f20714n);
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

    public void setCornerRadiusPx(float f6) {
        float max = Math.max(0.0f, f6);
        if (Math.abs(this.f20715o - max) > 0.25f) {
            this.f20715o = max;
            a(getWidth(), getHeight());
            invalidate();
        }
    }

    public void setFillColor(int i6) {
        if (this.f20718r != i6) {
            this.f20718r = i6;
            this.f20713m.setColor(i6);
            invalidate();
        }
    }

    public void setStrokeColor(int i6) {
        if (this.f20717q != i6) {
            this.f20717q = i6;
            this.f20714n.setColor(i6);
            invalidate();
        }
    }
}
