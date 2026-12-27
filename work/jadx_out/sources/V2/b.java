package V2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f3766k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f3767l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f3768m;

    public b(boolean z5, View view, View view2) {
        this.f3766k = z5;
        this.f3767l = view;
        this.f3768m = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f3766k) {
            this.f3767l.setVisibility(4);
            View view = this.f3768m;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.f3766k) {
            this.f3767l.setVisibility(0);
            View view = this.f3768m;
            view.setAlpha(0.0f);
            view.setVisibility(4);
        }
    }
}
