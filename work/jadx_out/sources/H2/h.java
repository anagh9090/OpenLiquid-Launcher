package H2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public boolean f1467k;

    /* renamed from: l, reason: collision with root package name */
    public float f1468l;

    /* renamed from: m, reason: collision with root package name */
    public float f1469m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k f1470n;

    public h(k kVar) {
        this.f1470n = kVar;
    }

    public abstract float a();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f6 = (int) this.f1469m;
        P2.g gVar = this.f1470n.f1479b;
        if (gVar != null) {
            gVar.j(f6);
        }
        this.f1467k = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f6;
        boolean z5 = this.f1467k;
        k kVar = this.f1470n;
        if (!z5) {
            P2.g gVar = kVar.f1479b;
            if (gVar == null) {
                f6 = 0.0f;
            } else {
                f6 = gVar.f2426k.f2414m;
            }
            this.f1468l = f6;
            this.f1469m = a();
            this.f1467k = true;
        }
        float f7 = this.f1468l;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f1469m - f7)) + f7);
        P2.g gVar2 = kVar.f1479b;
        if (gVar2 != null) {
            gVar2.j(animatedFraction);
        }
    }
}
