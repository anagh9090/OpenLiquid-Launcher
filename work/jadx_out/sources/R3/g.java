package R3;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import m3.w;

/* loaded from: classes.dex */
public final class g extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f2957a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f2958b;

    /* renamed from: c, reason: collision with root package name */
    public final Path f2959c;

    /* renamed from: d, reason: collision with root package name */
    public final Path f2960d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public int f2961f;
    public int[] g;

    /* renamed from: h, reason: collision with root package name */
    public int f2962h;

    /* renamed from: i, reason: collision with root package name */
    public float f2963i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2964j;

    public g(float f6) {
        Paint paint = new Paint(1);
        this.f2957a = paint;
        Paint paint2 = new Paint(1);
        this.f2958b = paint2;
        this.f2959c = new Path();
        this.f2960d = new Path();
        this.f2961f = 0;
        this.f2962h = 0;
        this.f2963i = 0.0f;
        this.f2964j = true;
        this.e = Math.max(0.0f, f6);
        paint.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.STROKE);
    }

    public final void a(int i6) {
        this.g = null;
        Paint paint = this.f2957a;
        paint.setShader(null);
        this.f2961f = i6;
        paint.setColor(i6);
        invalidateSelf();
    }

    public final void b(int[] iArr) {
        this.g = iArr;
        int i6 = 0;
        if (iArr.length > 0) {
            i6 = iArr[0];
        }
        this.f2961f = i6;
        this.f2964j = true;
        invalidateSelf();
    }

    public final void c(int i6, float f6) {
        float max = Math.max(0.0f, f6);
        if (Math.abs(this.f2963i - max) <= 0.1f && this.f2962h == i6) {
            return;
        }
        this.f2963i = max;
        this.f2962h = i6;
        Paint paint = this.f2958b;
        paint.setStrokeWidth(max);
        paint.setColor(i6);
        this.f2964j = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Path path;
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            boolean z5 = this.f2964j;
            Paint paint = this.f2957a;
            Path path2 = this.f2960d;
            Path path3 = this.f2959c;
            if (!z5) {
                path = path3;
            } else {
                this.f2964j = false;
                int width = bounds.width();
                int height = bounds.height();
                if (width <= 0 || height <= 0) {
                    path = path3;
                    path.reset();
                    path2.reset();
                } else {
                    float min = Math.min(this.e, Math.min(width, height) * 0.5f);
                    w.b(path3, bounds.left, bounds.top, bounds.right, bounds.bottom, min, min);
                    path = path3;
                    if (this.f2963i > 0.0f && Color.alpha(this.f2962h) > 0) {
                        float f6 = this.f2963i * 0.5f;
                        float max = Math.max(0.0f, min - f6);
                        w.b(path2, bounds.left + f6, bounds.top + f6, bounds.right - f6, bounds.bottom - f6, max, max);
                    } else {
                        path2.reset();
                    }
                    int[] iArr = this.g;
                    if (iArr != null && iArr.length >= 2) {
                        paint.setShader(new LinearGradient(bounds.left, bounds.top, bounds.right, bounds.bottom, this.g, (float[]) null, Shader.TileMode.CLAMP));
                    } else {
                        paint.setShader(null);
                        paint.setColor(this.f2961f);
                    }
                }
            }
            if (this.g != null || Color.alpha(this.f2961f) > 0) {
                canvas.drawPath(path, paint);
            }
            if (this.f2963i > 0.0f && Color.alpha(this.f2962h) > 0) {
                canvas.drawPath(path2, this.f2958b);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f2964j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f2957a.setAlpha(i6);
        this.f2958b.setAlpha(i6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f2957a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
