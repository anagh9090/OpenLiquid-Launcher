package com.luutinhit.weather.utils;

import I4.d;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.g;
import java.util.Arrays;
import w3.a0;

/* loaded from: classes.dex */
public class RangeSeekBar extends View {

    /* renamed from: A, reason: collision with root package name */
    public Point f20991A;

    /* renamed from: B, reason: collision with root package name */
    public Point f20992B;

    /* renamed from: C, reason: collision with root package name */
    public int f20993C;

    /* renamed from: D, reason: collision with root package name */
    public int f20994D;

    /* renamed from: E, reason: collision with root package name */
    public int f20995E;

    /* renamed from: F, reason: collision with root package name */
    public int f20996F;

    /* renamed from: k, reason: collision with root package name */
    public final Rect f20997k;

    /* renamed from: l, reason: collision with root package name */
    public final Rect f20998l;

    /* renamed from: m, reason: collision with root package name */
    public String f20999m;

    /* renamed from: n, reason: collision with root package name */
    public String f21000n;

    /* renamed from: o, reason: collision with root package name */
    public int f21001o;

    /* renamed from: p, reason: collision with root package name */
    public int f21002p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f21003q;

    /* renamed from: r, reason: collision with root package name */
    public final Paint f21004r;

    /* renamed from: s, reason: collision with root package name */
    public Paint f21005s;

    /* renamed from: t, reason: collision with root package name */
    public int f21006t;

    /* renamed from: u, reason: collision with root package name */
    public int f21007u;

    /* renamed from: v, reason: collision with root package name */
    public int f21008v;

    /* renamed from: w, reason: collision with root package name */
    public int f21009w;

    /* renamed from: x, reason: collision with root package name */
    public int f21010x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f21011y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f21012z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RangeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        d.e(context, "context");
        this.f20997k = new Rect();
        this.f20998l = new Rect();
        this.f20999m = "";
        this.f21000n = "";
        this.f21001o = -16776961;
        this.f21002p = -65536;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(getResources().getDimensionPixelSize(R.dimen.rsb_text_size));
        this.f21003q = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        this.f21004r = paint2;
        new RectF();
        this.f20993C = 1;
        this.f20994D = 100;
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.rsb_trackDefaultThickness);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.rsb_touchRadius);
        int l2 = i.l(context, R.color.rsb_trackDefaultColor);
        int l5 = i.l(context, R.color.rsb_trackSelectedDefaultColor);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, g.f20322u, 0, 0);
        d.d(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            setMax(obtainStyledAttributes.getInteger(2, 100));
            setMinRange(obtainStyledAttributes.getInteger(6, 1));
            this.f21010x = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize2);
            this.f21006t = obtainStyledAttributes.getDimensionPixelSize(16, dimensionPixelSize);
            this.f21007u = obtainStyledAttributes.getDimensionPixelSize(15, dimensionPixelSize);
            this.f21008v = obtainStyledAttributes.getColor(11, l2);
            this.f21009w = obtainStyledAttributes.getColor(13, l5);
            this.f20991A = new Point(obtainStyledAttributes.getDimensionPixelSize(8, 0), obtainStyledAttributes.getDimensionPixelSize(9, 0));
            this.f20992B = new Point(obtainStyledAttributes.getDimensionPixelSize(4, 0), obtainStyledAttributes.getDimensionPixelSize(5, 0));
            this.f21011y = obtainStyledAttributes.getBoolean(12, true);
            this.f21012z = obtainStyledAttributes.getBoolean(14, true);
            int integer = obtainStyledAttributes.getInteger(1, -1);
            int integer2 = obtainStyledAttributes.getInteger(0, -1);
            if (integer != -1) {
                this.f20995E = Math.max(0, integer);
                b(1);
            }
            if (integer2 != -1) {
                this.f20996F = Math.min(this.f20994D, integer2);
                b(2);
            }
            obtainStyledAttributes.recycle();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static int a(int i6, float f6, int i7) {
        float[] fArr = new float[3];
        float[] fArr2 = new float[3];
        Color.colorToHSV(i6, fArr);
        Color.colorToHSV(i7, fArr2);
        for (int i8 = 0; i8 < 3; i8++) {
            float f7 = fArr[i8];
            fArr2[i8] = a0.a(fArr2[i8], f7, f6, f7);
        }
        return Color.HSVToColor(fArr2);
    }

    private final void setMaxThumbValue(int i6) {
        this.f20996F = Math.min(i6, this.f20994D);
        b(2);
        invalidate();
    }

    private final void setMinThumbValue(int i6) {
        this.f20995E = Math.max(i6, 0);
        b(1);
        invalidate();
    }

    public final void b(int i6) {
        if (i6 != 1) {
            if (i6 == 2) {
                int i7 = this.f20996F;
                int i8 = this.f20995E;
                int i9 = this.f20993C;
                if (i7 <= i8 + i9) {
                    this.f20995E = i7 - i9;
                    return;
                }
                return;
            }
            return;
        }
        int i10 = this.f20995E;
        int i11 = this.f20996F;
        int i12 = this.f20993C;
        if (i10 > i11 - i12) {
            this.f20996F = i10 + i12;
        }
    }

    public final void c(int i6, int i7, int i8, int i9) {
        this.f20999m = String.format("%s%s", Arrays.copyOf(new Object[]{Integer.valueOf(i6), (char) 176}, 2));
        this.f21000n = String.format("%s%s", Arrays.copyOf(new Object[]{Integer.valueOf(i7), (char) 176}, 2));
        setMax(i9 - i8);
        setMinThumbValue(i6 - i8);
        setMaxThumbValue(i7 - i8);
        this.f21001o = a(Color.parseColor("#7BD2FF"), (i6 + 50) / 100.0f, Color.parseColor("#FF0000"));
        this.f21002p = a(Color.parseColor("#7BD2FF"), (i7 + 50) / 100.0f, Color.parseColor("#FF0000"));
    }

    public final int getMax() {
        return this.f20994D;
    }

    public final Point getMaxThumbOffset() {
        return this.f20992B;
    }

    public final int getMaxThumbValue() {
        return this.f20996F;
    }

    public final int getMinRange() {
        return this.f20993C;
    }

    public final Point getMinThumbOffset() {
        return this.f20991A;
    }

    public final int getMinThumbValue() {
        return this.f20995E;
    }

    public final int getTouchRadius() {
        return this.f21010x;
    }

    public final int getTrackColor() {
        return this.f21008v;
    }

    public final boolean getTrackRoundedCaps() {
        return this.f21011y;
    }

    public final int getTrackSelectedColor() {
        return this.f21009w;
    }

    public final boolean getTrackSelectedRoundedCaps() {
        return this.f21012z;
    }

    public final int getTrackSelectedThickness() {
        return this.f21007u;
    }

    public final int getTrackThickness() {
        return this.f21006t;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f6;
        float f7;
        d.e(canvas, "canvas");
        super.onDraw(canvas);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        float height = getHeight() / 2.0f;
        Paint paint = this.f21003q;
        String str = this.f20999m;
        paint.getTextBounds(str, 0, str.length(), this.f20997k);
        float width = r10.width() / 3.0f;
        float width2 = r10.width() + paddingLeft + width;
        String str2 = this.f21000n;
        paint.getTextBounds(str2, 0, str2.length(), this.f20998l);
        float width3 = ((getWidth() - paddingRight) - r13.width()) - width;
        float abs = Math.abs(width3 - width2);
        float f8 = this.f20995E;
        int i6 = this.f20994D;
        float f9 = ((f8 / i6) * abs) + width2;
        float f10 = ((this.f20996F / i6) * abs) + width2;
        float f11 = 2;
        canvas.drawText(this.f20999m, (r10.width() / 2.0f) + paddingLeft, (getHeight() / 2.0f) - ((paint.ascent() + paint.descent()) / f11), paint);
        canvas.drawText(this.f21000n, (r13.width() / 2.0f) + width + width3, (getHeight() / 2.0f) - ((paint.ascent() + paint.descent()) / f11), paint);
        Paint paint2 = this.f21004r;
        paint2.setColor(this.f21008v);
        float f12 = this.f21006t;
        float f13 = f12 / f11;
        float f14 = height - f13;
        float f15 = height + f13;
        if (this.f21011y) {
            canvas.drawRoundRect(width2 - f13, f14, f13 + width3, f15, f12, f12, paint2);
            f6 = width2;
        } else {
            f6 = width2;
            canvas.drawRect(f6, f14, width3, f15, paint2);
        }
        if (this.f21005s == null) {
            Paint paint3 = new Paint(1);
            paint3.setStyle(Paint.Style.FILL);
            f7 = f11;
            paint3.setShader(new LinearGradient(f6, 0.0f, width3, 0.0f, this.f21001o, this.f21002p, Shader.TileMode.CLAMP));
            this.f21005s = paint3;
        } else {
            f7 = f11;
        }
        float f16 = this.f21007u;
        Paint paint4 = this.f21005s;
        d.b(paint4);
        float f17 = f16 / f7;
        float f18 = height - f17;
        float f19 = height + f17;
        if (this.f21012z) {
            canvas.drawRoundRect(f9 - f17, f18, f10 + f17, f19, f16, f16, paint4);
        } else {
            canvas.drawRect(f9, f18, f10, f19, paint4);
        }
    }

    public final void setMax(int i6) {
        this.f20994D = i6;
        this.f20995E = 0;
        this.f20996F = i6;
    }

    public final void setMaxThumbOffset(Point point) {
        d.e(point, "<set-?>");
        this.f20992B = point;
    }

    public final void setMinRange(int i6) {
        this.f20993C = Math.max(i6, 1);
    }

    public final void setMinThumbOffset(Point point) {
        d.e(point, "<set-?>");
        this.f20991A = point;
    }

    public final void setTouchRadius(int i6) {
        this.f21010x = i6;
    }

    public final void setTrackColor(int i6) {
        this.f21008v = i6;
    }

    public final void setTrackRoundedCaps(boolean z5) {
        this.f21011y = z5;
    }

    public final void setTrackSelectedColor(int i6) {
        this.f21009w = i6;
    }

    public final void setTrackSelectedRoundedCaps(boolean z5) {
        this.f21012z = z5;
    }

    public final void setTrackSelectedThickness(int i6) {
        this.f21007u = i6;
    }

    public final void setTrackThickness(int i6) {
        this.f21006t = i6;
    }
}
