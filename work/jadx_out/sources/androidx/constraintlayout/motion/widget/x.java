package androidx.constraintlayout.motion.widget;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public float f5574a = Float.NaN;

    /* renamed from: b, reason: collision with root package name */
    public float f5575b = Float.NaN;

    /* renamed from: c, reason: collision with root package name */
    public int f5576c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f5577d = -1;
    public final /* synthetic */ MotionLayout e;

    public x(MotionLayout motionLayout) {
        this.e = motionLayout;
    }

    public final void a() {
        int i6 = this.f5576c;
        MotionLayout motionLayout = this.e;
        if (i6 != -1 || this.f5577d != -1) {
            if (i6 == -1) {
                motionLayout.transitionToState(this.f5577d);
            } else {
                int i7 = this.f5577d;
                if (i7 == -1) {
                    motionLayout.setState(i6, -1, -1);
                } else {
                    motionLayout.setTransition(i6, i7);
                }
            }
            motionLayout.setState(z.f5579l);
        }
        if (Float.isNaN(this.f5575b)) {
            if (Float.isNaN(this.f5574a)) {
                return;
            }
            motionLayout.setProgress(this.f5574a);
        } else {
            motionLayout.setProgress(this.f5574a, this.f5575b);
            this.f5574a = Float.NaN;
            this.f5575b = Float.NaN;
            this.f5576c = -1;
            this.f5577d = -1;
        }
    }
}
