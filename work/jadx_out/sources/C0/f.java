package C0;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;

/* loaded from: classes.dex */
public final class f implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f675a;

    /* renamed from: b, reason: collision with root package name */
    public Object f676b;

    public /* synthetic */ f(int i6) {
        this.f675a = i6;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f6, Object obj, Object obj2) {
        switch (this.f675a) {
            case 0:
                H.d[] dVarArr = (H.d[]) obj;
                H.d[] dVarArr2 = (H.d[]) obj2;
                if (com.bumptech.glide.d.f(dVarArr, dVarArr2)) {
                    if (!com.bumptech.glide.d.f((H.d[]) this.f676b, dVarArr)) {
                        this.f676b = com.bumptech.glide.d.n(dVarArr);
                    }
                    for (int i6 = 0; i6 < dVarArr.length; i6++) {
                        H.d dVar = ((H.d[]) this.f676b)[i6];
                        H.d dVar2 = dVarArr[i6];
                        H.d dVar3 = dVarArr2[i6];
                        dVar.getClass();
                        dVar.f1416a = dVar2.f1416a;
                        int i7 = 0;
                        while (true) {
                            float[] fArr = dVar2.f1417b;
                            if (i7 < fArr.length) {
                                dVar.f1417b[i7] = (dVar3.f1417b[i7] * f6) + ((1.0f - f6) * fArr[i7]);
                                i7++;
                            }
                        }
                    }
                    return (H.d[]) this.f676b;
                }
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            default:
                float floatValue = ((FloatEvaluator) this.f676b).evaluate(f6, (Number) obj, (Number) obj2).floatValue();
                if (floatValue < 0.1f) {
                    floatValue = 0.0f;
                }
                return Float.valueOf(floatValue);
        }
    }
}
