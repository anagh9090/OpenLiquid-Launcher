package r0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: r0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2070e extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23672k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2071f f23673l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f23674m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f23675n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C2073h f23676o;

    public /* synthetic */ C2070e(C2073h c2073h, C2071f c2071f, ViewPropertyAnimator viewPropertyAnimator, View view, int i6) {
        this.f23672k = i6;
        this.f23676o = c2073h;
        this.f23673l = c2071f;
        this.f23674m = viewPropertyAnimator;
        this.f23675n = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f23672k) {
            case 0:
                this.f23674m.setListener(null);
                View view = this.f23675n;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                C2071f c2071f = this.f23673l;
                e0 e0Var = c2071f.f23697a;
                C2073h c2073h = this.f23676o;
                c2073h.c(e0Var);
                c2073h.f23721r.remove(c2071f.f23697a);
                c2073h.i();
                return;
            default:
                this.f23674m.setListener(null);
                View view2 = this.f23675n;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                C2071f c2071f2 = this.f23673l;
                e0 e0Var2 = c2071f2.f23698b;
                C2073h c2073h2 = this.f23676o;
                c2073h2.c(e0Var2);
                c2073h2.f23721r.remove(c2071f2.f23698b);
                c2073h2.i();
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f23672k) {
            case 0:
                e0 e0Var = this.f23673l.f23697a;
                this.f23676o.getClass();
                return;
            default:
                e0 e0Var2 = this.f23673l.f23698b;
                this.f23676o.getClass();
                return;
        }
    }
}
