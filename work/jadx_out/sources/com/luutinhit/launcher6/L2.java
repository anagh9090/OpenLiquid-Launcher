package com.luutinhit.launcher6;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public final class L2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17113k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f17114l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ O2 f17115m;

    public L2(O2 o22, int i6, int i7) {
        this.f17115m = o22;
        this.f17113k = i6;
        this.f17114l = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        int i7;
        int i8;
        O2 o22 = this.f17115m;
        int i9 = this.f17113k;
        o22.n0(i9);
        int i10 = this.f17114l;
        if (i10 < i9) {
            i6 = -1;
        } else {
            i6 = 1;
        }
        if (i10 < i9) {
            i7 = i10 + 1;
        } else {
            i7 = i9;
        }
        if (i10 > i9) {
            i8 = i10 - 1;
        } else {
            i8 = i9;
        }
        while (i7 <= i8) {
            View childAt = o22.getChildAt(i7);
            int J2 = o22.J(i7) + o22.getViewportOffsetX();
            int J5 = o22.J(i7 + i6) + o22.getViewportOffsetX();
            AnimatorSet animatorSet = (AnimatorSet) childAt.getTag(100);
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            childAt.setTranslationX(J2 - J5);
            AnimatorSet animatorSet2 = new AnimatorSet();
            Matrix matrix = O2.f17202u0;
            animatorSet2.setDuration(Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT);
            animatorSet2.playTogether(ObjectAnimator.ofFloat(childAt, "translationX", 0.0f));
            animatorSet2.start();
            childAt.setTag(animatorSet2);
            i7++;
        }
        o22.removeView(o22.f17241l0);
        o22.addView(o22.f17241l0, i9);
        o22.f17245n0 = -1;
        PageIndicatorSpotlight pageIndicatorSpotlight = o22.f17235h0;
        if (pageIndicatorSpotlight != null) {
            pageIndicatorSpotlight.setActiveMarker(o22.getNextPage());
        }
    }
}
