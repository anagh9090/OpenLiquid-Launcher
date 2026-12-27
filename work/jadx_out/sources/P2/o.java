package P2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* loaded from: classes.dex */
public final class o extends t {

    /* renamed from: b, reason: collision with root package name */
    public final q f2477b;

    public o(q qVar) {
        this.f2477b = qVar;
    }

    @Override // P2.t
    public final void a(Matrix matrix, O2.a aVar, int i6, Canvas canvas) {
        boolean z5;
        q qVar = this.f2477b;
        float f6 = qVar.f2485f;
        float f7 = qVar.g;
        RectF rectF = new RectF(qVar.f2482b, qVar.f2483c, qVar.f2484d, qVar.e);
        aVar.getClass();
        if (f7 < 0.0f) {
            z5 = true;
        } else {
            z5 = false;
        }
        Path path = aVar.g;
        int[] iArr = O2.a.f2302k;
        if (z5) {
            iArr[0] = 0;
            iArr[1] = aVar.f2308f;
            iArr[2] = aVar.e;
            iArr[3] = aVar.f2307d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f6, f7);
            path.close();
            float f8 = -i6;
            rectF.inset(f8, f8);
            iArr[0] = 0;
            iArr[1] = aVar.f2307d;
            iArr[2] = aVar.e;
            iArr[3] = aVar.f2308f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f9 = 1.0f - (i6 / width);
        float[] fArr = O2.a.f2303l;
        fArr[1] = f9;
        fArr[2] = ((1.0f - f9) / 2.0f) + f9;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = aVar.f2305b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z5) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f2309h);
        }
        canvas.drawArc(rectF, f6, f7, true, paint);
        canvas.restore();
    }
}
