package com.luutinhit.launcher6;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class PreloadIconDrawable extends Drawable {

    /* renamed from: k, reason: collision with root package name */
    public static final Rect f17293k = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public boolean f17295b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f17296c;

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f17297d;
    public Drawable e;

    /* renamed from: f, reason: collision with root package name */
    public int f17298f;

    /* renamed from: j, reason: collision with root package name */
    public ObjectAnimator f17301j;

    /* renamed from: a, reason: collision with root package name */
    public final RectF f17294a = new RectF();
    public int g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f17299h = 0;

    /* renamed from: i, reason: collision with root package name */
    public float f17300i = -1.0f;

    public PreloadIconDrawable(Drawable drawable, Resources.Theme theme) {
        this.f17297d = drawable;
        Paint paint = new Paint(1);
        this.f17296c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        setBounds(drawable.getBounds());
        a(theme);
        onLevelChange(0);
    }

    public final void a(Resources.Theme theme) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(com.luutinhit.launcherios.g.f20321t);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        this.e = drawable;
        drawable.setFilterBitmap(true);
        this.f17296c.setStrokeWidth(obtainStyledAttributes.getDimension(1, 0.0f));
        this.f17298f = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        obtainStyledAttributes.recycle();
        onBoundsChange(getBounds());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect(getBounds());
        Rect rect2 = f17293k;
        if (canvas.getClipBounds(rect2) && !Rect.intersects(rect2, rect)) {
            return;
        }
        boolean z5 = this.f17295b;
        RectF rectF = this.f17294a;
        Paint paint = this.f17296c;
        if (z5) {
            Drawable drawable = this.e;
            Rect bounds = drawable.getBounds();
            drawable.getPadding(rect2);
            float width = bounds.width() / drawable.getIntrinsicWidth();
            float height = bounds.height() / drawable.getIntrinsicHeight();
            rectF.set((rect2.left * width) + bounds.left, (rect2.top * height) + bounds.top, bounds.right - (rect2.right * width), bounds.bottom - (rect2.bottom * height));
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f17295b = false;
        }
        float f6 = this.f17300i;
        float f7 = 0.5f;
        if (f6 >= 0.0f && f6 < 1.0f) {
            paint.setAlpha((int) ((1.0f - f6) * 255.0f));
            this.e.setAlpha(paint.getAlpha());
            this.e.draw(canvas);
            canvas.drawOval(rectF, paint);
            f7 = 0.5f + (this.f17300i * 0.5f);
        } else if (f6 == -1.0f) {
            paint.setAlpha(255);
            this.e.setAlpha(255);
            this.e.draw(canvas);
            int i6 = this.f17299h;
            if (i6 >= 100) {
                canvas.drawOval(rectF, paint);
            } else if (i6 > 0) {
                canvas.drawArc(rectF, -90.0f, i6 * 3.6f, false, paint);
            }
        } else {
            f7 = 1.0f;
        }
        canvas.save();
        canvas.scale(f7, f7, rect.exactCenterX(), rect.exactCenterY());
        this.f17297d.draw(canvas);
        canvas.restore();
    }

    @Keep
    public float getAnimationProgress() {
        return this.f17300i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f17297d.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f17297d.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f17297d.setBounds(rect);
        if (this.e != null) {
            Rect rect2 = f17293k;
            rect2.set(rect);
            int i6 = this.f17298f;
            rect2.inset(-i6, -i6);
            this.e.setBounds(rect2);
        }
        this.f17295b = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i6) {
        EnumC1655u0 enumC1655u0;
        this.f17299h = i6;
        ObjectAnimator objectAnimator = this.f17301j;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.f17301j = null;
        }
        this.f17300i = -1.0f;
        Drawable drawable = this.f17297d;
        if (i6 > 0) {
            int i7 = this.g;
            if (i7 == 0) {
                if (!(drawable instanceof FastBitmapDrawable)) {
                    this.g = -16738680;
                } else {
                    int q5 = f3.q(((FastBitmapDrawable) drawable).f16797b);
                    this.g = q5;
                    float[] fArr = new float[3];
                    Color.colorToHSV(q5, fArr);
                    if (fArr[1] < 0.2f) {
                        this.g = -16738680;
                    } else {
                        fArr[2] = Math.max(0.6f, fArr[2]);
                        i7 = Color.HSVToColor(fArr);
                        this.g = i7;
                    }
                }
                i7 = -16738680;
            }
            this.f17296c.setColor(i7);
        }
        if (drawable instanceof FastBitmapDrawable) {
            FastBitmapDrawable fastBitmapDrawable = (FastBitmapDrawable) drawable;
            if (i6 <= 0) {
                enumC1655u0 = EnumC1655u0.DISABLED;
            } else {
                enumC1655u0 = EnumC1655u0.NORMAL;
            }
            fastBitmapDrawable.i(enumC1655u0);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f17297d.setAlpha(i6);
    }

    @Keep
    public void setAnimationProgress(float f6) {
        if (f6 != this.f17300i) {
            this.f17300i = f6;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f17297d.setColorFilter(colorFilter);
    }
}
