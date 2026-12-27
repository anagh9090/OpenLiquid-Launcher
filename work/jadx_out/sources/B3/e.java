package B3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.luutinhit.launcher6.widget.SwipeMenuLayout;

/* loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f543k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SwipeMenuLayout f544l;

    public /* synthetic */ e(SwipeMenuLayout swipeMenuLayout, int i6) {
        this.f543k = i6;
        this.f544l = swipeMenuLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        SwipeMenuLayout swipeMenuLayout = this.f544l;
        switch (this.f543k) {
            case 0:
                SwipeMenuLayout swipeMenuLayout2 = SwipeMenuLayout.f19381C;
                swipeMenuLayout.getClass();
                return;
            default:
                SwipeMenuLayout swipeMenuLayout3 = SwipeMenuLayout.f19381C;
                swipeMenuLayout.getClass();
                return;
        }
    }
}
