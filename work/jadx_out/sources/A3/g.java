package A3;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public final class g implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f142a;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        switch (this.f142a) {
            case 0:
                float f7 = f6 - 1.0f;
                return (f7 * f7 * f7 * f7 * f7) + 1.0f;
            case 1:
                float f8 = f6 - 1.0f;
                return (f8 * f8 * f8 * f8 * f8) + 1.0f;
            case 2:
                return (float) (1.0d - Math.pow(1.0f - f6, 4.0d));
            case 3:
                float f9 = f6 - 1.0f;
                return (f9 * f9 * f9 * f9 * f9) + 1.0f;
            case 4:
                float f10 = f6 - 1.0f;
                return (f10 * f10 * f10 * f10 * f10) + 1.0f;
            case 5:
                return f6 * f6 * f6 * f6 * f6;
            case 6:
                float f11 = f6 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
            default:
                float f12 = f6 - 1.0f;
                return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    }
}
