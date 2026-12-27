package B0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class C extends AnimatorListenerAdapter implements n {

    /* renamed from: k, reason: collision with root package name */
    public final View f200k;

    /* renamed from: l, reason: collision with root package name */
    public final int f201l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f202m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f204o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f205p = false;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f203n = true;

    public C(int i6, View view) {
        this.f200k = view;
        this.f201l = i6;
        this.f202m = (ViewGroup) view.getParent();
        f(true);
    }

    @Override // B0.n
    public final void b() {
        f(false);
    }

    @Override // B0.n
    public final void c(o oVar) {
        if (!this.f205p) {
            w.f284a.T(this.f201l, this.f200k);
            ViewGroup viewGroup = this.f202m;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
        oVar.z(this);
    }

    @Override // B0.n
    public final void d() {
        f(true);
    }

    public final void f(boolean z5) {
        ViewGroup viewGroup;
        if (this.f203n && this.f204o != z5 && (viewGroup = this.f202m) != null) {
            this.f204o = z5;
            com.bumptech.glide.d.g0(viewGroup, z5);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f205p = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f205p) {
            w.f284a.T(this.f201l, this.f200k);
            ViewGroup viewGroup = this.f202m;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (!this.f205p) {
            w.f284a.T(this.f201l, this.f200k);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (!this.f205p) {
            w.f284a.T(0, this.f200k);
        }
    }

    @Override // B0.n
    public final void e() {
    }

    @Override // B0.n
    public final void a(o oVar) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
