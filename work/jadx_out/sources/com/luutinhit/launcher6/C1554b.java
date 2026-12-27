package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.luutinhit.launcher6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1554b extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: k, reason: collision with root package name */
    public final ViewGroup f17767k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f17768l;

    public C1554b(ViewGroup viewGroup, boolean z5) {
        this.f17767k = viewGroup;
        this.f17768l = z5;
    }

    public static void a(View view, boolean z5) {
        int i6;
        if (z5) {
            i6 = 8;
        } else {
            i6 = 4;
        }
        if (view.getAlpha() < 0.01f && view.getVisibility() != i6) {
            view.setVisibility(i6);
        } else if (view.getAlpha() > 0.01f && view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(this.f17767k, this.f17768l);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f17767k.setVisibility(0);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a(this.f17767k, this.f17768l);
    }
}
