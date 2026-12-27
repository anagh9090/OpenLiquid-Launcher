package T2;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3226k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f3227l;

    public /* synthetic */ f(g gVar, int i6) {
        this.f3226k = i6;
        this.f3227l = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f3226k) {
            case 0:
                this.f3227l.f3257c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g gVar = this.f3227l;
                gVar.f3257c.setScaleX(floatValue);
                gVar.f3257c.setScaleY(floatValue);
                return;
        }
    }
}
