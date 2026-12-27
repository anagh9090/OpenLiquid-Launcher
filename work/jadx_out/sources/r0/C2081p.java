package r0;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: r0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2081p implements Animator.AnimatorListener {

    /* renamed from: k, reason: collision with root package name */
    public final float f23793k;

    /* renamed from: l, reason: collision with root package name */
    public final float f23794l;

    /* renamed from: m, reason: collision with root package name */
    public final float f23795m;

    /* renamed from: n, reason: collision with root package name */
    public final float f23796n;

    /* renamed from: o, reason: collision with root package name */
    public final e0 f23797o;

    /* renamed from: p, reason: collision with root package name */
    public final int f23798p;

    /* renamed from: q, reason: collision with root package name */
    public final ValueAnimator f23799q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f23800r;

    /* renamed from: s, reason: collision with root package name */
    public float f23801s;

    /* renamed from: t, reason: collision with root package name */
    public float f23802t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f23803u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f23804v = false;

    /* renamed from: w, reason: collision with root package name */
    public float f23805w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f23806x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ e0 f23807y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ C2084s f23808z;

    public C2081p(C2084s c2084s, e0 e0Var, int i6, float f6, float f7, float f8, float f9, int i7, e0 e0Var2) {
        this.f23808z = c2084s;
        this.f23806x = i7;
        this.f23807y = e0Var2;
        this.f23798p = i6;
        this.f23797o = e0Var;
        this.f23793k = f6;
        this.f23794l = f7;
        this.f23795m = f8;
        this.f23796n = f9;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f23799q = ofFloat;
        ofFloat.addUpdateListener(new I3.a(5, this));
        ofFloat.setTarget(e0Var.f23681k);
        ofFloat.addListener(this);
        this.f23805w = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.f23804v) {
            this.f23797o.C(true);
        }
        this.f23804v = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f23805w = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (!this.f23803u) {
            int i6 = this.f23806x;
            e0 e0Var = this.f23807y;
            C2084s c2084s = this.f23808z;
            if (i6 <= 0) {
                c2084s.f23838w.a(c2084s.f23815B, e0Var);
            } else {
                c2084s.f23826k.add(e0Var.f23681k);
                this.f23800r = true;
                if (i6 > 0) {
                    c2084s.f23815B.post(new D.b(c2084s, this, i6, 7, false));
                }
            }
            View view = c2084s.f23820G;
            View view2 = e0Var.f23681k;
            if (view == view2) {
                c2084s.r(view2);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
