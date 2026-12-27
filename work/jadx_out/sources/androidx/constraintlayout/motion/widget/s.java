package androidx.constraintlayout.motion.widget;

/* loaded from: classes.dex */
public final class s extends q {

    /* renamed from: a, reason: collision with root package name */
    public float f5551a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public float f5552b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public float f5553c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f5554d;

    public s(MotionLayout motionLayout) {
        this.f5554d = motionLayout;
    }

    @Override // androidx.constraintlayout.motion.widget.q
    public final float a() {
        return this.f5554d.mLastVelocity;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        float f7 = this.f5551a;
        MotionLayout motionLayout = this.f5554d;
        if (f7 > 0.0f) {
            float f8 = this.f5553c;
            if (f7 / f8 < f6) {
                f6 = f7 / f8;
            }
            motionLayout.mLastVelocity = f7 - (f8 * f6);
            return ((f7 * f6) - (((f8 * f6) * f6) / 2.0f)) + this.f5552b;
        }
        float f9 = this.f5553c;
        if ((-f7) / f9 < f6) {
            f6 = (-f7) / f9;
        }
        motionLayout.mLastVelocity = (f9 * f6) + f7;
        return (((f9 * f6) * f6) / 2.0f) + (f7 * f6) + this.f5552b;
    }
}
