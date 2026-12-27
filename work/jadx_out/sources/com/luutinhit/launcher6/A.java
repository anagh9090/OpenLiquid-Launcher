package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class A extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public boolean f16474k = false;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f16475l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ BlurScreenLayout f16476m;

    public A(BlurScreenLayout blurScreenLayout, boolean z5) {
        this.f16476m = blurScreenLayout;
        this.f16475l = z5;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f16474k = true;
        BlurScreenLayout blurScreenLayout = this.f16476m;
        if (blurScreenLayout.f16542R == animator) {
            blurScreenLayout.f16542R = null;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Launcher launcher;
        BlurScreenLayout blurScreenLayout = this.f16476m;
        if (blurScreenLayout.f16542R == animator) {
            blurScreenLayout.f16542R = null;
        }
        if (!this.f16474k) {
            blurScreenLayout.A(false);
            if (this.f16475l && (launcher = blurScreenLayout.f16552s) != null && launcher.getDragLayer() != null && blurScreenLayout.getParent() == launcher.getDragLayer()) {
                launcher.getDragLayer().removeView(blurScreenLayout);
            }
        }
    }
}
