package com.luutinhit.weather.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public class WindCompassView extends View {

    /* renamed from: A, reason: collision with root package name */
    public final Paint f21020A;

    /* renamed from: B, reason: collision with root package name */
    public final Paint f21021B;

    /* renamed from: C, reason: collision with root package name */
    public double f21022C;

    /* renamed from: D, reason: collision with root package name */
    public int f21023D;

    /* renamed from: k, reason: collision with root package name */
    public Canvas f21024k;

    /* renamed from: l, reason: collision with root package name */
    public int f21025l;

    /* renamed from: m, reason: collision with root package name */
    public int f21026m;

    /* renamed from: n, reason: collision with root package name */
    public int f21027n;

    /* renamed from: o, reason: collision with root package name */
    public int f21028o;

    /* renamed from: p, reason: collision with root package name */
    public float f21029p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f21030q;

    /* renamed from: r, reason: collision with root package name */
    public final Paint f21031r;

    /* renamed from: s, reason: collision with root package name */
    public final Paint f21032s;

    /* renamed from: t, reason: collision with root package name */
    public final Paint f21033t;

    /* renamed from: u, reason: collision with root package name */
    public final Path f21034u;

    /* renamed from: v, reason: collision with root package name */
    public final Paint f21035v;

    /* renamed from: w, reason: collision with root package name */
    public final Paint f21036w;

    /* renamed from: x, reason: collision with root package name */
    public final Rect f21037x;

    /* renamed from: y, reason: collision with root package name */
    public final Rect f21038y;

    /* renamed from: z, reason: collision with root package name */
    public final Rect f21039z;

    public WindCompassView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f21022C = 0.0d;
        this.f21023D = 0;
        Paint paint = new Paint();
        this.f21030q = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        paint.setColor(context.getResources().getColor(R.color.white));
        Paint paint2 = new Paint();
        this.f21031r = paint2;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(context.getResources().getColor(R.color.lightGray));
        Paint paint3 = new Paint();
        this.f21032s = paint3;
        paint3.setStyle(style);
        paint3.setAntiAlias(true);
        paint3.setColor(context.getResources().getColor(R.color.gray));
        Paint paint4 = new Paint();
        this.f21033t = paint4;
        paint4.setStyle(style);
        paint4.setAntiAlias(true);
        paint4.setColor(context.getResources().getColor(R.color.red));
        this.f21034u = new Path();
        Paint paint5 = new Paint();
        this.f21035v = paint5;
        paint5.setStyle(style);
        paint5.setAntiAlias(true);
        paint5.setTextSize(40.0f);
        paint5.setColor(context.getResources().getColor(R.color.red));
        Paint paint6 = new Paint();
        this.f21036w = paint6;
        paint6.setStyle(style);
        paint6.setAntiAlias(true);
        paint6.setTextSize(40.0f);
        paint6.setColor(context.getResources().getColor(R.color.white));
        this.f21037x = new Rect();
        this.f21038y = new Rect();
        this.f21039z = new Rect();
        Paint paint7 = new Paint();
        this.f21020A = paint7;
        paint7.setStyle(style);
        paint7.setAntiAlias(true);
        paint7.setColor(context.getResources().getColor(R.color.white));
        Paint paint8 = new Paint();
        this.f21021B = paint8;
        paint8.setStyle(style);
        paint8.setAntiAlias(true);
        paint8.setColor(context.getResources().getColor(R.color.white));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f6;
        super.onDraw(canvas);
        this.f21024k = canvas;
        canvas.save();
        int i6 = this.f21028o;
        int i7 = i6 / 8;
        this.f21024k.rotate(this.f21023D, this.f21026m, i6);
        Path path = this.f21034u;
        path.moveTo(this.f21026m, 0.0f);
        float f7 = 2.0f;
        float sqrt = ((float) ((i7 / Math.sqrt(3.0d)) * 2.0d)) / 2.0f;
        float f8 = i7;
        path.lineTo(this.f21026m - sqrt, f8);
        path.lineTo(this.f21026m + sqrt, f8);
        path.close();
        this.f21024k.drawPath(path, this.f21033t);
        this.f21024k.rotate(-this.f21023D, this.f21026m, this.f21028o);
        Paint paint = this.f21035v;
        paint.setTextSize(this.f21028o / 5.0f);
        Paint paint2 = this.f21036w;
        paint2.setTextSize(this.f21028o / 5.0f);
        Rect rect = this.f21037x;
        paint.getTextBounds("N", 0, 1, rect);
        int width = rect.width();
        int height = rect.height();
        paint.getTextBounds("W", 0, 1, rect);
        rect.width();
        int height2 = rect.height();
        float f9 = this.f21029p / 2.0f;
        int i8 = 0;
        while (i8 < 180) {
            if (i8 == 0 || i8 == 45 || i8 == 90 || i8 == 135) {
                f6 = 2.0f;
                this.f21024k.drawLine(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, this.f21029p, this.f21030q);
            } else if (i8 % 15 == 0) {
                f6 = 2.0f;
                this.f21024k.drawLine(getWidth() / f7, 0.0f, getWidth() / f7, this.f21029p, this.f21031r);
            } else {
                f6 = 2.0f;
                this.f21024k.drawLine(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, this.f21029p, this.f21032s);
            }
            if (i8 == 0) {
                this.f21024k.drawText("N", this.f21026m - (width / f6), (this.f21027n - this.f21028o) + f9 + height + this.f21029p, paint);
            } else if (i8 == 45) {
                this.f21024k.rotate(-90.0f, this.f21026m, this.f21028o);
                this.f21024k.drawText("E", (((this.f21026m + this.f21028o) - width) - this.f21029p) - f9, (height / f6) + this.f21027n, paint2);
                this.f21024k.rotate(90.0f, this.f21026m, this.f21028o);
            } else if (i8 == 90) {
                this.f21024k.rotate(-180.0f, this.f21026m, this.f21028o);
                this.f21024k.drawText("S", this.f21026m - (width / f6), ((this.f21027n + this.f21028o) - f9) - this.f21029p, paint2);
                this.f21024k.rotate(180.0f, this.f21026m, this.f21028o);
            } else if (i8 == 135) {
                this.f21024k.rotate(-270.0f, this.f21026m, this.f21028o);
                this.f21024k.drawText("W", (this.f21026m - this.f21028o) + this.f21029p + f9, (height2 / f6) + this.f21027n, paint2);
                this.f21024k.rotate(270.0f, this.f21026m, this.f21028o);
            }
            this.f21024k.rotate(2.0f, this.f21026m, this.f21028o);
            i8++;
            f7 = 2.0f;
        }
        this.f21024k.restore();
        String valueOf = String.valueOf((int) this.f21022C);
        Paint paint3 = this.f21020A;
        paint3.setTextSize(this.f21028o / 3.0f);
        int length = valueOf.length();
        Rect rect2 = this.f21038y;
        paint3.getTextBounds(valueOf, 0, length, rect2);
        Paint paint4 = this.f21021B;
        paint4.setTextSize(this.f21028o / 5.0f);
        Rect rect3 = this.f21039z;
        paint4.getTextBounds("km/h", 0, 4, rect3);
        int width2 = rect2.width();
        int height3 = rect2.height();
        int width3 = rect3.width();
        int height4 = rect3.height();
        Canvas canvas2 = this.f21024k;
        float f10 = this.f21026m - (width2 / 2.0f);
        float f11 = (this.f21027n + height3) - height4;
        float f12 = height3 / 3.0f;
        canvas2.drawText(valueOf, f10, f11 - f12, paint3);
        this.f21024k.drawText("km/h", this.f21026m - (width3 / 2.0f), this.f21027n + height4 + f12, paint4);
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        super.onMeasure(i6, i7);
        int size = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i7);
        this.f21025l = Math.min(size, size2);
        if (mode == 0) {
            this.f21025l = size2;
        } else if (mode2 == 0) {
            this.f21025l = size;
        }
        this.f21026m = size / 2;
        int i8 = this.f21025l;
        this.f21027n = i8 / 2;
        int i9 = i8 / 2;
        this.f21028o = i9;
        this.f21029p = i9 / 9.0f;
    }
}
