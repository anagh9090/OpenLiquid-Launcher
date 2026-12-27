package P2;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* loaded from: classes.dex */
public final class p extends t {

    /* renamed from: b, reason: collision with root package name */
    public final r f2478b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2479c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2480d;

    public p(r rVar, float f6, float f7) {
        this.f2478b = rVar;
        this.f2479c = f6;
        this.f2480d = f7;
    }

    @Override // P2.t
    public final void a(Matrix matrix, O2.a aVar, int i6, Canvas canvas) {
        r rVar = this.f2478b;
        float f6 = rVar.f2487c;
        float f7 = this.f2480d;
        float f8 = rVar.f2486b;
        float f9 = this.f2479c;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f6 - f7, f8 - f9), 0.0f);
        Matrix matrix2 = new Matrix(matrix);
        matrix2.preTranslate(f9, f7);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i6;
        rectF.offset(0.0f, -i6);
        int[] iArr = O2.a.f2300i;
        iArr[0] = aVar.f2308f;
        iArr[1] = aVar.e;
        iArr[2] = aVar.f2307d;
        Paint paint = aVar.f2306c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, O2.a.f2301j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        r rVar = this.f2478b;
        return (float) Math.toDegrees(Math.atan((rVar.f2487c - this.f2480d) / (rVar.f2486b - this.f2479c)));
    }
}
