package S2;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f3052k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f3053l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f3054m;

    public e(g gVar, View view, View view2) {
        this.f3054m = gVar;
        this.f3052k = view;
        this.f3053l = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f3054m.c(this.f3052k, this.f3053l, valueAnimator.getAnimatedFraction());
    }
}
