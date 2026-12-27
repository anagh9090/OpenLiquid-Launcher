package n3;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import w3.f0;

/* loaded from: classes.dex */
public final class c extends Drawable {

    /* renamed from: c, reason: collision with root package name */
    public final float f23133c;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f23134d;

    /* renamed from: a, reason: collision with root package name */
    public float f23131a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public float f23132b = 0.0f;
    public final RectF e = new RectF();

    /* renamed from: f, reason: collision with root package name */
    public final boolean f23135f = true;
    public final boolean g = true;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f23136h = true;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f23137i = true;

    /* renamed from: j, reason: collision with root package name */
    public final Path f23138j = new Path();

    public c(int i6, float f6) {
        this.f23133c = 80.0f;
        this.f23133c = f6;
        Paint paint = new Paint(1);
        this.f23134d = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i6);
        new Paint(1).setColor(1062228048);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f23131a > 0.0f && this.f23132b > 0.0f) {
            canvas.drawPath(this.f23138j, this.f23134d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float f6;
        float f7;
        float f8;
        float f9;
        super.onBoundsChange(rect);
        this.f23131a = rect.width();
        this.f23132b = rect.height();
        float f10 = this.f23131a / 10.0f;
        this.e.set(0.0f, 0.0f, f10, f10 / 8.0f);
        Path path = this.f23138j;
        path.reset();
        float f11 = this.f23131a;
        if (f11 > 0.0f) {
            float f12 = this.f23132b;
            if (f12 > 0.0f) {
                boolean z5 = this.f23135f;
                float f13 = this.f23133c;
                if (z5) {
                    f6 = f13;
                } else {
                    f6 = 0.0f;
                }
                if (this.g) {
                    f7 = f13;
                } else {
                    f7 = 0.0f;
                }
                if (this.f23137i) {
                    f8 = f13;
                } else {
                    f8 = 0.0f;
                }
                if (this.f23136h) {
                    f9 = f13;
                } else {
                    f9 = 0.0f;
                }
                path.set(f0.c(f11, f12, f6, f7, f8, f9));
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f23134d.setAlpha(i6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f23134d.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
