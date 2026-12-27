package r0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: r0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2069d extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e0 f23659k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f23660l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f23661m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f23662n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f23663o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C2073h f23664p;

    public C2069d(C2073h c2073h, e0 e0Var, int i6, View view, int i7, ViewPropertyAnimator viewPropertyAnimator) {
        this.f23664p = c2073h;
        this.f23659k = e0Var;
        this.f23660l = i6;
        this.f23661m = view;
        this.f23662n = i7;
        this.f23663o = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i6 = this.f23660l;
        View view = this.f23661m;
        if (i6 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f23662n != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f23663o.setListener(null);
        C2073h c2073h = this.f23664p;
        e0 e0Var = this.f23659k;
        c2073h.c(e0Var);
        c2073h.f23719p.remove(e0Var);
        c2073h.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f23664p.getClass();
    }
}
