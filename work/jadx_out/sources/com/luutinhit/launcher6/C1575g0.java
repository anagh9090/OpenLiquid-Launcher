package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: com.luutinhit.launcher6.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1575g0 extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Runnable f18270k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f18271l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ DragLayer f18272m;

    public C1575g0(DragLayer dragLayer, Runnable runnable, int i6) {
        this.f18272m = dragLayer;
        this.f18270k = runnable;
        this.f18271l = i6;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable = this.f18270k;
        if (runnable != null) {
            runnable.run();
        }
        if (this.f18271l != 0) {
            return;
        }
        this.f18272m.clearAnimatedView();
    }
}
