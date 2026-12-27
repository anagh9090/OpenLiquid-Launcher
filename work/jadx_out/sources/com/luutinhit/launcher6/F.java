package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.luutinhit.launcher6.util.CustomIconView;

/* loaded from: classes.dex */
public final class F extends AnimatorListenerAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16755k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BubbleTextView f16756l;

    public /* synthetic */ F(BubbleTextView bubbleTextView, int i6) {
        this.f16755k = i6;
        this.f16756l = bubbleTextView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f16755k) {
            case 0:
                this.f16756l.setIconNameHardwareLayer(false);
                return;
            default:
                this.f16756l.setIconNameHardwareLayer(false);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f16755k) {
            case 0:
                this.f16756l.setIconNameHardwareLayer(false);
                return;
            default:
                this.f16756l.setIconNameHardwareLayer(false);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f16755k) {
            case 0:
                BubbleTextView bubbleTextView = this.f16756l;
                bubbleTextView.f16592n1 = true;
                bubbleTextView.setIconNameHardwareLayer(true);
                CustomIconView customIconView = bubbleTextView.f16588g1;
                customIconView.getLeft();
                customIconView.getTop();
                float left = customIconView.getLeft();
                int i6 = bubbleTextView.f16578W0;
                bubbleTextView.setPivotX((i6 / 2.0f) + left);
                bubbleTextView.setPivotY((i6 / 2.0f) + customIconView.getTop());
                super.onAnimationStart(animator);
                return;
            default:
                super.onAnimationStart(animator);
                this.f16756l.setIconNameHardwareLayer(true);
                return;
        }
    }
}
