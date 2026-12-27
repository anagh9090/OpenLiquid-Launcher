package r0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: r0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2068c extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23654k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e0 f23655l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f23656m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f23657n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C2073h f23658o;

    public C2068c(C2073h c2073h, e0 e0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f23658o = c2073h;
        this.f23655l = e0Var;
        this.f23657n = viewPropertyAnimator;
        this.f23656m = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f23654k) {
            case 1:
                this.f23656m.setAlpha(1.0f);
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f23654k) {
            case 0:
                this.f23657n.setListener(null);
                this.f23656m.setAlpha(1.0f);
                C2073h c2073h = this.f23658o;
                e0 e0Var = this.f23655l;
                c2073h.c(e0Var);
                c2073h.f23720q.remove(e0Var);
                c2073h.i();
                return;
            default:
                this.f23657n.setListener(null);
                C2073h c2073h2 = this.f23658o;
                e0 e0Var2 = this.f23655l;
                c2073h2.c(e0Var2);
                c2073h2.f23718o.remove(e0Var2);
                c2073h2.i();
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f23654k) {
            case 0:
                this.f23658o.getClass();
                return;
            default:
                this.f23658o.getClass();
                return;
        }
    }

    public C2068c(C2073h c2073h, e0 e0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f23658o = c2073h;
        this.f23655l = e0Var;
        this.f23656m = view;
        this.f23657n = viewPropertyAnimator;
    }
}
