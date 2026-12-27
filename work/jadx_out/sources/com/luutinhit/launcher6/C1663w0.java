package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: com.luutinhit.launcher6.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1663w0 extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: p, reason: collision with root package name */
    public static ViewTreeObserverOnDrawListenerC1659v0 f19361p;

    /* renamed from: q, reason: collision with root package name */
    public static long f19362q;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f19363r;

    /* renamed from: k, reason: collision with root package name */
    public View f19364k;

    /* renamed from: l, reason: collision with root package name */
    public long f19365l;

    /* renamed from: m, reason: collision with root package name */
    public long f19366m = -1;

    /* renamed from: n, reason: collision with root package name */
    public boolean f19367n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f19368o;

    public C1663w0(ObjectAnimator objectAnimator, View view) {
        this.f19364k = view;
        objectAnimator.addUpdateListener(this);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ValueAnimator valueAnimator = (ValueAnimator) animator;
        valueAnimator.addUpdateListener(this);
        onAnimationUpdate(valueAnimator);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z5;
        long j6;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (this.f19366m == -1) {
                this.f19365l = f19362q;
                this.f19366m = currentTimeMillis;
            }
            long currentPlayTime = valueAnimator.getCurrentPlayTime();
            if (Float.compare(1.0f, valueAnimator.getAnimatedFraction()) == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!this.f19367n && f19363r && currentPlayTime < valueAnimator.getDuration() && !z5) {
                this.f19367n = true;
                long j7 = f19362q - this.f19365l;
                View view = this.f19364k;
                if (j7 == 0) {
                    j6 = 1000;
                    if (currentTimeMillis < this.f19366m + 1000 && currentPlayTime > 0) {
                        view.getRootView().invalidate();
                        valueAnimator.setCurrentPlayTime(0L);
                        this.f19367n = false;
                    }
                } else {
                    j6 = 1000;
                }
                if (j7 == 1) {
                    long j8 = this.f19366m;
                    if (currentTimeMillis < j8 + j6 && !this.f19368o && currentTimeMillis > j8 + 16 && currentPlayTime > 16) {
                        valueAnimator.setCurrentPlayTime(16L);
                        this.f19368o = true;
                        this.f19367n = false;
                    }
                }
                if (j7 > 1) {
                    view.post(new RunnableC1672y1(3, this, valueAnimator));
                }
                this.f19367n = false;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
