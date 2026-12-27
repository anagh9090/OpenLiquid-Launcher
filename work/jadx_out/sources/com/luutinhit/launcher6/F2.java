package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.EnumSet;

/* loaded from: classes.dex */
public final class F2 extends Animator implements Animator.AnimatorListener {

    /* renamed from: l, reason: collision with root package name */
    public ViewPropertyAnimator f16763l;

    /* renamed from: m, reason: collision with root package name */
    public final View f16764m;

    /* renamed from: n, reason: collision with root package name */
    public float f16765n;

    /* renamed from: o, reason: collision with root package name */
    public float f16766o;

    /* renamed from: p, reason: collision with root package name */
    public float f16767p;

    /* renamed from: q, reason: collision with root package name */
    public float f16768q;

    /* renamed from: r, reason: collision with root package name */
    public long f16769r;

    /* renamed from: s, reason: collision with root package name */
    public long f16770s;

    /* renamed from: t, reason: collision with root package name */
    public TimeInterpolator f16771t;

    /* renamed from: w, reason: collision with root package name */
    public C1663w0 f16774w;

    /* renamed from: k, reason: collision with root package name */
    public final EnumSet f16762k = EnumSet.noneOf(E2.class);

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f16772u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public boolean f16773v = false;

    public F2(View view) {
        this.f16764m = view;
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.f16772u.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void cancel() {
        ViewPropertyAnimator viewPropertyAnimator = this.f16763l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.animation.Animator
    public final Object clone() {
        return super.clone();
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        return this.f16770s;
    }

    @Override // android.animation.Animator
    public final ArrayList getListeners() {
        return this.f16772u;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        return this.f16769r;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        return this.f16773v;
    }

    @Override // android.animation.Animator
    public final boolean isStarted() {
        if (this.f16763l != null) {
            return true;
        }
        return false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f16772u;
            if (i6 < arrayList.size()) {
                ((Animator.AnimatorListener) arrayList.get(i6)).onAnimationCancel(this);
                i6++;
            } else {
                this.f16773v = false;
                return;
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f16772u;
            if (i6 < arrayList.size()) {
                ((Animator.AnimatorListener) arrayList.get(i6)).onAnimationEnd(this);
                i6++;
            } else {
                this.f16773v = false;
                return;
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f16772u;
            if (i6 < arrayList.size()) {
                ((Animator.AnimatorListener) arrayList.get(i6)).onAnimationRepeat(this);
                i6++;
            } else {
                return;
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f16774w.onAnimationStart(animator);
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f16772u;
            if (i6 < arrayList.size()) {
                ((Animator.AnimatorListener) arrayList.get(i6)).onAnimationStart(this);
                i6++;
            } else {
                this.f16773v = true;
                return;
            }
        }
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.f16772u.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.f16772u.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long j6) {
        this.f16762k.add(E2.f16750r);
        this.f16770s = j6;
        return this;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.f16762k.add(E2.f16751s);
        this.f16771t = timeInterpolator;
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long j6) {
        this.f16762k.add(E2.f16749q);
        this.f16769r = j6;
    }

    @Override // android.animation.Animator
    public final void setTarget(Object obj) {
        throw new RuntimeException("Not implemented");
    }

    @Override // android.animation.Animator
    public final void setupEndValues() {
    }

    @Override // android.animation.Animator
    public final void setupStartValues() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.luutinhit.launcher6.w0, android.animation.Animator$AnimatorListener, android.animation.AnimatorListenerAdapter] */
    @Override // android.animation.Animator
    public final void start() {
        View view = this.f16764m;
        this.f16763l = view.animate();
        ViewPropertyAnimator viewPropertyAnimator = this.f16763l;
        ?? animatorListenerAdapter = new AnimatorListenerAdapter();
        animatorListenerAdapter.f19366m = -1L;
        animatorListenerAdapter.f19364k = view;
        viewPropertyAnimator.setListener(animatorListenerAdapter);
        this.f16774w = animatorListenerAdapter;
        E2 e22 = E2.f16743k;
        EnumSet enumSet = this.f16762k;
        if (enumSet.contains(e22)) {
            this.f16763l.translationX(0.0f);
        }
        if (enumSet.contains(E2.f16744l)) {
            this.f16763l.translationY(this.f16765n);
        }
        if (enumSet.contains(E2.f16745m)) {
            this.f16763l.scaleX(this.f16766o);
        }
        if (enumSet.contains(E2.f16747o)) {
            this.f16763l.rotationY(0.0f);
        }
        if (enumSet.contains(E2.f16746n)) {
            this.f16763l.scaleY(this.f16767p);
        }
        if (enumSet.contains(E2.f16748p)) {
            this.f16763l.alpha(this.f16768q);
        }
        if (enumSet.contains(E2.f16749q)) {
            this.f16763l.setStartDelay(this.f16769r);
        }
        if (enumSet.contains(E2.f16750r)) {
            this.f16763l.setDuration(this.f16770s);
        }
        if (enumSet.contains(E2.f16751s)) {
            this.f16763l.setInterpolator(this.f16771t);
        }
        if (enumSet.contains(E2.f16752t)) {
            this.f16763l.withLayer();
        }
        this.f16763l.setListener(this);
        this.f16763l.start();
        addListener(S1.f17336b);
    }
}
