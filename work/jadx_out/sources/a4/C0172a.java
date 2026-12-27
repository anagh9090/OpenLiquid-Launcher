package a4;

import I4.d;
import P2.e;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* renamed from: a4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0172a {

    /* renamed from: l, reason: collision with root package name */
    public static Paint f4680l;

    /* renamed from: m, reason: collision with root package name */
    public static Paint f4681m;

    /* renamed from: n, reason: collision with root package name */
    public static float f4682n;

    /* renamed from: a, reason: collision with root package name */
    public float f4683a;

    /* renamed from: b, reason: collision with root package name */
    public float f4684b;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f4687f;

    /* renamed from: j, reason: collision with root package name */
    public RadialGradient f4690j;

    /* renamed from: c, reason: collision with root package name */
    public int f4685c = 255;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4686d = true;
    public int g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f4688h = 654311423;

    /* renamed from: i, reason: collision with root package name */
    public int f4689i = 10;

    /* renamed from: k, reason: collision with root package name */
    public final Matrix f4691k = new Matrix();

    public C0172a(int i6, int i7) {
        if (f4682n == 0.0f) {
            f4682n = 0.02f;
        }
        if (f4680l == null) {
            Paint paint = new Paint();
            f4680l = paint;
            paint.setAntiAlias(true);
            Paint paint2 = f4680l;
            d.b(paint2);
            paint2.setColor(-1);
            Paint paint3 = f4680l;
            d.b(paint3);
            paint3.setAlpha(this.f4685c);
            Paint paint4 = f4680l;
            d.b(paint4);
            paint4.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        if (f4681m == null) {
            Paint paint5 = new Paint();
            f4681m = paint5;
            paint5.setAntiAlias(true);
            Paint paint6 = f4681m;
            d.b(paint6);
            paint6.setColor(-1);
            Paint paint7 = f4681m;
            d.b(paint7);
            paint7.setAlpha(this.f4685c);
            Paint paint8 = f4681m;
            d.b(paint8);
            paint8.setStyle(Paint.Style.FILL_AND_STROKE);
            Paint paint9 = f4681m;
            d.b(paint9);
            paint9.setStrokeWidth(1.0f);
        }
        a(i6, i7);
    }

    public final void a(int i6, int i7) {
        float min = Math.min(i7, i6);
        float random = ((float) Math.random()) * min * f4682n;
        if (random < 0.001f) {
            random = 0.001f;
        }
        this.e = random;
        this.f4687f = min / 5000;
        this.f4683a = i7 * ((float) Math.random());
        this.f4684b = e.g(i6, this.e);
        J4.a aVar = J4.e.f1799k;
        J4.a aVar2 = J4.e.f1799k;
        int c6 = H.a.c(Color.argb(255, aVar2.a().nextInt(256), aVar2.a().nextInt(256), aVar2.a().nextInt(256)), 0.68f, -1);
        this.g = c6;
        this.f4688h = H.a.i(c6, 26);
        this.f4689i = (int) (Math.random() * 10);
        this.f4690j = new RadialGradient(0.0f, 0.0f, this.e, new int[]{this.g, this.f4688h, 0}, new float[]{0.0f, 0.3f, 1.0f}, Shader.TileMode.MIRROR);
    }
}
