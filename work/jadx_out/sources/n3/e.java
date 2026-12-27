package n3;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23141k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f23142l;

    public /* synthetic */ e(j jVar, int i6) {
        this.f23141k = i6;
        this.f23142l = jVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f23141k) {
            case 0:
                j.j0(this.f23142l, valueAnimator);
                return;
            default:
                j.i0(this.f23142l, valueAnimator);
                return;
        }
    }
}
