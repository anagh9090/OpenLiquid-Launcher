package B3;

import android.animation.ValueAnimator;
import com.luutinhit.launcher6.widget.SwipeMenuLayout;

/* loaded from: classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f541k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SwipeMenuLayout f542l;

    public /* synthetic */ d(SwipeMenuLayout swipeMenuLayout, int i6) {
        this.f541k = i6;
        this.f542l = swipeMenuLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f541k) {
            case 0:
                this.f542l.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                return;
            default:
                this.f542l.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                return;
        }
    }
}
