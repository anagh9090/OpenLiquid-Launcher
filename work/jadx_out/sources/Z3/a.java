package Z3;

import I4.d;
import android.graphics.Paint;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: h, reason: collision with root package name */
    public static Paint f4383h;

    /* renamed from: i, reason: collision with root package name */
    public static float f4384i;

    /* renamed from: a, reason: collision with root package name */
    public final float f4385a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4386b = (float) (Math.random() / 100);

    /* renamed from: c, reason: collision with root package name */
    public float f4387c;

    /* renamed from: d, reason: collision with root package name */
    public float f4388d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f4389f;
    public float g;

    public a(int i6, float f6, int i7) {
        this.f4385a = f6;
        if (f4384i == 0.0f) {
            f4384i = 0.01f;
        }
        if (f6 < 0.2f) {
            this.f4385a = 0.2f;
        } else if (f6 > 1.0f) {
            this.f4385a = 1.0f;
        }
        if (f4383h == null) {
            Paint paint = new Paint();
            f4383h = paint;
            paint.setAntiAlias(true);
            Paint paint2 = f4383h;
            d.b(paint2);
            paint2.setColor(-1);
            Paint paint3 = f4383h;
            d.b(paint3);
            paint3.setStyle(Paint.Style.FILL_AND_STROKE);
            Paint paint4 = f4383h;
            d.b(paint4);
            paint4.setAlpha((int) (this.f4385a * 255));
        }
        a(i6, i7);
    }

    public final void a(int i6, int i7) {
        float min = Math.min(i7, i6);
        this.e = ((float) Math.random()) * min * f4384i;
        this.f4389f = ((min * ((float) Math.random())) * f4384i) / 3;
        this.g = (float) (Math.random() * 2.0d * 3.141592653589793d);
        this.f4387c = i7 * ((float) Math.random());
        this.f4388d = (i6 * ((float) Math.random())) - (this.e * 2);
    }
}
