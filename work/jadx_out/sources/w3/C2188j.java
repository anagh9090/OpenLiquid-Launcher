package w3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.luutinhit.launcher6.util.BadgeTextView;

/* renamed from: w3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2188j extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f24787k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BadgeTextView f24788l;

    public /* synthetic */ C2188j(BadgeTextView badgeTextView, int i6) {
        this.f24787k = i6;
        this.f24788l = badgeTextView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f24787k) {
            case 1:
                BadgeTextView.q(this.f24788l);
                super.onAnimationEnd(animator);
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f24787k) {
            case 0:
                BadgeTextView.j(this.f24788l);
                super.onAnimationStart(animator);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
