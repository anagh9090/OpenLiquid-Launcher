package c0;

import android.view.animation.Interpolator;
import w3.a0;

/* renamed from: c0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractInterpolatorC0226b implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f6705a;

    /* renamed from: b, reason: collision with root package name */
    public final float f6706b;

    public AbstractInterpolatorC0226b(float[] fArr) {
        this.f6705a = fArr;
        this.f6706b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        if (f6 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f6705a;
        int min = Math.min((int) ((fArr.length - 1) * f6), fArr.length - 2);
        float f7 = this.f6706b;
        float f8 = (f6 - (min * f7)) / f7;
        float f9 = fArr[min];
        return a0.a(fArr[min + 1], f9, f8, f9);
    }
}
