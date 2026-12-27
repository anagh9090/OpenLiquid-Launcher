package w3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.SweepGradient;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: n, reason: collision with root package name */
    public static final PorterDuffXfermode f24535n = new PorterDuffXfermode(PorterDuff.Mode.OVERLAY);

    /* renamed from: o, reason: collision with root package name */
    public static final float[] f24536o = {0.0f, 0.1f, 0.23f, 0.4f, 0.5f, 0.6f, 0.77f, 0.9f, 1.0f};

    /* renamed from: p, reason: collision with root package name */
    public static volatile int[] f24537p;

    /* renamed from: q, reason: collision with root package name */
    public static volatile int[] f24538q;

    /* renamed from: a, reason: collision with root package name */
    public final Paint f24539a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f24540b;

    /* renamed from: c, reason: collision with root package name */
    public final Path f24541c;

    /* renamed from: d, reason: collision with root package name */
    public final float f24542d;
    public final int[] e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f24543f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f24544h;

    /* renamed from: i, reason: collision with root package name */
    public float f24545i;

    /* renamed from: j, reason: collision with root package name */
    public float f24546j;

    /* renamed from: k, reason: collision with root package name */
    public float f24547k;

    /* renamed from: l, reason: collision with root package name */
    public float f24548l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f24549m;

    public A(Context context) {
        Paint paint = new Paint(1);
        this.f24539a = paint;
        Paint paint2 = new Paint(1);
        this.f24540b = paint2;
        this.f24541c = new Path();
        this.g = -1;
        this.f24544h = -1;
        this.f24545i = -1.0f;
        this.f24546j = -1.0f;
        this.f24547k = -1.0f;
        this.f24548l = -1.0f;
        this.f24549m = false;
        Context applicationContext = context.getApplicationContext();
        float max = Math.max(2.0f, applicationContext.getResources().getDimension(R.dimen.widget_glass_edge_stroke_width));
        this.f24542d = max;
        int[] iArr = f24537p;
        if (iArr == null) {
            int l2 = android.support.v4.media.session.i.l(applicationContext, R.color.widget_glass_edge_subtle);
            int l5 = android.support.v4.media.session.i.l(applicationContext, R.color.widget_glass_edge_mid);
            int l6 = android.support.v4.media.session.i.l(applicationContext, R.color.widget_glass_edge_highlight);
            iArr = new int[]{l2, l5, l6, l5, l2, l5, l6, l5, l2};
            f24537p = iArr;
        }
        this.e = iArr;
        int[] iArr2 = f24538q;
        if (iArr2 == null) {
            int l7 = android.support.v4.media.session.i.l(applicationContext, R.color.widget_glass_edge_specular_subtle);
            int l8 = android.support.v4.media.session.i.l(applicationContext, R.color.widget_glass_edge_specular_mid);
            int l9 = android.support.v4.media.session.i.l(applicationContext, R.color.widget_glass_edge_specular_highlight);
            iArr2 = new int[]{l7, l8, l9, l8, l7, l8, l9, l8, l7};
            f24538q = iArr2;
        }
        this.f24543f = iArr2;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint.setStrokeWidth(max);
        paint.setXfermode(f24535n);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        paint2.setStrokeWidth(max);
    }

    public final void a(Canvas canvas) {
        if (this.f24549m) {
            Path path = this.f24541c;
            canvas.drawPath(path, this.f24539a);
            canvas.drawPath(path, this.f24540b);
        }
    }

    public final void b(float f6, float f7, float f8, float f9, int i6, int i7) {
        boolean z5;
        if (i6 > 0 && i7 > 0) {
            if (i6 == this.g && i7 == this.f24544h) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5 && this.f24549m && f6 == this.f24545i && f7 == this.f24546j && f8 == this.f24547k && f9 == this.f24548l) {
                return;
            }
            this.g = i6;
            this.f24544h = i7;
            this.f24545i = f6;
            this.f24546j = f7;
            this.f24547k = f8;
            this.f24548l = f9;
            float f10 = this.f24542d * 0.5f;
            float f11 = i6;
            float f12 = f11 - f10;
            float f13 = i7;
            float f14 = f13 - f10;
            if (f12 > f10 && f14 > f10) {
                m3.w.c(this.f24541c, f10, f10, f12, f14, Math.max(0.0f, f6 - f10), Math.max(0.0f, f7 - f10), Math.max(0.0f, f8 - f10), Math.max(0.0f, f9 - f10));
                Paint paint = this.f24540b;
                Paint paint2 = this.f24539a;
                if (z5 || paint2.getShader() == null || paint.getShader() == null) {
                    float f15 = f11 * 0.5f;
                    float f16 = f13 * 0.5f;
                    int[] iArr = this.e;
                    float[] fArr = f24536o;
                    paint2.setShader(new SweepGradient(f15, f16, iArr, fArr));
                    paint.setShader(new SweepGradient(f15, f16, this.f24543f, fArr));
                }
                this.f24549m = true;
                return;
            }
            this.f24549m = false;
            return;
        }
        this.f24549m = false;
    }
}
