package S2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f3055k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f3056l;

    public f(g gVar, int i6) {
        this.f3056l = gVar;
        this.f3055k = i6;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f3056l.f3059l = this.f3055k;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f3056l.f3059l = this.f3055k;
    }
}
