package w3;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.SweepGradient;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final Path f24600a;

    /* renamed from: b, reason: collision with root package name */
    public final Path f24601b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f24602c;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f24603d;

    public L(int i6, boolean z5) {
        int i7;
        int i8;
        float f6 = i6;
        Path e = com.luutinhit.launcher6.ioslauncher.j.e(f6, f6);
        this.f24600a = e;
        if (z5) {
            i7 = M.f24638e0;
        } else {
            i7 = M.f24635c0;
        }
        int i9 = i7;
        if (z5) {
            i8 = M.f0;
        } else {
            i8 = M.f24637d0;
        }
        int i10 = i8;
        Paint paint = new Paint(1);
        this.f24602c = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f6, i9, i10, Shader.TileMode.CLAMP));
        float max = Math.max(1.5f, 0.018f * f6);
        Paint paint2 = new Paint(1);
        this.f24603d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(max);
        float f7 = 0.5f * f6;
        paint2.setShader(new SweepGradient(f7, f7, M.f24619P, M.f24620Q));
        Matrix matrix = new Matrix();
        float max2 = Math.max(0.01f, (f6 - max) / f6);
        matrix.setScale(max2, max2, f7, f7);
        Path path = new Path();
        this.f24601b = path;
        if (e != null) {
            e.transform(matrix, path);
        }
    }
}
