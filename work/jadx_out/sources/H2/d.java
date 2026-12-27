package H2;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import w3.a0;

/* loaded from: classes.dex */
public final class d implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f1452a = new float[9];

    /* renamed from: b, reason: collision with root package name */
    public final float[] f1453b = new float[9];

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f1454c = new Matrix();

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f1455d;

    public d(i iVar) {
        this.f1455d = iVar;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f6, Object obj, Object obj2) {
        this.f1455d.f1491p = f6;
        float[] fArr = this.f1452a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f1453b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i6 = 0; i6 < 9; i6++) {
            float f7 = fArr2[i6];
            float f8 = fArr[i6];
            fArr2[i6] = a0.a(f7, f8, f6, f8);
        }
        Matrix matrix = this.f1454c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
