package D3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class r extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f949a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f950b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f951c;

    /* renamed from: d, reason: collision with root package name */
    public final RectF f952d;

    public r(Context context, boolean z5) {
        int i6;
        int i7;
        Paint paint = new Paint(1);
        this.f949a = paint;
        Paint paint2 = new Paint(1);
        this.f950b = paint2;
        Paint paint3 = new Paint(1);
        this.f951c = paint3;
        this.f952d = new RectF();
        float f6 = context.getResources().getDisplayMetrics().density;
        paint3.setStyle(Paint.Style.FILL);
        if (z5) {
            i6 = 587202559;
        } else {
            i6 = 335544320;
        }
        paint3.setColor(i6);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(1.2f * f6);
        if (z5) {
            i7 = 1728053247;
        } else {
            i7 = 855638016;
        }
        paint.setColor(i7);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(f6 * 2.0f);
        paint2.setColor(-50384);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        RectF rectF = this.f952d;
        rectF.set(bounds);
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
        Paint paint = this.f949a;
        float strokeWidth = min - paint.getStrokeWidth();
        canvas.drawCircle(centerX, centerY, strokeWidth, this.f951c);
        canvas.drawCircle(centerX, centerY, strokeWidth, paint);
        float f6 = strokeWidth * 0.6f;
        canvas.drawLine(centerX - f6, centerY + f6, centerX + f6, centerY - f6, this.f950b);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f949a.setAlpha(i6);
        this.f950b.setAlpha(i6);
        this.f951c.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f949a.setColorFilter(colorFilter);
        this.f950b.setColorFilter(colorFilter);
        this.f951c.setColorFilter(colorFilter);
    }
}
