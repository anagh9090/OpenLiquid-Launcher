package com.luutinhit.launcher6.appslibrary;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.luutinhit.launcher6.LauncherRootView;
import w3.M;

/* loaded from: classes.dex */
public final class g extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17706k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h f17707l;

    public /* synthetic */ g(h hVar, int i6) {
        this.f17706k = i6;
        this.f17707l = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f17706k) {
            case 0:
                if (M.K()) {
                    this.f17707l.e(false);
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f17706k) {
            case 0:
                h hVar = this.f17707l;
                hVar.getClass();
                if (M.K()) {
                    hVar.e(false);
                    return;
                }
                return;
            default:
                h hVar2 = this.f17707l;
                hVar2.setLayerType(0, null);
                LauncherRootView launcherRootView = (LauncherRootView) hVar2.getParent();
                if (launcherRootView != null) {
                    launcherRootView.removeView(hVar2);
                    return;
                }
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f17706k) {
            case 0:
                this.f17707l.getClass();
                return;
            default:
                h hVar = this.f17707l;
                hVar.getClass();
                hVar.f17708o.showAppsLibrary();
                return;
        }
    }
}
