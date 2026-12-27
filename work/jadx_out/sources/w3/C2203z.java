package w3;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: w3.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2203z extends Drawable {
    public static final int[] e = {0, -1, 0, -1, 0};

    /* renamed from: f, reason: collision with root package name */
    public static final float[] f24931f = {0.0f, 0.2f, 0.5f, 0.7f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f24932a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f24933b;

    /* renamed from: c, reason: collision with root package name */
    public int f24934c;

    /* renamed from: d, reason: collision with root package name */
    public int f24935d;

    public C2203z() {
        Paint paint = new Paint(1);
        this.f24932a = paint;
        Paint paint2 = new Paint(1);
        this.f24933b = paint2;
        this.f24934c = -1;
        this.f24935d = -1;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-2134061876);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.5f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int width = getBounds().width();
        int height = getBounds().height();
        if (width > 0 && height > 0) {
            int i6 = this.f24934c;
            Paint paint = this.f24932a;
            if (width != i6 || height != this.f24935d) {
                this.f24934c = width;
                this.f24935d = height;
                paint.setShader(new LinearGradient(0.0f, 0.0f, width / 2.0f, height / 2.0f, e, f24931f, Shader.TileMode.CLAMP));
            }
            float f6 = width;
            float f7 = height;
            com.luutinhit.launcher6.ioslauncher.j.b(canvas, f6, f7, this.f24933b);
            com.luutinhit.launcher6.ioslauncher.j.b(canvas, f6, f7, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int width = rect.width();
        int height = rect.height();
        if (width > 0 && height > 0) {
            if (width != this.f24934c || height != this.f24935d) {
                this.f24934c = width;
                this.f24935d = height;
                this.f24932a.setShader(new LinearGradient(0.0f, 0.0f, width / 2.0f, height / 2.0f, e, f24931f, Shader.TileMode.CLAMP));
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f24933b.setAlpha(i6);
        this.f24932a.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f24933b.setColorFilter(colorFilter);
        this.f24932a.setColorFilter(colorFilter);
    }
}
